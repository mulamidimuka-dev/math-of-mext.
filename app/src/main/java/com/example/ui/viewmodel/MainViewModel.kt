package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.curriculum.DiagnosticBank
import com.example.data.local.ActivityEntity
import com.example.data.local.AppPreferences
import com.example.data.local.AppPreferencesState
import com.example.data.local.AttemptEntity
import com.example.data.local.AvatarProfileEntity
import com.example.data.local.ChapterEntity
import com.example.data.local.LessonEntity
import com.example.data.local.MathOfMextDatabase
import com.example.data.local.ModuleEntity
import com.example.data.local.UserStatsEntity
import com.example.data.repository.LearningRepository
import com.example.domain.engine.DeterministicMathEngine
import com.example.domain.engine.DiagnosticEngine
import com.example.domain.engine.GuideEngine
import com.example.domain.engine.VerificationResult
import com.example.domain.model.AcademicRank
import com.example.domain.model.AcademicRanks
import com.example.domain.model.DiagnosticQuestion
import com.example.domain.model.DiagnosticReport
import com.example.domain.model.DiagnosticTopic
import com.example.domain.model.GuideCompanionState
import com.example.domain.model.MasteryCriteria
import com.example.domain.model.MasteryStatus
import com.example.domain.model.PerformanceTier
import com.example.domain.model.RemediationPlan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class AppShellState(
    val isReady: Boolean = false,
    val preferences: AppPreferencesState = AppPreferencesState(),
    val modules: List<ModuleEntity> = emptyList(),
    val stats: UserStatsEntity = UserStatsEntity(),
    val avatars: List<AvatarProfileEntity> = emptyList(),
    val recentAttempts: List<AttemptEntity> = emptyList(),
    // "Programme du jour" (31/12/2026) : le calendrier jour par jour (Mois 1 en cours de
    // construction), ordonné par programDay croissant — indépendant de la liste par modules.
    val dailyProgram: List<LessonEntity> = emptyList()
) {
    val masteredCount: Int
        get() = modules.count {
            it.masteryStatus == MasteryStatus.MASTERED.name ||
                it.masteryStatus == MasteryStatus.CONSOLIDATED.name
        }

    val academicRank: AcademicRank
        get() = AcademicRanks.resolve(masteredCount)

    val nextRecommendedModule: ModuleEntity?
        get() = modules.firstOrNull {
            it.masteryStatus == MasteryStatus.IN_PROGRESS.name ||
                it.masteryStatus == MasteryStatus.AVAILABLE.name
        } ?: modules.firstOrNull()

    /**
     * The persistent Guide companion's state (Brilliant-style "where do I start / where did I stop"),
     * recomputed deterministically from already-loaded modules + stats — no extra reads, no AI call.
     */
    val guide: GuideCompanionState?
        get() = GuideEngine.buildState(modules, stats)
}

data class DiagnosticUiState(
    val currentIndex: Int = 0,
    val answersById: Map<String, Boolean> = emptyMap(),
    val rawAnswersByTopic: Map<String, String> = emptyMap(),
    val selectedOption: String = "",
    val lastFeedback: VerificationResult? = null,
    val haltedEarly: Boolean = false,
    val report: DiagnosticReport? = null
) {
    val questions: List<DiagnosticQuestion> get() = DiagnosticBank.QUESTIONS
    val currentQuestion: DiagnosticQuestion? get() = questions.getOrNull(currentIndex)
    val totalCount: Int get() = questions.size
}

data class LessonFeedbackState(
    val activityId: String = "",
    val verification: VerificationResult? = null,
    val latestCriteria: MasteryCriteria? = null,
    val remediation: RemediationPlan? = null
)

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val db = MathOfMextDatabase.getInstance(application)
    private val prefs = AppPreferences(application)
    val repository = LearningRepository(db, prefs)

    private data class ShellSources(
        val pref: AppPreferencesState,
        val mods: List<ModuleEntity>,
        val stats: UserStatsEntity,
        val avatars: List<AvatarProfileEntity>,
        val attempts: List<AttemptEntity>
    )

    val shellState: StateFlow<AppShellState> = combine(
        repository.preferences,
        repository.modules,
        repository.userStats,
        repository.avatars,
        repository.recentAttempts
    ) { pref, mods, stats, avatars, attempts ->
        ShellSources(pref, mods, stats, avatars, attempts)
    }.combine(repository.observeDailyProgram()) { sources, dailyProgram ->
        AppShellState(
            isReady = sources.mods.isNotEmpty(),
            preferences = sources.pref,
            modules = sources.mods,
            stats = sources.stats,
            avatars = sources.avatars,
            recentAttempts = sources.attempts,
            dailyProgram = dailyProgram
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AppShellState()
    )

    private val _diagnosticState = MutableStateFlow(DiagnosticUiState())
    val diagnosticState: StateFlow<DiagnosticUiState> = _diagnosticState.asStateFlow()

    private val _lessonFeedback = MutableStateFlow(LessonFeedbackState())
    val lessonFeedback: StateFlow<LessonFeedbackState> = _lessonFeedback.asStateFlow()

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
        }
    }

    fun completeOnboarding() {
        viewModelScope.launch {
            repository.setOnboardingCompleted(true)
        }
    }

    fun resetDiagnostic() {
        _diagnosticState.value = DiagnosticUiState()
    }

    fun selectDiagnosticOption(option: String) {
        _diagnosticState.value = _diagnosticState.value.copy(selectedOption = option)
    }

    fun submitDiagnosticAnswer() {
        val state = _diagnosticState.value
        val question = state.currentQuestion ?: return
        val answer = state.selectedOption
        if (answer.isBlank()) return

        val verification = DeterministicMathEngine.verifyAnswer(answer, question.expectedAnswer)
        val newAnswers = state.answersById + (question.id to verification.isCorrect)
        val newRaw = state.rawAnswersByTopic + (question.topic.name to answer)

        // Check early halt rule when transitioning out of fundamental items
        val fundamentalResults = mutableMapOf<DiagnosticTopic, Boolean>()
        state.questions.filter { it.topic.isFundamental }.forEach { q ->
            newAnswers[q.id]?.let { fundamentalResults[q.topic] = it }
        }

        val nextIndex = state.currentIndex + 1
        val nextQuestion = state.questions.getOrNull(nextIndex)
        val enteringAdvanced = question.topic.isFundamental &&
            (nextQuestion == null || !nextQuestion.topic.isFundamental)

        if ((enteringAdvanced && DiagnosticEngine.shouldHaltBeforeAdvanced(fundamentalResults)) ||
            nextQuestion == null
        ) {
            val halted = enteringAdvanced && DiagnosticEngine.shouldHaltBeforeAdvanced(fundamentalResults)
            val report = DiagnosticEngine.buildReport(
                questions = state.questions,
                answersById = newAnswers,
                haltedEarly = halted
            )
            _diagnosticState.value = state.copy(
                answersById = newAnswers,
                rawAnswersByTopic = newRaw,
                lastFeedback = verification,
                haltedEarly = halted,
                report = report
            )
            viewModelScope.launch {
                repository.saveDiagnosticReport(report, newRaw)
            }
        } else {
            _diagnosticState.value = state.copy(
                currentIndex = nextIndex,
                answersById = newAnswers,
                rawAnswersByTopic = newRaw,
                selectedOption = "",
                lastFeedback = verification
            )
        }
    }

    fun observeModule(moduleId: String): Flow<ModuleEntity?> = repository.observeModule(moduleId)
    fun observeChapters(moduleId: String): Flow<List<ChapterEntity>> = repository.observeChapters(moduleId)
    fun observeLessons(moduleId: String): Flow<List<LessonEntity>> = repository.observeLessons(moduleId)
    fun observeLesson(lessonId: String): Flow<LessonEntity?> = repository.observeLesson(lessonId)
    fun observeActivities(lessonId: String): Flow<List<ActivityEntity>> = repository.observeActivities(lessonId)

    fun clearLessonFeedback() {
        _lessonFeedback.value = LessonFeedbackState()
    }

    fun submitActivityAnswer(
        activity: ActivityEntity,
        userAnswer: String,
        usedHint: Boolean,
        durationSeconds: Int
    ) {
        val result = DeterministicMathEngine.verifyAnswer(userAnswer, activity.expectedAnswer)
        viewModelScope.launch {
            val (criteria, remediation) = repository.recordAttempt(
                lessonId = activity.lessonId,
                moduleId = activity.moduleId,
                activityId = activity.id,
                userAnswer = userAnswer,
                isCorrect = result.isCorrect,
                usedHint = usedHint,
                durationSeconds = durationSeconds
            )
            _lessonFeedback.value = LessonFeedbackState(
                activityId = activity.id,
                verification = result,
                latestCriteria = criteria,
                remediation = remediation
            )
        }
    }

    fun setPerformanceTier(tier: PerformanceTier) {
        viewModelScope.launch { repository.setPerformanceTier(tier) }
    }

    fun setVoiceEnabled(enabled: Boolean) {
        viewModelScope.launch { repository.setVoiceEnabled(enabled) }
    }

    fun setStudentName(name: String) {
        viewModelScope.launch { repository.setStudentName(name) }
    }

    fun selectAvatar(id: String) {
        viewModelScope.launch { repository.selectAvatar(id) }
    }

    fun updateAvatar(profile: AvatarProfileEntity) {
        viewModelScope.launch { repository.saveAvatar(profile) }
    }

    /**
     * "Je recommence à 0" — the UI must confirm with the user before calling this; it is irreversible.
     */
    fun resetProgressionToZero() {
        viewModelScope.launch {
            repository.resetProgressionToZero()
        }
    }
}

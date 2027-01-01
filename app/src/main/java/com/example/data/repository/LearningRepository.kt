package com.example.data.repository

import com.example.data.curriculum.CurriculumCatalog
import com.example.data.curriculum.StudioCatalog
import com.example.data.local.ActivityEntity
import com.example.data.local.AppPreferences
import com.example.data.local.AppPreferencesState
import com.example.data.local.AttemptEntity
import com.example.data.local.AvatarProfileEntity
import com.example.data.local.ChapterEntity
import com.example.data.local.ChatMessageEntity
import com.example.data.local.DiagnosticResultEntity
import com.example.data.local.LessonEntity
import com.example.data.local.MathOfMextDatabase
import com.example.data.local.ModuleEntity
import com.example.data.local.UserStatsEntity
import com.example.domain.engine.MasteryEngine
import com.example.domain.model.DiagnosticReport
import com.example.domain.model.MasteryCriteria
import com.example.domain.model.MasteryStatus
import com.example.domain.model.PerformanceTier
import com.example.domain.model.RemediationPlan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class LearningRepository(
    private val db: MathOfMextDatabase,
    private val prefs: AppPreferences
) {
    val preferences: Flow<AppPreferencesState> = prefs.state
    val modules: Flow<List<ModuleEntity>> = db.moduleDao().observeAll()
    val recentAttempts: Flow<List<AttemptEntity>> = db.attemptDao().observeRecent()
    val diagnosticResults: Flow<List<DiagnosticResultEntity>> = db.diagnosticDao().observeAll()
    val chatMessages: Flow<List<ChatMessageEntity>> = db.chatDao().observeAll()
    val avatars: Flow<List<AvatarProfileEntity>> = db.avatarDao().observeAll()
    val userStats: Flow<UserStatsEntity> = db.userStatsDao().observe().map { it ?: UserStatsEntity() }

    // "Programme du jour" (31/12/2026) : le calendrier jour par jour, indépendant du classement
    // par module. Utilisé par l'écran "Programme" façon Brilliant/Duolingo.
    fun observeDailyProgram(): Flow<List<LessonEntity>> = db.lessonDao().observeDailyProgram()

    suspend fun ensureSeeded() {
        if (db.moduleDao().count() == 0) {
            val seed = CurriculumCatalog.buildSeed()
            db.moduleDao().insertAll(seed.modules)
            db.chapterDao().insertAll(seed.chapters)
            db.lessonDao().insertAll(seed.lessons)
            db.activityDao().insertAll(seed.activities)
        }
        if (db.avatarDao().count() == 0) {
            db.avatarDao().insertAll(StudioCatalog.DEFAULT_AVATARS)
        }
        if (db.userStatsDao().get() == null) {
            db.userStatsDao().upsert(UserStatsEntity())
        }
    }

    fun observeModule(moduleId: String): Flow<ModuleEntity?> = db.moduleDao().observeById(moduleId)
    fun observeChapters(moduleId: String): Flow<List<ChapterEntity>> = db.chapterDao().observeByModule(moduleId)
    fun observeLessons(moduleId: String): Flow<List<LessonEntity>> = db.lessonDao().observeByModule(moduleId)
    fun observeLesson(lessonId: String): Flow<LessonEntity?> = db.lessonDao().observeById(lessonId)
    fun observeActivities(lessonId: String): Flow<List<ActivityEntity>> = db.activityDao().observeByLesson(lessonId)

    suspend fun getModule(moduleId: String): ModuleEntity? = db.moduleDao().getById(moduleId)
    suspend fun getActivitiesForLesson(lessonId: String): List<ActivityEntity> = db.activityDao().getByLesson(lessonId)
    suspend fun getAttemptsForModule(moduleId: String): List<AttemptEntity> = db.attemptDao().getByModule(moduleId)

    suspend fun setOnboardingCompleted(completed: Boolean) = prefs.setOnboardingCompleted(completed)
    suspend fun setPerformanceTier(tier: PerformanceTier) = prefs.setPerformanceTier(tier)
    suspend fun setVoiceEnabled(enabled: Boolean) = prefs.setVoiceEnabled(enabled)
    suspend fun setStudentName(name: String) = prefs.setStudentName(name)

    suspend fun saveDiagnosticReport(report: DiagnosticReport, rawAnswers: Map<String, String>) {
        db.diagnosticDao().clear()
        val entities = report.topicScores.map { (topic, isCorrect) ->
            DiagnosticResultEntity(
                topicName = topic.name,
                isCorrect = isCorrect,
                isFundamental = topic.isFundamental,
                userAnswer = rawAnswers[topic.name].orEmpty()
            )
        }
        db.diagnosticDao().insertAll(entities)
        prefs.setDiagnosticResult(completed = true, levelFr = report.levelLabelFr)

        // Add welcome message from Professor to persistent chat history
        db.chatDao().insert(
            ChatMessageEntity(
                role = "professor",
                contentFr = "${report.professorMessageFr}\n\nDiagnostic enregistré : ${report.levelLabelFr}.",
                mood = if (report.haltedEarly) "ENCOURAGING" else "CALM",
                verifiedBadge = "Parcours initialisé"
            )
        )
    }

    /**
     * Records a verified attempt, updates RPG XP separately, and recalculates
     * academic mastery & prerequisite unlocks purely from pedagogical evidence.
     */
    suspend fun recordAttempt(
        lessonId: String,
        moduleId: String,
        activityId: String,
        userAnswer: String,
        isCorrect: Boolean,
        usedHint: Boolean,
        durationSeconds: Int
    ): Pair<MasteryCriteria, RemediationPlan?> {
        db.attemptDao().insert(
            AttemptEntity(
                lessonId = lessonId,
                moduleId = moduleId,
                activityId = activityId,
                userAnswer = userAnswer,
                isCorrect = isCorrect,
                usedHint = usedHint,
                durationSeconds = durationSeconds
            )
        )

        // Update RPG progression separately (XP NEVER unlocks lessons!)
        val currentStats = db.userStatsDao().get() ?: UserStatsEntity()
        val gainedXp = if (isCorrect) (if (usedHint) 15 else 30) else 5
        val newXp = currentStats.xp + gainedXp
        val newLevel = 1 + (newXp / 150)
        val newTitle = when {
            newLevel >= 12 -> "Sage Plus Ultra"
            newLevel >= 8 -> "Stratège MEXT"
            newLevel >= 5 -> "Analyste d’Élite"
            newLevel >= 3 -> "Explorateur Algébrique"
            else -> "Apprenti des Nombres"
        }
        db.userStatsDao().upsert(
            currentStats.copy(
                xp = newXp,
                rpgLevel = newLevel,
                rpgTitle = newTitle,
                totalCorrectAnswers = currentStats.totalCorrectAnswers + if (isCorrect) 1 else 0,
                totalExercisesCompleted = currentStats.totalExercisesCompleted + 1,
                pendingSyncEvents = currentStats.pendingSyncEvents + 1
            )
        )

        // "Programme du jour" (31/12/2026) : mise à jour du streak façon Duolingo, UNIQUEMENT si
        // cette tentative porte sur une leçon réellement planifiée dans le calendrier jour par
        // jour (programDay > 0). Les leçons hors-calendrier (révision libre, modules étendus) ne
        // touchent jamais au streak. Basé sur le jour calendaire réel (epoch day), jamais sur le
        // nombre de sessions, pour ne pas compter deux leçons du même jour comme deux jours.
        val attemptedLesson = db.lessonDao().getById(lessonId)
        if (attemptedLesson != null && attemptedLesson.programDay > 0) {
            val todayEpochDay = System.currentTimeMillis() / 86_400_000L
            val refreshedStats = db.userStatsDao().get() ?: UserStatsEntity()
            val updatedStreak = when (todayEpochDay) {
                refreshedStats.lastStreakEpochDay -> refreshedStats.dailyStreak // déjà compté aujourd'hui
                refreshedStats.lastStreakEpochDay + 1 -> refreshedStats.dailyStreak + 1 // jour consécutif
                else -> 1 // premier jour, ou un jour sauté : le streak repart à 1
            }
            db.userStatsDao().upsert(
                refreshedStats.copy(
                    dailyStreak = updatedStreak,
                    lastStreakEpochDay = todayEpochDay,
                    lastCompletedProgramDay = maxOf(attemptedLesson.programDay, refreshedStats.lastCompletedProgramDay)
                )
            )
        }

        // Recalculate strict academic mastery across all modules
        val allModules = db.moduleDao().getAll().toMutableList()
        val targetModule = allModules.firstOrNull { it.id == moduleId }
        val modActivities = db.activityDao().getByModule(moduleId)
        val modAttempts = db.attemptDao().getByModule(moduleId)
        val criteria = MasteryEngine.evaluateCriteria(modAttempts, modActivities.size)

        if (targetModule != null) {
            val statusMap = allModules.associate {
                it.id to runCatching { MasteryStatus.valueOf(it.masteryStatus) }.getOrDefault(MasteryStatus.LOCKED)
            }.toMutableMap()

            val prereqsMet = MasteryEngine.arePrerequisitesMet(targetModule, statusMap)
            val newStatus = MasteryEngine.resolveStatus(
                module = targetModule,
                criteria = criteria,
                hasAttempts = modAttempts.isNotEmpty(),
                prerequisitesMet = prereqsMet
            )
            statusMap[targetModule.id] = newStatus

            val modLessons = db.lessonDao().getByModule(moduleId)
            val completedLessonsCount = if (newStatus == MasteryStatus.MASTERED || newStatus == MasteryStatus.CONSOLIDATED) {
                modLessons.size
            } else 0

            modLessons.forEach { lesson ->
                db.lessonDao().update(
                    lesson.copy(
                        masteryStatus = newStatus.name,
                        lastScore = criteria.weightedScore
                    )
                )
            }

            db.moduleDao().update(
                targetModule.copy(
                    masteryStatus = newStatus.name,
                    accuracy = criteria.accuracy,
                    comprehension = criteria.comprehension,
                    autonomy = criteria.autonomy,
                    application = criteria.application,
                    stability = criteria.stability,
                    completedLessons = completedLessonsCount,
                    totalLessons = modLessons.size
                )
            )

            // Unlock downstream modules ONLY if prerequisites are now MASTERED or CONSOLIDATED
            allModules.filter { it.id != targetModule.id }.forEach { other ->
                val currentOther = statusMap[other.id] ?: MasteryStatus.LOCKED
                if (currentOther == MasteryStatus.LOCKED && MasteryEngine.arePrerequisitesMet(other, statusMap)) {
                    db.moduleDao().update(other.copy(masteryStatus = MasteryStatus.AVAILABLE.name))
                    db.lessonDao().getByModule(other.id).forEach { l ->
                        if (l.masteryStatus == MasteryStatus.LOCKED.name) {
                            db.lessonDao().update(l.copy(masteryStatus = MasteryStatus.AVAILABLE.name))
                        }
                    }
                    statusMap[other.id] = MasteryStatus.AVAILABLE
                }
            }

            val remediation = MasteryEngine.buildRemediationPlan(targetModule, criteria)
            return criteria to remediation
        }

        return criteria to null
    }

    suspend fun insertChatMessage(
        role: String,
        contentFr: String,
        mood: String = "CALM",
        verifiedBadge: String? = null
    ) {
        db.chatDao().insert(
            ChatMessageEntity(
                role = role,
                contentFr = contentFr,
                mood = mood,
                verifiedBadge = verifiedBadge
            )
        )
    }

    suspend fun clearChatHistory() = db.chatDao().clear()

    suspend fun selectAvatar(id: String) = db.avatarDao().select(id)

    suspend fun saveAvatar(profile: AvatarProfileEntity) = db.avatarDao().upsert(profile)

    /**
     * "Je recommence à 0" — hard reset of ALL academic + RPG progression back to the true starting
     * point (only MOD_00 available, everything else locked), exactly as a fresh install would be.
     * Irreversible by design: the UI must confirm with the user before calling this.
     */
    suspend fun resetProgressionToZero() {
        val allModules = db.moduleDao().getAll()
        allModules.forEach { module ->
            val isRoot = module.number == 0
            db.moduleDao().update(
                module.copy(
                    masteryStatus = if (isRoot) MasteryStatus.AVAILABLE.name else MasteryStatus.LOCKED.name,
                    accuracy = 0f,
                    comprehension = 0f,
                    autonomy = 0f,
                    application = 0f,
                    stability = 0f,
                    completedLessons = 0
                )
            )
            db.lessonDao().getByModule(module.id).forEach { lesson ->
                db.lessonDao().update(
                    lesson.copy(
                        masteryStatus = if (isRoot) MasteryStatus.AVAILABLE.name else MasteryStatus.LOCKED.name,
                        lastScore = 0f
                    )
                )
            }
        }
        db.attemptDao().clearAll()
        db.diagnosticDao().clear()
        db.userStatsDao().upsert(UserStatsEntity())
        prefs.setDiagnosticResult(completed = false, levelFr = "Non évalué")
    }
}

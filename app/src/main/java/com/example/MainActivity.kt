package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ai.configureAppCheck
import com.example.ui.components.CosmicObsidianBackground
import com.example.ui.components.GuideCompanionCard
import com.example.ui.screens.curriculum.CurriculumScreen
import com.example.ui.screens.diagnostic.DiagnosticScreen
import com.example.ui.screens.home.HomeScreen
import com.example.ui.screens.launch.SplashSequenceScreen
import com.example.ui.screens.lesson.LessonScreen
import com.example.ui.screens.mext.MextPrepScreen
import com.example.ui.screens.onboarding.OnboardingScreen
import com.example.ui.screens.professor.ProfessorScreen
import com.example.ui.screens.studio.StudioAndUniverseScreen
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.MathOfMextTheme
import com.example.ui.theme.MidnightSurface
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.VioletCore
import com.example.ui.viewmodel.MainViewModel
import com.example.ui.viewmodel.ProfessorViewModel

private enum class AppStage {
    SPLASH,
    ONBOARDING,
    DIAGNOSTIC,
    MAIN,
    LESSON
}

private enum class MainTab(
    val route: String,
    val labelFr: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME("route_home", "Accueil", Icons.Rounded.Home, Icons.Outlined.Home),
    CURRICULUM("route_curriculum", "Programme", Icons.Rounded.MenuBook, Icons.Outlined.MenuBook),
    PROFESSOR("route_professor", "Prof. IA", Icons.Rounded.AutoAwesome, Icons.Outlined.AutoAwesome),
    MEXT("route_mext", "MEXT", Icons.Rounded.School, Icons.Outlined.School),
    STUDIO("route_studio", "Univers", Icons.Rounded.Public, Icons.Outlined.Public)
}

class MainActivity : ComponentActivity() {
    private val mainViewModel: MainViewModel by viewModels()
    private val professorViewModel: ProfessorViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1 (MANDATORY): Configure Firebase App Check with launch intent before any UI or ViewModel work.
        configureAppCheck(this, intent)

        enableEdgeToEdge()

        setContent {
            MathOfMextTheme {
                MathOfMextApp(
                    mainViewModel = mainViewModel,
                    professorViewModel = professorViewModel
                )
            }
        }
    }
}

@Composable
private fun MathOfMextApp(
    mainViewModel: MainViewModel,
    professorViewModel: ProfessorViewModel
) {
    val shellState by mainViewModel.shellState.collectAsStateWithLifecycle()
    val diagnosticState by mainViewModel.diagnosticState.collectAsStateWithLifecycle()
    val lessonFeedback by mainViewModel.lessonFeedback.collectAsStateWithLifecycle()

    val profMessages by professorViewModel.messages.collectAsStateWithLifecycle()
    val profAiState by professorViewModel.aiState.collectAsStateWithLifecycle()
    val profMood by professorViewModel.mood.collectAsStateWithLifecycle()

    var stage by remember { mutableStateOf(AppStage.SPLASH) }
    var currentTab by remember { mutableStateOf(MainTab.HOME) }
    var activeModuleId by remember { mutableStateOf("MOD_00") }
    // "Programme du jour" (31/12/2026) : quand non-nul, la leçon précise à ouvrir dans le module
    // actif — nécessaire car un module peut avoir plusieurs leçons (ex: MOD_01/MOD_02 scindés en
    // "vraies bases" + approfondissement) et la 1ère leçon n'est plus toujours la bonne cible.
    var activeLessonId by remember { mutableStateOf<String?>(null) }
    var prefillProfPrompt by remember { mutableStateOf<String?>(null) }

    when (stage) {
        AppStage.SPLASH -> {
            SplashSequenceScreen(
                onContinue = {
                    stage = when {
                        !shellState.preferences.onboardingCompleted -> AppStage.ONBOARDING
                        !shellState.preferences.diagnosticCompleted -> AppStage.DIAGNOSTIC
                        else -> AppStage.MAIN
                    }
                }
            )
        }

        AppStage.ONBOARDING -> {
            OnboardingScreen(
                onFinished = {
                    mainViewModel.completeOnboarding()
                    mainViewModel.resetDiagnostic()
                    stage = AppStage.DIAGNOSTIC
                }
            )
        }

        AppStage.DIAGNOSTIC -> {
            DiagnosticScreen(
                state = diagnosticState,
                onSelectOption = mainViewModel::selectDiagnosticOption,
                onSubmitAnswer = mainViewModel::submitDiagnosticAnswer,
                onCompleteToApp = {
                    stage = AppStage.MAIN
                    currentTab = MainTab.HOME
                }
            )
        }

        AppStage.LESSON -> {
            val module by mainViewModel.observeModule(activeModuleId)
                .collectAsStateWithLifecycle(initialValue = null)
            val lessons by mainViewModel.observeLessons(activeModuleId)
                .collectAsStateWithLifecycle(initialValue = emptyList())
            // Cible la leçon précise demandée (ex: "Programme du jour") ; sinon, se rabat sur la
            // 1ère leçon du module (comportement historique, toujours valable pour l'ouverture
            // "libre" d'un module depuis la Carte des compétences).
            val targetLesson = lessons.firstOrNull { it.id == activeLessonId } ?: lessons.firstOrNull()
            val activities by mainViewModel.observeActivities(targetLesson?.id.orEmpty())
                .collectAsStateWithLifecycle(initialValue = emptyList())

            LessonScreen(
                module = module,
                lesson = targetLesson,
                activities = activities,
                feedback = lessonFeedback,
                onSubmitAnswer = mainViewModel::submitActivityAnswer,
                onAskProfessor = { prompt ->
                    prefillProfPrompt = prompt
                    currentTab = MainTab.PROFESSOR
                    stage = AppStage.MAIN
                },
                onBack = {
                    mainViewModel.clearLessonFeedback()
                    activeLessonId = null
                    stage = AppStage.MAIN
                }
            )
        }

        AppStage.MAIN -> {
            val openModule: (String) -> Unit = { modId ->
                activeModuleId = modId
                activeLessonId = null
                mainViewModel.clearLessonFeedback()
                stage = AppStage.LESSON
            }
            // "Programme du jour" : ouvre une leçon PRÉCISE (pas forcément la 1ère du module).
            val openLesson: (String, String) -> Unit = { lessonId, modId ->
                activeModuleId = modId
                activeLessonId = lessonId
                mainViewModel.clearLessonFeedback()
                stage = AppStage.LESSON
            }

            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useRail = maxWidth >= 600.dp
                CosmicObsidianBackground {
                    Scaffold(
                        containerColor = Color.Transparent,
                        contentWindowInsets = WindowInsets.navigationBars,
                        bottomBar = {
                            if (!useRail) {
                                NavigationBar(
                                    containerColor = MidnightSurface.copy(alpha = 0.96f),
                                    tonalElevation = 0.dp
                                ) {
                                    MainTab.entries.forEach { tab ->
                                        val selected = currentTab == tab
                                        NavigationBarItem(
                                            selected = selected,
                                            onClick = { currentTab = tab },
                                            icon = {
                                                Icon(
                                                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                                    contentDescription = tab.labelFr
                                                )
                                            },
                                            label = { Text(tab.labelFr, maxLines = 1) },
                                            colors = NavigationBarItemDefaults.colors(
                                                selectedIconColor = ElectricBlue,
                                                selectedTextColor = TextPrimary,
                                                indicatorColor = VioletCore.copy(alpha = 0.28f),
                                                unselectedIconColor = TextMuted,
                                                unselectedTextColor = TextMuted
                                            ),
                                            modifier = Modifier.testTag("nav_${tab.route}")
                                        )
                                    }
                                }
                            }
                        }
                    ) { innerPadding ->
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .statusBarsPadding()
                                .padding(innerPadding)
                        ) {
                            // Persistent Guide companion (Brilliant-style): visible on EVERY tab,
                            // always says where to start / where the student stopped, and offers
                            // "Je recommence à 0" — never gated by or coupled to the RPG XP/level.
                            GuideCompanionCard(
                                guide = shellState.guide,
                                onContinue = {
                                    shellState.guide?.currentModuleId?.let { openModule(it) }
                                },
                                onConfirmReset = mainViewModel::resetProgressionToZero,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 8.dp)
                            )

                            Row(modifier = Modifier.fillMaxSize()) {
                                if (useRail) {
                                    NavigationRail(
                                        containerColor = MidnightSurface.copy(alpha = 0.96f)
                                    ) {
                                        MainTab.entries.forEach { tab ->
                                            val selected = currentTab == tab
                                            NavigationRailItem(
                                                selected = selected,
                                                onClick = { currentTab = tab },
                                                icon = {
                                                    Icon(
                                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                                        contentDescription = tab.labelFr
                                                    )
                                                },
                                                label = { Text(tab.labelFr, maxLines = 1) },
                                                colors = NavigationRailItemDefaults.colors(
                                                    selectedIconColor = ElectricBlue,
                                                    selectedTextColor = TextPrimary,
                                                    indicatorColor = VioletCore.copy(alpha = 0.28f),
                                                    unselectedIconColor = TextMuted,
                                                    unselectedTextColor = TextMuted
                                                ),
                                                modifier = Modifier.testTag("rail_${tab.route}")
                                            )
                                        }
                                    }
                                }

                                when (currentTab) {
                                MainTab.HOME -> HomeScreen(
                                    state = shellState,
                                    onOpenModule = openModule,
                                    onOpenCurriculum = { currentTab = MainTab.CURRICULUM },
                                    onOpenProfessor = { currentTab = MainTab.PROFESSOR },
                                    onOpenDiagnostic = {
                                        mainViewModel.resetDiagnostic()
                                        stage = AppStage.DIAGNOSTIC
                                    },
                                    onOpenMext = { currentTab = MainTab.MEXT }
                                )

                                MainTab.CURRICULUM -> CurriculumScreen(
                                    modules = shellState.modules,
                                    dailyProgram = shellState.dailyProgram,
                                    stats = shellState.stats,
                                    onOpenModule = openModule,
                                    onOpenLesson = openLesson
                                )

                                MainTab.PROFESSOR -> ProfessorScreen(
                                    messages = profMessages,
                                    aiState = profAiState,
                                    mood = profMood,
                                    voiceEnabled = shellState.preferences.voiceEnabled,
                                    prefillPrompt = prefillProfPrompt,
                                    onPrefillConsumed = { prefillProfPrompt = null },
                                    onSendQuestion = { q, speak ->
                                        professorViewModel.sendQuestion(
                                            question = q,
                                            contextModuleLabel = shellState.nextRecommendedModule?.let { "${it.code} ${it.titleFr}" },
                                            speakResponse = speak
                                        )
                                    },
                                    onSpeakMessage = professorViewModel::speakMessage,
                                    onStopSpeaking = professorViewModel::stopSpeaking,
                                    onClearHistory = professorViewModel::clearHistory,
                                    onDismissError = professorViewModel::dismissError
                                )

                                MainTab.MEXT -> MextPrepScreen(
                                    modules = shellState.modules,
                                    masteredCount = shellState.masteredCount,
                                    onOpenModule = openModule
                                )

                                MainTab.STUDIO -> StudioAndUniverseScreen(
                                    avatars = shellState.avatars,
                                    performanceTier = shellState.preferences.performanceTier,
                                    voiceEnabled = shellState.preferences.voiceEnabled,
                                    pendingSyncEvents = shellState.stats.pendingSyncEvents,
                                    onSelectAvatar = mainViewModel::selectAvatar,
                                    onUpdateAvatar = mainViewModel::updateAvatar,
                                    onSelectPerformanceTier = mainViewModel::setPerformanceTier,
                                    onToggleVoice = mainViewModel::setVoiceEnabled
                                )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

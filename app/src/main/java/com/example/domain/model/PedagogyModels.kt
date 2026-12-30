package com.example.domain.model

enum class MasteryStatus(val labelFr: String) {
    LOCKED("Verrouillé"),
    AVAILABLE("Disponible"),
    IN_PROGRESS("En cours"),
    MASTERED("Maîtrisé"),
    CONSOLIDATED("Consolidé")
}

enum class ActivityType(val labelFr: String) {
    MCQ("Choix multiples"),
    NUMERIC("Réponse numérique"),
    WRITTEN("Réponse rédigée"),
    ORDERING("Classement"),
    MATCHING("Association"),
    EQUATION_BUILDER("Construction d’équation"),
    GRAPH_MANIPULATION("Manipulation de graphique"),
    PROBLEM_SOLVING("Résolution de problème"),
    TIMED("Exercice chronométré"),
    ERROR_DETECTION("Détection d’erreur")
}

enum class DiagnosticTopic(
    val titleFr: String,
    val isFundamental: Boolean,
    val targetModuleId: String
) {
    NUMERATION("Numération", true, "MOD_01"),
    MENTAL_MATH("Calcul mental", true, "MOD_02"),
    ADDITION("Addition", true, "MOD_02"),
    SUBTRACTION("Soustraction", true, "MOD_02"),
    MULTIPLICATION("Multiplication", true, "MOD_02"),
    DIVISION("Division", true, "MOD_02"),
    FRACTIONS("Fractions", true, "MOD_03"),
    DECIMALS("Nombres décimaux", true, "MOD_04"),
    PERCENTAGES("Pourcentages", true, "MOD_05"),
    ALGEBRA("Algèbre", false, "MOD_07"),
    GEOMETRY("Géométrie", false, "MOD_13"),
    FUNCTIONS("Fonctions", false, "MOD_11"),
    LOGIC("Raisonnement logique", false, "MOD_23") // relocalisé le 30/12/2026 (MOD_00 est redevenu le vrai niveau 0)
}

enum class PerformanceTier(
    val labelFr: String,
    val descriptionFr: String,
    val animationScale: Float,
    val maxParticles: Int
) {
    ECO("Économique", "Fluide sur appareils modestes, effets réduits", 0.35f, 8),
    STANDARD("Standard", "Équilibre idéal qualité et autonomie", 0.7f, 18),
    HIGH("Élevé", "Rendu enrichi, ombres et dégradés complets", 1.0f, 32),
    ULTRA("Ultra", "Détails maximaux, 3D WebGL2 haute résolution", 1.25f, 52)
}

enum class ProfessorMood(val labelFr: String) {
    CALM("Serein"),
    ENCOURAGING("Encourageant"),
    ANALYTICAL("Analytique"),
    CELEBRATING("Félicitations"),
    FOCUSED("Concentré")
}

data class MasteryCriteria(
    val accuracy: Float,       // 0..1 Exactitude
    val comprehension: Float,  // 0..1 Compréhension
    val autonomy: Float,       // 0..1 Autonomie (sans indice)
    val application: Float,    // 0..1 Capacité à appliquer
    val stability: Float       // 0..1 Stabilité des acquis
) {
    val weightedScore: Float
        get() = (accuracy * 0.30f + comprehension * 0.25f + autonomy * 0.15f +
            application * 0.20f + stability * 0.10f).coerceIn(0f, 1f)

    val meetsMasteryThreshold: Boolean
        get() = accuracy >= 0.75f && comprehension >= 0.70f &&
            application >= 0.70f && weightedScore >= 0.75f

    val meetsConsolidatedThreshold: Boolean
        get() = accuracy >= 0.90f && comprehension >= 0.85f &&
            autonomy >= 0.80f && application >= 0.85f && stability >= 0.85f
}

data class AcademicRank(
    val code: String,
    val titleFr: String,
    val minMasteredModules: Int
)

object AcademicRanks {
    // Échelle RPG recalibrée sur 24 modules (ajout du 30/12/2026 : MOD_23 "Logique et raisonnement",
    // relocalisé depuis l'ancien MOD_00) et les 3 phases de la reconstruction "Zéro Absolu → Plus Ultra" :
    // Phase 0 (0-4 modules : MOD_00, MOD_01, MOD_02, MOD_21) → Phase 1 (5-18 : MOD_03..MOD_18, MOD_22, MOD_23)
    // → Phase 2 (19-24 : MOD_19, MOD_20 + épreuves).
    val ALL = listOf(
        AcademicRank("E0", "Pré-débutant — Niveau 0", 0),
        AcademicRank("E", "Initié Fondamental", 2),
        AcademicRank("D", "Bâtisseur Numérique", 4),
        AcademicRank("C", "Analyste Algébrique", 8),
        AcademicRank("C+", "Ingénieur des Équations", 11),
        AcademicRank("B", "Stratège Géométrique", 13),
        AcademicRank("B+", "Héros en Devenir", 15),
        AcademicRank("A", "Candidat MEXT", 18),
        AcademicRank("S", "Maître MEXT", 21),
        AcademicRank("S+", "Grand Maître MEXT", 23),
        AcademicRank("PLUS_ULTRA", "Plus Ultra — Ultra Expert MEXT", 24)
    )

    fun resolve(masteredModules: Int): AcademicRank =
        ALL.lastOrNull { masteredModules >= it.minMasteredModules } ?: ALL.first()
}

data class UniverseEnvironment(
    val id: String,
    val name: String,
    val subtitleFr: String,
    val statusFr: String,
    val modes: List<String>
)

data class SecondaryTrack(
    val id: String,
    val nameFr: String,
    val descriptionFr: String,
    val statusFr: String
)

data class DiagnosticQuestion(
    val id: String,
    val topic: DiagnosticTopic,
    val promptFr: String,
    val hintFr: String,
    val expectedAnswer: String,
    val choices: List<String>,
    val explanationFr: String,
    val difficulty: Int // 1 = fondamental, 2 = intermédiaire, 3 = avancé
)

data class DiagnosticReport(
    val levelLabelFr: String,
    val fundamentalScore: Float,
    val advancedScore: Float,
    val haltedEarly: Boolean,
    val haltReasonFr: String?,
    val recommendedModuleIds: List<String>,
    val topicScores: Map<DiagnosticTopic, Boolean>,
    val professorMessageFr: String
)

data class RemediationPlan(
    val moduleId: String,
    val weakestCriterionFr: String,
    val explanationFr: String,
    val recommendedActions: List<String>
)

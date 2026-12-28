package com.example.domain.model

/**
 * The 3 macro-phases of the "Zéro Absolu → Plus Ultra" reconstruction.
 * Purely a display/guidance grouping over ModuleEntity.phase — never used to unlock anything.
 */
enum class GuidePhase(
    val code: String,
    val titleFr: String,
    val taglineFr: String
) {
    ZERO(
        "Phase 0",
        "Zéro Absolu",
        "On repart de zéro : nombres, calcul, formes géométriques de base."
    ),
    FOUNDATIONS(
        "Phase 1",
        "Bases de Tout",
        "Les 8 piliers du MEXT : algèbre, géométrie, fonctions, stats, probabilités, suites…"
    ),
    MEXT_MASTERY(
        "Phase 2",
        "Maîtrise MEXT Réelle",
        "Méthodologie d'examen, sujets réels et examens blancs chronométrés."
    )
}

/**
 * The single source of truth for "where do I start / where did I stop", shown by the persistent
 * Guide companion across every screen (Brilliant-style). Built once by GuideEngine from already-loaded
 * module + stats data — no extra DB reads, no AI call, 100% deterministic and offline.
 */
data class GuideCompanionState(
    val phase: GuidePhase,
    val headlineFr: String,
    val detailFr: String,
    val currentModuleId: String?,
    val currentModuleCode: String?,
    val currentModuleTitleFr: String?,
    val progressInPhase: Float,
    val modulesLeftInPhase: Int,
    val isFreshStart: Boolean,
    val isEverythingMastered: Boolean
)

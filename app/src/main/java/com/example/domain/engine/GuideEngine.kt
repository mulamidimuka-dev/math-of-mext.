package com.example.domain.engine

import com.example.data.local.ModuleEntity
import com.example.data.local.UserStatsEntity
import com.example.domain.model.GuideCompanionState
import com.example.domain.model.GuidePhase
import com.example.domain.model.MasteryStatus

/**
 * Drives the persistent "Guide" companion (Brilliant-style): a single, deterministic answer to
 * "where do I start" and "where did I stop", built strictly from ModuleEntity.sequenceOrder —
 * NEVER from RPG level/XP, which (per the hard architectural rule) can never gate or imply academic
 * progression. This is the backbone of the linear Zéro Absolu → Plus Ultra RPG-style path the user
 * asked for: one true module order, one true "next step", shown everywhere in the app.
 */
object GuideEngine {

    private fun phaseOf(rawPhase: Int): GuidePhase = when (rawPhase) {
        0 -> GuidePhase.ZERO
        2 -> GuidePhase.MEXT_MASTERY
        else -> GuidePhase.FOUNDATIONS
    }

    fun buildState(modules: List<ModuleEntity>, stats: UserStatsEntity): GuideCompanionState? {
        if (modules.isEmpty()) return null

        val ordered = modules.sortedBy { it.sequenceOrder }

        val nothingStartedYet = stats.totalExercisesCompleted == 0 &&
            ordered.all { it.completedLessons == 0 }

        val current = ordered.firstOrNull {
            it.masteryStatus != MasteryStatus.MASTERED.name &&
                it.masteryStatus != MasteryStatus.CONSOLIDATED.name
        }

        val everythingMastered = current == null
        val referencePhaseValue = current?.phase ?: ordered.last().phase
        val phase = phaseOf(referencePhaseValue)

        val modulesInPhase = ordered.filter { it.phase == referencePhaseValue }
        val masteredInPhase = modulesInPhase.count {
            it.masteryStatus == MasteryStatus.MASTERED.name || it.masteryStatus == MasteryStatus.CONSOLIDATED.name
        }
        val progressInPhase = if (modulesInPhase.isEmpty()) 0f
        else masteredInPhase.toFloat() / modulesInPhase.size.toFloat()

        val headline = when {
            everythingMastered -> "Plus Ultra atteint — tous les modules sont maîtrisés !"
            nothingStartedYet -> "On recommence vraiment de zéro."
            current?.masteryStatus == MasteryStatus.IN_PROGRESS.name -> "Tu t'es arrêté ici :"
            else -> "Ta prochaine étape :"
        }

        val detail = when {
            everythingMastered -> "Reviens réviser n'importe quel module, ou lance un examen blanc chronométré."
            current != null -> "${current.code} · ${current.titleFr} — ${phase.taglineFr}"
            else -> phase.taglineFr
        }

        return GuideCompanionState(
            phase = phase,
            headlineFr = headline,
            detailFr = detail,
            currentModuleId = current?.id,
            currentModuleCode = current?.code,
            currentModuleTitleFr = current?.titleFr,
            progressInPhase = progressInPhase,
            modulesLeftInPhase = (modulesInPhase.size - masteredInPhase).coerceAtLeast(0),
            isFreshStart = nothingStartedYet,
            isEverythingMastered = everythingMastered
        )
    }
}

package com.example.domain.engine

import com.example.domain.model.DiagnosticQuestion
import com.example.domain.model.DiagnosticReport
import com.example.domain.model.DiagnosticTopic

/**
 * Adaptive diagnostic engine:
 * - Always checks fundamentals first.
 * - Automatically halts advanced questions when fundamental gaps are detected.
 * - Produces a personalized pathway without deleting mandatory modules.
 */
object DiagnosticEngine {
    const val MAX_FUNDAMENTAL_ERRORS_BEFORE_HALT = 3

    fun shouldHaltBeforeAdvanced(
        fundamentalResults: Map<DiagnosticTopic, Boolean>
    ): Boolean {
        val errors = fundamentalResults.values.count { !it }
        return errors >= MAX_FUNDAMENTAL_ERRORS_BEFORE_HALT
    }

    fun buildReport(
        questions: List<DiagnosticQuestion>,
        answersById: Map<String, Boolean>,
        haltedEarly: Boolean
    ): DiagnosticReport {
        val topicScores = mutableMapOf<DiagnosticTopic, Boolean>()
        questions.forEach { q ->
            answersById[q.id]?.let { topicScores[q.topic] = it }
        }

        val fundamentalPairs = questions.filter { it.topic.isFundamental }
            .mapNotNull { q -> answersById[q.id]?.let { q to it } }
        val advancedPairs = questions.filter { !it.topic.isFundamental }
            .mapNotNull { q -> answersById[q.id]?.let { q to it } }

        val fundamentalScore = if (fundamentalPairs.isEmpty()) 0f
        else fundamentalPairs.count { it.second }.toFloat() / fundamentalPairs.size

        val advancedScore = if (advancedPairs.isEmpty()) 0f
        else advancedPairs.count { it.second }.toFloat() / advancedPairs.size

        val levelLabel = when {
            haltedEarly || fundamentalScore < 0.55f -> "Niveau 0 — Bases fondamentales à bâtir"
            fundamentalScore < 0.85f -> "Niveau 1 — Consolidation arithmétique"
            advancedScore < 0.50f -> "Niveau 2 — Transition algébrique"
            advancedScore < 0.85f -> "Niveau 3 — Préparation MEXT intermédiaire"
            else -> "Niveau 4 — Candidat MEXT avancé"
        }

        val recommended = topicScores
            .filterValues { !it }
            .keys
            .map { it.targetModuleId }
            .distinct()
            .ifEmpty { listOf("MOD_00") }

        val haltReason = if (haltedEarly) {
            "Plusieurs lacunes fondamentales ont été détectées. L’évaluation avancée a été interrompue pour vous éviter toute surcharge inutile : nous commençons par des fondations solides sans supprimer de chapitre."
        } else null

        val message = if (haltedEarly) {
            "Bienvenue dans Mathematics Infinite ! Le niveau zéro est un excellent point de départ : nous allons construire ensemble des bases inébranlables du Module 00 jusqu’à l’examen MEXT — et bien au-delà."
        } else if (fundamentalScore >= 0.85f && advancedScore >= 0.75f) {
            "Excellente maîtrise de base ! Votre parcours conserve l’intégralité des chapitres obligatoires pour sécuriser vos prérequis avant les examens blancs MEXT."
        } else {
            "Diagnostic terminé avec succès. J’ai identifié les chapitres prioritaires à consolider tout en gardant un parcours complet et progressif."
        }

        return DiagnosticReport(
            levelLabelFr = levelLabel,
            fundamentalScore = fundamentalScore,
            advancedScore = advancedScore,
            haltedEarly = haltedEarly,
            haltReasonFr = haltReason,
            recommendedModuleIds = recommended,
            topicScores = topicScores,
            professorMessageFr = message
        )
    }
}

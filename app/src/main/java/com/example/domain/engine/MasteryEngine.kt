package com.example.domain.engine

import com.example.data.local.AttemptEntity
import com.example.data.local.ModuleEntity
import com.example.domain.model.MasteryCriteria
import com.example.domain.model.MasteryStatus
import com.example.domain.model.RemediationPlan

/**
 * Prerequisite and 5-dimension pedagogical mastery engine.
 * XP / RPG levels can NEVER unlock or validate a module here.
 */
object MasteryEngine {

    fun parsePrerequisites(csv: String): List<String> =
        csv.split(",").map { it.trim() }.filter { it.isNotEmpty() }

    fun evaluateCriteria(attempts: List<AttemptEntity>, expectedActivitiesCount: Int): MasteryCriteria {
        if (attempts.isEmpty()) {
            return MasteryCriteria(0f, 0f, 0f, 0f, 0f)
        }

        // Latest attempt per activity determines current accuracy & coverage
        val latestByActivity = attempts.groupBy { it.activityId }
            .mapValues { (_, list) -> list.maxByOrNull { it.timestampMs }!! }

        val correctCount = latestByActivity.values.count { it.isCorrect }
        val denominator = expectedActivitiesCount.coerceAtLeast(latestByActivity.size).coerceAtLeast(1)
        val accuracy = correctCount.toFloat() / denominator.toFloat()

        // Comprehension rewards solving without repeated failures on the same item
        val firstTrySuccess = attempts.groupBy { it.activityId }
            .count { (_, list) -> list.minByOrNull { it.timestampMs }?.isCorrect == true }
        val comprehension = (firstTrySuccess.toFloat() / denominator.toFloat())
            .coerceAtLeast(accuracy * 0.85f)

        // Autonomy measures share of correct answers completed without a hint
        val correctAttempts = latestByActivity.values.filter { it.isCorrect }
        val noHintCorrect = correctAttempts.count { !it.usedHint }
        val autonomy = if (correctAttempts.isEmpty()) 0f
        else noHintCorrect.toFloat() / correctAttempts.size.toFloat()

        // Application reflects completion ratio across the module's exercises
        val application = (latestByActivity.size.toFloat() / denominator.toFloat()).coerceIn(0f, 1f)

        // Stability rewards repeat success or multiple consistent valid attempts
        val stability = if (attempts.size >= denominator + 1 && accuracy >= 0.85f) {
            0.9f
        } else {
            (accuracy * 0.7f + autonomy * 0.3f).coerceIn(0f, 1f)
        }

        return MasteryCriteria(
            accuracy = accuracy.coerceIn(0f, 1f),
            comprehension = comprehension.coerceIn(0f, 1f),
            autonomy = autonomy.coerceIn(0f, 1f),
            application = application.coerceIn(0f, 1f),
            stability = stability.coerceIn(0f, 1f)
        )
    }

    fun resolveStatus(
        module: ModuleEntity,
        criteria: MasteryCriteria,
        hasAttempts: Boolean,
        prerequisitesMet: Boolean
    ): MasteryStatus {
        if (!prerequisitesMet && module.number != 0) return MasteryStatus.LOCKED
        if (criteria.meetsConsolidatedThreshold) return MasteryStatus.CONSOLIDATED
        if (criteria.meetsMasteryThreshold) return MasteryStatus.MASTERED
        if (hasAttempts) return MasteryStatus.IN_PROGRESS
        return MasteryStatus.AVAILABLE
    }

    fun arePrerequisitesMet(
        module: ModuleEntity,
        statusMap: Map<String, MasteryStatus>
    ): Boolean {
        val prereqs = parsePrerequisites(module.prerequisitesCsv)
        if (prereqs.isEmpty()) return true
        return prereqs.all { prereqId ->
            val st = statusMap[prereqId]
            st == MasteryStatus.MASTERED || st == MasteryStatus.CONSOLIDATED
        }
    }

    fun buildRemediationPlan(
        module: ModuleEntity,
        criteria: MasteryCriteria
    ): RemediationPlan? {
        if (criteria.meetsMasteryThreshold) return null

        val ranked = listOf(
            "Exactitude" to criteria.accuracy,
            "Compréhension" to criteria.comprehension,
            "Autonomie (sans indice)" to criteria.autonomy,
            "Application" to criteria.application,
            "Stabilité des acquis" to criteria.stability
        ).minByOrNull { it.second }!!

        val explanation = when (ranked.first) {
            "Exactitude" -> "Certaines réponses restent erronées dans ${module.titleFr}. Relisez l’exemple illustré et reprenez chaque étape de calcul."
            "Compréhension" -> "Le concept de base n’est pas encore stabilisé. Demandez une explication reformulée au Professeur IA."
            "Autonomie (sans indice)" -> "Vous réussissez avec des indices : refaites les exercices sans aide pour sécuriser votre niveau examen."
            "Application" -> "Terminez l’ensemble des activités du module pour valider la compétence."
            else -> "Repassez une session de révision rapide après une courte pause pour consolider vos acquis."
        }

        return RemediationPlan(
            moduleId = module.id,
            weakestCriterionFr = ranked.first,
            explanationFr = explanation,
            recommendedActions = listOf(
                "Revoir la section « Exemple illustré » de ${module.code}",
                "Refaire les activités manquées sans utiliser d’indice",
                "Solliciter le Professeur IA sur votre point de blocage précis"
            )
        )
    }
}

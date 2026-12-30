package com.example

import com.example.data.curriculum.CurriculumCatalog
import com.example.data.curriculum.DiagnosticBank
import com.example.data.local.AttemptEntity
import com.example.data.local.UserStatsEntity
import com.example.domain.engine.DeterministicMathEngine
import com.example.domain.engine.DiagnosticEngine
import com.example.domain.engine.GuideEngine
import com.example.domain.engine.MasteryEngine
import com.example.domain.model.DiagnosticTopic
import com.example.domain.model.GuidePhase
import com.example.domain.model.MasteryStatus
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MathOfMextEnginesTest {

    @Test
    fun deterministicEngine_verifiesEquivalentFractionsAndDecimals() {
        assertTrue(DeterministicMathEngine.verifyAnswer("3/4", "0.75").isCorrect)
        assertTrue(DeterministicMathEngine.verifyAnswer("0,75", "3/4").isCorrect)
        assertTrue(DeterministicMathEngine.verifyAnswer("11/12", "2/3 + 1/4").isCorrect)
        assertTrue(DeterministicMathEngine.verifyAnswer("sqrt(144)", "12").isCorrect)
        assertTrue(DeterministicMathEngine.verifyAnswer("2^4", "16").isCorrect)
    }

    @Test
    fun deterministicEngine_rejectsIncorrectAnswers() {
        assertFalse(DeterministicMathEngine.verifyAnswer("2/6", "3/4").isCorrect)
        assertFalse(DeterministicMathEngine.verifyAnswer("3", "-3").isCorrect)
        assertFalse(DeterministicMathEngine.verifyAnswer("", "12").isCorrect)
        assertFalse(DeterministicMathEngine.verifyAnswer("41", "42").isCorrect)
    }

    @Test
    fun deterministicEngine_auditsEqualityClaims() {
        val ok = DeterministicMathEngine.auditEqualityClaim("Donc 2+3*4 = 14")
        assertNotNull(ok)
        assertTrue(ok!!.startsWith("Vérifié"))

        val bad = DeterministicMathEngine.auditEqualityClaim("Donc 2+3*4 = 20")
        assertNotNull(bad)
        assertTrue(bad!!.startsWith("Alerte"))
    }

    @Test
    fun curriculumCatalog_containsAll24Modules_andOnlyMod00IsAvailable() {
        val seed = CurriculumCatalog.buildSeed()
        // 24 depuis le 30/12/2026 : ajout de MOD_23 "Logique et raisonnement", relocalisé depuis
        // l'ancien MOD_00 (contenu trop avancé — implication/contraposée — pour un vrai niveau 0).
        assertEquals(24, seed.modules.size)
        val available = seed.modules.filter { it.masteryStatus == MasteryStatus.AVAILABLE.name }
        assertEquals(1, available.size)
        assertEquals("MOD_00", available.first().id)

        // Ensure zero empty modules
        seed.modules.forEach { mod ->
            val modLessons = seed.lessons.filter { it.moduleId == mod.id }
            val modActivities = seed.activities.filter { it.moduleId == mod.id }
            assertTrue("${mod.id} should have at least 1 lesson", modLessons.isNotEmpty())
            assertTrue("${mod.id} should have at least 2 activities", modActivities.size >= 2)
        }
    }

    @Test
    fun curriculumCatalog_sequenceOrderPlacesMod21And22AtTheirTruePedagogicalPosition() {
        val seed = CurriculumCatalog.buildSeed()

        // sequenceOrder must be a clean 0..23 permutation (never equal to the fixed `number` field
        // for MOD_21/MOD_22/MOD_23, which were inserted later without renumbering existing modules).
        val sequenceOrders = seed.modules.map { it.sequenceOrder }.sorted()
        assertEquals((0..23).toList(), sequenceOrders)

        val ordered = seed.modules.sortedBy { it.sequenceOrder }
        val orderedIds = ordered.map { it.id }

        // MOD_21 (Formes géométriques de base, phase 0) belongs right after MOD_02 and before MOD_03.
        assertTrue(orderedIds.indexOf("MOD_21") > orderedIds.indexOf("MOD_02"))
        assertTrue(orderedIds.indexOf("MOD_21") < orderedIds.indexOf("MOD_03"))

        // MOD_22 (Vecteurs, phase 1) belongs right after MOD_13 and before MOD_14.
        assertTrue(orderedIds.indexOf("MOD_22") > orderedIds.indexOf("MOD_13"))
        assertTrue(orderedIds.indexOf("MOD_22") < orderedIds.indexOf("MOD_14"))

        // MOD_23 (Logique et raisonnement, relocalisé depuis l'ancien MOD_00 le 30/12/2026) belongs
        // right after MOD_09 and before MOD_10 — only once the algebra prerequisites (MOD_08) are in place.
        assertTrue(orderedIds.indexOf("MOD_23") > orderedIds.indexOf("MOD_09"))
        assertTrue(orderedIds.indexOf("MOD_23") < orderedIds.indexOf("MOD_10"))

        // Ordering by `number` ASC (the old, buggy behavior) would instead push both to the very end —
        // guard explicitly against ever regressing back to that.
        val orderedByNumberIds = seed.modules.sortedBy { it.number }.map { it.id }
        assertTrue(orderedByNumberIds.indexOf("MOD_21") > orderedByNumberIds.indexOf("MOD_18"))
    }

    @Test
    fun guideEngine_pointsToMod00OnFreshStart_andNeverUsesRpgStatsToDecide() {
        val seed = CurriculumCatalog.buildSeed()
        val freshGuide = GuideEngine.buildState(seed.modules, UserStatsEntity())
        assertNotNull(freshGuide)
        assertEquals("MOD_00", freshGuide!!.currentModuleId)
        assertEquals(GuidePhase.ZERO, freshGuide.phase)
        assertTrue(freshGuide.isFreshStart)

        // A sky-high RPG level/XP must NEVER change which module the Guide recommends:
        // only ModuleEntity.masteryStatus (academic truth) can do that.
        val highRpgStats = UserStatsEntity(xp = 999_999, rpgLevel = 99, totalExercisesCompleted = 500)
        val guideWithHighRpg = GuideEngine.buildState(seed.modules, highRpgStats)
        assertEquals(freshGuide.currentModuleId, guideWithHighRpg!!.currentModuleId)
    }

    @Test
    fun masteryEngine_locksDownstreamUntilPrerequisitesMastered() {
        val seed = CurriculumCatalog.buildSeed()
        val mod00 = seed.modules.first { it.id == "MOD_00" }
        val mod01 = seed.modules.first { it.id == "MOD_01" }

        val initialMap = seed.modules.associate {
            it.id to MasteryStatus.valueOf(it.masteryStatus)
        }
        assertFalse(MasteryEngine.arePrerequisitesMet(mod01, initialMap))

        // Perfect independent attempts on MOD_00 activities unlock MOD_01
        // (réponses conformes au contenu "vrai niveau 0" de MOD_00 depuis le 30/12/2026 : compter/comparer)
        val attempts = listOf(
            AttemptEntity(1, "L00_1", "MOD_00", "A00_1", "4", true, false, 12, 100L),
            AttemptEntity(2, "L00_1", "MOD_00", "A00_2", "21", true, false, 10, 200L),
            AttemptEntity(3, "L00_1", "MOD_00", "A00_3", "13", true, false, 14, 300L),
            AttemptEntity(4, "L00_1", "MOD_00", "A00_1", "4", true, false, 9, 400L)
        )
        val criteria = MasteryEngine.evaluateCriteria(attempts, 3)
        val status = MasteryEngine.resolveStatus(mod00, criteria, true, true)
        assertTrue(status == MasteryStatus.MASTERED || status == MasteryStatus.CONSOLIDATED)

        val updatedMap = initialMap + ("MOD_00" to status)
        assertTrue(MasteryEngine.arePrerequisitesMet(mod01, updatedMap))
    }

    @Test
    fun masteryEngine_generatesRemediationWhenFailed() {
        val seed = CurriculumCatalog.buildSeed()
        val mod00 = seed.modules.first { it.id == "MOD_00" }
        val failedAttempts = listOf(
            AttemptEntity(1, "L00_1", "MOD_00", "A00_1", "3", false, true, 20, 100L),
            AttemptEntity(2, "L00_1", "MOD_00", "A00_2", "9", false, true, 25, 200L)
        )
        val criteria = MasteryEngine.evaluateCriteria(failedAttempts, 3)
        val remediation = MasteryEngine.buildRemediationPlan(mod00, criteria)
        assertNotNull(remediation)
        assertTrue(remediation!!.recommendedActions.isNotEmpty())
    }

    @Test
    fun diagnosticEngine_haltsEarlyOnFundamentalGaps() {
        val gaps = mapOf(
            DiagnosticTopic.NUMERATION to false,
            DiagnosticTopic.MENTAL_MATH to false,
            DiagnosticTopic.FRACTIONS to false,
            DiagnosticTopic.ADDITION to true
        )
        assertTrue(DiagnosticEngine.shouldHaltBeforeAdvanced(gaps))

        val report = DiagnosticEngine.buildReport(
            questions = DiagnosticBank.QUESTIONS,
            answersById = mapOf("D01" to false, "D02" to false, "D07" to false),
            haltedEarly = true
        )
        assertTrue(report.haltedEarly)
        assertNotNull(report.haltReasonFr)
        assertTrue(report.levelLabelFr.contains("Niveau 0"))
    }
}

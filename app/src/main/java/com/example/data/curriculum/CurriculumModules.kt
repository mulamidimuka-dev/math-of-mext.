package com.example.data.curriculum

import com.example.data.local.ActivityEntity
import com.example.data.local.ChapterEntity
import com.example.data.local.LessonEntity
import com.example.data.local.ModuleEntity
import com.example.domain.model.ActivityType
import com.example.domain.model.MasteryStatus

data class CurriculumSeed(
    val modules: List<ModuleEntity>,
    val chapters: List<ChapterEntity>,
    val lessons: List<LessonEntity>,
    val activities: List<ActivityEntity>
)

internal data class ModuleBluePrint(
    val id: String,
    val number: Int,
    val code: String,
    val titleFr: String,
    val subtitleFr: String,
    val prereqs: List<String>,
    val estimatedMinutes: Int,
    val isMextCore: Boolean,
    val chapterTitle: String,
    val chapterSummary: String,
    val phase: Int // 0 = Zéro absolu, 1 = Bases de tout (8 piliers MEXT), 2 = Maîtrise MEXT réelle
)

internal val ALL_MODULE_BLUEPRINTS: List<ModuleBluePrint> = listOf(
    // Fix du 30/12/2026 : MOD_00 contenait de la logique formelle (P ⇒ Q, contraposée) — bien trop
    // avancé pour un vrai "niveau 0". Ce contenu est légitime pour la MEXT mais déplacé en MOD_23
    // (phase 1, après les équations). MOD_00 redevient le vrai point de départ : compter et comparer.
    ModuleBluePrint("MOD_00", 0, "M00", "Les nombres et le comptage", "Compter, lire, écrire et comparer les nombres", emptyList(), 20, false, "Premiers pas avec les nombres", "Compter des objets un par un et comparer deux nombres entre 0 et 100.", 0),
    ModuleBluePrint("MOD_01", 1, "M01", "Nombres et numération", "Entiers, relatifs, base décimale et droite graduée", listOf("MOD_00"), 35, false, "Systèmes de nombres", "Maîtriser la valeur de position, l’ordre et la comparaison des nombres.", 0),
    ModuleBluePrint("MOD_02", 2, "M02", "Opérations fondamentales", "Addition, soustraction, multiplication, division et priorités", listOf("MOD_01"), 45, false, "Calcul exact et priorités", "Exécuter les quatre opérations et respecter l’ordre PEMDAS.", 0),
    ModuleBluePrint("MOD_21", 21, "M21", "Formes géométriques de base", "Vocabulaire des figures, périmètres et aires usuelles", listOf("MOD_00"), 40, false, "Géométrie plane élémentaire", "Identifier les figures usuelles et calculer périmètres et aires avec exactitude.", 0),
    ModuleBluePrint("MOD_03", 3, "M03", "Fractions", "Simplification, mise au même dénominateur et opérations", listOf("MOD_02"), 50, true, "Arithmétique fractionnaire", "Additionner, multiplier, diviser et simplifier toute fraction rationnelle.", 1),
    ModuleBluePrint("MOD_04", 4, "M04", "Nombres décimaux", "Écriture décimale, arrondis et passage fraction-décimal", listOf("MOD_03"), 40, false, "Précision décimale", "Convertir, encadrer et calculer sans erreur avec les décimaux.", 1),
    ModuleBluePrint("MOD_05", 5, "M05", "Pourcentages et proportions", "Taux d’évolution, règle de trois et coefficients multiplicateurs", listOf("MOD_04"), 45, true, "Proportionnalité appliquée", "Résoudre les variations en pourcentage et problèmes de mélange.", 1),
    ModuleBluePrint("MOD_06", 6, "M06", "Puissances et racines", "Exposants entiers, notation scientifique et radicaux", listOf("MOD_02", "MOD_03"), 55, true, "Lois des exposants", "Manipuler puissances, racines carrées et rationalisation.", 1),
    ModuleBluePrint("MOD_07", 7, "M07", "Calcul littéral", "Développement, factorisation et identités remarquables", listOf("MOD_06"), 60, true, "Algèbre symbolique", "Transformer des expressions polynomiales avec rigueur.", 1),
    ModuleBluePrint("MOD_08", 8, "M08", "Équations", "Équations du 1er degré, produit nul et quadratiques", listOf("MOD_07"), 65, true, "Résolution algébrique", "Isoler l’inconnue et appliquer le discriminant Δ.", 1),
    ModuleBluePrint("MOD_09", 9, "M09", "Inéquations", "Intervalles, inversion du signe et tableaux de signes", listOf("MOD_08"), 55, true, "Ordre et intervalles", "Résoudre les inéquations linéaires et quadratiques.", 1),
    // Relocalisé depuis MOD_00 le 30/12/2026 : ce contenu (implication, contraposée, contre-exemples)
    // est réel et utile pour la MEXT, mais nécessite déjà l'aisance algébrique des équations/inéquations —
    // il n'a donc plus sa place en tout premier module. Prérequis MOD_08 : il faut déjà manier une équation
    // (ex. x² = 9) pour comprendre les exemples de ce module.
    ModuleBluePrint("MOD_23", 23, "M23", "Logique et raisonnement mathématique", "Implication, contraposée, réciproque et contre-exemples", listOf("MOD_08"), 25, false, "Fondations du raisonnement", "Comprendre les énoncés, quantificateurs et stratégies de démonstration.", 1),
    ModuleBluePrint("MOD_10", 10, "M10", "Systèmes d’équations", "Substitution, combinaison linéaire et déterminant 2×2", listOf("MOD_08"), 60, true, "Systèmes linéaires", "Résoudre des systèmes à deux inconnues avec méthode.", 1),
    ModuleBluePrint("MOD_11", 11, "M11", "Fonctions", "Domaine, image, parité, fonctions affines et quadratiques", listOf("MOD_08", "MOD_09"), 75, true, "Analyse fonctionnelle", "Étudier le comportement des fonctions fondamentales.", 1),
    ModuleBluePrint("MOD_12", 12, "M12", "Graphiques", "Repère cartésien, pente, intersections et transformations", listOf("MOD_11"), 65, true, "Lecture et tracé", "Interpréter courbes, paraboles et décalages graphiques.", 1),
    ModuleBluePrint("MOD_13", 13, "M13", "Géométrie", "Angles, triangles, Pythagore, Thalès et cercles", listOf("MOD_02", "MOD_08"), 70, true, "Géométrie euclidienne", "Calculer aires, longueurs, angles et rapports semblables.", 1),
    ModuleBluePrint("MOD_22", 22, "M22", "Vecteurs", "Coordonnées, produit scalaire et orthogonalité", listOf("MOD_13", "MOD_11"), 65, true, "Algèbre vectorielle du plan", "Manipuler vecteurs, produit scalaire et orthogonalité comme au MEXT.", 1),
    ModuleBluePrint("MOD_14", 14, "M14", "Trigonométrie", "sin, cos, tan, cercle trigonométrique et identités", listOf("MOD_13", "MOD_11"), 80, true, "Relations trigonométriques", "Maîtriser les valeurs remarquables et la loi des cosinus.", 1),
    ModuleBluePrint("MOD_15", 15, "M15", "Suites", "Suites arithmétiques, géométriques et sommes partielles", listOf("MOD_06", "MOD_08"), 70, true, "Progressions numériques", "Calculer termes généraux et sommes finies/infinies.", 1),
    ModuleBluePrint("MOD_16", 16, "M16", "Statistiques", "Moyenne, médiane, variance et écart-type", listOf("MOD_05"), 50, false, "Analyse de données", "Synthétiser une série statistique et interpréter la dispersion.", 1),
    ModuleBluePrint("MOD_17", 17, "M17", "Probabilités", "Dénombrement, événements indépendants et conditionnelles", listOf("MOD_03", "MOD_16"), 75, true, "Calcul des chances", "Utiliser combinaisons, arrangements et probabilités conditionnelles.", 1),
    ModuleBluePrint("MOD_18", 18, "M18", "Mathématiques avancées", "Logarithmes, exponentielles, dérivées et intégrales", listOf("MOD_11", "MOD_14", "MOD_15"), 110, true, "Analyse supérieure", "Dériver, intégrer et résoudre des équations exponentielles/log.", 1),
    ModuleBluePrint("MOD_19", 19, "M19", "Préparation spécifique MEXT", "Méthodologie, gestion du temps et types d’exercices originaux", listOf("MOD_10", "MOD_12", "MOD_14", "MOD_17", "MOD_18"), 95, true, "Stratégie d’examen MEXT", "S’entraîner sur des sujets inspirés du format officiel MEXT.", 2),
    ModuleBluePrint("MOD_20", 20, "M20", "Examens blancs", "Épreuves complètes chronométrées avec correction détaillée", listOf("MOD_19"), 120, true, "Simulations complètes", "Valider la maîtrise globale sous conditions réelles d’examen.", 2)
)

object CurriculumCatalog {
    fun buildSeed(): CurriculumSeed {
        val lessons = mutableListOf<LessonEntity>()
        val activities = mutableListOf<ActivityEntity>()
        val chapters = mutableListOf<ChapterEntity>()

        val part1 = buildPart1LessonsAndActivities()
        val part2 = buildPart2LessonsAndActivities()
        val part3 = buildPart3LessonsAndActivities()
        // "Programme du jour" (31/12/2026) — Mois 1, Semaine 1 : Jours 1/2/4/5 (le Jour 3 est
        // déjà L00_1 dans part1). Voir CurriculumDailyProgramWeek1.kt.
        val dailyWeek1 = buildDailyProgramWeek1LessonsAndActivities()
        // "Programme du jour" (02/01/2027) — Mois 1, Semaines 2/3/4 (Jours 6-20) : termine le
        // Mois 1 complet (niveau 0 absolu). Contenu rattaché à MOD_02 (opérations) et MOD_21
        // (géométrie/mesures), bilans sous MOD_00. Voir CurriculumDailyProgramMonth1Weeks234.kt.
        val dailyMonth1Rest = buildDailyProgramMonth1Weeks234LessonsAndActivities()
        lessons.addAll(part1.first)
        lessons.addAll(part2.first)
        lessons.addAll(part3.first)
        lessons.add(buildPart3Lessons2())
        lessons.add(buildPart3Lessons3())
        lessons.addAll(dailyWeek1.first)
        lessons.addAll(dailyMonth1Rest.first)
        activities.addAll(part1.second)
        activities.addAll(part2.second)
        activities.addAll(part3.second)
        activities.addAll(dailyWeek1.second)
        activities.addAll(dailyMonth1Rest.second)

        ALL_MODULE_BLUEPRINTS.forEach { bp ->
            chapters.add(
                ChapterEntity(
                    id = "${bp.id}_CH1",
                    moduleId = bp.id,
                    orderIndex = 1,
                    titleFr = bp.chapterTitle,
                    summaryFr = bp.chapterSummary
                )
            )
            chapters.add(
                ChapterEntity(
                    id = "${bp.id}_CH2",
                    moduleId = bp.id,
                    orderIndex = 2,
                    titleFr = "Application et validation — ${bp.code}",
                    summaryFr = "Consolidation des acquis et résolution autonome."
                )
            )
        }

        val modules = ALL_MODULE_BLUEPRINTS.mapIndexed { index, bp ->
            val modLessons = lessons.count { it.moduleId == bp.id }
            // STRICT RULE: Only Module 00 starts AVAILABLE. All others stay LOCKED until prerequisites are mastered.
            val initialStatus = if (bp.number == 0) MasteryStatus.AVAILABLE.name else MasteryStatus.LOCKED.name
            ModuleEntity(
                id = bp.id,
                number = bp.number,
                code = bp.code,
                titleFr = bp.titleFr,
                subtitleFr = bp.subtitleFr,
                prerequisitesCsv = bp.prereqs.joinToString(","),
                masteryStatus = initialStatus,
                completedLessons = 0,
                totalLessons = modLessons,
                estimatedMinutes = bp.estimatedMinutes,
                isMextCore = bp.isMextCore,
                phase = bp.phase,
                // The blueprint list above IS the true Zéro Absolu → Plus Ultra curriculum order
                // (that's why MOD_21/MOD_22/MOD_23 sit right after MOD_02/MOD_13/MOD_09 in the list
                // even though their `number` is 21/22/23) — so the declaration index is the real
                // sequenceOrder.
                sequenceOrder = index
            )
        }

        return CurriculumSeed(
            modules = modules,
            chapters = chapters,
            lessons = lessons,
            activities = activities
        )
    }
}

internal fun act(
    id: String,
    lessonId: String,
    moduleId: String,
    order: Int,
    type: ActivityType,
    prompt: String,
    options: List<String> = emptyList(),
    answer: String,
    explanation: String,
    hint: String,
    timeLimitSec: Int = 0
) = ActivityEntity(
    id = id,
    lessonId = lessonId,
    moduleId = moduleId,
    orderIndex = order,
    type = type.name,
    promptFr = prompt,
    optionsCsv = options.joinToString("|"),
    expectedAnswer = answer,
    explanationFr = explanation,
    hintFr = hint,
    timeLimitSeconds = timeLimitSec
)

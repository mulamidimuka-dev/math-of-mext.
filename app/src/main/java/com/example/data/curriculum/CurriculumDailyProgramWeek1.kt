package com.example.data.curriculum

import com.example.data.local.ActivityEntity
import com.example.data.local.LessonEntity
import com.example.domain.model.ActivityType

/**
 * "Programme du jour" (31/12/2026) — Mois 1, Semaine 1 : les Jours 1, 2, 4 et 5 du calendrier
 * jour par jour façon Brilliant/Duolingo (le Jour 3 réutilise L00_1, déjà dans
 * CurriculumLessonsPart1.kt). Contenu ancré dans le vrai programme RDC 1ère année primaire
 * (MEPST — tri/sériation/correspondance terme à terme, numération 0-20, comptage par bonds) et
 * dans le "Niveau 0 : Pré-mathématiques" du plan ALL MIGHT ACADEMY validé le 31/12/2026
 * (reconnaître nombres/symboles, comparer, compter dans les deux sens, dizaines).
 *
 * Toutes ces leçons appartiennent à MOD_00 ("Les nombres et le comptage") — elles ne créent pas
 * de nouveau module, elles détaillent enfin son vrai contenu "niveau 0" jour par jour.
 */
internal fun buildDailyProgramWeek1LessonsAndActivities(): Pair<List<LessonEntity>, List<ActivityEntity>> {
    val lessons = listOf(
        // ---------- JOUR 1 (Lundi) : Trier et compter ----------
        LessonEntity(
            id = "L00_J1", chapterId = "MOD_00_CH1", moduleId = "MOD_00", orderIndex = 1,
            titleFr = "Trier et compter",
            introductionFr = "Avant même de compter des nombres, on apprend à ranger des objets ensemble et à les compter un par un sans en oublier.",
            objectiveFr = "Trier des objets selon un critère (couleur, forme, taille) et compter des objets de 0 à 10 en touchant chacun une seule fois.",
            explanationFr = "1. Trier, c’est regrouper des objets qui se ressemblent selon UN critère choisi (par exemple : tous les objets rouges ensemble).\n" +
                "2. Compter, c’est dire un seul nombre pour chaque objet, dans l’ordre (1, 2, 3…), en touchant chaque objet une seule fois : c’est la « correspondance terme à terme ».\n" +
                "3. Si on compte un objet deux fois, ou si on en oublie un, le résultat est faux — c’est l’erreur la plus fréquente à ce niveau.",
            illustratedExampleFr = "🔴🔵🔴🔵🔴 : en triant par couleur, il y a 3 ronds rouges et 2 ronds bleus. En comptant TOUS les ronds un par un : 1, 2, 3, 4, 5 — il y en a 5 en tout.",
            interactiveDemoPromptFr = "Combien y a-t-il de triangles ? 🔺🔺🔺",
            interactiveDemoFormula = "1, 2, 3 → il y a 3 triangles",
            guidedExerciseFr = "Comptez ces fleurs une par une, dans l’ordre : 🌸🌸🌸🌸.",
            guidedSolutionFr = "1 (première fleur), 2 (deuxième), 3 (troisième), 4 (quatrième) — il y a 4 fleurs. On ne recompte jamais la même fleur deux fois.",
            independentExerciseFr = "Combien y a-t-il d’étoiles ? ⭐⭐⭐⭐⭐⭐⭐",
            detailedCorrectionFr = "En touchant chaque étoile une seule fois en comptant : 1, 2, 3, 4, 5, 6, 7 — il y a 7 étoiles.",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude pour débloquer le Jour 2.",
            summaryFr = "Trier regroupe des objets semblables ; compter associe un seul nombre à chaque objet, dans l’ordre, sans en sauter ni en recompter.",
            revisionTipFr = "En cas de doute, pointez chaque objet du doigt en disant le nombre à voix haute : le doigt ne doit jamais toucher deux fois le même objet.",
            masteryStatus = "AVAILABLE",
            programDay = 1, programWeek = 1, programMonth = 1, dayLabelFr = "Lundi"
        ),
        // ---------- JOUR 2 (Mardi) : Les nombres de 10 à 20 ----------
        LessonEntity(
            id = "L00_J2", chapterId = "MOD_00_CH1", moduleId = "MOD_00", orderIndex = 2,
            titleFr = "Les nombres de 10 à 20",
            introductionFr = "Après avoir compté jusqu’à 10, on continue : entre 10 et 20, chaque nombre est « une dizaine complète » plus un petit reste.",
            objectiveFr = "Compter de 10 à 20, lire et écrire ces nombres, et comprendre que chacun est fait d’une dizaine (10) plus des unités.",
            explanationFr = "1. 10 veut dire « 1 paquet complet de dix ». On l’appelle une dizaine.\n" +
                "2. 11 = 1 dizaine + 1 unité. 12 = 1 dizaine + 2 unités. Et ainsi de suite jusqu’à 19 = 1 dizaine + 9 unités.\n" +
                "3. 20 veut dire « 2 paquets complets de dix » : 2 dizaines + 0 unité.",
            illustratedExampleFr = "📦(10)+✏️✏️✏️ = 13 : un paquet complet de 10 crayons, plus 3 crayons seuls, ça fait 13 crayons en tout.",
            interactiveDemoPromptFr = "📦(10)+✏️✏️✏️✏️✏️ : combien de crayons en tout ?",
            interactiveDemoFormula = "10 + 5 = 15",
            guidedExerciseFr = "Un paquet complet de 10 billes, plus 7 billes seules : combien de billes en tout ?",
            guidedSolutionFr = "10 + 7 = 17. Le paquet complet donne toujours le « 1 » des dizaines, et les billes seules donnent le chiffre des unités.",
            independentExerciseFr = "Écrivez en chiffres le nombre « dix-neuf ».",
            detailedCorrectionFr = "« Dix-neuf » = 1 dizaine (10) + 9 unités = 19.",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude pour débloquer le Jour 3.",
            summaryFr = "Entre 10 et 20, chaque nombre est une dizaine complète (10) plus un nombre d’unités de 0 à 9.",
            revisionTipFr = "Pensez toujours « un paquet de dix » + « ce qui reste tout seul ».",
            masteryStatus = "AVAILABLE",
            programDay = 2, programWeek = 1, programMonth = 1, dayLabelFr = "Mardi"
        ),
        // ---------- JOUR 4 (Jeudi) : Compter par bonds (2, 5, 10) ----------
        LessonEntity(
            id = "L00_J4", chapterId = "MOD_00_CH2", moduleId = "MOD_00", orderIndex = 4,
            titleFr = "Compter par bonds : par 2, par 5, par 10",
            introductionFr = "On peut compter plus vite en « sautant » toujours du même nombre de pas — c’est très utile pour aller plus vite, et plus tard pour les multiplications.",
            objectiveFr = "Compter par bonds de 2, de 5 et de 10 à partir de 0, et reconnaître une suite de bonds incomplète.",
            explanationFr = "1. Compter par 2 : 2, 4, 6, 8, 10… (on ajoute toujours 2 au nombre précédent).\n" +
                "2. Compter par 5 : 5, 10, 15, 20… (on ajoute toujours 5).\n" +
                "3. Compter par 10 : 10, 20, 30, 40… (on ajoute toujours 10). C’est le moyen le plus rapide de compter de grandes quantités.",
            illustratedExampleFr = "👟👟 👟👟 👟👟 : 3 paires de chaussures. En comptant par 2 : 2 (1ère paire), 4 (2e paire), 6 (3e paire) — il y a 6 chaussures.",
            interactiveDemoPromptFr = "Quel nombre vient juste après dans la suite : 5, 10, 15, … ?",
            interactiveDemoFormula = "15 + 5 = 20",
            guidedExerciseFr = "Complétez la suite en comptant par 10 : 10, 20, 30, __, 50.",
            guidedSolutionFr = "Après 30, on ajoute encore 10 : 30 + 10 = 40.",
            independentExerciseFr = "Complétez la suite en comptant par 2 : 2, 4, 6, 8, __.",
            detailedCorrectionFr = "On ajoute 2 à 8 : 8 + 2 = 10.",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude pour débloquer le Jour 5.",
            summaryFr = "Compter par bonds, c’est ajouter toujours le même nombre (2, 5 ou 10) pour avancer plus vite dans le comptage.",
            revisionTipFr = "Si vous hésitez, revenez au comptage un par un pour vérifier, puis reprenez le rythme par bonds.",
            masteryStatus = "AVAILABLE",
            programDay = 4, programWeek = 1, programMonth = 1, dayLabelFr = "Jeudi"
        ),
        // ---------- JOUR 5 (Vendredi) : Bilan de la semaine 1 ----------
        LessonEntity(
            id = "L00_J5", chapterId = "MOD_00_CH2", moduleId = "MOD_00", orderIndex = 5,
            titleFr = "Bilan de la semaine 1",
            introductionFr = "Une semaine complète de vrai niveau 0 : trier, compter, les nombres jusqu’à 20, et compter par bonds. C’est le moment de vérifier que tout est bien acquis avant la semaine 2.",
            objectiveFr = "Réviser et valider ensemble : tri et comptage un par un, nombres de 10 à 20, et comptage par bonds de 2/5/10.",
            explanationFr = "1. Rappel Jour 1 : compter un par un, sans sauter ni répéter un objet.\n" +
                "2. Rappel Jour 2 : un nombre entre 10 et 20 est toujours « 1 dizaine + des unités ».\n" +
                "3. Rappel Jour 4 : compter par bonds (2, 5, 10) va plus vite car on ajoute toujours le même nombre.",
            illustratedExampleFr = "🍎🍎🍎🍎🍎🍎🍎🍎🍎🍎🍎🍎🍎🍎 (14 pommes) : un par un → 14. Par 2 → 2,4,6,8,10,12,14. Les deux méthodes donnent le même résultat : 14.",
            interactiveDemoPromptFr = "16, c’est combien de dizaines et combien d’unités ?",
            interactiveDemoFormula = "16 = 1 dizaine + 6 unités",
            guidedExerciseFr = "Comptez par 5 jusqu’à 20 : 5, 10, __, 20.",
            guidedSolutionFr = "Entre 10 et 20 en comptant par 5, on ajoute 5 : 10 + 5 = 15.",
            independentExerciseFr = "Combien y a-t-il de bâtonnets ? |||||||||||||| (comptez-les un par un ou par bonds de 2, comme vous préférez).",
            detailedCorrectionFr = "En comptant un par un ou par bonds de 2 (2,4,6,8,10,12,14), le total est 14 bâtonnets.",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude pour terminer la Semaine 1 et débloquer la Semaine 2.",
            summaryFr = "La Semaine 1 a posé les vraies bases : compter sans erreur, comprendre les dizaines jusqu’à 20, et compter plus vite par bonds.",
            revisionTipFr = "Si un exercice de ce bilan pose problème, retournez revoir le Jour correspondant avant de continuer.",
            masteryStatus = "AVAILABLE",
            programDay = 5, programWeek = 1, programMonth = 1, dayLabelFr = "Vendredi"
        )
    )

    val activities = listOf(
        // Jour 1
        act("A00_J1_1", "L00_J1", "MOD_00", 1, ActivityType.NUMERIC, "Combien y a-t-il de cercles ? ⚪⚪⚪⚪⚪⚪", emptyList(), "6", "En comptant un par un : 1, 2, 3, 4, 5, 6.", "Touchez chaque cercle du doigt en comptant, une seule fois."),
        act("A00_J1_2", "L00_J1", "MOD_00", 2, ActivityType.MCQ, "Parmi ces groupes, lequel contient exactement 5 objets ?", listOf("🍊🍊🍊", "🍊🍊🍊🍊🍊", "🍊🍊🍊🍊🍊🍊🍊", "🍊🍊"), "🍊🍊🍊🍊🍊", "En comptant : 1, 2, 3, 4, 5 — ce groupe a bien 5 oranges.", "Comptez chaque groupe un par un avant de répondre."),
        act("A00_J1_3", "L00_J1", "MOD_00", 3, ActivityType.NUMERIC, "Combien y a-t-il de carrés ? ⬜⬜⬜⬜⬜⬜⬜⬜", emptyList(), "8", "En comptant un par un sans en sauter : 1 à 8.", "Comptez lentement, un carré à la fois."),
        // Jour 2
        act("A00_J2_1", "L00_J2", "MOD_00", 1, ActivityType.NUMERIC, "Quel nombre correspond à « 1 dizaine + 4 unités » ?", emptyList(), "14", "1 dizaine = 10, plus 4 unités = 14.", "Additionnez 10 et le nombre d’unités."),
        act("A00_J2_2", "L00_J2", "MOD_00", 2, ActivityType.MCQ, "Combien d’unités y a-t-il dans le nombre 17 ?", listOf("1", "7", "10", "17"), "7", "17 = 1 dizaine (10) + 7 unités.", "L’unité est le chiffre tout à droite du nombre."),
        act("A00_J2_3", "L00_J2", "MOD_00", 3, ActivityType.NUMERIC, "Écrivez en chiffres le nombre « seize ».", emptyList(), "16", "« Seize » = 1 dizaine (10) + 6 unités = 16.", "Seize est juste après quinze (15)."),
        // Jour 4
        act("A00_J4_1", "L00_J4", "MOD_00", 1, ActivityType.NUMERIC, "Complétez : 4, 6, 8, __, 12 (comptage par 2).", emptyList(), "10", "Entre 8 et 12 en ajoutant 2 à chaque fois : 8 + 2 = 10.", "On ajoute toujours 2 au nombre précédent."),
        act("A00_J4_2", "L00_J4", "MOD_00", 2, ActivityType.NUMERIC, "Complétez : 15, 20, __, 30 (comptage par 5).", emptyList(), "25", "20 + 5 = 25.", "On ajoute toujours 5 au nombre précédent."),
        act("A00_J4_3", "L00_J4", "MOD_00", 3, ActivityType.MCQ, "En comptant par 10 à partir de 0, quel nombre ne fait PAS partie de la suite ?", listOf("10", "20", "25", "30"), "25", "La suite par 10 est 0, 10, 20, 30, 40… 25 n’en fait pas partie.", "Chaque nombre de la suite se termine par un zéro."),
        // Jour 5 — bilan
        act("A00_J5_1", "L00_J5", "MOD_00", 1, ActivityType.NUMERIC, "Combien y a-t-il de triangles ? 🔺🔺🔺🔺🔺🔺🔺🔺🔺", emptyList(), "9", "En comptant un par un (ou par bonds de 3) : 9 triangles en tout.", "Vous pouvez compter un par un si vous hésitez avec les bonds."),
        act("A00_J5_2", "L00_J5", "MOD_00", 2, ActivityType.NUMERIC, "18, c’est combien de dizaines et combien d’unités ? Donnez le nombre d’unités.", emptyList(), "8", "18 = 1 dizaine (10) + 8 unités.", "Le chiffre des unités est le dernier chiffre du nombre."),
        act("A00_J5_3", "L00_J5", "MOD_00", 3, ActivityType.MCQ, "Quelle suite compte correctement par bonds de 5 ?", listOf("5, 10, 15, 20", "5, 10, 16, 20", "5, 9, 15, 20", "5, 10, 15, 21"), "5, 10, 15, 20", "Chaque nombre augmente bien de 5 à chaque étape.", "Vérifiez la différence entre chaque nombre de la suite.")
    )

    return lessons to activities
}

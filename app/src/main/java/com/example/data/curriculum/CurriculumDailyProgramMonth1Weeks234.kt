package com.example.data.curriculum

import com.example.data.local.ActivityEntity
import com.example.data.local.LessonEntity
import com.example.domain.model.ActivityType

/**
 * "Programme du jour" — Mois 1, Semaines 2, 3 et 4 (01/01/2027). Complète la Semaine 1
 * (CurriculumDailyProgramWeek1.kt) pour finir le Mois 1 entier du calendrier RDC/France
 * CP-CE1 → 1ère/2e primaire validé avec le directeur. Contenu rattaché au module qui
 * correspond vraiment au sujet du jour (MOD_02 "Opérations fondamentales" pour
 * addition/soustraction/multiplication/monnaie, MOD_21 "Formes géométriques de base" pour
 * les mesures de longueur, les figures et la lecture de l'heure), et non plus tout entassé
 * dans MOD_00 — seuls les 3 bilans (J10/J15/J20) restent sous MOD_00, qui sert de module
 * "hub" de la Phase 0 depuis la Semaine 1.
 */
internal fun buildDailyProgramMonth1Weeks234LessonsAndActivities(): Pair<List<LessonEntity>, List<ActivityEntity>> {
    val lessons = listOf(
        // ===================== SEMAINE 2 =====================
        // JOUR 6 (Lundi) — Addition sans retenue
        LessonEntity(
            id = "L02_J6", chapterId = "MOD_02_CH1", moduleId = "MOD_02", orderIndex = 3,
            titleFr = "Poser une addition sans retenue",
            introductionFr = "Maintenant qu’on sait ce que veut dire « additionner », on apprend à poser une addition en colonnes pour additionner facilement de grands nombres.",
            objectiveFr = "Poser et calculer une addition de deux nombres dont aucune colonne ne dépasse 9.",
            explanationFr = "1. On écrit les nombres l’un sous l’autre, unités sous unités, dizaines sous dizaines.\n" +
                "2. On additionne chaque colonne séparément, en commençant par la droite (les unités).\n" +
                "3. Tant qu’aucune colonne ne dépasse 9, le résultat s’écrit directement, colonne par colonne.",
            illustratedExampleFr = "  23\n+ 45\n----\n  68  →  unités : 3+5=8, dizaines : 2+4=6.",
            interactiveDemoPromptFr = "Calculez 31 + 26.",
            interactiveDemoFormula = "unités 1+6=7, dizaines 3+2=5 → 57",
            guidedExerciseFr = "Posez et calculez 42 + 35.",
            guidedSolutionFr = "Unités : 2+5=7. Dizaines : 4+3=7. Résultat : 77.",
            independentExerciseFr = "Calculez 54 + 23.",
            detailedCorrectionFr = "Unités : 4+3=7. Dizaines : 5+2=7. Résultat : 77.",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude pour débloquer le Jour 7.",
            summaryFr = "Poser une addition : aligner les chiffres par colonne et additionner colonne par colonne, de droite à gauche.",
            revisionTipFr = "Vérifiez toujours que les unités sont bien sous les unités avant de commencer à calculer.",
            masteryStatus = "AVAILABLE",
            programDay = 6, programWeek = 2, programMonth = 1, dayLabelFr = "Lundi"
        ),
        // JOUR 7 (Mardi) — Addition avec retenue
        LessonEntity(
            id = "L02_J7", chapterId = "MOD_02_CH1", moduleId = "MOD_02", orderIndex = 4,
            titleFr = "Poser une addition avec retenue",
            introductionFr = "Quand une colonne dépasse 9, il faut « retenir » un paquet de dix pour la colonne suivante : c’est la retenue.",
            objectiveFr = "Poser et calculer une addition avec report d’une retenue vers la colonne des dizaines.",
            explanationFr = "1. On additionne d’abord les unités. Si le total dépasse 9, on écrit seulement le chiffre des unités et on retient 1 dizaine.\n" +
                "2. On ajoute cette retenue à la colonne des dizaines avant de l’additionner.\n" +
                "3. On répète ce principe colonne par colonne si besoin.",
            illustratedExampleFr = "  27\n+ 15\n----\n  42  → unités : 7+5=12, on écrit 2 et on retient 1 ; dizaines : 2+1+1(retenue)=4.",
            interactiveDemoPromptFr = "Calculez 38 + 24 en posant l’addition.",
            interactiveDemoFormula = "unités 8+4=12 (écrire 2, retenir 1), dizaines 3+2+1=6 → 62",
            guidedExerciseFr = "Posez et calculez 46 + 27.",
            guidedSolutionFr = "Unités : 6+7=13 → on écrit 3, on retient 1. Dizaines : 4+2+1=7. Résultat : 73.",
            independentExerciseFr = "Calculez 58 + 36.",
            detailedCorrectionFr = "Unités : 8+6=14 → on écrit 4, on retient 1. Dizaines : 5+3+1=9. Résultat : 94.",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude pour débloquer le Jour 8.",
            summaryFr = "Une retenue, c’est un paquet de dix qu’on reporte sur la colonne suivante quand le total d’une colonne dépasse 9.",
            revisionTipFr = "Écrivez toujours la retenue en petit au-dessus de la colonne suivante pour ne jamais l’oublier.",
            masteryStatus = "AVAILABLE",
            programDay = 7, programWeek = 2, programMonth = 1, dayLabelFr = "Mardi"
        ),
        // JOUR 8 (Mercredi) — Problèmes additifs
        LessonEntity(
            id = "L02_J8", chapterId = "MOD_02_CH1", moduleId = "MOD_02", orderIndex = 5,
            titleFr = "Résoudre des problèmes d’addition",
            introductionFr = "Savoir additionner ne suffit pas : il faut aussi reconnaître, dans un texte, quand il faut additionner.",
            objectiveFr = "Identifier dans un énoncé les informations utiles et poser l’addition qui résout le problème.",
            explanationFr = "1. On repère les nombres donnés dans le texte et ce que la question demande.\n" +
                "2. Des mots comme « en tout », « au total », « ensemble » signalent souvent une addition.\n" +
                "3. On pose l’addition, on la calcule, puis on relit la réponse pour vérifier qu’elle répond bien à la question.",
            illustratedExampleFr = "Marie a 24 billes. Son frère lui en donne 18. Combien a-t-elle de billes en tout ? → 24 + 18 = 42 billes.",
            interactiveDemoPromptFr = "Un marché reçoit 35 sacs de riz le matin et 27 sacs l’après-midi. Combien de sacs en tout ?",
            interactiveDemoFormula = "35 + 27 = 62",
            guidedExerciseFr = "Un car transporte 19 passagers. À l’arrêt, 14 personnes montent. Combien de passagers y a-t-il maintenant ?",
            guidedSolutionFr = "19 + 14 = 33 passagers.",
            independentExerciseFr = "Un vendeur a 46 oranges le matin. Il en reçoit 28 de plus l’après-midi. Combien d’oranges a-t-il en tout ?",
            detailedCorrectionFr = "46 + 28 = 74 oranges.",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude pour débloquer le Jour 9.",
            summaryFr = "Résoudre un problème additif, c’est repérer les nombres et le mot-clé du texte, puis poser et calculer l’addition correspondante.",
            revisionTipFr = "Si vous hésitez entre additionner et soustraire, demandez-vous : « est-ce que la quantité augmente ou diminue ? »",
            masteryStatus = "AVAILABLE",
            programDay = 8, programWeek = 2, programMonth = 1, dayLabelFr = "Mercredi"
        ),
        // JOUR 9 (Jeudi) — Mesurer des longueurs
        LessonEntity(
            id = "L21_J9", chapterId = "MOD_21_CH1", moduleId = "MOD_21", orderIndex = 2,
            titleFr = "Mesurer des longueurs : le centimètre et le mètre",
            introductionFr = "Avant de calculer un périmètre, il faut savoir mesurer une longueur avec une unité commune à tous : le mètre et le centimètre.",
            objectiveFr = "Utiliser le centimètre (cm) et le mètre (m), et convertir entre les deux.",
            explanationFr = "1. Le centimètre (cm) sert à mesurer de petits objets (un crayon, un livre).\n" +
                "2. Le mètre (m) sert à mesurer de plus grandes distances (une pièce, un mur).\n" +
                "3. 1 mètre = 100 centimètres.",
            illustratedExampleFr = "Un crayon mesure 15 cm. Une porte mesure environ 2 m, soit 200 cm.",
            interactiveDemoPromptFr = "Combien de centimètres y a-t-il dans 3 mètres ?",
            interactiveDemoFormula = "3 × 100 = 300 cm",
            guidedExerciseFr = "Une table mesure 120 cm de long. Combien de mètres cela fait-il ?",
            guidedSolutionFr = "120 cm = 100 cm + 20 cm = 1 m et 20 cm.",
            independentExerciseFr = "Une corde mesure 4 m. Combien de centimètres cela fait-il ?",
            detailedCorrectionFr = "4 × 100 = 400 cm.",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude pour débloquer le Jour 10.",
            summaryFr = "1 mètre = 100 centimètres : pour convertir des mètres en centimètres, on multiplie par 100.",
            revisionTipFr = "Imaginez toujours un objet familier (un crayon = environ 15-20 cm) pour vérifier qu’une mesure est réaliste.",
            masteryStatus = "AVAILABLE",
            programDay = 9, programWeek = 2, programMonth = 1, dayLabelFr = "Jeudi"
        ),
        // JOUR 10 (Vendredi) — Bilan semaine 2
        LessonEntity(
            id = "L00_J10", chapterId = "MOD_00_CH2", moduleId = "MOD_00", orderIndex = 6,
            titleFr = "Bilan de la semaine 2",
            introductionFr = "Cette semaine : poser une addition sans puis avec retenue, résoudre des problèmes additifs, et mesurer des longueurs. Vérifions que tout est bien acquis.",
            objectiveFr = "Réviser et valider l’addition posée (avec et sans retenue), les problèmes additifs, et la conversion mètre/centimètre.",
            explanationFr = "1. Rappel Jour 6-7 : additionner colonne par colonne, de droite à gauche, en reportant la retenue si besoin.\n" +
                "2. Rappel Jour 8 : repérer les nombres et le mot-clé du problème avant de poser l’addition.\n" +
                "3. Rappel Jour 9 : 1 m = 100 cm.",
            illustratedExampleFr = "Un marchand vend 48 mangues le matin et 36 l’après-midi : 48 + 36 = 84 mangues en tout.",
            interactiveDemoPromptFr = "Calculez 67 + 28.",
            interactiveDemoFormula = "unités 7+8=15 (écrire 5, retenir 1), dizaines 6+2+1=9 → 95",
            guidedExerciseFr = "Une école a 125 élèves. Elle en accueille 18 de plus. Combien d’élèves a-t-elle maintenant ?",
            guidedSolutionFr = "125 + 18 = 143 élèves.",
            independentExerciseFr = "Convertissez 2 m et 30 cm entièrement en centimètres.",
            detailedCorrectionFr = "2 m = 200 cm, plus 30 cm = 230 cm.",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude pour terminer la Semaine 2 et débloquer la Semaine 3.",
            summaryFr = "La Semaine 2 a consolidé l’addition posée (avec retenue) et introduit la mesure des longueurs.",
            revisionTipFr = "En cas d’erreur, retournez d’abord revoir le Jour correspondant avant de continuer vers la Semaine 3.",
            masteryStatus = "AVAILABLE",
            programDay = 10, programWeek = 2, programMonth = 1, dayLabelFr = "Vendredi"
        ),

        // ===================== SEMAINE 3 =====================
        // JOUR 11 (Lundi) — Soustraction sans retenue
        LessonEntity(
            id = "L02_J11", chapterId = "MOD_02_CH1", moduleId = "MOD_02", orderIndex = 6,
            titleFr = "Poser une soustraction sans retenue",
            introductionFr = "Soustraire, c’est enlever une quantité à une autre. On apprend maintenant à poser une soustraction en colonnes.",
            objectiveFr = "Poser et calculer une soustraction où chaque chiffre du haut est plus grand ou égal au chiffre du bas.",
            explanationFr = "1. On écrit le plus grand nombre au-dessus du plus petit, unités sous unités, dizaines sous dizaines.\n" +
                "2. On soustrait chaque colonne séparément, en commençant par les unités.\n" +
                "3. Tant que chaque chiffre du haut est plus grand, le résultat s’écrit directement.",
            illustratedExampleFr = "  58\n- 23\n----\n  35  → unités : 8-3=5, dizaines : 5-2=3.",
            interactiveDemoPromptFr = "Calculez 76 − 42.",
            interactiveDemoFormula = "unités 6-2=4, dizaines 7-4=3 → 34",
            guidedExerciseFr = "Posez et calculez 89 − 56.",
            guidedSolutionFr = "Unités : 9-6=3. Dizaines : 8-5=3. Résultat : 33.",
            independentExerciseFr = "Calculez 67 − 24.",
            detailedCorrectionFr = "Unités : 7-4=3. Dizaines : 6-2=4. Résultat : 43.",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude pour débloquer le Jour 12.",
            summaryFr = "Poser une soustraction : le plus grand nombre en haut, puis soustraire colonne par colonne de droite à gauche.",
            revisionTipFr = "Vérifiez toujours quel nombre est le plus grand avant de poser la soustraction.",
            masteryStatus = "AVAILABLE",
            programDay = 11, programWeek = 3, programMonth = 1, dayLabelFr = "Lundi"
        ),
        // JOUR 12 (Mardi) — Soustraction avec retenue (emprunt)
        LessonEntity(
            id = "L02_J12", chapterId = "MOD_02_CH1", moduleId = "MOD_02", orderIndex = 7,
            titleFr = "Poser une soustraction avec emprunt",
            introductionFr = "Quand le chiffre du haut est plus petit que celui du bas, il faut « emprunter » une dizaine à la colonne voisine.",
            objectiveFr = "Poser et calculer une soustraction avec emprunt sur la colonne des dizaines.",
            explanationFr = "1. Si le chiffre des unités du haut est plus petit, on emprunte 1 dizaine à la colonne des dizaines (on ajoute 10 aux unités).\n" +
                "2. On soustrait alors normalement les unités.\n" +
                "3. On n’oublie pas de retirer 1 à la colonne des dizaines, puisqu’elle a été empruntée.",
            illustratedExampleFr = "  52\n- 27\n----\n  25  → unités : 2 est plus petit que 7, on emprunte : 12-7=5 ; dizaines : 5-1(emprunt)-2=2.",
            interactiveDemoPromptFr = "Calculez 61 − 38 en posant la soustraction.",
            interactiveDemoFormula = "unités : 1 petit, emprunt → 11-8=3 ; dizaines : 6-1-3=2 → 23",
            guidedExerciseFr = "Posez et calculez 73 − 46.",
            guidedSolutionFr = "Unités : 3 petit, emprunt → 13-6=7. Dizaines : 7-1-4=2. Résultat : 27.",
            independentExerciseFr = "Calculez 82 − 57.",
            detailedCorrectionFr = "Unités : 2 petit, emprunt → 12-7=5. Dizaines : 8-1-5=2. Résultat : 25.",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude pour débloquer le Jour 13.",
            summaryFr = "Emprunter, c’est prendre 1 dizaine à la colonne voisine pour pouvoir soustraire quand le chiffre du haut est trop petit.",
            revisionTipFr = "N’oubliez jamais de retirer 1 à la colonne des dizaines après avoir emprunté : c’est l’erreur la plus fréquente.",
            masteryStatus = "AVAILABLE",
            programDay = 12, programWeek = 3, programMonth = 1, dayLabelFr = "Mardi"
        ),
        // JOUR 13 (Mercredi) — Figures géométriques de base
        LessonEntity(
            id = "L21_J13", chapterId = "MOD_21_CH1", moduleId = "MOD_21", orderIndex = 3,
            titleFr = "Reconnaître les figures géométriques de base",
            introductionFr = "Avant de calculer périmètres et aires, il faut savoir reconnaître et nommer les figures qu’on rencontre tous les jours.",
            objectiveFr = "Identifier et distinguer le carré, le rectangle, le triangle et le cercle par leurs propriétés.",
            explanationFr = "1. Un carré a 4 côtés égaux et 4 angles droits.\n" +
                "2. Un rectangle a 4 côtés (2 longueurs égales, 2 largeurs égales) et 4 angles droits.\n" +
                "3. Un triangle a 3 côtés. Un cercle n’a pas de côté : c’est une courbe fermée dont tous les points sont à la même distance du centre.",
            illustratedExampleFr = "⬜ = carré (4 côtés égaux). ▭ = rectangle (longueur ≠ largeur). 🔺 = triangle (3 côtés). ⚪ = cercle (0 côté).",
            interactiveDemoPromptFr = "Une figure a 4 côtés égaux et 4 angles droits. Quel est son nom ?",
            interactiveDemoFormula = "4 côtés égaux + angles droits = carré",
            guidedExerciseFr = "Une figure a 3 côtés. Quel est son nom ?",
            guidedSolutionFr = "3 côtés = triangle.",
            independentExerciseFr = "Une figure a 4 côtés, mais ses longueurs et ses largeurs ne sont pas toutes égales entre elles. Quel est son nom ?",
            detailedCorrectionFr = "4 côtés avec longueur ≠ largeur = rectangle (si les angles sont droits).",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude pour débloquer le Jour 14.",
            summaryFr = "On reconnaît une figure par son nombre de côtés et la relation entre ses côtés (égaux ou non) et ses angles.",
            revisionTipFr = "Comptez toujours d’abord le nombre de côtés avant de chercher le nom exact de la figure.",
            masteryStatus = "AVAILABLE",
            programDay = 13, programWeek = 3, programMonth = 1, dayLabelFr = "Mercredi"
        ),
        // JOUR 14 (Jeudi) — La monnaie
        LessonEntity(
            id = "L02_J14", chapterId = "MOD_02_CH1", moduleId = "MOD_02", orderIndex = 8,
            titleFr = "La monnaie : additionner et faire l’appoint",
            introductionFr = "Manipuler de l’argent est une application directe de l’addition et de la soustraction dans la vraie vie.",
            objectiveFr = "Additionner des valeurs de billets/pièces, et calculer la monnaie à rendre lors d’un achat.",
            explanationFr = "1. Pour savoir combien d’argent on a en tout, on additionne la valeur de chaque billet ou pièce.\n" +
                "2. Pour savoir combien on doit rendre, on soustrait le prix payé à la somme donnée par le client.\n" +
                "3. On vérifie toujours que le résultat est positif et réaliste.",
            illustratedExampleFr = "Un client paie avec un billet de 100 pour un achat de 65 : 100 − 65 = 35 à rendre.",
            interactiveDemoPromptFr = "Vous avez un billet de 50 et un billet de 20. Combien avez-vous en tout ?",
            interactiveDemoFormula = "50 + 20 = 70",
            guidedExerciseFr = "Un article coûte 48. Le client paie avec 60. Combien faut-il lui rendre ?",
            guidedSolutionFr = "60 − 48 = 12 à rendre.",
            independentExerciseFr = "Un article coûte 73. Le client paie avec 100. Combien faut-il lui rendre ?",
            detailedCorrectionFr = "100 − 73 = 27 à rendre.",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude pour débloquer le Jour 15.",
            summaryFr = "Calculer la monnaie à rendre, c’est soustraire le prix payé à la somme donnée par le client.",
            revisionTipFr = "Si le résultat est négatif, relisez l’énoncé : le client n’a probablement pas donné assez d’argent, ou les nombres ont été inversés.",
            masteryStatus = "AVAILABLE",
            programDay = 14, programWeek = 3, programMonth = 1, dayLabelFr = "Jeudi"
        ),
        // JOUR 15 (Vendredi) — Bilan semaine 3
        LessonEntity(
            id = "L00_J15", chapterId = "MOD_00_CH2", moduleId = "MOD_00", orderIndex = 7,
            titleFr = "Bilan de la semaine 3",
            introductionFr = "Cette semaine : poser une soustraction sans puis avec emprunt, reconnaître les figures géométriques de base, et manipuler la monnaie.",
            objectiveFr = "Réviser et valider la soustraction posée (avec et sans emprunt), les figures géométriques de base, et les calculs de monnaie.",
            explanationFr = "1. Rappel Jour 11-12 : soustraire colonne par colonne, en empruntant une dizaine si le chiffre du haut est trop petit.\n" +
                "2. Rappel Jour 13 : reconnaître une figure par son nombre de côtés et ses propriétés.\n" +
                "3. Rappel Jour 14 : la monnaie à rendre = somme donnée − prix payé.",
            illustratedExampleFr = "Un client paie 84 pour un article à 59 : 84 − 59 = 25 à rendre (emprunt nécessaire sur les unités).",
            interactiveDemoPromptFr = "Calculez 91 − 47.",
            interactiveDemoFormula = "unités : 1 petit, emprunt → 11-7=4 ; dizaines : 9-1-4=4 → 44",
            guidedExerciseFr = "Une figure a 4 côtés égaux et 4 angles droits. Quel est son nom ?",
            guidedSolutionFr = "4 côtés égaux + angles droits = carré.",
            independentExerciseFr = "Un article coûte 36. Le client paie avec 50. Combien faut-il lui rendre ?",
            detailedCorrectionFr = "50 − 36 = 14 à rendre.",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude pour terminer la Semaine 3 et débloquer la Semaine 4.",
            summaryFr = "La Semaine 3 a consolidé la soustraction posée (avec emprunt), les figures de base, et une application concrète : la monnaie.",
            revisionTipFr = "En cas d’erreur, retournez d’abord revoir le Jour correspondant avant de continuer vers la Semaine 4.",
            masteryStatus = "AVAILABLE",
            programDay = 15, programWeek = 3, programMonth = 1, dayLabelFr = "Vendredi"
        ),

        // ===================== SEMAINE 4 =====================
        // JOUR 16 (Lundi) — Multiplication : le sens, table de 2
        LessonEntity(
            id = "L02_J16", chapterId = "MOD_02_CH1", moduleId = "MOD_02", orderIndex = 9,
            titleFr = "La multiplication : additionner le même nombre plusieurs fois",
            introductionFr = "Multiplier, c’est additionner rapidement un même nombre plusieurs fois — c’est un raccourci pour aller plus vite.",
            objectiveFr = "Comprendre le sens de la multiplication et connaître la table de 2.",
            explanationFr = "1. 3 × 4 veut dire « 4 ajouté 3 fois » : 4 + 4 + 4 = 12. On peut aussi voir 3 × 4 comme « 3 ajouté 4 fois ».\n" +
                "2. La table de 2 : 2×1=2, 2×2=4, 2×3=6, 2×4=8, 2×5=10… (on ajoute toujours 2).\n" +
                "3. Multiplier par 2, c’est la même chose que « doubler » un nombre.",
            illustratedExampleFr = "3 paquets de 2 billes : 🔵🔵 🔵🔵 🔵🔵 = 2+2+2 = 3 × 2 = 6 billes.",
            interactiveDemoPromptFr = "Combien font 4 × 2 ?",
            interactiveDemoFormula = "2+2+2+2 = 8, donc 4 × 2 = 8",
            guidedExerciseFr = "Calculez 5 × 2 en additionnant 2 cinq fois.",
            guidedSolutionFr = "2+2+2+2+2 = 10, donc 5 × 2 = 10.",
            independentExerciseFr = "Calculez 6 × 2.",
            detailedCorrectionFr = "2+2+2+2+2+2 = 12, donc 6 × 2 = 12.",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude pour débloquer le Jour 17.",
            summaryFr = "Multiplier par un nombre, c’est additionner ce nombre plusieurs fois. La table de 2, c’est doubler.",
            revisionTipFr = "En cas de doute, revenez toujours à l’addition répétée pour vérifier un résultat de multiplication.",
            masteryStatus = "AVAILABLE",
            programDay = 16, programWeek = 4, programMonth = 1, dayLabelFr = "Lundi"
        ),
        // JOUR 17 (Mardi) — Tables de 5 et de 10
        LessonEntity(
            id = "L02_J17", chapterId = "MOD_02_CH1", moduleId = "MOD_02", orderIndex = 10,
            titleFr = "Les tables de multiplication par 5 et par 10",
            introductionFr = "Les tables de 5 et de 10 sont les plus faciles à retenir, car elles suivent un motif très régulier.",
            objectiveFr = "Connaître et utiliser les tables de multiplication par 5 et par 10.",
            explanationFr = "1. Table de 5 : 5×1=5, 5×2=10, 5×3=15, 5×4=20… chaque résultat se termine par 0 ou par 5.\n" +
                "2. Table de 10 : 10×1=10, 10×2=20, 10×3=30… il suffit d’ajouter un 0 au nombre multiplié.\n" +
                "3. Ces deux tables sont liées au comptage par bonds déjà appris en Semaine 1.",
            illustratedExampleFr = "6 × 10 : on ajoute simplement un 0 à 6 → 60.",
            interactiveDemoPromptFr = "Combien font 7 × 5 ?",
            interactiveDemoFormula = "5,10,15,20,25,30,35 → 7 × 5 = 35",
            guidedExerciseFr = "Calculez 8 × 10.",
            guidedSolutionFr = "On ajoute un 0 à 8 : 8 × 10 = 80.",
            independentExerciseFr = "Calculez 9 × 5.",
            detailedCorrectionFr = "5,10,15,20,25,30,35,40,45 → 9 × 5 = 45.",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude pour débloquer le Jour 18.",
            summaryFr = "Multiplier par 10 : on ajoute un 0. Multiplier par 5 : le résultat se termine toujours par 0 ou 5.",
            revisionTipFr = "Pour la table de 5, comptez par bonds de 5 à voix haute si vous hésitez encore.",
            masteryStatus = "AVAILABLE",
            programDay = 17, programWeek = 4, programMonth = 1, dayLabelFr = "Mardi"
        ),
        // JOUR 18 (Mercredi) — Lire l'heure
        LessonEntity(
            id = "L21_J18", chapterId = "MOD_21_CH1", moduleId = "MOD_21", orderIndex = 4,
            titleFr = "Lire l’heure sur une horloge",
            introductionFr = "Savoir lire l’heure est une compétence de mesure essentielle dans la vie de tous les jours.",
            objectiveFr = "Lire les heures pile et les demi-heures sur une horloge à aiguilles.",
            explanationFr = "1. La petite aiguille indique l’heure. La grande aiguille indique les minutes.\n" +
                "2. Quand la grande aiguille est sur le 12, c’est une heure pile (exemple : 3 heures).\n" +
                "3. Quand la grande aiguille est sur le 6, c’est une demi-heure (exemple : 3 heures et demie = 3h30).",
            illustratedExampleFr = "🕒 petite aiguille sur 3, grande aiguille sur 12 → il est 3 heures.",
            interactiveDemoPromptFr = "La petite aiguille est sur 7, la grande sur 12. Quelle heure est-il ?",
            interactiveDemoFormula = "grande sur 12 = heure pile → 7 heures",
            guidedExerciseFr = "La petite aiguille est entre 5 et 6, la grande est sur 6. Quelle heure est-il ?",
            guidedSolutionFr = "Grande aiguille sur 6 = demi-heure → 5 heures et demie (5h30).",
            independentExerciseFr = "La petite aiguille est sur 9, la grande sur 12. Quelle heure est-il ?",
            detailedCorrectionFr = "Grande aiguille sur 12 = heure pile → 9 heures.",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude pour débloquer le Jour 19.",
            summaryFr = "La petite aiguille donne l’heure, la grande donne les minutes : sur 12 c’est une heure pile, sur 6 c’est une demi-heure.",
            revisionTipFr = "Identifiez toujours d’abord laquelle des deux aiguilles est la plus courte : c’est elle qui donne l’heure.",
            masteryStatus = "AVAILABLE",
            programDay = 18, programWeek = 4, programMonth = 1, dayLabelFr = "Mercredi"
        ),
        // JOUR 19 (Jeudi) — Problèmes mélangés
        LessonEntity(
            id = "L02_J19", chapterId = "MOD_02_CH1", moduleId = "MOD_02", orderIndex = 11,
            titleFr = "Problèmes mélangeant addition, soustraction et multiplication",
            introductionFr = "Dans la vraie vie, un problème peut demander plusieurs opérations différentes à la suite : il faut savoir laquelle choisir, et dans quel ordre.",
            objectiveFr = "Résoudre un problème en plusieurs étapes, combinant addition, soustraction et/ou multiplication.",
            explanationFr = "1. On lit l’énoncé en entier avant de commencer à calculer.\n" +
                "2. On découpe le problème en petites étapes, une opération à la fois.\n" +
                "3. On vérifie à chaque étape que le résultat a un sens par rapport à l’histoire racontée.",
            illustratedExampleFr = "Un marchand achète 4 cageots de 10 mangues chacun, puis en vend 15. Étape 1 : 4 × 10 = 40 mangues. Étape 2 : 40 − 15 = 25 mangues restantes.",
            interactiveDemoPromptFr = "Un vendeur a 3 paquets de 5 crayons. Il en vend 4. Combien lui en reste-t-il ?",
            interactiveDemoFormula = "3 × 5 = 15, puis 15 − 4 = 11",
            guidedExerciseFr = "Une classe a 6 rangées de 5 élèves. 3 élèves sont absents aujourd’hui. Combien d’élèves sont présents ?",
            guidedSolutionFr = "6 × 5 = 30 élèves au total, puis 30 − 3 = 27 élèves présents.",
            independentExerciseFr = "Un fermier a 5 cageots de 10 œufs. Il en vend 23. Combien d’œufs lui reste-t-il ?",
            detailedCorrectionFr = "5 × 10 = 50 œufs au total, puis 50 − 23 = 27 œufs restants.",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude pour débloquer le Jour 20.",
            summaryFr = "Un problème à plusieurs étapes se résout toujours étape par étape, jamais en une seule opération précipitée.",
            revisionTipFr = "Écrivez chaque étape séparément sur votre brouillon avant de donner la réponse finale.",
            masteryStatus = "AVAILABLE",
            programDay = 19, programWeek = 4, programMonth = 1, dayLabelFr = "Jeudi"
        ),
        // JOUR 20 (Vendredi) — BILAN DU MOIS 1
        LessonEntity(
            id = "L00_J20", chapterId = "MOD_00_CH2", moduleId = "MOD_00", orderIndex = 8,
            titleFr = "Grand bilan du Mois 1",
            introductionFr = "Un mois complet de vrai niveau 0 : compter, les 4 opérations posées, les figures géométriques de base, les mesures, la monnaie et l’heure. C’est le moment de tout vérifier ensemble avant d’attaquer le Mois 2.",
            objectiveFr = "Valider l’ensemble des acquis du Mois 1 : comptage, addition/soustraction posées (avec retenue/emprunt), multiplication de base, figures géométriques, mesures de longueur, monnaie et lecture de l’heure.",
            explanationFr = "1. Semaine 1 : compter sans erreur, les nombres jusqu’à 20, comptage par bonds.\n" +
                "2. Semaines 2-3 : addition et soustraction posées, avec retenue/emprunt, figures géométriques, monnaie.\n" +
                "3. Semaine 4 : début de la multiplication (tables de 2, 5, 10), lecture de l’heure, problèmes à plusieurs étapes.",
            illustratedExampleFr = "Un marché vend 3 paquets de 10 ignames (3 × 10 = 30), puis en reçoit 24 de plus (30 + 24 = 54) avant d’en vendre 19 (54 − 19 = 35 restantes).",
            interactiveDemoPromptFr = "Calculez 45 + 38.",
            interactiveDemoFormula = "unités 5+8=13 (écrire 3, retenir 1), dizaines 4+3+1=8 → 83",
            guidedExerciseFr = "Calculez 72 − 35.",
            guidedSolutionFr = "Unités : 2 petit, emprunt → 12-5=7. Dizaines : 7-1-3=3. Résultat : 37.",
            independentExerciseFr = "Un cultivateur récolte 7 sacs de 5 kg de haricots. Combien de kilogrammes a-t-il récoltés en tout ?",
            detailedCorrectionFr = "7 × 5 = 35 kilogrammes.",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude pour terminer officiellement le Mois 1 et débloquer le Mois 2.",
            summaryFr = "Le Mois 1 a posé toutes les vraies bases du niveau 0 : nombres, les 4 opérations posées, géométrie de base, mesures courantes.",
            revisionTipFr = "Si un domaine précis pose encore problème, reprenez la semaine correspondante avant de continuer vers le Mois 2.",
            masteryStatus = "AVAILABLE",
            programDay = 20, programWeek = 4, programMonth = 1, dayLabelFr = "Vendredi"
        )
    )

    val activities = listOf(
        // Jour 6
        act("A02_J6_1", "L02_J6", "MOD_02", 1, ActivityType.NUMERIC, "Calculez 34 + 15.", emptyList(), "49", "Unités : 4+5=9. Dizaines : 3+1=4. Résultat : 49.", "Posez l’addition en colonnes avant de calculer."),
        act("A02_J6_2", "L02_J6", "MOD_02", 2, ActivityType.NUMERIC, "Calculez 52 + 26.", emptyList(), "78", "Unités : 2+6=8. Dizaines : 5+2=7. Résultat : 78.", "Additionnez les unités d’abord."),
        act("A02_J6_3", "L02_J6", "MOD_02", 3, ActivityType.MCQ, "Quel est le résultat de 61 + 18 ?", listOf("79", "89", "69", "71"), "79", "Unités : 1+8=9. Dizaines : 6+1=7. Résultat : 79.", "Vérifiez bien chaque colonne séparément."),
        // Jour 7
        act("A02_J7_1", "L02_J7", "MOD_02", 1, ActivityType.NUMERIC, "Calculez 29 + 14.", emptyList(), "43", "Unités : 9+4=13 → écrire 3, retenir 1. Dizaines : 2+1+1=4. Résultat : 43.", "N’oubliez pas la retenue."),
        act("A02_J7_2", "L02_J7", "MOD_02", 2, ActivityType.NUMERIC, "Calculez 47 + 36.", emptyList(), "83", "Unités : 7+6=13 → écrire 3, retenir 1. Dizaines : 4+3+1=8. Résultat : 83.", "Vérifiez si le total des unités dépasse 9."),
        act("A02_J7_3", "L02_J7", "MOD_02", 3, ActivityType.MCQ, "Quel est le résultat de 65 + 28 ?", listOf("93", "83", "73", "95"), "93", "Unités : 5+8=13 → écrire 3, retenir 1. Dizaines : 6+2+1=9. Résultat : 93.", "N’oubliez pas d’ajouter la retenue à la colonne des dizaines."),
        // Jour 8
        act("A02_J8_1", "L02_J8", "MOD_02", 1, ActivityType.NUMERIC, "Un pêcheur attrape 27 poissons le matin et 19 l’après-midi. Combien de poissons a-t-il en tout ?", emptyList(), "46", "27 + 19 = 46.", "Cherchez le mot « en tout » dans l’énoncé."),
        act("A02_J8_2", "L02_J8", "MOD_02", 2, ActivityType.NUMERIC, "Une boutique reçoit 34 sacs de farine, puis 28 sacs de plus. Combien de sacs a-t-elle au total ?", emptyList(), "62", "34 + 28 = 62.", "« Au total » signale une addition."),
        act("A02_J8_3", "L02_J8", "MOD_02", 3, ActivityType.MCQ, "Un élève a 15 billes. Son ami lui en donne 27. Combien a-t-il de billes maintenant ?", listOf("42", "32", "12", "40"), "42", "15 + 27 = 42.", "La quantité de billes augmente : c’est une addition."),
        // Jour 9
        act("A00_J9_1", "L21_J9", "MOD_21", 1, ActivityType.NUMERIC, "Combien de centimètres y a-t-il dans 5 mètres ?", emptyList(), "500", "5 × 100 = 500 cm.", "1 m = 100 cm."),
        act("A00_J9_2", "L21_J9", "MOD_21", 2, ActivityType.NUMERIC, "Un ruban mesure 250 cm. Combien de mètres complets cela fait-il ?", emptyList(), "2", "250 cm = 2 m (200 cm) + 50 cm restants.", "Divisez par 100 pour trouver les mètres complets."),
        act("A00_J9_3", "L21_J9", "MOD_21", 3, ActivityType.MCQ, "Quel objet mesure le plus probablement 1 mètre ?", listOf("Une porte", "Un crayon", "Une fourmi", "Un grain de riz"), "Une porte", "Une porte mesure environ 2 m, donc bien plus proche de l’ordre du mètre que les autres objets.", "Comparez à des objets familiers."),
        // Jour 10 — bilan semaine 2
        act("A00_J10_1", "L00_J10", "MOD_00", 1, ActivityType.NUMERIC, "Calculez 58 + 37.", emptyList(), "95", "Unités : 8+7=15 → écrire 5, retenir 1. Dizaines : 5+3+1=9. Résultat : 95.", "N’oubliez pas la retenue."),
        act("A00_J10_2", "L00_J10", "MOD_00", 2, ActivityType.NUMERIC, "Un champ produit 64 sacs de maïs, puis 29 sacs de plus après la 2e récolte. Combien de sacs en tout ?", emptyList(), "93", "64 + 29 = 93.", "Cherchez le mot-clé qui indique l’addition."),
        act("A00_J10_3", "L00_J10", "MOD_00", 3, ActivityType.NUMERIC, "Convertissez 6 mètres en centimètres.", emptyList(), "600", "6 × 100 = 600 cm.", "1 m = 100 cm."),
        // Jour 11
        act("A02_J11_1", "L02_J11", "MOD_02", 1, ActivityType.NUMERIC, "Calculez 87 − 54.", emptyList(), "33", "Unités : 7-4=3. Dizaines : 8-5=3. Résultat : 33.", "Le plus grand nombre va toujours en haut."),
        act("A02_J11_2", "L02_J11", "MOD_02", 2, ActivityType.NUMERIC, "Calculez 96 − 43.", emptyList(), "53", "Unités : 6-3=3. Dizaines : 9-4=5. Résultat : 53.", "Soustrayez colonne par colonne."),
        act("A02_J11_3", "L02_J11", "MOD_02", 3, ActivityType.MCQ, "Quel est le résultat de 78 − 35 ?", listOf("43", "53", "33", "45"), "43", "Unités : 8-5=3. Dizaines : 7-3=4. Résultat : 43.", "Vérifiez chaque colonne séparément."),
        // Jour 12
        act("A02_J12_1", "L02_J12", "MOD_02", 1, ActivityType.NUMERIC, "Calculez 54 − 28.", emptyList(), "26", "Unités : 4 petit, emprunt → 14-8=6. Dizaines : 5-1-2=2. Résultat : 26.", "Empruntez 1 dizaine quand le chiffre du haut est trop petit."),
        act("A02_J12_2", "L02_J12", "MOD_02", 2, ActivityType.NUMERIC, "Calculez 81 − 47.", emptyList(), "34", "Unités : 1 petit, emprunt → 11-7=4. Dizaines : 8-1-4=3. Résultat : 34.", "N’oubliez pas de retirer 1 à la colonne des dizaines après l’emprunt."),
        act("A02_J12_3", "L02_J12", "MOD_02", 3, ActivityType.MCQ, "Quel est le résultat de 63 − 29 ?", listOf("34", "44", "36", "24"), "34", "Unités : 3 petit, emprunt → 13-9=4. Dizaines : 6-1-2=3. Résultat : 34.", "Vérifiez bien l’emprunt avant de soustraire les dizaines."),
        // Jour 13
        act("A21_J13_1", "L21_J13", "MOD_21", 1, ActivityType.MCQ, "Combien de côtés a un triangle ?", listOf("3", "4", "5", "0"), "3", "Un triangle a toujours exactement 3 côtés.", "Le nom « tri- » veut dire trois."),
        act("A21_J13_2", "L21_J13", "MOD_21", 2, ActivityType.MCQ, "Quelle figure n’a aucun côté droit ?", listOf("Le cercle", "Le carré", "Le rectangle", "Le triangle"), "Le cercle", "Le cercle est une courbe fermée, sans côté ni angle.", "Pensez à une roue."),
        act("A21_J13_3", "L21_J13", "MOD_21", 3, ActivityType.MCQ, "Un carré et un rectangle ont-ils tous les deux 4 angles droits ?", listOf("Oui", "Non, seulement le carré", "Non, seulement le rectangle", "Non, aucun des deux"), "Oui", "Le carré ET le rectangle ont chacun 4 angles droits ; seule l’égalité des côtés les distingue.", "La différence entre les deux porte sur les côtés, pas sur les angles."),
        // Jour 14
        act("A02_J14_1", "L02_J14", "MOD_02", 1, ActivityType.NUMERIC, "Un article coûte 42. Le client paie avec 50. Combien faut-il lui rendre ?", emptyList(), "8", "50 − 42 = 8.", "La monnaie à rendre = somme donnée − prix."),
        act("A02_J14_2", "L02_J14", "MOD_02", 2, ActivityType.NUMERIC, "Vous avez trois billets : 20, 20 et 10. Combien avez-vous en tout ?", emptyList(), "50", "20 + 20 + 10 = 50.", "Additionnez chaque billet un par un."),
        act("A02_J14_3", "L02_J14", "MOD_02", 3, ActivityType.MCQ, "Un article coûte 65. Le client paie avec 80. Combien faut-il lui rendre ?", listOf("15", "25", "10", "20"), "15", "80 − 65 = 15.", "Soustrayez le prix de l’article à la somme donnée."),
        // Jour 15 — bilan semaine 3
        act("A00_J15_1", "L00_J15", "MOD_00", 1, ActivityType.NUMERIC, "Calculez 92 − 58.", emptyList(), "34", "Unités : 2 petit, emprunt → 12-8=4. Dizaines : 9-1-5=3. Résultat : 34.", "Vérifiez l’emprunt avant de soustraire."),
        act("A00_J15_2", "L00_J15", "MOD_00", 2, ActivityType.MCQ, "Combien de côtés égaux a un carré ?", listOf("4", "3", "2", "0"), "4", "Un carré a ses 4 côtés tous égaux entre eux.", "C’est ce qui distingue le carré du rectangle."),
        act("A00_J15_3", "L00_J15", "MOD_00", 3, ActivityType.NUMERIC, "Un article coûte 54. Le client paie avec 70. Combien faut-il lui rendre ?", emptyList(), "16", "70 − 54 = 16.", "Monnaie à rendre = somme donnée − prix payé."),
        // Jour 16
        act("A02_J16_1", "L02_J16", "MOD_02", 1, ActivityType.NUMERIC, "Calculez 7 × 2.", emptyList(), "14", "2+2+2+2+2+2+2 = 14.", "Additionnez 2, sept fois."),
        act("A02_J16_2", "L02_J16", "MOD_02", 2, ActivityType.NUMERIC, "Calculez 9 × 2.", emptyList(), "18", "Le double de 9 est 18.", "Multiplier par 2, c’est doubler."),
        act("A02_J16_3", "L02_J16", "MOD_02", 3, ActivityType.MCQ, "Que vaut 8 × 2 ?", listOf("16", "18", "10", "14"), "16", "Le double de 8 est 16.", "Pensez au doublement."),
        // Jour 17
        act("A02_J17_1", "L02_J17", "MOD_02", 1, ActivityType.NUMERIC, "Calculez 6 × 5.", emptyList(), "30", "5,10,15,20,25,30 → 6 × 5 = 30.", "Comptez par bonds de 5."),
        act("A02_J17_2", "L02_J17", "MOD_02", 2, ActivityType.NUMERIC, "Calculez 7 × 10.", emptyList(), "70", "On ajoute un 0 à 7 : 70.", "Multiplier par 10 ajoute toujours un 0."),
        act("A02_J17_3", "L02_J17", "MOD_02", 3, ActivityType.MCQ, "Que vaut 8 × 5 ?", listOf("40", "45", "35", "50"), "40", "5,10,15,20,25,30,35,40 → 8 × 5 = 40.", "Le résultat se termine toujours par 0 ou 5."),
        // Jour 18
        act("A21_J18_1", "L21_J18", "MOD_21", 1, ActivityType.MCQ, "La grande aiguille est sur le 12, la petite sur le 4. Quelle heure est-il ?", listOf("4 heures", "12 heures", "4 heures et demie", "8 heures"), "4 heures", "Grande aiguille sur 12 = heure pile, indiquée par la petite aiguille : 4 heures.", "Regardez d’abord où pointe la petite aiguille."),
        act("A21_J18_2", "L21_J18", "MOD_21", 2, ActivityType.MCQ, "La grande aiguille est sur le 6, la petite entre 8 et 9. Quelle heure est-il ?", listOf("8 heures et demie", "9 heures", "8 heures", "6 heures"), "8 heures et demie", "Grande aiguille sur 6 = demi-heure ; la petite entre 8 et 9 indique 8h30.", "Sur le 6, c’est toujours une demi-heure."),
        act("A21_J18_3", "L21_J18", "MOD_21", 3, ActivityType.MCQ, "Quelle aiguille indique les minutes ?", listOf("La grande aiguille", "La petite aiguille", "Les deux aiguilles", "Aucune des deux"), "La grande aiguille", "La grande aiguille, plus longue, indique les minutes.", "La plus longue des deux aiguilles donne les minutes."),
        // Jour 19
        act("A02_J19_1", "L02_J19", "MOD_02", 1, ActivityType.PROBLEM_SOLVING, "Un vendeur a 4 paquets de 10 bonbons. Il en vend 16. Combien de bonbons lui reste-t-il ?", emptyList(), "24", "4 × 10 = 40 bonbons au total, puis 40 − 16 = 24 restants.", "Calculez d’abord le total, puis soustrayez ce qui est vendu."),
        act("A02_J19_2", "L02_J19", "MOD_02", 2, ActivityType.PROBLEM_SOLVING, "Une classe a 5 rangées de 5 élèves. 4 élèves sont absents. Combien sont présents ?", emptyList(), "21", "5 × 5 = 25 élèves au total, puis 25 − 4 = 21 présents.", "Trouvez d’abord le nombre total d’élèves."),
        act("A02_J19_3", "L02_J19", "MOD_02", 3, ActivityType.PROBLEM_SOLVING, "Un fermier a 3 cageots de 10 œufs, plus 7 œufs qui ne sont pas dans un cageot. Combien d’œufs a-t-il en tout ?", emptyList(), "37", "3 × 10 = 30 œufs en cageots, plus 7 = 37 œufs en tout.", "Additionnez les œufs en cageots et les œufs seuls."),
        // Jour 20 — grand bilan mois 1
        act("A00_J20_1", "L00_J20", "MOD_00", 1, ActivityType.NUMERIC, "Calculez 76 + 48.", emptyList(), "124", "Unités : 6+8=14 → écrire 4, retenir 1. Dizaines : 7+4+1=12 → écrire 2, retenir 1 centaine. Résultat : 124.", "Une retenue peut elle-même créer une nouvelle colonne (les centaines)."),
        act("A00_J20_2", "L00_J20", "MOD_00", 2, ActivityType.NUMERIC, "Calculez 83 − 56.", emptyList(), "27", "Unités : 3 petit, emprunt → 13-6=7. Dizaines : 8-1-5=2. Résultat : 27.", "Vérifiez l’emprunt avant de soustraire les dizaines."),
        act("A00_J20_3", "L00_J20", "MOD_00", 3, ActivityType.PROBLEM_SOLVING, "Un marchand a 6 sacs de 10 kg de riz. Il en vend 45 kg. Combien de kilogrammes lui reste-t-il ?", emptyList(), "15", "6 × 10 = 60 kg au total, puis 60 − 45 = 15 kg restants.", "Calculez le total en kilogrammes avant de soustraire la quantité vendue.")
    )

    return lessons to activities
}

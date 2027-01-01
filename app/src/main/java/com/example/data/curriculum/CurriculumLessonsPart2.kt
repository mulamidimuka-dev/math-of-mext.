package com.example.data.curriculum

import com.example.data.local.ActivityEntity
import com.example.data.local.LessonEntity
import com.example.domain.model.ActivityType

internal fun buildPart2LessonsAndActivities(): Pair<List<LessonEntity>, List<ActivityEntity>> {
    val lessons = listOf(
        LessonEntity(
            id = "L11_1", chapterId = "MOD_11_CH1", moduleId = "MOD_11", orderIndex = 1,
            titleFr = "Fonctions affines et quadratiques",
            introductionFr = "L’étude des fonctions est au cœur des problèmes MEXT (variations, extrema, racines).",
            objectiveFr = "Déterminer le sommet et les variations d’une parabole f(x) = ax² + bx + c.",
            explanationFr = "1. Forme canonique : f(x) = a(x − α)² + β.\n2. Abscisse du sommet : α = −b / (2a).\n3. Si a > 0, β est un minimum ; si a < 0, β est un maximum.",
            illustratedExampleFr = "f(x) = x² − 4x + 7 = (x − 2)² + 3 → minimum en (2 ; 3).",
            interactiveDemoPromptFr = "Observez que (x − 2)² ≥ 0 pour tout x réel.",
            interactiveDemoFormula = "α = −b / (2a)  |  β = f(α)",
            guidedExerciseFr = "Quelle est l’abscisse du sommet de f(x) = 2x² − 8x + 1 ?",
            guidedSolutionFr = "α = −(−8) / (2×2) = 8/4 = 2.",
            independentExerciseFr = "Calculez le minimum de f(x) = x² − 6x + 14.",
            detailedCorrectionFr = "(x − 3)² + 5 ⇒ minimum = 5 atteint en x = 3.",
            evaluationSummaryFr = "Passez aisément à la forme canonique.",
            summaryFr = "La forme canonique révèle instantanément l’extremum.",
            revisionTipFr = "Vérifiez toujours le signe de a."
        ),
        LessonEntity(
            id = "L12_1", chapterId = "MOD_12_CH1", moduleId = "MOD_12", orderIndex = 1,
            titleFr = "Pente, intersections et transformations",
            introductionFr = "Lire un graphique avec justesse permet d’anticiper et vérifier ses résultats algébriques.",
            objectiveFr = "Calculer la pente d’une droite et repérer l’intersection de deux courbes.",
            explanationFr = "1. Pente m = (y₂ − y₁) / (x₂ − x₁).\n2. Deux droites sont perpendiculaires si m₁ · m₂ = −1.\n3. L’intersection vérifie f(x) = g(x).",
            illustratedExampleFr = "Entre A(1 ; 2) et B(4 ; 11) : m = (11 − 2) / (4 − 1) = 3.",
            interactiveDemoPromptFr = "Visualisez le déplacement : +1 en abscisse entraîne +m en ordonnée.",
            interactiveDemoFormula = "m = Δy / Δx  |  m₁ · m₂ = −1 (⊥)",
            guidedExerciseFr = "Pente de la droite passant par (0 ; 3) et (2 ; 7) ?",
            guidedSolutionFr = "(7 − 3) / (2 − 0) = 2.",
            independentExerciseFr = "Quelle est la pente perpendiculaire à y = 2x + 5 ?",
            detailedCorrectionFr = "m₂ = −1/2 car 2 × (−1/2) = −1.",
            evaluationSummaryFr = "Reliez toujours équation et interprétation géométrique.",
            summaryFr = "La pente mesure le taux d’accroissement constant.",
            revisionTipFr = "Deux droites parallèles ont la même pente."
        ),
        LessonEntity(
            id = "L13_1", chapterId = "MOD_13_CH1", moduleId = "MOD_13", orderIndex = 1,
            titleFr = "Pythagore, Thalès et aires remarquables",
            introductionFr = "Les triangles rectangles et les rapports semblables reviennent fréquemment au MEXT.",
            objectiveFr = "Calculer des longueurs et aires à l’aide de Pythagore et Thalès.",
            explanationFr = "1. Triangle rectangle : a² + b² = c².\n2. Triplets célèbres : (3, 4, 5), (5, 12, 13), (8, 15, 17).\n3. Aire d’un triangle : (base × hauteur) / 2.",
            illustratedExampleFr = "Cathètes 5 et 12 ⇒ hypoténuse √(25 + 144) = √169 = 13.",
            interactiveDemoPromptFr = "Repérez les triplets pythagoriciens pour gagner du temps.",
            interactiveDemoFormula = "a² + b² = c²  |  A = (b·h) / 2",
            guidedExerciseFr = "Hypoténuse d’un triangle rectangle de côtés 6 et 8 ?",
            guidedSolutionFr = "√(36 + 64) = √100 = 10.",
            independentExerciseFr = "Aire d’un triangle de base 10 et hauteur 7 ?",
            detailedCorrectionFr = "(10 × 7) / 2 = 35.",
            evaluationSummaryFr = "Vérifiez toujours que l’hypoténuse est le plus grand côté.",
            summaryFr = "Pythagore ne s’applique qu’aux triangles rectangles.",
            revisionTipFr = "Faites un schéma clair avant de poser l’équation."
        ),
        LessonEntity(
            id = "L14_1", chapterId = "MOD_14_CH1", moduleId = "MOD_14", orderIndex = 1,
            titleFr = "Valeurs remarquables et identités trigonométriques",
            introductionFr = "Les valeurs exactes de sin, cos et tan sont indispensables sans calculatrice au MEXT.",
            objectiveFr = "Connaître 0°, 30°, 45°, 60°, 90° et utiliser sin²θ + cos²θ = 1.",
            explanationFr = "1. sin(30°) = 1/2, sin(45°) = √2/2, sin(60°) = √3/2.\n2. cos(60°) = 1/2, tan(45°) = 1.\n3. Identité fondamentale : sin²θ + cos²θ = 1.",
            illustratedExampleFr = "Si sin θ = 3/5 (angle aigu), alors cos θ = √(1 − 9/25) = 4/5.",
            interactiveDemoPromptFr = "Observez la symétrie : sin(θ) = cos(90° − θ).",
            interactiveDemoFormula = "sin²θ + cos²θ = 1  |  tan θ = sin θ / cos θ",
            guidedExerciseFr = "Que vaut 2 · sin(30°) + cos(60°) ?",
            guidedSolutionFr = "2(1/2) + 1/2 = 3/2.",
            independentExerciseFr = "Calculez tan(45°) + sin(90°).",
            detailedCorrectionFr = "1 + 1 = 2.",
            evaluationSummaryFr = "Maîtrisez le cercle trigonométrique par cœur.",
            summaryFr = "Sinus = ordonnée, Cosinus = abscisse.",
            revisionTipFr = "Retenez la suite √0/2, √1/2, √2/2, √3/2, √4/2."
        ),
        LessonEntity(
            id = "L15_1", chapterId = "MOD_15_CH1", moduleId = "MOD_15", orderIndex = 1,
            titleFr = "Suites arithmétiques et géométriques",
            introductionFr = "Reconnaître la nature d’une suite donne immédiatement son terme général et sa somme.",
            objectiveFr = "Calculer uₙ et la somme Sₙ d’une progression arithmétique ou géométrique.",
            explanationFr = "1. Arithmétique : uₙ = u₁ + (n−1)r ; Sₙ = n(u₁ + uₙ)/2.\n2. Géométrique : uₙ = u₁·qⁿ⁻¹ ; Sₙ = u₁(1 − qⁿ)/(1 − q) (q ≠ 1).",
            illustratedExampleFr = "Somme 1 + 2 + … + 10 = 10 × 11 / 2 = 55.",
            interactiveDemoPromptFr = "Doublez les termes : 2, 4, 8, 16 → géométrique de raison q = 2.",
            interactiveDemoFormula = "Sₙ = n(u₁ + uₙ) / 2",
            guidedExerciseFr = "10e terme de la suite arithmétique u₁ = 3, r = 4 ?",
            guidedSolutionFr = "3 + 9×4 = 39.",
            independentExerciseFr = "Calculez la somme des 20 premiers entiers naturels non nuls.",
            detailedCorrectionFr = "20 × 21 / 2 = 210.",
            evaluationSummaryFr = "Distinguez clairement raison additive et multiplicative.",
            summaryFr = "Comptez précisément le nombre de termes (n = fin − début + 1).",
            revisionTipFr = "Testez votre formule sur n = 1 et n = 2."
        ),
        LessonEntity(
            id = "L16_1", chapterId = "MOD_16_CH1", moduleId = "MOD_16", orderIndex = 1,
            titleFr = "Moyenne, médiane et dispersion",
            introductionFr = "La médiane résiste aux valeurs extrêmes contrairement à la moyenne arithmétique.",
            objectiveFr = "Calculer moyenne, médiane et étendue d’une série.",
            explanationFr = "1. Moyenne = somme des valeurs / effectif.\n2. Médiane = valeur centrale après TRI.\n3. Variance = moyenne des carrés des écarts à la moyenne.",
            illustratedExampleFr = "Série {2, 4, 5, 9, 10} : moyenne = 6, médiane = 5, étendue = 8.",
            interactiveDemoPromptFr = "Triez toujours les données avant de chercher la médiane.",
            interactiveDemoFormula = "x̄ = (∑ xᵢ) / n",
            guidedExerciseFr = "Moyenne de 10, 14, 18 ?",
            guidedSolutionFr = "(10 + 14 + 18) / 3 = 14.",
            independentExerciseFr = "Médiane de {12, 3, 7, 19, 8} ?",
            detailedCorrectionFr = "Triée : {3, 7, 8, 12, 19} ⇒ médiane = 8.",
            evaluationSummaryFr = "Ne confondez jamais moyenne et médiane.",
            summaryFr = "La variance est toujours positive ou nulle.",
            revisionTipFr = "Vérifiez l’effectif total avant de diviser."
        ),
        LessonEntity(
            id = "L17_1", chapterId = "MOD_17_CH1", moduleId = "MOD_17", orderIndex = 1,
            titleFr = "Dénombrement et probabilités conditionnelles",
            introductionFr = "Les combinaisons C(n, k) résolvent rapidement les problèmes de tirage simultané MEXT.",
            objectiveFr = "Calculer P(A), C(n, k) et utiliser l’événement contraire.",
            explanationFr = "1. P(Ā) = 1 − P(A).\n2. C(n, k) = n! / (k!(n−k)!).\n3. P(A | B) = P(A ∩ B) / P(B).",
            illustratedExampleFr = "C(5, 2) = (5×4)/2 = 10 façons de choisir 2 élèves parmi 5.",
            interactiveDemoPromptFr = "Probabilité d’obtenir au moins un « pile » en 2 lancers : 1 − 1/4 = 3/4.",
            interactiveDemoFormula = "C(n, k) = n! / (k!(n−k)!)",
            guidedExerciseFr = "Que vaut C(6, 2) ?",
            guidedSolutionFr = "(6 × 5) / 2 = 15.",
            independentExerciseFr = "Un dé équilibré est lancé. Probabilité d’obtenir un multiple de 3 ?",
            detailedCorrectionFr = "{3, 6} : 2 cas favorables sur 6 ⇒ 1/3.",
            evaluationSummaryFr = "Pensez à l’événement contraire pour « au moins un ».",
            summaryFr = "Une probabilité est toujours comprise entre 0 et 1.",
            revisionTipFr = "Vérifiez si l’ordre compte (arrangement) ou non (combinaison)."
        ),
        LessonEntity(
            id = "L18_1", chapterId = "MOD_18_CH1", moduleId = "MOD_18", orderIndex = 1,
            titleFr = "Logarithmes, dérivées et intégrales",
            introductionFr = "L’analyse avancée (logarithmes, dérivées, intégrales définies) distingue les meilleurs candidats MEXT.",
            objectiveFr = "Calculer des dérivées polynomiales, logarithmes usuels et intégrales simples.",
            explanationFr = "1. logₐ(xy) = logₐx + logₐy ; logₐ(aᵏ) = k.\n2. (xⁿ)’ = n·xⁿ⁻¹.\n3. ∫ₐᵇ xⁿ dx = [xⁿ⁺¹/(n+1)]ₐᵇ.",
            illustratedExampleFr = "∫₀² 3x² dx = [x³]₀² = 8 − 0 = 8.",
            interactiveDemoPromptFr = "Contrôlez : la dérivée de x³ est bien 3x².",
            interactiveDemoFormula = "(xⁿ)’ = n·xⁿ⁻¹  |  ∫₀ᵃ x dx = a²/2",
            guidedExerciseFr = "Calculez log₂(32).",
            guidedSolutionFr = "2⁵ = 32 ⇒ log₂(32) = 5.",
            independentExerciseFr = "Quelle est la dérivée de f(x) = x³ − 4x en x = 2 ?",
            detailedCorrectionFr = "f’(x) = 3x² − 4 ⇒ f’(2) = 12 − 4 = 8.",
            evaluationSummaryFr = "Vérifiez les bornes lors d’une intégrale définie.",
            summaryFr = "Dérivée = pente de la tangente ; intégrale = aire algébrique.",
            revisionTipFr = "Exigez toujours x > 0 dans un logarithme."
        ),
        LessonEntity(
            id = "L19_1", chapterId = "MOD_19_CH1", moduleId = "MOD_19", orderIndex = 1,
            titleFr = "Méthodologie officielle et pièges MEXT",
            introductionFr = "L’épreuve de mathématiques MEXT demande vitesse, exactitude symbolique et calme absolu.",
            objectiveFr = "Structurer sa résolution en 60 minutes et éviter les erreurs de signe ou de domaine.",
            explanationFr = "1. Lisez tout le sujet en 3 minutes pour repérer les questions rapides.\n2. Simplifiez les fractions et rationalisez systématiquement.\n3. Vérifiez les conditions d’existence (ln, racines, dénominateurs).\n4. Exercices originaux inspirés de la structure académique MEXT (Undergraduate / Specialized Training).",
            illustratedExampleFr = "Résoudre log₂(x − 1) = 3 : condition x > 1, puis x − 1 = 2³ = 8 ⇒ x = 9.",
            interactiveDemoPromptFr = "Vérifiez : 9 > 1 et log₂(8) = 3.",
            interactiveDemoFormula = "logₐ(u) = k  ⇔  u = aᵏ  (u > 0)",
            guidedExerciseFr = "Combien de racines réelles admet x² + 2x + 5 = 0 ?",
            guidedSolutionFr = "Δ = 4 − 20 = −16 < 0 ⇒ 0 racine réelle.",
            independentExerciseFr = "Calculez ∫₀³ 2x dx.",
            detailedCorrectionFr = "[x²]₀³ = 9.",
            evaluationSummaryFr = "Vous êtes prêt pour l’épreuve blanche chronométrée !",
            summaryFr = "Exactitude > précipitation.",
            revisionTipFr = "Gardez les 5 dernières minutes pour contrôler les signes."
        ),
        LessonEntity(
            id = "L20_1", chapterId = "MOD_20_CH1", moduleId = "MOD_20", orderIndex = 1,
            titleFr = "Examen Blanc MEXT — Série Alpha",
            introductionFr = "Simulation complète originale inspirée du niveau requis pour la bourse MEXT (sans calculatrice).",
            objectiveFr = "Valider simultanément algèbre, trigonométrie, suites, probabilités et analyse.",
            explanationFr = "Consignes : chaque question est chronométrée et vérifiée par le moteur déterministe Mathematics Infinite. Les corrections détaillées expliquent chaque étape.",
            illustratedExampleFr = "Astuce : simplifiez avant de multiplier pour réduire le temps de calcul.",
            interactiveDemoPromptFr = "Mode simulation : concentrez-vous sur la précision.",
            interactiveDemoFormula = "PLUS ULTRA — MEXT MOCK EXAM",
            guidedExerciseFr = "Si sin θ = 1/2 et 0° < θ < 90°, que vaut θ ?",
            guidedSolutionFr = "θ = 30° (ou π/6 radians).",
            independentExerciseFr = "Évaluez log₃(27) + 2⁴.",
            detailedCorrectionFr = "3 + 16 = 19.",
            evaluationSummaryFr = "Objectif : ≥ 80 % pour obtenir le rang Plus Ultra.",
            summaryFr = "Analysez chaque erreur avec le Professeur IA.",
            revisionTipFr = "Refaites l’épreuve sans indice après 48 h pour valider la stabilité."
        )
    )

    val activities = listOf(
        // MOD_11
        act("A11_1", "L11_1", "MOD_11", 1, ActivityType.NUMERIC, "Abscisse du sommet de f(x) = 2x² − 8x + 1 :", emptyList(), "2", "α = −(−8)/(2×2) = 2.", "α = −b / (2a)."),
        act("A11_2", "L11_1", "MOD_11", 2, ActivityType.GRAPH_MANIPULATION, "Minimum de la parabole f(x) = x² − 6x + 14 :", emptyList(), "5", "(x − 3)² + 5 ≥ 5.", "Mettez sous forme canonique."),
        // MOD_12
        act("A12_1", "L12_1", "MOD_12", 1, ActivityType.NUMERIC, "Pente entre (0 ; 3) et (2 ; 7) :", emptyList(), "2", "(7 − 3)/(2 − 0) = 2.", "Δy / Δx."),
        act("A12_2", "L12_1", "MOD_12", 2, ActivityType.MCQ, "Pente d’une droite perpendiculaire à y = 2x + 5 :", listOf("-1/2", "1/2", "-2", "2"), "-1/2", "m₁ · m₂ = −1 ⇒ m₂ = −1/2.", "Opposé de l’inverse."),
        // MOD_13
        act("A13_1", "L13_1", "MOD_13", 1, ActivityType.NUMERIC, "Hypoténuse d’un triangle rectangle de côtés 6 et 8 :", emptyList(), "10", "√(36 + 64) = 10.", "Triplet 3-4-5 doublé."),
        act("A13_2", "L13_1", "MOD_13", 2, ActivityType.NUMERIC, "Aire d’un triangle de base 10 et hauteur 7 :", emptyList(), "35", "(10 × 7)/2 = 35.", "N’oubliez pas de diviser par 2."),
        // MOD_14
        act("A14_1", "L14_1", "MOD_14", 1, ActivityType.NUMERIC, "Calculez 2·sin(30°) + cos(60°) :", emptyList(), "3/2", "2(1/2) + 1/2 = 3/2.", "sin(30°) = cos(60°) = 1/2."),
        act("A14_2", "L14_1", "MOD_14", 2, ActivityType.NUMERIC, "Calculez tan(45°) + sin(90°) :", emptyList(), "2", "1 + 1 = 2.", "tan(45°) = 1."),
        // MOD_15
        act("A15_1", "L15_1", "MOD_15", 1, ActivityType.NUMERIC, "10e terme de la suite arithmétique (u₁ = 3, r = 4) :", emptyList(), "39", "3 + 9 × 4 = 39.", "uₙ = u₁ + (n − 1)r."),
        act("A15_2", "L15_1", "MOD_15", 2, ActivityType.NUMERIC, "Somme 1 + 2 + … + 20 :", emptyList(), "210", "20 × 21 / 2 = 210.", "Formule n(n+1)/2."),
        // MOD_16
        act("A16_1", "L16_1", "MOD_16", 1, ActivityType.NUMERIC, "Moyenne de 10, 14 et 18 :", emptyList(), "14", "(10 + 14 + 18)/3 = 14.", "Somme divisée par 3."),
        act("A16_2", "L16_1", "MOD_16", 2, ActivityType.NUMERIC, "Médiane de {12, 3, 7, 19, 8} :", emptyList(), "8", "Série triée : {3, 7, 8, 12, 19}.", "Triez d’abord !"),
        // MOD_17
        act("A17_1", "L17_1", "MOD_17", 1, ActivityType.NUMERIC, "Combien vaut la combinaison C(6, 2) ?", emptyList(), "15", "(6 × 5) / 2 = 15.", "n(n−1)/2."),
        act("A17_2", "L17_1", "MOD_17", 2, ActivityType.NUMERIC, "Probabilité d’un multiple de 3 sur un dé équilibré (fraction) :", emptyList(), "1/3", "2 faces sur 6 ⇒ 1/3.", "Faces 3 et 6."),
        // MOD_18
        act("A18_1", "L18_1", "MOD_18", 1, ActivityType.NUMERIC, "Calculez log₂(32) :", emptyList(), "5", "2⁵ = 32.", "Comptez les puissances de 2."),
        act("A18_2", "L18_1", "MOD_18", 2, ActivityType.NUMERIC, "Valeur de f’(2) pour f(x) = x³ − 4x :", emptyList(), "8", "f’(x) = 3x² − 4 ⇒ f’(2) = 8.", "Dérivez puis remplacez."),
        act("A18_3", "L18_1", "MOD_18", 3, ActivityType.NUMERIC, "Intégrale définie ∫₀² 3x² dx :", emptyList(), "8", "[x³]₀² = 8.", "Primitive : x³."),
        // MOD_19
        act("A19_1", "L19_1", "MOD_19", 1, ActivityType.NUMERIC, "Résolvez log₂(x − 1) = 3. Valeur de x :", emptyList(), "9", "x − 1 = 2³ = 8 ⇒ x = 9.", "Passez à l’exponentielle base 2."),
        act("A19_2", "L19_1", "MOD_19", 2, ActivityType.TIMED, "Intégrale rapide : ∫₀³ 2x dx =", emptyList(), "9", "[x²]₀³ = 9.", "Primitive : x².", timeLimitSec = 45),
        // MOD_20
        act("A20_1", "L20_1", "MOD_20", 1, ActivityType.TIMED, "Évaluez log₃(27) + 2⁴ :", emptyList(), "19", "3 + 16 = 19.", "log₃(3³) = 3.", timeLimitSec = 45),
        act("A20_2", "L20_1", "MOD_20", 2, ActivityType.TIMED, "Résolvez 2x² − 8 = 0 (racine positive) :", emptyList(), "2", "x² = 4 ⇒ x = 2.", "Isolez x².", timeLimitSec = 40),
        act("A20_3", "L20_1", "MOD_20", 3, ActivityType.TIMED, "Somme des 10 premiers entiers pairs non nuls (2 + 4 + … + 20) :", emptyList(), "110", "2 × (10 × 11 / 2) = 110.", "Mettez 2 en facteur.", timeLimitSec = 60)
    )
    return lessons to activities
}

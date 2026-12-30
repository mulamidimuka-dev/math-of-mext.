package com.example.data.curriculum

import com.example.data.local.ActivityEntity
import com.example.data.local.LessonEntity
import com.example.domain.model.ActivityType

/**
 * PART 3 — Modules ajoutés lors de la restructuration "Zéro Absolu → Plus Ultra" :
 * - MOD_21 "Formes géométriques de base" (Phase 0 : absent de la version précédente, requis pour
 *   progresser de pré-débutant à la géométrie MEXT du MOD_13).
 * - MOD_22 "Vecteurs" (Phase 1 : confirmé absent alors que les vecteurs apparaissent dans les sujets
 *   MEXT officiels réels 2019 et 2024 — cf. produit scalaire, orthogonalité, vecteurs 2D/3D).
 * - MOD_23 "Logique et raisonnement mathématique" (Phase 1 : relocalisé le 30/12/2026 depuis l'ancien
 *   MOD_00 — ce contenu (implication, contraposée, contre-exemples) est légitime pour la MEXT mais
 *   bien trop avancé pour servir de tout premier module ; MOD_00 est redevenu le vrai niveau 0).
 */
internal fun buildPart3LessonsAndActivities(): Pair<List<LessonEntity>, List<ActivityEntity>> {
    val lessons = listOf(
        // ===================== MOD_21 — Formes géométriques de base =====================
        LessonEntity(
            id = "L21_1", chapterId = "MOD_21_CH1", moduleId = "MOD_21", orderIndex = 1,
            titleFr = "Points, droites, segments et polygones",
            introductionFr = "Avant d’attaquer la géométrie du MEXT (triangles, cercles, Pythagore), il faut nommer avec précision chaque figure et compter correctement ses éléments.",
            objectiveFr = "Distinguer segment, droite et demi-droite ; identifier un polygone par son nombre de côtés et calculer la somme de ses angles intérieurs.",
            explanationFr = "1. Un segment relie deux points et a une longueur finie ; une droite est infinie dans les deux sens ; une demi-droite part d’un point et continue dans une seule direction.\n2. Un polygone à n côtés possède n sommets et n angles. Triangle (3), quadrilatère (4), pentagone (5), hexagone (6), octogone (8).\n3. Un polygone est convexe si tout segment reliant deux de ses points reste à l’intérieur.\n4. Somme des angles intérieurs d’un polygone à n côtés : (n − 2) × 180°.",
            illustratedExampleFr = "Un hexagone régulier (n = 6) a pour somme des angles (6 − 2) × 180° = 720°, soit 120° par angle si régulier.",
            interactiveDemoPromptFr = "Découpez mentalement un pentagone en 3 triangles depuis un même sommet : 3 × 180° = 540°.",
            interactiveDemoFormula = "Somme des angles intérieurs = (n − 2) × 180°",
            guidedExerciseFr = "Quelle est la somme des angles intérieurs d’un hexagone (n = 6) ?",
            guidedSolutionFr = "(6 − 2) × 180° = 4 × 180° = 720°.",
            independentExerciseFr = "Quelle est la somme des angles intérieurs d’un pentagone (n = 5) ?",
            detailedCorrectionFr = "(5 − 2) × 180° = 3 × 180° = 540°.",
            evaluationSummaryFr = "Validez le vocabulaire des figures planes avant de passer aux calculs d’aires.",
            summaryFr = "Tout polygone peut être découpé en (n − 2) triangles depuis un même sommet.",
            revisionTipFr = "Mémorisez les sommes clés : triangle 180°, quadrilatère 360°, pentagone 540°, hexagone 720°.",
            masteryStatus = "AVAILABLE"
        ),
        LessonEntity(
            id = "L21_2", chapterId = "MOD_21_CH2", moduleId = "MOD_21", orderIndex = 1,
            titleFr = "Périmètres et aires des figures usuelles",
            introductionFr = "Calculer vite et juste un périmètre ou une aire est un prérequis absolu avant la géométrie analytique du MEXT.",
            objectiveFr = "Appliquer les formules de périmètre et d’aire du carré, du rectangle, du triangle, du parallélogramme et du cercle.",
            explanationFr = "1. Carré (côté c) : périmètre = 4c, aire = c².\n2. Rectangle (L, l) : périmètre = 2(L + l), aire = L × l.\n3. Triangle (base b, hauteur h) : aire = (b × h) / 2.\n4. Parallélogramme : aire = base × hauteur.\n5. Cercle (rayon r) : périmètre = 2πr, aire = πr².",
            illustratedExampleFr = "Un rectangle de 7 cm sur 4 cm a pour aire 7 × 4 = 28 cm² et pour périmètre 2 × (7 + 4) = 22 cm.",
            interactiveDemoPromptFr = "Vérifiez qu’un triangle est la moitié exacte du rectangle qui le contient (même base, même hauteur).",
            interactiveDemoFormula = "Aire triangle = (base × hauteur) / 2",
            guidedExerciseFr = "Quelle est l’aire d’un triangle de base 9 cm et de hauteur 6 cm ?",
            guidedSolutionFr = "(9 × 6) / 2 = 54 / 2 = 27 cm².",
            independentExerciseFr = "Quel est le périmètre d’un carré de côté 9 cm ?",
            detailedCorrectionFr = "4 × 9 = 36 cm.",
            evaluationSummaryFr = "Toutes les formules de base doivent être automatiques avant le MOD_13 Géométrie.",
            summaryFr = "Périmètre = contour (addition de longueurs) ; aire = surface (produit de deux dimensions).",
            revisionTipFr = "Ne confondez jamais unité de périmètre (cm) et unité d’aire (cm²)."
        ),
        // ===================== MOD_23 — Logique et raisonnement (relocalisé depuis MOD_00) =====================
        LessonEntity(
            id = "L23_1", chapterId = "MOD_23_CH1", moduleId = "MOD_23", orderIndex = 1,
            titleFr = "Penser comme un mathématicien",
            introductionFr = "Avant les démonstrations rigoureuses du niveau MEXT, les mathématiques exigent un langage précis : une proposition est soit vraie, soit fausse, jamais ambiguë.",
            objectiveFr = "Distinguer une implication (P ⇒ Q), une équivalence (P ⇔ Q) et une réciproque.",
            explanationFr = "1. Une implication « Si P alors Q » garantit Q lorsque P est vrai.\n2. La réciproque « Si Q alors P » n’est pas automatiquement vraie.\n3. La contraposée « Si non-Q alors non-P » possède toujours la même valeur de vérité que P ⇒ Q.",
            illustratedExampleFr = "P : « n est divisible par 4 ». Q : « n est pair ».\nP ⇒ Q est vraie. La réciproque est fausse (n = 6 est pair mais non divisible par 4).",
            interactiveDemoPromptFr = "Évaluez le contre-exemple : pour n = 6, P est faux et Q est vrai.",
            interactiveDemoFormula = "P ⇒ Q  ≡  (¬Q ⇒ ¬P)",
            guidedExerciseFr = "Quelle est la contraposée de « Si x > 5, alors x² > 25 » ?",
            guidedSolutionFr = "On nie la conclusion puis l’hypothèse : « Si x² ≤ 25, alors x ≤ 5 ».",
            independentExerciseFr = "Trouvez un contre-exemple prouvant que « Si x² = 9, alors x = 3 » est faux.",
            detailedCorrectionFr = "x = -3 vérifie (-3)² = 9, mais x ≠ 3. L’affirmation est donc fausse sans la condition x ≥ 0.",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude.",
            summaryFr = "Un seul contre-exemple suffit à réfuter une généralité ; une preuve doit couvrir tous les cas.",
            revisionTipFr = "Notez toujours les hypothèses implicites (entier naturel, réel positif, dénominateur non nul).",
            masteryStatus = "AVAILABLE"
        )
    )

    val activities = listOf(
        // MOD_21
        act("A21_1", "L21_1", "MOD_21", 1, ActivityType.NUMERIC, "Somme des angles intérieurs d’un pentagone (n = 5) :", emptyList(), "540", "(5 − 2) × 180° = 540°.", "Découpez le pentagone en 3 triangles."),
        act("A21_2", "L21_1", "MOD_21", 2, ActivityType.MCQ, "Combien de côtés possède un octogone ?", listOf("6", "7", "8", "10"), "8", "Le préfixe « octo » signifie 8.", "Pensez à une pieuvre (8 tentacules)."),
        act("A21_3", "L21_2", "MOD_21", 1, ActivityType.NUMERIC, "Périmètre d’un carré de côté 9 cm :", emptyList(), "36", "4 × 9 = 36 cm.", "Périmètre du carré = 4 × côté."),
        act("A21_4", "L21_2", "MOD_21", 2, ActivityType.NUMERIC, "Aire d’un rectangle de 7 cm sur 4 cm :", emptyList(), "28", "7 × 4 = 28 cm².", "Aire du rectangle = longueur × largeur."),
        act("A21_5", "L21_2", "MOD_21", 3, ActivityType.NUMERIC, "Aire d’un triangle de base 9 et de hauteur 6 :", emptyList(), "27", "(9 × 6) / 2 = 27.", "N’oubliez pas de diviser par 2."),

        // ===================== MOD_22 — Vecteurs =====================
        act("A22_1", "L22_1", "MOD_22", 1, ActivityType.NUMERIC, "Norme du vecteur u(6 ; 8) :", emptyList(), "10", "√(6² + 8²) = √100 = 10.", "Reconnaissez le triplet 6-8-10."),
        act("A22_2", "L22_1", "MOD_22", 2, ActivityType.NUMERIC, "Coordonnée x du vecteur allant de A(2 ; 1) à B(5 ; 5) :", emptyList(), "3", "xB − xA = 5 − 2 = 3.", "Vecteur AB = (xB − xA ; yB − yA)."),
        act("A22_3", "L22_2", "MOD_22", 1, ActivityType.NUMERIC, "Produit scalaire de u(2 ; 3) et v(−3 ; 2) :", emptyList(), "0", "2×(−3) + 3×2 = −6 + 6 = 0.", "u·v = x₁x₂ + y₁y₂."),
        act("A22_4", "L22_2", "MOD_22", 2, ActivityType.MCQ, "Si u·v = 0 et u, v non nuls, que peut-on conclure ?", listOf("u et v sont orthogonaux", "u et v sont colinéaires", "u et v sont égaux", "Rien de particulier"), "u et v sont orthogonaux", "Un produit scalaire nul entre vecteurs non nuls signifie qu’ils sont perpendiculaires.", "C’est le test d’orthogonalité du MEXT."),
        act("A22_5", "L22_2", "MOD_22", 3, ActivityType.NUMERIC, "Valeur de k pour que u(3 ; k) et v(2 ; −6) soient orthogonaux :", emptyList(), "1", "3×2 + k×(−6) = 0 ⇒ 6 = 6k ⇒ k = 1.", "Posez u·v = 0 et résolvez."),

        // ===================== MOD_23 — Logique et raisonnement (relocalisé depuis MOD_00) =====================
        act("A23_1", "L23_1", "MOD_23", 1, ActivityType.MCQ, "Quelle proposition équivaut toujours à « P ⇒ Q » ?", listOf("Q ⇒ P", "non-Q ⇒ non-P", "non-P ⇒ non-Q", "P et Q"), "non-Q ⇒ non-P", "La contraposée (non-Q ⇒ non-P) a toujours la même valeur de vérité que P ⇒ Q.", "Inversez l’ordre et niez les deux termes."),
        act("A23_2", "L23_1", "MOD_23", 2, ActivityType.NUMERIC, "Quel entier négatif réfute « Si x² = 9 alors x = 3 » ?", emptyList(), "-3", "(-3)² = 9 mais -3 ≠ 3.", "Pensez à l’opposé de 3."),
        act("A23_3", "L23_1", "MOD_23", 3, ActivityType.ERROR_DETECTION, "Un élève écrit : « 6 est pair, donc 6 est divisible par 4 ». Quelle est l’erreur ?", listOf("Il confond implication et réciproque", "6 est impair", "4 est premier", "Aucune erreur"), "Il confond implication et réciproque", "Divisible par 4 ⇒ pair, mais la réciproque est fausse.", "Vérifiez le sens de la flèche logique.")
    )

    return lessons to activities
}

internal fun buildPart3Lessons2(): LessonEntity = LessonEntity(
    id = "L22_1", chapterId = "MOD_22_CH1", moduleId = "MOD_22", orderIndex = 1,
    titleFr = "Vecteurs du plan : coordonnées, somme et norme",
    introductionFr = "Les vecteurs (direction, sens, longueur) apparaissent directement dans les sujets MEXT officiels 2019 et 2024 confirmés : orthogonalité, norme, combinaisons.",
    objectiveFr = "Calculer les coordonnées d’un vecteur AB, l’additionner à un autre et déterminer sa norme.",
    explanationFr = "1. Le vecteur AB allant de A(xA ; yA) à B(xB ; yB) a pour coordonnées (xB − xA ; yB − yA).\n2. Somme : (a₁ ; a₂) + (b₁ ; b₂) = (a₁ + b₁ ; a₂ + b₂).\n3. Norme : ‖v‖ = √(x² + y²), toujours positive ou nulle.",
    illustratedExampleFr = "De A(1 ; 2) à B(4 ; 6) : vecteur (3 ; 4), norme = √(9 + 16) = √25 = 5.",
    interactiveDemoPromptFr = "Reconnaissez le triplet pythagoricien (3, 4, 5) caché dans la norme du vecteur.",
    interactiveDemoFormula = "‖v‖ = √(x² + y²)",
    guidedExerciseFr = "Quelles sont les coordonnées du vecteur allant de A(2 ; 1) à B(5 ; 5) ?",
    guidedSolutionFr = "(5 − 2 ; 5 − 1) = (3 ; 4).",
    independentExerciseFr = "Quelle est la norme du vecteur u(6 ; 8) ?",
    detailedCorrectionFr = "√(36 + 64) = √100 = 10.",
    evaluationSummaryFr = "Un vecteur se manipule comme un couple de nombres : additionnez composante par composante.",
    summaryFr = "La norme mesure la longueur du vecteur, jamais sa direction.",
    revisionTipFr = "Tracez toujours un petit schéma A → B avant de calculer les coordonnées."
)

internal fun buildPart3Lessons3(): LessonEntity = LessonEntity(
    id = "L22_2", chapterId = "MOD_22_CH2", moduleId = "MOD_22", orderIndex = 2,
    titleFr = "Produit scalaire et orthogonalité",
    introductionFr = "Le test d’orthogonalité par produit scalaire nul tombe régulièrement dans les sujets MEXT (vecteurs 2D et 3D).",
    objectiveFr = "Calculer un produit scalaire et déterminer si deux vecteurs sont orthogonaux.",
    explanationFr = "1. Produit scalaire dans le plan : u·v = x₁x₂ + y₁y₂.\n2. u et v (non nuls) sont orthogonaux si et seulement si u·v = 0.\n3. En dimension 3 : u·v = x₁x₂ + y₁y₂ + z₁z₂.",
    illustratedExampleFr = "u(2 ; 3) et v(−3 ; 2) : u·v = 2×(−3) + 3×2 = −6 + 6 = 0 → orthogonaux.",
    interactiveDemoPromptFr = "Vérifiez qu’inverser et changer un signe (a ; b) → (−b ; a) donne toujours un vecteur orthogonal.",
    interactiveDemoFormula = "u ⟂ v  ⇔  u·v = 0 (u, v non nuls)",
    guidedExerciseFr = "Calculez le produit scalaire de u(1 ; 2) et v(4 ; −2).",
    guidedSolutionFr = "1×4 + 2×(−2) = 4 − 4 = 0 (donc orthogonaux).",
    independentExerciseFr = "Pour quelle valeur de k les vecteurs u(3 ; k) et v(2 ; −6) sont-ils orthogonaux ?",
    detailedCorrectionFr = "3×2 + k×(−6) = 0 ⇒ 6 − 6k = 0 ⇒ k = 1.",
    evaluationSummaryFr = "Le produit scalaire nul est la méthode officielle de preuve d’orthogonalité au MEXT.",
    summaryFr = "Toujours vérifier qu’aucun des deux vecteurs n’est nul avant de conclure à l’orthogonalité.",
    revisionTipFr = "Posez systématiquement l’équation u·v = 0 puis isolez l’inconnue."
)

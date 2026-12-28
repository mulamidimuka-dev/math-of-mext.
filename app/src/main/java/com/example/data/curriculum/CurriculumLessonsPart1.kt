package com.example.data.curriculum

import com.example.data.local.ActivityEntity
import com.example.data.local.LessonEntity
import com.example.domain.model.ActivityType

internal fun buildPart1LessonsAndActivities(): Pair<List<LessonEntity>, List<ActivityEntity>> {
    val lessons = listOf(
        LessonEntity(
            id = "L00_1", chapterId = "MOD_00_CH1", moduleId = "MOD_00", orderIndex = 1,
            titleFr = "Penser comme un mathématicien",
            introductionFr = "Avant de calculer, les mathématiques exigent un langage précis : une proposition est soit vraie, soit fausse, jamais ambiguë.",
            objectiveFr = "Distinguer une implication (P ⇒ Q), une équivalence (P ⇔ Q) et une réciproque.",
            explanationFr = "1. Une implication « Si P alors Q » garantit Q lorsque P est vrai.\n2. La réciproque « Si Q alors P » n’est pas automatiquement vraie.\n3. La contraposée « Si non-Q alors non-P » possède toujours la même valeur de vérité que P ⇒ Q.",
            illustratedExampleFr = "P : « n est divisible par 4 ». Q : « n est pair ».\nP ⇒ Q est vraie. La réciproque est fausse (n = 6 est pair mais non divisible par 4).",
            interactiveDemoPromptFr = "Évaluez le contre-exemple : pour n = 6, P est faux et Q est vrai.",
            interactiveDemoFormula = "P ⇒ Q  ≡  (¬Q ⇒ ¬P)",
            guidedExerciseFr = "Quelle est la contraposée de « Si x > 5, alors x² > 25 » ?",
            guidedSolutionFr = "On nie la conclusion puis l’hypothèse : « Si x² ≤ 25, alors x ≤ 5 ».",
            independentExerciseFr = "Trouvez un contre-exemple prouvant que « Si x² = 9, alors x = 3 » est faux.",
            detailedCorrectionFr = "x = -3 vérifie (-3)² = 9, mais x ≠ 3. L’affirmation est donc fausse sans la condition x ≥ 0.",
            evaluationSummaryFr = "Validez les 3 activités avec au moins 75 % d’exactitude pour débloquer le Module 01.",
            summaryFr = "Un seul contre-exemple suffit à réfuter une généralité ; une preuve doit couvrir tous les cas.",
            revisionTipFr = "Notez toujours les hypothèses implicites (entier naturel, réel positif, dénominateur non nul).",
            masteryStatus = "AVAILABLE"
        ),
        LessonEntity(
            id = "L01_1", chapterId = "MOD_01_CH1", moduleId = "MOD_01", orderIndex = 1,
            titleFr = "Entiers relatifs et droite graduée",
            introductionFr = "Les ensembles ℕ ⊂ ℤ ⊂ ℚ ⊂ ℝ organisent tous les nombres utilisés jusqu’à l’examen MEXT.",
            objectiveFr = "Comparer, encadrer et calculer la distance entre deux nombres relatifs.",
            explanationFr = "1. Sur la droite graduée, un nombre est plus petit que tout nombre situé à sa droite.\n2. La valeur absolue |a| mesure la distance à 0.\n3. La distance entre a et b vaut |b − a|.",
            illustratedExampleFr = "Entre −7 et +5 : |5 − (−7)| = |12| = 12 unités.",
            interactiveDemoPromptFr = "Vérifiez que −12 < −3 même si |−12| > |−3|.",
            interactiveDemoFormula = "d(a, b) = |b − a|",
            guidedExerciseFr = "Quelle est la valeur de |−8 − 5| ?",
            guidedSolutionFr = "−8 − 5 = −13, donc |−13| = 13.",
            independentExerciseFr = "Rangez dans l’ordre croissant : −9, 0, −2, 4, −15.",
            detailedCorrectionFr = "−15 < −9 < −2 < 0 < 4.",
            evaluationSummaryFr = "Maîtrisez la valeur absolue et le signe d’une différence.",
            summaryFr = "La distance est toujours positive ou nulle.",
            revisionTipFr = "Tracez mentalement la droite graduée avant de comparer deux nombres négatifs."
        ),
        LessonEntity(
            id = "L02_1", chapterId = "MOD_02_CH1", moduleId = "MOD_02", orderIndex = 1,
            titleFr = "Priorités opératoires et calcul mental",
            introductionFr = "Une erreur de priorité opératoire coûte des points gratuits aux QCM chronométrés.",
            objectiveFr = "Appliquer rigoureusement PEMDAS et les astuces de distributivité.",
            explanationFr = "1. Parenthèses d’abord.\n2. Exposants et racines.\n3. Multiplications et divisions de gauche à droite.\n4. Additions et soustractions de gauche à droite.",
            illustratedExampleFr = "18 − 2 × (3 + 4) = 18 − 2 × 7 = 18 − 14 = 4.",
            interactiveDemoPromptFr = "Calculez mentalement 99 × 24 = (100 − 1) × 24 = 2400 − 24 = 2376.",
            interactiveDemoFormula = "a × (b + c) = a·b + a·c",
            guidedExerciseFr = "Évaluez 24 ÷ 6 × 2.",
            guidedSolutionFr = "De gauche à droite : (24 ÷ 6) × 2 = 4 × 2 = 8 (et non 2).",
            independentExerciseFr = "Calculez 7 + 3 × (10 − 4) ÷ 2.",
            detailedCorrectionFr = "7 + 3 × 6 ÷ 2 = 7 + 18 ÷ 2 = 7 + 9 = 16.",
            evaluationSummaryFr = "Atteignez la précision totale sur les expressions combinées.",
            summaryFr = "La multiplication et la division ont la même priorité.",
            revisionTipFr = "Entraînez-vous à regrouper les facteurs qui forment 10 ou 100."
        ),
        LessonEntity(
            id = "L03_1", chapterId = "MOD_03_CH1", moduleId = "MOD_03", orderIndex = 1,
            titleFr = "Addition et division de fractions",
            introductionFr = "Les fractions exactes sont privilégiées face aux arrondis dans les corrections MEXT.",
            objectiveFr = "Simplifier, additionner et diviser des fractions irréductibles.",
            explanationFr = "1. Addition : mettre au dénominateur commun PPCM(b, d).\n2. Multiplication : (a/b) × (c/d) = (ac)/(bd), puis simplifier.\n3. Division : multiplier par l’inverse de la seconde fraction.",
            illustratedExampleFr = "2/3 + 1/4 = 8/12 + 3/12 = 11/12.",
            interactiveDemoPromptFr = "Simplifiez avant de multiplier : (6/5) × (15/4) = (3×3)/(1×2) = 9/2.",
            interactiveDemoFormula = "(a/b) ÷ (c/d) = (a·d) / (b·c)",
            guidedExerciseFr = "Calculez 3/4 + 5/6.",
            guidedSolutionFr = "PPCM(4, 6) = 12 → 9/12 + 10/12 = 19/12.",
            independentExerciseFr = "Calculez (5/8) ÷ (15/4) sous forme irréductible.",
            detailedCorrectionFr = "(5/8) × (4/15) = 20/120 = 1/6.",
            evaluationSummaryFr = "Toute réponse fractionnaire doit être simplifiée.",
            summaryFr = "Ne jamais additionner les dénominateurs entre eux.",
            revisionTipFr = "Cherchez le plus petit dénominateur commun plutôt que le produit brut."
        ),
        LessonEntity(
            id = "L04_1", chapterId = "MOD_04_CH1", moduleId = "MOD_04", orderIndex = 1,
            titleFr = "Décimaux et conversion rationnelle",
            introductionFr = "Savoir passer instantanément de 0,125 à 1/8 accélère nettement les épreuves sans calculatrice.",
            objectiveFr = "Convertir entre écriture décimale et fraction et arrondir avec précision.",
            explanationFr = "1. 0,25 = 1/4 ; 0,125 = 1/8 ; 0,2 = 1/5.\n2. Pour multiplier deux décimaux, comptez le nombre total de chiffres après la virgule.\n3. Un décimal périodique 0,333… = 1/3.",
            illustratedExampleFr = "0,6 × 0,04 = 0,024 (1 + 2 = 3 décimales).",
            interactiveDemoPromptFr = "Transformez 0,375 = 375/1000 = 3/8.",
            interactiveDemoFormula = "0,375 = 3/8  |  0,625 = 5/8",
            guidedExerciseFr = "Convertissez 7/8 en nombre décimal.",
            guidedSolutionFr = "7 ÷ 8 = 0,875.",
            independentExerciseFr = "Calculez 1,25 × 0,8.",
            detailedCorrectionFr = "5/4 × 4/5 = 1.",
            evaluationSummaryFr = "Passez aisément des fractions aux décimaux.",
            summaryFr = "Les fractions réduisent les erreurs de virgule.",
            revisionTipFr = "Mémorisez les huitièmes et les vingtièmes."
        ),
        LessonEntity(
            id = "L05_1", chapterId = "MOD_05_CH1", moduleId = "MOD_05", orderIndex = 1,
            titleFr = "Coefficients multiplicateurs et variations",
            introductionFr = "Deux variations successives ne s’additionnent jamais : elles se multiplient.",
            objectiveFr = "Modéliser hausses et baisses en pourcentage avec un coefficient multiplicateur.",
            explanationFr = "1. Hausse de t % → multiplier par (1 + t/100).\n2. Baisse de t % → multiplier par (1 − t/100).\n3. Pour retrouver la valeur initiale, diviser par le coefficient.",
            illustratedExampleFr = "+20 % puis −20 % : 1,20 × 0,80 = 0,96 soit une baisse nette de 4 %.",
            interactiveDemoPromptFr = "Un article à 150 ¥ subit −20 % : 150 × 0,8 = 120 ¥.",
            interactiveDemoFormula = "CM = 1 ± (t / 100)",
            guidedExerciseFr = "Quel coefficient représente une hausse de 15 % ?",
            guidedSolutionFr = "1 + 15/100 = 1,15.",
            independentExerciseFr = "Après −25 %, un prix vaut 90. Quel était le prix initial ?",
            detailedCorrectionFr = "Prix initial = 90 ÷ 0,75 = 120.",
            evaluationSummaryFr = "Évitez le piège classique de l’addition des pourcentages.",
            summaryFr = "Travaillez toujours en coefficient multiplicateur.",
            revisionTipFr = "Pour retrouver l’initial, divisez : ne réajoutez pas le même pourcentage."
        ),
        LessonEntity(
            id = "L06_1", chapterId = "MOD_06_CH1", moduleId = "MOD_06", orderIndex = 1,
            titleFr = "Lois des puissances et radicaux",
            introductionFr = "Les exposants et racines structurent l’algèbre, la trigonométrie et le calcul différentiel MEXT.",
            objectiveFr = "Simplifier des produits, quotients et racines carrées.",
            explanationFr = "1. aᵐ · aⁿ = aᵐ⁺ⁿ et (aᵐ)ⁿ = aᵐⁿ.\n2. a⁰ = 1 (a ≠ 0) et a⁻ⁿ = 1/aⁿ.\n3. √(a·b) = √a · √b pour a, b ≥ 0.",
            illustratedExampleFr = "√72 = √(36 × 2) = 6√2.",
            interactiveDemoPromptFr = "Rationalisez 1/√2 = √2 / 2.",
            interactiveDemoFormula = "aᵐ · aⁿ = aᵐ⁺ⁿ  |  √a² = |a|",
            guidedExerciseFr = "Simplifiez (2³ × 2⁴) ÷ 2⁵.",
            guidedSolutionFr = "2^(3+4−5) = 2² = 4.",
            independentExerciseFr = "Calculez 3⁻² en fraction irréductible.",
            detailedCorrectionFr = "3⁻² = 1 / 3² = 1/9.",
            evaluationSummaryFr = "Maîtrisez les exposants négatifs et radicaux.",
            summaryFr = "Attention : √(a² + b²) ≠ a + b.",
            revisionTipFr = "Extrayez systématiquement le plus grand carré parfait sous la racine."
        ),
        LessonEntity(
            id = "L07_1", chapterId = "MOD_07_CH1", moduleId = "MOD_07", orderIndex = 1,
            titleFr = "Identités remarquables et factorisation",
            introductionFr = "Factoriser rapidement permet de résoudre en secondes des équations MEXT complexes.",
            objectiveFr = "Développer et factoriser grâce aux trois identités fondamentales.",
            explanationFr = "1. (a + b)² = a² + 2ab + b².\n2. (a − b)² = a² − 2ab + b².\n3. a² − b² = (a − b)(a + b).",
            illustratedExampleFr = "x² − 49 = (x − 7)(x + 7).",
            interactiveDemoPromptFr = "Testez 102² = (100 + 2)² = 10000 + 400 + 4 = 10404.",
            interactiveDemoFormula = "a² − b² = (a − b)(a + b)",
            guidedExerciseFr = "Factorisez x² + 6x + 9.",
            guidedSolutionFr = "x² + 2(3)x + 3² = (x + 3)².",
            independentExerciseFr = "Factorisez 4x² − 25.",
            detailedCorrectionFr = "(2x)² − 5² = (2x − 5)(2x + 5).",
            evaluationSummaryFr = "Reconnaissez instantanément la forme factorisée.",
            summaryFr = "Factoriser transforme une somme en produit.",
            revisionTipFr = "Vérifiez toujours en redéveloppant le résultat."
        ),
        LessonEntity(
            id = "L08_1", chapterId = "MOD_08_CH1", moduleId = "MOD_08", orderIndex = 1,
            titleFr = "Équations du 1er et 2nd degré",
            introductionFr = "Le discriminant Δ est la clé de toute résolution quadratique exacte.",
            objectiveFr = "Résoudre ax + b = c et ax² + bx + c = 0.",
            explanationFr = "1. Linéaire : isoler x en appliquant la même opération des deux côtés.\n2. Quadratique : Δ = b² − 4ac.\n   • Δ > 0 : deux racines réelles (−b ± √Δ) / (2a).\n   • Δ = 0 : racine double −b / (2a).",
            illustratedExampleFr = "x² − 5x + 6 = 0 → Δ = 25 − 24 = 1 → x ∈ {2, 3}.",
            interactiveDemoPromptFr = "Vérifiez la somme des racines : x₁ + x₂ = −b/a = 5 et produit c/a = 6.",
            interactiveDemoFormula = "Δ = b² − 4ac  |  x = (−b ± √Δ) / 2a",
            guidedExerciseFr = "Résolvez 3x − 7 = 11.",
            guidedSolutionFr = "3x = 18 ⇒ x = 6.",
            independentExerciseFr = "Calculez le discriminant de 2x² − 4x + 2 = 0.",
            detailedCorrectionFr = "Δ = (−4)² − 4(2)(2) = 16 − 16 = 0 (racine double x = 1).",
            evaluationSummaryFr = "Vérifiez chaque racine par substitution.",
            summaryFr = "Un produit est nul si et seulement si l’un de ses facteurs est nul.",
            revisionTipFr = "Testez d’abord si une factorisation simple existe avant Δ."
        ),
        LessonEntity(
            id = "L09_1", chapterId = "MOD_09_CH1", moduleId = "MOD_09", orderIndex = 1,
            titleFr = "Inéquations et inversion de signe",
            introductionFr = "Oublier d’inverser le sens d’une inégalité lors d’une division négative est une erreur classique.",
            objectiveFr = "Résoudre des inéquations linéaires et écrire les solutions en intervalle.",
            explanationFr = "1. Ajouter ou soustraire un réel ne change pas le sens.\n2. Multiplier ou diviser par un nombre NÉGATIF inverse le sens (< devient >).",
            illustratedExampleFr = "−2x ≥ 8 ⇔ x ≤ −4, soit S = ]−∞ ; −4].",
            interactiveDemoPromptFr = "Testez x = −5 : −2(−5) = 10 ≥ 8 (vrai).",
            interactiveDemoFormula = "a < b et k < 0  ⇒  k·a > k·b",
            guidedExerciseFr = "Résolvez 5 − x > 2.",
            guidedSolutionFr = "−x > −3 ⇔ x < 3.",
            independentExerciseFr = "Résolvez −3x + 4 ≤ 13.",
            detailedCorrectionFr = "−3x ≤ 9 ⇔ x ≥ −3.",
            evaluationSummaryFr = "Contrôlez toujours avec une valeur test dans votre intervalle.",
            summaryFr = "Division négative = inversion immédiate du symbole.",
            revisionTipFr = "Transférez x du côté où son coefficient reste positif."
        ),
        LessonEntity(
            id = "L10_1", chapterId = "MOD_10_CH1", moduleId = "MOD_10", orderIndex = 1,
            titleFr = "Systèmes linéaires 2×2",
            introductionFr = "Les systèmes modélisent de nombreux problèmes de géométrie analytique et de mélange.",
            objectiveFr = "Résoudre un système par substitution ou combinaison linéaire.",
            explanationFr = "1. Substitution : exprimer y en fonction de x dans (1), puis injecter dans (2).\n2. Combinaison : multiplier pour éliminer une inconnue par addition.\n3. Déterminant D = ad − bc : solution unique si D ≠ 0.",
            illustratedExampleFr = "{ x + y = 10 ; x − y = 2 } → en additionnant : 2x = 12 ⇒ x = 6 et y = 4.",
            interactiveDemoPromptFr = "Vérifiez (6, 4) dans les deux équations.",
            interactiveDemoFormula = "D = a·d − b·c ≠ 0",
            guidedExerciseFr = "Résolvez { 2x + y = 9 ; y = 3 }.",
            guidedSolutionFr = "2x + 3 = 9 ⇒ 2x = 6 ⇒ x = 3.",
            independentExerciseFr = "Si x + y = 12 et x − y = 4, que vaut x ?",
            detailedCorrectionFr = "2x = 16 ⇒ x = 8 (et y = 4).",
            evaluationSummaryFr = "Vérifiez toujours le couple (x, y) dans les deux équations.",
            summaryFr = "La combinaison linéaire limite les fractions intermédiaires.",
            revisionTipFr = "Cherchez d’abord deux coefficients opposés ou égaux."
        )
    )

    val activities = listOf(
        // MOD_00
        act("A00_1", "L00_1", "MOD_00", 1, ActivityType.MCQ, "Quelle proposition équivaut toujours à « P ⇒ Q » ?", listOf("Q ⇒ P", "non-Q ⇒ non-P", "non-P ⇒ non-Q", "P et Q"), "non-Q ⇒ non-P", "La contraposée (non-Q ⇒ non-P) a toujours la même valeur de vérité que P ⇒ Q.", "Inversez l’ordre et niez les deux termes."),
        act("A00_2", "L00_1", "MOD_00", 2, ActivityType.NUMERIC, "Quel entier négatif réfute « Si x² = 9 alors x = 3 » ?", emptyList(), "-3", "(-3)² = 9 mais -3 ≠ 3.", "Pensez à l’opposé de 3."),
        act("A00_3", "L00_1", "MOD_00", 3, ActivityType.ERROR_DETECTION, "Un élève écrit : « 6 est pair, donc 6 est divisible par 4 ». Quelle est l’erreur ?", listOf("Il confond implication et réciproque", "6 est impair", "4 est premier", "Aucune erreur"), "Il confond implication et réciproque", "Divisible par 4 ⇒ pair, mais la réciproque est fausse.", "Vérifiez le sens de la flèche logique."),
        // MOD_01
        act("A01_1", "L01_1", "MOD_01", 1, ActivityType.NUMERIC, "Calculez la distance |5 − (−7)| sur la droite graduée.", emptyList(), "12", "5 − (−7) = 5 + 7 = 12.", "Soustraire un négatif revient à additionner son opposé."),
        act("A01_2", "L01_1", "MOD_01", 2, ActivityType.MCQ, "Quel nombre est le plus petit ?", listOf("-15", "-9", "-2", "0"), "-15", "Sur la droite graduée, −15 est le plus à gauche.", "Plus un négatif a une grande distance à 0, plus il est petit."),
        act("A01_3", "L01_1", "MOD_01", 3, ActivityType.NUMERIC, "Évaluez |−8 − 5|.", emptyList(), "13", "−8 − 5 = −13, dont la valeur absolue est 13.", "La valeur absolue est toujours ≥ 0."),
        // MOD_02
        act("A02_1", "L02_1", "MOD_02", 1, ActivityType.NUMERIC, "Calculez 18 − 2 × (3 + 4).", emptyList(), "4", "Parenthèses : 7 ; multiplication : 14 ; 18 − 14 = 4.", "Respectez PEMDAS."),
        act("A02_2", "L02_1", "MOD_02", 2, ActivityType.TIMED, "Calcul mental rapide : 24 ÷ 6 × 2 = ?", emptyList(), "8", "De gauche à droite : 4 × 2 = 8.", "÷ et × ont la même priorité.", timeLimitSec = 25),
        act("A02_3", "L02_1", "MOD_02", 3, ActivityType.NUMERIC, "Calculez 7 + 3 × (10 − 4) ÷ 2.", emptyList(), "16", "7 + 3 × 6 ÷ 2 = 7 + 9 = 16.", "Commencez par (10 − 4)."),
        // MOD_03
        act("A03_1", "L03_1", "MOD_03", 1, ActivityType.NUMERIC, "Calculez 2/3 + 1/4 (répondez sous forme a/b).", emptyList(), "11/12", "8/12 + 3/12 = 11/12.", "Le dénominateur commun est 12."),
        act("A03_2", "L03_1", "MOD_03", 2, ActivityType.NUMERIC, "Calculez (5/8) ÷ (15/4) (fraction irréductible).", emptyList(), "1/6", "(5/8) × (4/15) = 20/120 = 1/6.", "Multipliez par l’inverse 4/15."),
        act("A03_3", "L03_1", "MOD_03", 3, ActivityType.MCQ, "Quelle est la forme irréductible de 18/24 ?", listOf("3/4", "6/8", "9/12", "2/3"), "3/4", "On divise numérateur et dénominateur par PGCD(18, 24) = 6.", "Divisez par 6."),
        // MOD_04
        act("A04_1", "L04_1", "MOD_04", 1, ActivityType.NUMERIC, "Convertissez 7/8 en écriture décimale.", emptyList(), "0.875", "7 ÷ 8 = 0,875.", "1/8 = 0,125."),
        act("A04_2", "L04_1", "MOD_04", 2, ActivityType.NUMERIC, "Calculez 1,25 × 0,8.", emptyList(), "1", "5/4 × 4/5 = 1.", "Pensez aux fractions."),
        act("A04_3", "L04_1", "MOD_04", 3, ActivityType.MCQ, "Quelle fraction vaut 0,375 ?", listOf("3/8", "3/10", "5/8", "2/5"), "3/8", "375/1000 = 3/8.", "3 × 0,125 = ?"),
        // MOD_05
        act("A05_1", "L05_1", "MOD_05", 1, ActivityType.NUMERIC, "Un prix subit +20 % puis −20 %. Quel est le coefficient multiplicateur final ?", emptyList(), "0.96", "1,20 × 0,80 = 0,96 (−4 %).", "Multipliez les deux coefficients."),
        act("A05_2", "L05_1", "MOD_05", 2, ActivityType.PROBLEM_SOLVING, "Après −25 %, un livre coûte 90. Quel était son prix initial ?", emptyList(), "120", "90 ÷ 0,75 = 120.", "Divisez par 0,75."),
        act("A05_3", "L05_1", "MOD_05", 3, ActivityType.NUMERIC, "Combien vaut 15 % de 200 ?", emptyList(), "30", "0,15 × 200 = 30.", "10 % + 5 %."),
        // MOD_06
        act("A06_1", "L06_1", "MOD_06", 1, ActivityType.NUMERIC, "Simplifiez (2³ × 2⁴) ÷ 2⁵.", emptyList(), "4", "2^(3+4−5) = 2² = 4.", "Additionnez puis soustrayez les exposants."),
        act("A06_2", "L06_1", "MOD_06", 2, ActivityType.NUMERIC, "Calculez 3⁻² en fraction.", emptyList(), "1/9", "3⁻² = 1/3² = 1/9.", "Un exposant négatif donne l’inverse."),
        act("A06_3", "L06_1", "MOD_06", 3, ActivityType.MCQ, "Que vaut √72 simplifiée ?", listOf("6√2", "8√2", "3√8", "12√2"), "6√2", "√(36 × 2) = 6√2.", "Cherchez le carré parfait 36."),
        // MOD_07
        act("A07_1", "L07_1", "MOD_07", 1, ActivityType.MCQ, "Quelle est la forme factorisée de 4x² − 25 ?", listOf("(2x − 5)(2x + 5)", "(4x − 5)(x + 5)", "(2x − 5)²", "2(x − 5)(x + 5)"), "(2x − 5)(2x + 5)", "Identité a² − b² avec a = 2x et b = 5.", "Reconnaissez deux carrés."),
        act("A07_2", "L07_1", "MOD_07", 2, ActivityType.EQUATION_BUILDER, "Calculez 102² grâce à (100 + 2)².", emptyList(), "10404", "10000 + 400 + 4 = 10404.", "a² + 2ab + b²."),
        act("A07_3", "L07_1", "MOD_07", 3, ActivityType.MCQ, "Que vaut (x + 3)² ?", listOf("x² + 6x + 9", "x² + 9", "x² + 3x + 9", "x² + 6x + 6"), "x² + 6x + 9", "N’oubliez pas le double produit 2·x·3 = 6x.", "Identité (a+b)²."),
        // MOD_08
        act("A08_1", "L08_1", "MOD_08", 1, ActivityType.NUMERIC, "Résolvez 3x − 7 = 11. Valeur de x :", emptyList(), "6", "3x = 18 ⇒ x = 6.", "Ajoutez 7 des deux côtés."),
        act("A08_2", "L08_1", "MOD_08", 2, ActivityType.NUMERIC, "Calculez le discriminant Δ de 2x² − 4x + 2 = 0.", emptyList(), "0", "Δ = (−4)² − 4×2×2 = 16 − 16 = 0.", "Utilisez b² − 4ac."),
        act("A08_3", "L08_1", "MOD_08", 3, ActivityType.MCQ, "Quelles sont les racines de x² − 5x + 6 = 0 ?", listOf("2 et 3", "−2 et −3", "1 et 6", "−1 et 6"), "2 et 3", "(x − 2)(x − 3) = 0.", "Somme = 5, produit = 6."),
        // MOD_09
        act("A09_1", "L09_1", "MOD_09", 1, ActivityType.MCQ, "Résolvez −3x + 4 ≤ 13.", listOf("x ≥ −3", "x ≤ −3", "x ≥ 3", "x ≤ 3"), "x ≥ −3", "−3x ≤ 9 puis division par −3 inverse l’inégalité.", "Inversion de signe !"),
        act("A09_2", "L09_1", "MOD_09", 2, ActivityType.ERROR_DETECTION, "Erreur dans « −2x > 6 ⇒ x > −3 » ?", listOf("Le sens n’a pas été inversé", "−3 est faux", "Division impossible", "Aucune erreur"), "Le sens n’a pas été inversé", "Il faut écrire x < −3.", "On divise par −2 < 0."),
        // MOD_10
        act("A10_1", "L10_1", "MOD_10", 1, ActivityType.NUMERIC, "Système : x + y = 12 et x − y = 4. Que vaut x ?", emptyList(), "8", "En additionnant : 2x = 16 ⇒ x = 8.", "Additionnez les deux équations."),
        act("A10_2", "L10_1", "MOD_10", 2, ActivityType.NUMERIC, "Dans le système précédent, que vaut y ?", emptyList(), "4", "8 + y = 12 ⇒ y = 4.", "Remplacez x par 8.")
    )
    return lessons to activities
}

package com.example.data.curriculum

import com.example.data.local.AvatarProfileEntity
import com.example.domain.model.DiagnosticQuestion
import com.example.domain.model.DiagnosticTopic
import com.example.domain.model.SecondaryTrack
import com.example.domain.model.UniverseEnvironment

object DiagnosticBank {
    val QUESTIONS: List<DiagnosticQuestion> = listOf(
        // FUNDAMENTALS (strictly checked first!)
        DiagnosticQuestion(
            id = "D01", topic = DiagnosticTopic.NUMERATION,
            promptFr = "Quel est le plus petit nombre parmi ceux-ci ?",
            hintFr = "Plus un nombre négatif est éloigné de zéro, plus il est petit.",
            expectedAnswer = "-12",
            choices = listOf("-12", "-5", "0", "3"),
            explanationFr = "Sur la droite graduée, −12 est le plus à gauche.",
            difficulty = 1
        ),
        DiagnosticQuestion(
            id = "D02", topic = DiagnosticTopic.MENTAL_MATH,
            promptFr = "Calculez mentalement : 15 + 27",
            hintFr = "Faites (15 + 20) + 7.",
            expectedAnswer = "42",
            choices = listOf("32", "41", "42", "52"),
            explanationFr = "35 + 7 = 42.",
            difficulty = 1
        ),
        DiagnosticQuestion(
            id = "D03", topic = DiagnosticTopic.ADDITION,
            promptFr = "Calculez : −8 + 13",
            hintFr = "Partez de −8 et avancez de 13 vers la droite.",
            expectedAnswer = "5",
            choices = listOf("-21", "-5", "5", "21"),
            explanationFr = "13 − 8 = 5.",
            difficulty = 1
        ),
        DiagnosticQuestion(
            id = "D04", topic = DiagnosticTopic.SUBTRACTION,
            promptFr = "Calculez : 9 − (−4)",
            hintFr = "Soustraire un nombre négatif revient à ajouter son opposé.",
            expectedAnswer = "13",
            choices = listOf("5", "13", "-5", "-13"),
            explanationFr = "9 + 4 = 13.",
            difficulty = 1
        ),
        DiagnosticQuestion(
            id = "D05", topic = DiagnosticTopic.MULTIPLICATION,
            promptFr = "Calculez : 7 × 8 − 6",
            hintFr = "La multiplication est prioritaire sur la soustraction.",
            expectedAnswer = "50",
            choices = listOf("14", "50", "56", "48"),
            explanationFr = "56 − 6 = 50.",
            difficulty = 1
        ),
        DiagnosticQuestion(
            id = "D06", topic = DiagnosticTopic.DIVISION,
            promptFr = "Calculez : 72 ÷ 9",
            hintFr = "Cherchez le nombre qui multiplié par 9 donne 72.",
            expectedAnswer = "8",
            choices = listOf("6", "7", "8", "9"),
            explanationFr = "9 × 8 = 72.",
            difficulty = 1
        ),
        DiagnosticQuestion(
            id = "D07", topic = DiagnosticTopic.FRACTIONS,
            promptFr = "Calculez : 1/2 + 1/4",
            hintFr = "Transformez 1/2 en quarts : 2/4.",
            expectedAnswer = "3/4",
            choices = listOf("2/6", "3/4", "1/8", "2/4"),
            explanationFr = "2/4 + 1/4 = 3/4.",
            difficulty = 1
        ),
        DiagnosticQuestion(
            id = "D08", topic = DiagnosticTopic.DECIMALS,
            promptFr = "Que vaut 3/4 en écriture décimale ?",
            hintFr = "Divisez 3 par 4.",
            expectedAnswer = "0.75",
            choices = listOf("0.25", "0.34", "0.75", "1.33"),
            explanationFr = "3 ÷ 4 = 0,75.",
            difficulty = 1
        ),
        DiagnosticQuestion(
            id = "D09", topic = DiagnosticTopic.PERCENTAGES,
            promptFr = "Combien font 20 % de 150 ?",
            hintFr = "10 % de 150 vaut 15, doublez ce résultat.",
            expectedAnswer = "30",
            choices = listOf("20", "25", "30", "45"),
            explanationFr = "0,20 × 150 = 30.",
            difficulty = 1
        ),
        // ADVANCED (halted automatically if fundamental gaps exceed threshold!)
        DiagnosticQuestion(
            id = "D10", topic = DiagnosticTopic.ALGEBRA,
            promptFr = "Résolvez l’équation : 2x + 5 = 13",
            hintFr = "Retirez 5 puis divisez par 2.",
            expectedAnswer = "4",
            choices = listOf("3", "4", "6", "9"),
            explanationFr = "2x = 8 ⇒ x = 4.",
            difficulty = 2
        ),
        DiagnosticQuestion(
            id = "D11", topic = DiagnosticTopic.GEOMETRY,
            promptFr = "Triangle rectangle de côtés 3 et 4 : longueur de l’hypoténuse ?",
            hintFr = "Appliquez le théorème de Pythagore.",
            expectedAnswer = "5",
            choices = listOf("5", "6", "7", "12"),
            explanationFr = "√(3² + 4²) = √25 = 5.",
            difficulty = 2
        ),
        DiagnosticQuestion(
            id = "D12", topic = DiagnosticTopic.FUNCTIONS,
            promptFr = "Pour f(x) = x² − 2x, que vaut f(3) ?",
            hintFr = "Remplacez x par 3.",
            expectedAnswer = "3",
            choices = listOf("1", "3", "6", "9"),
            explanationFr = "9 − 6 = 3.",
            difficulty = 2
        ),
        DiagnosticQuestion(
            id = "D13", topic = DiagnosticTopic.LOGIC,
            promptFr = "Si « Tous les carrés sont des rectangles » est vrai, la contraposée est :",
            hintFr = "Niez la conclusion puis l’hypothèse.",
            expectedAnswer = "Un non-rectangle n’est pas un carré",
            choices = listOf(
                "Tout rectangle est un carré",
                "Un non-rectangle n’est pas un carré",
                "Aucun carré n’est un rectangle",
                "Un rectangle peut être un triangle"
            ),
            explanationFr = "La contraposée (non-Q ⇒ non-P) est toujours équivalente à P ⇒ Q.",
            difficulty = 3
        )
    )
}

object StudioCatalog {
    val DEFAULT_AVATARS = listOf(
        AvatarProfileEntity(
            id = "AV_REN", displayName = "Ren (Stratège)", archetype = "Masculin",
            hairStyle = "Rasé structuré", accentColorHex = "#8B5CF6",
            outfitName = "Uniforme Académie Nocturne", accessory = "Lunettes holographiques",
            pose = "Analytique", expression = "Concentré", isSelected = true
        ),
        AvatarProfileEntity(
            id = "AV_HANA", displayName = "Hana (Prodige)", archetype = "Féminin",
            hairStyle = "Cheveux longs", accentColorHex = "#EC4899",
            outfitName = "Blazer Magenta MEXT", accessory = "Écouteurs neuraux",
            pose = "Déterminée", expression = "Confiante", isSelected = false
        ),
        AvatarProfileEntity(
            id = "AV_SORA", displayName = "Sora (Explorateur)", archetype = "Neutre",
            hairStyle = "Chignon haut", accentColorHex = "#38BDF8",
            outfitName = "Manteau Blizzard Cyber", accessory = "Anneau sigma lumineux",
            pose = "Ouverte", expression = "Souriant", isSelected = false
        )
    )

    // Les 4 libellés ci-dessous sont désormais adossés à de vrais fichiers GLTF
    // (app/src/main/assets/avatar3d/models/) depuis l'intégration du 28/12/2026 —
    // voir StudioAndUniverseScreen.hairStyleToAssetKey(). Avant cette date, c'était
    // du texte cosmétique qui ne chargeait jamais rien de réel ; la liste a été
    // réduite de 5 à 4 pour ne proposer que des coiffures qui existent vraiment.
    val HAIR_STYLES = listOf("Rasé structuré", "Rasé court (coupe féminine)", "Cheveux longs", "Chignon haut")
    val OUTFITS = listOf("Uniforme Académie Nocturne", "Blazer Magenta MEXT", "Manteau Blizzard Cyber", "Tenue Gala Tokyo")
    val ACCESSORIES = listOf("Lunettes holographiques", "Écouteurs neuraux", "Anneau sigma lumineux", "Broche Plus Ultra", "Aucun")
    val POSES = listOf("Analytique", "Déterminée", "Ouverte", "Victoire")
    val EXPRESSIONS = listOf("Concentré", "Confiante", "Souriant", "Serein")
    val ACCENT_HEXES = listOf("#8B5CF6", "#EC4899", "#38BDF8", "#10B981", "#FBBF24")

    val ENVIRONMENTS = listOf(
        UniverseEnvironment(
            id = "ACADEMY", name = "ACADEMY WORLD",
            subtitleFr = "Campus principal de révision et salles thématiques MEXT",
            statusFr = "Architecture prête",
            modes = listOf("Campaign", "Free Practice")
        ),
        UniverseEnvironment(
            id = "RPG_MAP", name = "RPG WORLD MAP",
            subtitleFr = "Carte des 24 citadelles mathématiques connectées par prérequis",
            statusFr = "Intégré au programme",
            modes = listOf("Daily Quest", "Boss Challenge")
        ),
        UniverseEnvironment(
            id = "MATH_ARENA", name = "MATH ARENA",
            subtitleFr = "Arène de vitesse et duels académiques chronométrés",
            statusFr = "Mode local actif",
            modes = listOf("Math Battle", "Survival Challenge", "MEXT Exam Arena", "Friend Duel", "Team Challenge")
        ),
        UniverseEnvironment(
            id = "PERSONAL_SPACE", name = "PERSONAL SPACE",
            subtitleFr = "Sanctuaire personnel, trophées académiques et bibliothèque audio",
            statusFr = "Architecture prête",
            modes = listOf("Garde-robe", "Historique")
        )
    )

    val SECONDARY_TRACKS = listOf(
        SecondaryTrack("CODE", "Programmation", "Algorithmique, logique binaire et bases Kotlin/Python.", "Espace préparé"),
        SecondaryTrack("CS", "Informatique", "Complexité, structures de données et architecture.", "Espace préparé"),
        SecondaryTrack("EN", "Anglais", "Compréhension scientifique et vocabulaire MEXT.", "Espace préparé"),
        SecondaryTrack("JP", "Japonais", "Hiragana, Katakana et lecture de sujets officiels.", "Espace préparé"),
        SecondaryTrack("PHYS", "Physique", "Mécanique, électricité et optique pour candidats MEXT.", "Espace préparé"),
        SecondaryTrack("CHEM", "Chimie", "Stœchiométrie, réactions et équilibres.", "Espace préparé")
    )
}

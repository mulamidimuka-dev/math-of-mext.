# MATHEMATICS INFINITE — ALL MIGHT ACADEMY (BLIZZARD GAME STUDIO, BY MULAMI)

> **PLUS ULTRA — BEYOND LIMITS.**

*(Anciennement "Math of Mext" — renommé le 31/12/2026 lors de la fusion avec la vision long terme ALL MIGHT ACADEMY : un parcours de mathématiques sans plafond, du niveau zéro absolu jusqu'à la recherche, dont la préparation MEXT est la Phase I prioritaire.)*

Application Android native (**Kotlin · Jetpack Compose · Material 3 · Room · DataStore · Firebase AI Logic**) conçue en priorité absolue pour la maîtrise des **mathématiques** et la **préparation aux examens MEXT**.

## Fonctionnalités principales implémentées
- **Séquence de lancement cinématique (5 étapes)** : Emblème animé → *BLIZZARD GAME STUDIO / ALL MIGHT ACADEMY* → *MATHEMATICS INFINITE* → *BY MULAMI* → bouton `CONTINUER`.
- **Onboarding (3 écrans en français)** avec illustrations 3D générées intégrées.
- **Diagnostic initial adaptatif (13 domaines)** : commence par les fondamentaux et interrompt automatiquement les questions avancées si des lacunes fondamentales sont détectées.
- **"Programme du jour" façon Brilliant/Duolingo** : calendrier jour par jour (Mois 1, Semaine 1 en cours) avec streak quotidien réel, indépendant du classement par module ci-dessous.
- **Curriculum complet offline-first (MODULE 00 → MODULE 20 + MOD_21/22/23)** stocké dans **Room** : 24 modules, chapitres, leçons en 11 étapes pédagogiques et activités vérifiées.
- **Moteur déterministe de vérification mathématique (`DeterministicMathEngine`)** : fractions, décimaux, priorités PEMDAS, puissances, racines carrées, audit d’égalités.
- **Moteur de maîtrise & prérequis (`MasteryEngine`)** : seul le Module 00 est accessible au départ ; 5 critères évalués (`Exactitude`, `Compréhension`, `Autonomie`, `Application`, `Stabilité`) + plan de remédiation personnalisé.
- **Professeur IA réel (`Firebase AI Logic`)** : modèle `gemini-4-hydrogen` (`ThinkingLevel.LOW`) avec bascule automatique sur `gemini-3.5-flash-lite`, streaming, App Check, historique persistant Room, synthèse vocale Android native (étiquetée honnêtement comme TTS).
- **Progressions indépendantes** : Académique (rangs `E` → `PLUS ULTRA`) vs Ludique/RPG (`XP`, niveaux, titres — ne débloque jamais un cours).
- **Espace MEXT & Math Arena** : exercices chronométrés originaux inspirés du format officiel MEXT.
- **Modules secondaires modulaires** : hôte **WebGL2 / Babylon.js-ready** (`assets/babylon_preview.html`), Avatar Studio multi-profils, 4 environnements d’univers hybride, 6 parcours secondaires, profils de performance (`ECO`, `STANDARD`, `HIGH`, `ULTRA`).

## Compilation locale Android
```bash
./gradlew :app:testDebugUnitTest
./gradlew :app:assembleDebug
```

*Note : Aucune clé API ni mot de passe n’est stocké dans le code source. Firebase AI Logic utilise App Check (`app/google-services.json` + `configureAppCheck(this, intent)`).*

# HANDOFF_TO_CLAUDE.md — MATH OF MEXT V3.0

**Studio :** BLIZZARD GAME STUDIO  
**Signature :** BY MULAMI  
**Slogan :** PLUS ULTRA — BEYOND LIMITS  
**Package / ApplicationId :** `com.aistudio.mathofmext.blzrmx` (namespace conservé : `com.example`)

---

## 1. Architecture exacte
Architecture **MVVM + Clean Layers** modulaire en **Kotlin / Jetpack Compose (Material 3)** :

- `app/src/main/java/com/example/domain/model/` : modèles métier (`MasteryStatus`, `ActivityType`, `DiagnosticTopic`, `PerformanceTier`, `MasteryCriteria`, `AcademicRanks`, `DiagnosticReport`, `RemediationPlan`).
- `app/src/main/java/com/example/domain/engine/` :
  - `DeterministicMathEngine.kt` : parseur récursif déterministe (+, -, *, /, ^, parenthèses, `sqrt`, `pi`, fractions, décimaux virgule/point), réduction PGCD, audit d’égalités `A = B`.
  - `MasteryEngine.kt` : graphe de prérequis DAG + calcul pondéré des 5 critères (`Exactitude`, `Compréhension`, `Autonomie`, `Application`, `Stabilité`) + plan de remédiation ciblé.
  - `DiagnosticEngine.kt` : évaluation adaptative commençant par les fondamentaux avec arrêt anticipé (`MAX_FUNDAMENTAL_ERRORS_BEFORE_HALT = 3`).
- `app/src/main/java/com/example/data/local/` : base **Room** (`MathOfMextDatabase`, 9 entités, DAOs réactifs `Flow<T>`) + **DataStore Preferences** (`AppPreferences`).
- `app/src/main/java/com/example/data/curriculum/` : catalogue pédagogique complet **MODULE 00 → MODULE 20** (`CurriculumModules.kt`, `CurriculumLessonsPart1.kt`, `CurriculumLessonsPart2.kt`, `DiagnosticAndExtraData.kt`).
- `app/src/main/java/com/example/data/repository/LearningRepository.kt` : source de vérité unique (offline-first), séparation stricte entre progression académique et RPG/XP.
- `app/src/main/java/com/example/ai/` :
  - `AppCheckInitializer.kt` : `configureAppCheck(this, intent)` appelé en premier dans `MainActivity.onCreate()` (`.commit()` synchrone en debug).
  - `AiProfessorService.kt` : **Firebase AI Logic** (`gemini-4-hydrogen` / `ThinkingLevel.LOW` → bascule auto `gemini-3.5-flash-lite` / `ThinkingLevel.MINIMAL`), streaming, timeouts scindés (`25s` / `35s`), audit déterministe, moteur vocal **Android `TextToSpeech`** (identifié clairement comme synthèse vocale).
- `app/src/main/java/com/example/ui/` : thème obsidian/violet/magenta/bleu (`Space Grotesk`, `Plus Jakarta Sans`, `JetBrains Mono`), composants réutilisables, `MainViewModel`, `ProfessorViewModel`, et écrans (`SplashSequenceScreen`, `OnboardingScreen`, `DiagnosticScreen`, `HomeScreen`, `CurriculumScreen`, `LessonScreen`, `ProfessorScreen`, `MextPrepScreen`, `StudioAndUniverseScreen`).
- `app/src/main/assets/babylon_preview.html` : hôte **WebGL2** autonome avec pont JS `window.Mext3DBridge` prêt à charger **Babylon.js** et des modèles **GLB/GLTF**.

## 2. Langages et dépendances clés
- **Kotlin 2.4.21**, **AGP 9.1.1**, **Compose BOM 2026.06.01**, **Material 3**, **KSP 2.3.14**
- **Room 2.7.0**, **DataStore Preferences 1.1.7**, **Coil 2.7.0**, **Navigation Compose 2.8.9**
- **Firebase BoM 35.1.0** (`firebase-ai`, `firebase-appcheck-debug`, `firebase-appcheck-recaptcha`)
- **Tests** : JUnit 4, **Robolectric 4.16.1** (`@Config(sdk = [36])`), `kotlinx-coroutines-test`
- **Polices locales** : `space_grotesk.ttf`, `plus_jakarta_sans.ttf`, `jetbrains_mono.ttf`

## 3. Fonctionnalités terminées et vérifiées
- Identité visuelle complète (icône adaptative personnalisée + PNG multi-densités, 4 illustrations 3D générées).
- Séquence de lancement exacte en 5 étapes (sans boucle infinie).
- Onboarding 3 écrans en français (`Suivant`, `Précédent`, `Passer`, `Commencer`, indicateurs).
- Diagnostic adaptatif 13 domaines avec arrêt anticipé sur lacunes fondamentales et sauvegarde Room/DataStore.
- Curriculum de **21 modules (M00–M20)** avec **uniquement M00 disponible au départ**, chapitres, leçons en 11 étapes et activités vérifiées par le moteur déterministe.
- Moteur de maîtrise à 5 critères, déverrouillage strict par prérequis et remédiation automatique.
- Professeur IA réel branché à Firebase AI Logic (`gemini-4-hydrogen` + failover), streaming, historique Room, synthèse vocale TTS.
- Progressions indépendantes **Académique** vs **RPG/XP**.
- Espace MEXT & Math Arena chronométrée.
- Avatar Studio multi-profils persistant dans Room, modes de performance (`ECO`/`STANDARD`/`HIGH`/`ULTRA`), et hôte WebGL2 prêt pour Babylon.js.
- Aucun secret ou clé API en dur dans le code source (`.env.example` nettoyé).

## 4. Fonctionnalités incomplètes / Phase 2
- **Modèles 3D GLB/GLTF** : aucun mesh `.glb`/`.gltf` riggé ni script Babylon.js complet n’est encore embarqué (seul l’hôte WebGL2 autonome + `Mext3DBridge` est livré).
- **Bibliothèque audio humaine & synchronisation labiale** : actuellement seul Android `TextToSpeech` natif est implémenté (sans lip-sync phonème).
- **Social, messagerie, groupes et synchronisation cloud** : architecture documentée et compteur `pendingSyncEvents` présent dans Room, mais non relié à Firestore/Firebase Auth (l’app reste volontairement 100 % offline-first sans mur de connexion).
- **Banque massive de contenus** : chaque module M00–M20 contient 1 leçon complète en 11 étapes et 2–3 activités vérifiées ; prêt à être étendu à des centaines/milliers de leçons via le même schéma Room ou import JSON.
- **Activités interactives avancées** : drag-and-drop, association graphique interactive et tracé de courbes manipulables restent à enrichir (les types sont déjà modélisés dans `ActivityType`).
- **Parcours secondaires** (Programmation, Informatique, Anglais, Japonais, Physique, Chimie) : espaces catalogués, cours à rédiger.

## 5. Erreurs / limitations connues
- Aucun émulateur Android / ADB n’est disponible dans cet environnement cloud pour tester le rendu visuel interactif ni la synthèse vocale sur appareil physique.
- Les tests d’inférence live Gemini requièrent un jeton App Check valide fourni par l’environnement de lancement ou une clé reCAPTCHA Enterprise en release.
- L’application utilise un `AppStage` interne avec `BackHandler` dans `LessonScreen` (les dépendances `navigation-compose` sont prêtes pour migrer vers un graphe complet si le nombre de sous-écrans augmente).

## 6. Tests réellement exécutés et résultats
- **`compile_applet`** : **SUCCÈS** (`Build succeeded - the applet is compiled`).
- **`./gradlew :app:testDebugUnitTest`** : **BUILD SUCCESSFUL** en 25 s (0 échec).
  - `MathOfMextEnginesTest` : vérification déterministe fractions/décimaux/racines/puissances, rejet strict des mauvaises réponses, audit d’égalités `A = B`, présence des 21 modules non vides (`MOD_00` seul `AVAILABLE`), déverrouillage DAG par prérequis, remédiation sur échec, arrêt anticipé du diagnostic initial.
  - `ExampleRobolectricTest` (`@Config(sdk = [36])`) : identité de marque (`strings.xml`) et initialisation offline-first Room (`21` modules, `3` avatars par défaut).
- *Non testés sur appareil/émulateur (ADB indisponible)* : rendu Compose interactif, inférence réseau Gemini live, WebGL2 WebView, synthèse vocale Android `TextToSpeech`.

## 7. Fichiers importants
- `app/src/main/java/com/example/MainActivity.kt`
- `app/src/main/java/com/example/ai/AppCheckInitializer.kt`
- `app/src/main/java/com/example/ai/AiProfessorService.kt`
- `app/src/main/java/com/example/domain/engine/DeterministicMathEngine.kt`
- `app/src/main/java/com/example/domain/engine/MasteryEngine.kt`
- `app/src/main/java/com/example/domain/engine/DiagnosticEngine.kt`
- `app/src/main/java/com/example/data/local/MathOfMextDatabase.kt`
- `app/src/main/java/com/example/data/curriculum/CurriculumModules.kt`
- `app/src/main/java/com/example/data/repository/LearningRepository.kt`
- `app/src/main/assets/babylon_preview.html`

## 8. Assets manquants
- Modèles `.glb`/`.gltf` professionnels pour le Professeur et les avatars ZEPETO-like.
- Bundle JS local `babylon.js` (hors ligne) pour remplacer le rendu WebGL2/Canvas procédural de transition.
- Fichiers audio `.ogg`/`.mp3` de dialogues humains préenregistrés (si souhaité).

## 9. Instructions de lancement et de compilation
```bash
# Tests unitaires et Robolectric
./gradlew :app:testDebugUnitTest

# Compilation APK Debug
./gradlew :app:assembleDebug
```
*(Ne jamais créer de `local.properties` dans l’environnement AI Studio.)*

## 10. Prochaines tâches recommandées pour Claude
1. Étendre `CurriculumLessonsPart1/2` vers une ingestion JSON paginée pour ajouter des centaines d’exercices MEXT par module.
2. Implémenter un moteur d’activités interactives dédié pour `ORDERING`, `MATCHING` et `GRAPH_MANIPULATION` (Canvas Compose interactif pour paraboles et cercle trigonométrique).
3. Embarquer `babylon.js` + premiers modèles `.glb` riggés du Professeur dans `app/src/main/assets/models/`.
4. Ajouter Firestore + Credential Manager Google Sign-In en mode **opt-in** pour activer la synchronisation cloud et la messagerie sans casser le mode hors ligne.
5. Ajouter la reconnaissance vocale (`SpeechRecognizer`) dans `ProfessorScreen` avec demande runtime `RECORD_AUDIO`.

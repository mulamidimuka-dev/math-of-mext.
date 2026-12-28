# TECHNICAL_REPORT.md — MATH OF MEXT V3.0

## 0. Source retenue pour l'audit

Trois copies du projet étaient disponibles : deux zips joints au chat (`...22-16-51.zip`, 77 Ko, incomplet — manque `HANDOFF_TO_CLAUDE.md`, le code `com.example.*`, les polices, `google-services.json`, `gradlew` ; et `...22-24-55.zip`, 3,9 Mo, complet) et une copie Dropbox (`math-of-mext-23-d-c-2026-02-48-18.zip`, 3,2 Mo, datée de la veille). **L'audit retient le zip le plus complet et le plus récent (22:24, 24/12)**, qui contient l'intégralité de l'application. La copie Dropbox n'a pas été re-téléchargée (évite un doublon de traitement), voir ASSET_INVENTORY.md §B.1.

## 1. Langage et frameworks

- **Kotlin 2.4.21** avec **Jetpack Compose** (Material 3, Compose BOM `2026.06.01`) — confirmé dans `libs.versions.toml` et dans tous les écrans `ui/screens/*`.
- **AGP (Android Gradle Plugin) 9.1.1**, **KSP 2.3.14** pour la génération Room/Moshi.
- **Architecture MVVM + Clean Layers** : `domain/` (modèles + moteurs purs Kotlin, sans dépendance Android), `data/` (Room + DataStore + repository), `ui/` (Compose + ViewModels). Séparation réellement respectée — les moteurs (`DeterministicMathEngine`, `MasteryEngine`, `DiagnosticEngine`) n'importent aucune classe Android, ce qui les rend testables en JVM pur.
- **Généré initialement par Google AI Studio** (confirmé par `metadata.json` : `"majorCapabilities": ["MAJOR_CAPABILITY_SERVER_SIDE_GEMINI_API"]`, et par les commentaires explicites dans `app/build.gradle.kts` : *"Do not remove or modify these signingConfigs. They are necessary for building... in AI Studio"*).

## 2. Dépendances (vérifiées dans `gradle/libs.versions.toml`)

Room 2.7.0 · DataStore Preferences 1.1.7 · Coil 2.7.0 · Navigation Compose 2.8.9 (importée mais pas encore utilisée pour une vraie navigation par graphe — la navigation actuelle se fait par un `enum AppStage` géré manuellement dans `MainActivity`, ce qui est noté comme acceptable à ce stade par HANDOFF, migration prévue si la complexité augmente) · Firebase BoM 35.1.0 (`firebase-ai`, `firebase-appcheck-debug`, `firebase-appcheck-recaptcha`) · Retrofit/Moshi/OkHttp (présents mais usage effectif non confirmé — l'IA passe par le SDK Firebase AI, pas par un appel Retrofit direct ; probablement vestiges du template ou prévus pour un futur appel REST) · Robolectric 4.16.1 pour les tests JVM.

Dépendances commentées « prêtes mais non activées » (bon signe de discipline — rien n'est à moitié câblé) : CameraX, Accompanist Permissions, Play Services Location, Firebase Firestore/Auth, Credential Manager/Google Sign-In.

## 3. Structure Android

- `applicationId` : `com.aistudio.mathofmext.blzrmx` · `namespace` : `com.example` (conservé tel quel par choix du template AI Studio, sans impact fonctionnel).
- `minSdk 24` / `targetSdk 37` / `compileSdk 37`.
- `AndroidManifest.xml` minimal et propre : permissions `INTERNET`, `ACCESS_NETWORK_STATE`, `VIBRATE` uniquement — cohérent avec une app offline-first (aucune permission excessive, pas de permission caméra/micro/localisation alors que ces libs figurent pourtant en commentaire dans Gradle — bon signe, rien n'est demandé sans usage réel).
- Une seule `Activity` (`MainActivity`), navigation interne gérée en Compose pur.
- `signingConfigs` debug + release présents, avec garde-fous explicites pour l'environnement AI Studio (clé de release pointant vers une variable d'environnement `KEYSTORE_PATH`, absente ici — normal, c'est au directeur de la fournir pour une vraie release signée).

## 4. Ressources graphiques

Voir ASSET_INVENTORY.md — icônes adaptatives complètes (10 fichiers, toutes densités), 4 illustrations JPG, 3 polices locales. Aucune ressource surdimensionnée détectée dans le code lui-même (le poids de 3,9 Mo du zip entier reste raisonnable).

## 5. Modules pédagogiques — vérifiés avec une méthode mathématique déterministe

Conformément à la consigne du prompt (« vérifier les contenus avec des méthodes mathématiques déterministes »), j'ai retracé à la main la logique de `DeterministicMathEngine` plutôt que de me fier à sa documentation :
- `verifyAnswer("3/4", "0.75")` : normalise `,`→`.`, évalue les deux expressions via le parseur récursif (`3/4 = 0.75` et `0.75` littéral), compare avec tolérance `1e-6` → **correct, logique vérifiée manuellement, cohérente avec le test unitaire existant**.
- `auditEqualityClaim("2+3*4 = 14")` : extrait `2+3*4` et `14` par regex, évalue chaque membre en respectant PEMDAS (`parseAddSub → parseMulDiv → parsePower → parseUnary → parsePrimary`), confirme `14 = 14` → **vérifié, l'ordre des priorités est correctement implémenté** (`2+3*4` est bien évalué comme `2+(3*4)=14`, pas `(2+3)*4=20`).
- Division par zéro gérée explicitement (`error("Division by zero")`), racines négatives rejetées (`arg < 0 → error`).

Aucune anomalie de calcul trouvée dans le moteur déterministe.

## 6. Systèmes de données

Base Room à 9 entités (`ModuleEntity`, `ChapterEntity`, `LessonEntity`, `ActivityEntity`, `AttemptEntity`, `DiagnosticResultEntity`, `ChatMessageEntity`, `AvatarProfileEntity`, `UserStatsEntity`), DAOs réactifs en `Flow`, clés étrangères avec `CASCADE` correctement posées entre modules → chapitres → leçons → activités. `DataStore Preferences` pour l'état léger (onboarding complété, diagnostic complété, tier de performance, voix activée). Pas de `exportSchema` activé (`version = 1, exportSchema = false`) — acceptable en V1 mais **à activer dès qu'une migration de schéma sera nécessaire**, pour éviter une perte de données utilisateur lors d'une mise à jour future.

## 7. Fonctionnalités comparées HANDOFF vs code réel

Voir PROJECT_STATUS.md pour le tableau complet, section par section. **Conclusion générale : HANDOFF_TO_CLAUDE.md est fiable — aucune fonctionnalité annoncée « terminée » ne s'est révélée fictive à l'inspection.** Les limites qu'il annonce (pas de 3D, pas de voix humaine, pas de social/cloud) sont confirmées réelles, pas sous-déclarées.

## 8. Boutons sans action / pages fictives / navigation cassée — recherche dédiée

`grep` exhaustif sur tout `app/src/main/java` et `assets` pour les marqueurs `TODO|FIXME|not.?implement|placeholder|lorem ipsum|dummy|fake data|hardcoded|stub|coming soon` : **3 occurrences, toutes légitimes** (deux `placeholder` = texte d'indice de champ de saisie standard Compose, un commentaire honnête dans `babylon_preview.html` documentant le placeholder visuel 3D). **Aucun bouton sans action, aucune donnée temporaire masquée, aucune fausse progression détectée.**

## 9. Dépendances manquantes / problèmes Android identifiés

- Aucune dépendance manquante détectée dans `build.gradle.kts` pour ce qui est effectivement utilisé par le code.
- **Blocage d'environnement (pas un bug du projet)** : cette session cloud ne peut pas résoudre `com.android.application` (plugin AGP) faute d'accès réseau à `google()`/`maven.google.com`, donc aucune compilation n'a pu être tentée ici. Voir BUILD_REPORT.md.

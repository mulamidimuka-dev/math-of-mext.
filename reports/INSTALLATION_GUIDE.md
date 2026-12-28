# INSTALLATION_GUIDE.md — MATH OF MEXT V3.0

Aucun APK n'a pu être compilé dans la session cloud Claude (voir BUILD_REPORT.md). Voici comment compiler et installer réellement le projet, en attendant la mise en place du CI GitHub Actions (REMAINING_TASKS.md, point 1).

## Option recommandée : Android Studio (locale, sur votre machine)

1. Installer **Android Studio** (dernière version stable) — inclut déjà le SDK Android nécessaire.
2. Ouvrir le dossier du projet (celui extrait du zip `math-of-mext-24-d-c-2026-22-24-55.zip`).
3. Laisser Android Studio synchroniser Gradle (il téléchargera automatiquement AGP, AndroidX, Compose, etc. — votre machine a un accès réseau normal, contrairement à la session cloud).
4. Ne pas créer de fichier `local.properties` manuellement dans l'environnement d'origine AI Studio (le commentaire du projet l'indique) — sur votre machine locale, Android Studio le génère lui-même automatiquement au premier sync, c'est normal et attendu.
5. Lancer les tests unitaires :
   ```bash
   ./gradlew :app:testDebugUnitTest
   ```
6. Compiler l'APK debug :
   ```bash
   ./gradlew :app:assembleDebug
   ```
   L'APK généré se trouve dans `app/build/outputs/apk/debug/app-debug.apk`.
7. Installer sur un appareil Android connecté (USB + débogage activé, ex. Tecno Spark 40) :
   ```bash
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

## Option alternative : GitHub Actions (une fois le dépôt créé — voir REMAINING_TASKS.md point 1)

Un workflow CI pourra exécuter les mêmes commandes (`testDebugUnitTest`, `assembleDebug`) sur un runner GitHub disposant d'un SDK Android complet, et produire l'APK en artefact téléchargeable — sans dépendre d'une machine locale ni de la session cloud Claude.

## Configuration Firebase requise pour une release signée

- `app/google-services.json` est déjà présent (projet Firebase existant) — suffisant pour le mode debug avec `DebugAppCheckProviderFactory`.
- Pour une **release** (hors debug), il faut fournir :
  - Une clé reCAPTCHA Enterprise (ressource `recaptcha_site_key`, actuellement absente — l'app logue une erreur explicite si elle manque, elle ne plante pas silencieusement).
  - Un keystore de signature (`KEYSTORE_PATH`, `STORE_PASSWORD`, `KEY_PASSWORD` en variables d'environnement) — pointe actuellement vers un fichier qui n'existe pas dans cet environnement (`my-upload-key.jks`), normal pour une build debug.

## Pas de compte requis pour l'usage hors-ligne

Conforme à la section 13 du cahier des charges (« Offline Master ») : l'application fonctionne entièrement en local (Room + DataStore) sans connexion ni compte, dès l'installation. Seul le Professeur IA (Firebase AI Logic) nécessite une connexion réseau pour répondre — le reste du contenu pédagogique (cours, exercices, progression) reste accessible hors-ligne.

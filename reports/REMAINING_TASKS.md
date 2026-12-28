# REMAINING_TASKS.md — MATH OF MEXT V3.0

Classé par ce qui requiert une action du directeur (règle PARTICIPATION MINIMISÉE) vs ce que Claude peut continuer à faire seul.

## 🔴 Actions qui requièrent concrètement le directeur (bloquantes)

1. **Créer le dépôt GitHub `math-of-mext`** (ou autoriser la création de dépôts pour l'app GitHub installée sur cette session). Tentative de création automatique refusée : `403 Resource not accessible by integration`. Une fois le dépôt existant (vide suffit), je peux y pousser tout le code + mettre en place un workflow GitHub Actions pour obtenir un **vrai build + tests vérifiables** (runners GitHub = SDK Android + réseau complet, contrairement à cette session cloud). C'est le chemin le plus réaliste vers une compilation réellement prouvée.
2. **Fournir un appareil Android réel (Tecno Spark 40 ou autre)** pour l'installation et les tests d'interface, de voix, de rendu WebGL2 — aucun environnement cloud (ni AI Studio ni Claude) ne peut s'y substituer.
3. **Confirmer la nature exacte des sujets `MATH🔢` trouvés sur Dropbox** (épreuves « SE » 2015-2019) : sont-ce bien des sujets MEXT officiels, ou un autre examen de bourse ? Nécessaire avant de les présenter comme « format officiel MEXT » dans l'app.
4. **Décision de licence sur `ICE-EM7 3ed book.pdf`** (manuel commercial de 19,4 Mo) : confirmer qu'il ne sera utilisé que comme référence de structure pédagogique, jamais reproduit — ou fournir une source alternative libre de droits si un contenu doit être repris textuellement.
5. **Clé(s) API / configuration de production** : `recaptcha_site_key` pour App Check en release, jeton App Check valide pour tester l'inférence Gemini en direct — ces éléments ne peuvent pas être générés par Claude, ils appartiennent à la console Firebase du directeur.

## 🟡 Ce que Claude peut faire seul à la prochaine session (pas de blocage, juste du volume de travail)

6. Étendre `CurriculumLessonsPart1/2.kt` : actuellement 1 leçon + 2-3 activités par module (21 modules) — ajouter des centaines d'exercices supplémentaires, en s'inspirant (sans copier) des sujets `MATH🔢` trouvés sur Dropbox pour le module M19 (prépa MEXT) et M20 (examens blancs).
7. Implémenter un moteur d'activités interactives pour les types déjà modélisés mais non enrichis : `ORDERING`, `MATCHING`, `GRAPH_MANIPULATION` (ex. tracé de parabole, cercle trigonométrique manipulable en Canvas Compose).
8. Ajouter la reconnaissance vocale (`SpeechRecognizer`) dans `ProfessorScreen` avec permission runtime `RECORD_AUDIO` — HANDOFF le recommande déjà, cohérent avec section 7 du prompt.
9. Finaliser l'audit détaillé de la personnalisation globale (thème clair/sombre, profil, badges, titres — section 11 du prompt, non auditée en détail faute de temps dans cette première passe) et des 9 modes de jeu RPG (section 10, actuellement non implémentés).
10. Une fois le dépôt GitHub créé (point 1) : rédiger et pousser un workflow `.github/workflows/android-ci.yml` (`./gradlew :app:testDebugUnitTest` puis `:app:assembleDebug`), déclencher un run réel, et mettre à jour BUILD_REPORT.md / TEST_REPORT.md avec les résultats **réellement obtenus** (lien du run, logs).
11. Commencer le travail de modélisation 3D : soit créer des modèles `.glb` simples/stylisés en interne (cohérent avec le budget 0 USD de BGS et les standards déjà utilisés sur d'autres projets BGS avec assets Kenney/KayKit), soit identifier des assets gratuits compatibles (licence vérifiable) pour le professeur et les avatars.
12. Rédiger les parcours secondaires (Programmation, Informatique, Anglais, Japonais, Physique, Chimie) — actuellement juste catalogués, aucun cours rédigé.
13. Créer dans Dropbox un dossier dédié `BGS_ASSET_LIBRARY/MATH_OF_MEXT/` pour centraliser les futurs assets du projet, suivant la convention des autres jeux BGS.

## Non classé — à discuter

- Faut-il rattacher ce projet aux standards transverses BGS (3 modes de connexion Offline/LAN/Online, 20 modules BGS Global Mobile Experience Standard, cinématiques 40 modules) listés dans `/areas/blizzard-game-studio.md` ? Pour l'instant Math of Mext suit son propre cahier des charges (le prompt fourni), distinct des standards des jeux d'arène BGS. Je ne force pas l'alignement sans confirmation, pour ne pas modifier une décision déjà prise sans autorisation.

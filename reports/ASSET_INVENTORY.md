# ASSET_INVENTORY.md — MATH OF MEXT V3.0

Audité le 25/12/2026. Deux sources inspectées : (A) les fichiers embarqués dans le code de l'application, (B) le Dropbox connecté du directeur (compte MULAMI).

## A. Assets déjà intégrés dans l'application (`app/src/main/res` et `assets`)

| Nom | Type | Taille | Format | Usage | Compatibilité | État d'intégration | Optimisation nécessaire |
|---|---|---|---|---|---|---|---|
| `img_app_icon_fg.jpg` | Image icône | non mesurée | JPG | Icône adaptative (foreground) | OK Android | Intégré | Convertir en WebP/PNG recommandé (JPG sans alpha pour une icône adaptative est un choix inhabituel, à vérifier au rendu réel) |
| `img_onboarding_ai.jpg`, `img_onboarding_pathway.jpg`, `img_onboarding_visual.jpg` | Illustrations 3D générées | non mesurée | JPG | Écrans d'onboarding (3) | OK | Intégré | Vérifier poids total (impact taille APK, section 20 du prompt) |
| `img_professor_avatar.jpg` | Illustration | non mesurée | JPG | Avatar du professeur (statique) | OK | Intégré | À terme remplacé par le vrai modèle 3D (section 8) |
| `ic_launcher*.png` (10 fichiers, densités hdpi→xxxhdpi) + `mipmap-anydpi-v26/*.xml` | Icônes de lancement | standard | PNG + XML adaptive-icon | Icône app toutes densités | OK Android complet | Intégré et complet | Aucune |
| `jetbrains_mono.ttf`, `plus_jakarta_sans.ttf`, `space_grotesk.ttf` | Polices | non mesurée | TTF | Typographie (3 familles, cohérent avec la DA obsidienne/violette documentée) | OK | Intégré, locales (pas de dépendance réseau) | Vérifier licence de distribution de chaque police avant publication (section 15) |
| `babylon_preview.html` | Page hôte WebGL2 | léger (HTML/JS inline) | HTML | Pont `window.Mext3DBridge`, prêt à charger Babylon.js + GLB/GLTF | OK WebView Android | **Hôte seulement — aucun moteur Babylon.js ni modèle 3D chargé** | Nécessite : (1) bundle `babylon.js` embarqué hors-ligne, (2) modèles `.glb` riggés |
| `google-services.json` | Config Firebase | léger | JSON | Firebase AI Logic + App Check | OK | Intégré | Ne contient que des identifiants publics de projet — pas un secret, rien à changer |

**Aucun modèle 3D (`.glb`/`.gltf`), aucun fichier audio (`.mp3`/`.ogg`) de dialogue humain, aucune animation (`.fbx`/`.anim`) n'existe dans le projet actuel.** C'est le manque le plus important identifié, confirmé par `HANDOFF_TO_CLAUDE.md` lui-même (section 8 du handoff).

## B. Dropbox du directeur (compte MULAMI, `mulamidimuka@gmail.com`)

### B.1 — Fichier explicitement cité par le prompt

| Nom | Type | Taille | Modifié | État |
|---|---|---|---|---|
| `/math-of-mext-23-d-c-2026-02-48-18.zip` | Archive projet | 3 202 416 o (≈3,2 Mo) | 2026-12-23T02:22:48Z | **Non ré-extrait** : c'est une version antérieure (23/12) au zip déjà fourni en pièce jointe de ce chat (24/12, 22:24 — 3 894 680 o, plus volumineux donc probablement plus complet). Je n'ai pas dupliqué le téléchargement pour éviter un double traitement, conformément à la consigne « ne pas télécharger plusieurs fois les mêmes fichiers ». **À confirmer** : si le directeur sait que cette copie Dropbox contient quelque chose que les zips du 24/12 n'ont pas, me le signaler. |

### B.2 — Dossier pédagogique trouvé : `/MATH🔢/` (24 fichiers, ~30 Mo au total)

Ce dossier **n'est pas encore relié au projet** — c'est une vraie trouvaille pour la base d'exercices MEXT (section 5 du prompt, « créer une base d'exercices extensible »).

| Fichier | Taille | Nature probable | Utilisation prévue | État d'intégration |
|---|---|---|---|---|
| `2015_se_math.pdf` (+ doublons `.pdf5`) | 184 Ko | Sujet d'examen « SE » (Scholarship/Secondary Exam) mathématiques 2015 | Source d'inspiration pour générer des exercices MEXT originaux (M19) | Non intégré |
| `2015_se_answer.pdf` | 78 Ko | Corrigé 2015 | idem | Non intégré |
| `2016_se_math.pdf` (+ doublon) | 189 Ko | Sujet 2016 | idem | Non intégré |
| `2016_se_math_ans.pdf` | 103 Ko | Corrigé 2016 | idem | Non intégré |
| `2017_se_math.pdf` (+ doublon `.pdf1`) | 170 Ko | Sujet 2017 | idem | Non intégré |
| `2017_se_answer.pdf` | 103 Ko | Corrigé 2017 | idem | Non intégré |
| `2018_se_math.pdf` (+ doublon `.pdf2`) | 115 Ko | Sujet 2018 | idem | Non intégré |
| `2018_se_math_ans.pdf` | 36 Ko | Corrigé 2018 | idem | Non intégré |
| `2019_se_math.pdf` (+ doublons `.pdf3`, `(1)`) | 583 Ko | Sujet 2019 | idem | Non intégré |
| `2019_se_math_ans.pdf` | 164 Ko | Corrigé 2019 | idem | Non intégré |
| `2019_se_en.pdf` (+ doublon `(1)`) | 5,7 Mo | Sujet 2019 — version/section anglais | Référence méthodologie bilingue | Non intégré |
| `2019_se_en_ans.pdf` (+ doublons `(1)`, `(2)`) | 71 Ko | Corrigé anglais 2019 | idem | Non intégré |
| `se_math.pdf` / `se_answer.pdf` (sans année) | 319 Ko / 91 Ko | Sujet/corrigé non daté | idem | Non intégré |
| `'ICE-EM7 3ed book.pdf` | **19,4 Mo** | Manuel scolaire complet (« ICE-EM Mathematics », 3ᵉ édition, niveau 7) | Référence pédagogique **à ne pas reproduire telle quelle** | ⚠️ **Vérification de licence requise avant toute utilisation** — c'est un manuel édité commercialement (AMSI/Cambridge University Press en Australie). Le reproduire ou en extraire du contenu substantiel dans l'app violerait le droit d'auteur. Utilisable uniquement comme référence de structure pédagogique pour **créer du contenu 100% original**, jamais comme source de copie. |

**Remarque de doublons** : plusieurs fichiers apparaissent avec des suffixes numériques (`.pdf1`, `.pdf2`, `(1)`, `(2)`) — ce sont des doublons Dropbox issus d'uploads répétés du même contenu, pas des fichiers distincts. À nettoyer côté Dropbox si souhaité (je n'ai supprimé aucun original, conformément à la consigne).

**Important sur la provenance** : le motif de nommage (`se_math`, `se_answer`) suggère des épreuves de type « Scholarship/Secondary Entrance Exam » — je n'ai pas pu confirmer avec certitude qu'il s'agit d'épreuves officielles MEXT (bourse du gouvernement japonais) par opposition à un autre examen national de bourse. **À clarifier avec le directeur** avant de les présenter dans l'app comme « sujets MEXT officiels ».

### B.3 — Reste du Dropbox (aperçu, 300 entrées à la racine)

Le compte Dropbox contient une bibliothèque volumineuse d'assets pour **d'autres projets BGS** (K-Pop Overdrive, Glorion Engine, Prism Royale, etc. — voir mémoire `/areas/bgs-projects-inventory.md`). **Aucun dossier dédié `BGS_ASSET_LIBRARY/MATH_OF_MEXT/`** n'existe, contrairement aux autres jeux BGS qui ont chacun leur sous-dossier structuré. Logos, modèles 3D, textures, sons spécifiquement destinés à Math of Mext sont donc **à créer/organiser** — rien n'est caché quelque part, le dossier n'existe simplement pas encore.

## Besoins d'assets identifiés et non comblés (à signaler précisément, comme demandé section 3)

1. **Modèles 3D riggés** (`.glb`/`.gltf`) du professeur et des archétypes d'avatars — aucun n'existe, ni dans le code ni dans le Dropbox.
2. **Bundle `babylon.js` hors-ligne** (actuellement seul un hôte WebGL2 vide existe).
3. **Fichiers audio** de dialogues humains préenregistrés (optionnels selon HANDOFF — actuellement TTS natif Android uniquement).
4. **Dossier Dropbox dédié** `MATH_OF_MEXT` pour centraliser logos/illustrations/3D futurs (recommandé, suit la convention des autres projets BGS).

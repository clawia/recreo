# Backlog

Les numéros V, E, M, D, C, R et G renvoient à `squad/conformite/criteres-prealables.md`. Les lignes et
leurs paquets sont dans [`matrice.md`](matrice.md). Les familles de jeux sont définies dans `DEC-0002`.

## Sprint 1

**Objectif** : 118 lignes sur 138 couvertes (CP 52/59, CM1 66/79). Une ligne est couverte quand son texte
est repris et son couple mécanique et type d'item validé (R15), avec un run de CI vert.

### Ordre et répartition

| Étape | `lea-dev` | `marc-dev` |
|---|---|---|
| 0 | S1-0 avec `theo-archi` | S1-0 avec `theo-archi` |
| 1 | S1-1 partie et vies | S1-2 design |
| 2 | S1-3 jeu à choix | S1-4 import du contenu |
| 3 | S1-6 saisie | S1-5 contrôle d'écran, S1-7 désignation |

`lea-dev` tient le domaine, l'application et les gabarits de jeu. `marc-dev` tient le gabarit commun, le
style, le contenu et les contrôles. S1-6 et S1-7 attendent les critères de `nadia-prof`.

### S1-0 - Contrat entre contenu et mécanique

En tant qu'élève, je veux que chaque jeu lise son contenu de la même façon. Transverse.

- Le schéma YAML est celui de `round-two` (`DEC-0001`).
- Un paquet CP et un paquet CM1 se chargent et se jouent dans un test, sans code propre au paquet.
- Chaque mécanique déclare sa famille de `DEC-0002`, et un test échoue si elle manque.

### S1-1 - Partie et vies

En tant qu'élève, je veux pouvoir me tromper et apprendre la réponse, afin de continuer à m'exercer.
Transverse.

- Des tests côté serveur vérifient V1 à V7 et V9 aux deux niveaux, puis E1 à E5 avec deux et trois
  propositions.
- E9 à E11 sont vérifiés par des tests d'acceptation.
- Aucun message ne contredit V6 ni E6.

### S1-2 - Design

En tant qu'élève, je veux lire et toucher sans peine sur un téléphone ou une tablette. Transverse.

- D1 à D11 et E7 sont tenus aux fenêtres 360 x 640 et 744 x 551.
- Un test calcule le contraste des couleurs déclarées (D1). Un test d'écran vérifie D4 à D6.
- La police est servie par l'application (D2).

### S1-3 - Jeu à choix

En tant qu'élève, je veux choisir ma réponse sur un écran qui montre tout ce qu'il faut pour répondre.

- **Mécanique** : choix, en deux présentations. Rouleaux (M1a à M1d) quand toutes les propositions font 12
  caractères au plus, carte-question sans le mot « aventure » (M8a, M8b) sinon. 76 des 113 paquets à choix
  ont au moins une proposition plus longue.
- **Lignes** : celles des 113 paquets à choix validés.
- E8 ne s'applique pas. E12 est tenu : texte à voix haute, texte support, tableau et image s'affichent.
- D10 : figures, quantités, monnaie et heures sont dessinées.

### S1-4 - Import du contenu validé

En tant qu'élève, je veux retrouver les exercices déjà validés.

- **Lignes** : les lignes « validé » et « validé sous réserve » de la matrice, hors `FRA-CP-09`,
  `QLM-CP-11` et `QLM-CP-14`.
- Les 113 paquets à choix validés sont importés, aucun paquet « non validé ».
- Une comparaison automatique avec `69d13a14` ne trouve aucune différence sur les champs de R1.
- Les validateurs sont génériques : aucune classe de test par paquet.
- R5 et R6 sont tenus avec la liste de réserves [`reserves.md`](reserves.md). R8 pour toute réserve corrigée.

### S1-5 - Contrôle d'écran de tous les items

En tant qu'élève, je veux qu'aucune question ne soit coupée ou cachée. Transverse.

- Le contrôle de R13 tourne en CI sur tous les paquets servis et échoue en nommant paquet, item, largeur
  et état.
- `nadia-prof` peut lister les couples de R11 et leur item le plus long (R12).

### S1-6 - Saisie

En tant qu'élève de CP, je veux écrire moi-même ma réponse, afin de montrer que je sais écrire le mot.

- **Lignes** : `FRA-CP-09`, et `MAT-CP-05` en second jeu. **Mécanique** : saisie.
- `cp-mot-dicte` et `cp-complements-10-saisie` sont importés selon R1.
- Sections 1 à 4, plus les critères propres à la saisie que `nadia-prof` écrit avant le code.

### S1-7 - Désignation

En tant qu'élève de CP, je veux toucher un endroit d'une image, afin de me repérer sur un plan et une
frise.

- **Lignes** : `QLM-CP-11`, `QLM-CP-14`. **Mécanique** : désignation.
- `cp-plan-de-la-classe` et `cp-frise-de-la-journee` sont importés selon R1.
- Sections 1 à 4, plus les critères propres à la désignation que `nadia-prof` écrit avant le code.

### Hors développement

| Tâche | Qui | Quand |
|---|---|---|
| Critères propres à la saisie et à la désignation | `nadia-prof` | avant l'étape 3 |
| Liste des réserves ouvertes des paquets sous réserve (R5), avec celles qui touchent l'exactitude (R6) | `camille-po` | avant S1-4 |
| Audit d'écran par couple (R12) | `nadia-prof` | après S1-5 |

Si le sprint atteint 2 millions de tokens générés, S1-6 et S1-7 passent au sprint 2.

## Sprint 2

**Objectif** :

- 120 lignes sur 138 couvertes (CP 53/59, CM1 67/79), soit 2 de plus : `QLM-CP-16`, `HDA-CM1-01` ;
- au moins 22 nouvelles entrées de catalogue des familles « classer » et « mémoriser » validées, 10 au CP et
  12 au CM1.

Le plafond de `DEC-0003` se mesure au sprint 4, pas à la clôture de ce sprint. Pour tenir 70 % avec les 113
jeux à choix actuels, il faut d'ici là 20 entrées hors « choisir » de plus au CP et 25 au CM1 : le sprint 2 en
apporte 10 et 12. Tout nouveau jeu de la famille « choisir » augmente ce nombre.

### Ordre et répartition

| Étape | `lea-dev` | `marc-dev` |
|---|---|---|
| 0 | S2-1 contrat du plateau avec `theo-archi` | S2-0 cible tablette |
| 1 | S2-2 associer | S2-4 contenus à associer |
| 2 | S2-3 memory | S2-5 contenus du memory |

`lea-dev` tient le domaine, l'application, les gabarits et les gestes des deux mécaniques. `marc-dev` tient
le gabarit commun, le style, le contenu et les contrôles.

Si le sprint approche 2 millions de tokens générés, S2-3 et S2-5 passent au sprint 3. L'objectif garde les 2
lignes, et le nombre d'entrées devient celui des seuls jeux à associer.

### S2-0 - Cible tablette

En tant qu'élève, je veux que chaque écran tienne sur ma tablette, en portrait et en paysage. Transverse.

- Un ADR fixe les fenêtres en portrait et en paysage (`DEC-0005`). `nadia-prof` l'accepte avant le code et
  remplace les fenêtres de ses critères (D5, D6, E7, M3a, R12, R13).
- Le contrôle d'écran de la CI passe sur tous les jeux servis à ces fenêtres et échoue sur ses cas fautifs.
  Plus aucun contrôle ne mesure à 360 px.
- La consigne et la question se distinguent sur les écrans joués par `nadia-prof` (`P0414`).
- Aucune lettre ne touche le bord d'un rouleau (`P0413`).
- `nadia-prof` rejoue les couples que le changement de gabarit ou de style touche (R14).

### S2-1 - Contrat du plateau

En tant qu'élève, je veux que les paires et les catégories se lisent de la même façon dans tous les jeux.
Transverse.

- Un ADR remplace `ADR-0005` : forme de la réponse à un plateau, types de paquet des paires et des
  catégories. Il dit si un même paquet de paires peut servir à associer et au memory.
- Un plateau peut porter un support affiché pendant tout le plateau : deux textes courts (Q1) ou une œuvre
  du registre (H1).
- `Mecanique` déclare associer (famille « classer ») et memory (famille « mémoriser »). `MecaniqueTest`
  passe.
- Un paquet hors schéma empêche le démarrage (`CatalogueYamlTest`), dont les paquets qui enfreignent M2a,
  M2b, M2c ou M3a.
- `comparer-contenu.py` accepte un paquet neuf validé dans `paquets.md`, refuse un paquet sans verdict et
  garde la comparaison R1 des 117 paquets repris. Un test le vérifie.

### S2-2 - Associer

En tant qu'élève, je veux ranger des éléments dans des catégories ou relier des paires, afin de comparer les
réponses entre elles.

- **Mécanique** : associer, pour classer (M2a) et pour relier un à un (M2b, M2c).
- **Lignes** : aucune à elle seule, voir S2-4.
- Des tests côté serveur vérifient E1 à E6, E8 et les vies (V1 à V7, V9) sur un plateau, aux deux niveaux.
- Une partie compte 3 à 5 plateaux (E9), et l'écran de fin tient E10.
- G1 et G2 sont vérifiés par des tests d'acceptation, au doigt et au clavier (D8).
- Le contrôle d'écran couvre tous les états du plateau, avec ses cas fautifs dans le même commit
  (`ADR-0004`).
- Verdict de `nadia-prof` dans `squad/conformite/ecran-associer.md`, pour les couples paires et catégories.

### S2-3 - Memory

En tant qu'élève, je veux retrouver des paires cachées, afin de revoir des couples déjà appris.

- **Mécanique** : memory.
- **Lignes** : aucune (M3 : le memory ne couvre seul aucune ligne).
- Des tests côté serveur vérifient V8, M3b, M3d, M3e et E9 (un seul plateau). Les cartes cachées ne sont pas
  lisibles dans le HTML servi.
- Le plateau entier est visible sans défiler aux fenêtres de S2-0 (M3a), et une paire trouvée se lit ensemble
  (M3c).
- Le contrôle d'écran couvre cartes cachées, cartes retournées et fin, avec ses cas fautifs.
- Verdict de `nadia-prof` dans `squad/conformite/ecran-memory.md`.

### S2-4 - Contenus à associer

En tant qu'élève, je veux de nouveaux exercices où je range et je relie.

- **Mécanique** : associer. Tout est contenu neuf (R9), relu plateau par plateau par `nadia-prof`.
- **Lignes nouvelles** :

| Ligne | Ce que l'enfant fait |
|---|---|
| `QLM-CP-16` | lit deux portraits d'enfants et classe des faits : les deux, l'un seulement, l'autre seulement (Q1 à Q5) |
| `HDA-CM1-01` | regarde une œuvre et classe des mots de description (H1 à H4) |

`MAT-CP-01` reçoit un exercice à relier et reste « en cours » : la couvrir demande N1 à N3, au sprint 3.
`HDA-CM1-04` sort du sprint, voir « Images attendues pour `HDA-CM1-04` ».

- **Lignes déjà couvertes** : au moins 8 entrées en tout au CP et 9 au CM1, lignes nouvelles comprises, sur au
  moins 3 matières par niveau.
- Les paquets sans verdict de `QLM-CP-16` et `HDA-CM1-01` peuvent servir de source de faits (`P0103`), pas
  de forme. Conditions de `nadia-prof` : section 8 des critères.
- Chaque paquet a un verdict dans `squad/conformite/`, et aucun test ne lui est dédié.
- Chaque ligne nouvelle passe à « couverte » dans la matrice avec son run et son verdict.

### S2-5 - Contenus du memory

En tant qu'élève, je veux revoir en memory ce que j'ai déjà appris.

- **Mécanique** : memory. Contenu neuf (R9), tiré de paquets déjà validés ou des paires de S2-4.
- **Lignes** : des lignes déjà couvertes, aucune nouvelle.
- Au moins 2 entrées validées au CP et 3 au CM1, sur au moins 2 matières par niveau.
- 4 à 6 paires au CP, 6 à 8 au CM1 (M3a), et toute paire défendable est acceptée (M3e).

### Problèmes ouverts du sprint 1

| Problème | Sprint 2 | Où | Qui |
|---|---|---|---|
| `P0103`, paquets sans validation | en partie : les seuls paquets repris en S2-4 | S2-4 | `camille-po` |
| `P0402`, exigence de forme sans cas fautif | oui | S2-1 | `lea-dev` |
| `P0403`, commentaires qui citent des ADR remplacées | oui, après les ADR de S2-0 et S2-1 | S2-1 | `theo-archi` |
| `P0404`, durée des tests de `bootstrap` | oui, action de rétro : mesure par classe | hors développement | `yanis-qa` |
| `P0413`, lettres au bord du rouleau | oui | S2-0 | `lea-dev` |
| `P0414`, consigne et question confondues | oui | S2-0 | `ines-design` |
| `P0430`, signe "=" d'une division avec reste | oui, texte accepté d'avance | S2-4 | `marc-dev` |
| `P0406`, ordre des jeux de saisie | non | | |
| `P0407`, "en l'etat" sans accent | non | | |
| `P0415`, image trop sombre | non, à revoir si S2-0 rejoue l'item | | |
| `P0431`, bas du plan hors de la fenêtre | non, abandonné (`DEC-0005`) | | |

### Hors développement

| Tâche | Qui | Quand |
|---|---|---|
| ADR des fenêtres de tablette et proposition de design (S2-0, plateau, memory) | `theo-archi`, `ines-design` | étape 0 |
| Critères : fenêtres de tablette, compléments sur M2 et M3, avis sur les 4 lignes nouvelles | `nadia-prof` | avant l'étape 1 |
| Liste des paquets à associer et au memory, avec leurs lignes | `camille-po` | avant S2-4 |
| Relevé de tokens et décision sur S2-3 et S2-5 | `sofia-sm` | avant leur premier commit, dans `s02.md` |
| Mesure des tests de `bootstrap` par classe (`P0404`) | `yanis-qa` | après S2-0 |
| Relecture des textes | `relecteur-pedagogique` | avant le Done pédagogique |
| Audit d'écran par couple (R12) | `nadia-prof` | après S2-2 et S2-3 |

### Paquets à associer et au memory

Identifiants de paquets neufs (R9). La source donne la matière première, pas un verdict. « Classer » suit
M2a, « relier » suit M2b. Un jeu à associer a de quoi remplir au moins 3 plateaux (E9), quitte à ajouter des
éléments à ceux de la source.

**S2-4, associer au CP** (8 entrées, 3 matières)

| Paquet | Forme | Ce que l'enfant associe | Ligne | Source |
|---|---|---|---|---|
| `cp-nombres-collections-associer` | relier | collection dessinée en SVG, paquets de dix visibles et jamais coupés, et nombre ; distracteurs de N3 | `MAT-CP-01`, reste « en cours » | `cp-nombres-jusqu-a-100` |
| `cp-complements-10-associer` | relier | nombre et son complément à 10 | `MAT-CP-05` | `cp-complements-10` |
| `cp-syllabes-associer` | classer | mots par nombre de syllabes | `FRA-CP-01` | `cp-syllabes` |
| `cp-pluriel-associer` | classer | groupes au singulier ou au pluriel | `FRA-CP-10` | `cp-pluriel` |
| `cp-nature-mot-associer` | classer | nom ou verbe, le mot restant dans sa phrase (R10) | `FRA-CP-11` | `cp-nature-mot` |
| `cp-qlm-vivant-associer` | classer | être vivant, objet, matière inerte | `QLM-CP-01` | `cp-qlm-vivant-non-vivant` |
| `cp-qlm-matiere-associer` | classer | objets par matière | `QLM-CP-06` | `cp-qlm-matiere` |
| `cp-qlm-modes-de-vie-associer` | classer | faits sur deux enfants : les deux, l'un seulement, l'autre seulement (Q1 à Q5) | `QLM-CP-16` | `cp-qlm-modes-de-vie`, sans verdict |

**S2-4, associer au CM1** (9 entrées, 6 matières)

| Paquet | Forme | Ce que l'enfant associe | Ligne | Source |
|---|---|---|---|---|
| `cm1-hda-decrire-associer` | classer | 4 ou 5 plateaux, une œuvre chacun : 3 des 5 catégories et « Ne va pas avec cette œuvre » (H1 à H4) | `HDA-CM1-01` | `cm1-hda-decrire-lexique`, sans verdict |
| `cm1-synonymes-associer` | relier | mot et son synonyme | `FRA-CM1-11` | `cm1-synonymes` |
| `cm1-fractions-associer` | relier | fraction écrite et fraction en lettres | `MAT-CM1-06` | `cm1-fractions` |
| `cm1-mesures-associer` | relier | deux écritures d'une même mesure | `MAT-CM1-08` | `cm1-mesures` |
| `cm1-sciences-etats-associer` | classer | corps solides, liquides, gaz | `SCI-CM1-01` | `cm1-sciences-etats-matiere` |
| `cm1-sciences-melanges-associer` | classer | mélanges homogènes ou hétérogènes | `SCI-CM1-02` | `cm1-sciences-melanges` |
| `cm1-sciences-regimes-associer` | classer | animaux par régime alimentaire | `SCI-CM1-07` | `cm1-sciences-regimes-alimentaires` |
| `cm1-histoire-traces-associer` | classer | traces des Gaulois, des Grecs, des Romains | `HG-CM1-03` | `cm1-histoire-geographie-nommer-en-histoire` |
| `cm1-emc-fait-opinion-associer` | classer | phrases : fait ou opinion | `EMC-CM1-11` | `cm1-emc-fait-opinion` |

**S2-5, memory** (2 au CP, 3 au CM1)

| Paquet | Paire | Ligne | Source |
|---|---|---|---|
| `cp-complements-10-memory` | deux nombres qui font 10 | `MAT-CP-05` | `cp-complements-10` |
| `cp-pluriel-memory` | un groupe au singulier et son pluriel | `FRA-CP-10` | `cp-pluriel` |
| `cm1-tables-memory` | multiplication et résultat | `MAT-CM1-02` | `cm1-tables-multiplication` |
| `cm1-anglais-memory` | mot français et mot anglais | `LVE-CM1-04` | `cm1-anglais` |
| `cm1-antonymes-memory` | un mot et son contraire, sens fixé sans la phrase (R10) | `FRA-CM1-11` | `cm1-antonymes` |

Total : 22 entrées, 10 au CP et 12 au CM1. C'est le minimum de l'objectif, sans marge : un paquet refusé est
corrigé ou remplacé par `camille-po`.

### Images attendues pour `HDA-CM1-04`

H6 demande au moins 12 œuvres et 5 époques ou civilisations avec au moins deux images chacune. `nadia-prof`
retient 6 des 12 œuvres du registre `oeuvres-domaine-public.yaml` pour cette ligne (H8, section 9 des critères).
Il manque 6 images, sans marge : une image refusée se remplace.

| Époque ou civilisation | Images | Ce qu'il faut |
|---|---|---|
| Égypte antique | 1 | un objet ou une peinture |
| Grèce antique | 2 | originaux grecs, par exemple des vases peints ; pas de copie romaine (H9) |
| Moyen Âge | 2 | par exemple une enluminure et une sculpture ou un vitrail |
| Époque contemporaine | 1 | un détail visible qui la date, par exemple un train ou une usine |

Chaque image : reproduction CC0-1.0, œuvre anonyme antérieure à 1900 ou auteur mort avant 1900, fiche du
musée avec identifiant d'objet, attribution et date (`ReproductionsLibresTest`, H9), et un détail qui situe
l'œuvre, visible à 148 px de large (H8, M2l). Les œuvres précises ne sont pas choisies.

## Sprint 3

**Objectif** :

- 122 lignes sur 138 couvertes (CP 54/59, CM1 68/79), soit 2 de plus : `MAT-CP-01`, `HDA-CM1-04`. `FRA-CP-05`
  n'en fait pas partie : le puzzle est refusé pour cette ligne, la forme A1 à A4 est au sprint 4 ;
- au moins 24 nouvelles entrées de catalogue validées des familles « composer » et « ordonner », 11 au CP et 13
  au CM1 ;
- 7 jeux à phrase trouée passés du jeu à choix au texte à trou, 2 au CP et 5 au CM1.

**Plafond de `DEC-0003`**, mesuré à la clôture du sprint 4 (70 %). Au catalogue de `4d4cc7e5`, par famille
de `DEC-0002` :

| Niveau | Jeux | « choisir » | « classer » | « ordonner » | « composer » | « mémoriser » | « écrire » | « désigner » | Part de « choisir » |
|---|---|---|---|---|---|---|---|---|---|
| CP | 81 | 56 | 8 | 6 | 5 | 2 | 2 | 2 | 69,1 % |
| CM1 | 84 | 58 | 10 | 8 | 5 | 3 | 0 | 0 | 69,0 % |

Chaque niveau admet 2 entrées « choisir » de plus sans dépasser 70 %.

Le texte à trou et le quiz sont de la famille « choisir » (`DEC-0002`). Un paquet compte une fois par famille :
passer un jeu à choix en texte à trou ne change pas la part. Un jeu « choisir » sur un paquet qui n'en a pas la
relève, au sprint 4 compris pour le quiz.

### Ordre et répartition

| Étape | `lea-dev` | `marc-dev` |
|---|---|---|
| 0 | S3-0 contrat avec `theo-archi` | S3-7 images au registre ; S3-8 (`P0644`, `P0650`) |
| 1 | S3-1 glisser-déposer | S3-3 texte à trou |
| 2 | S3-2 puzzle | S3-4 contenus à ordonner, S3-7 plateaux |
| 3 | S3-6 dénombrer ; S3-8 (`P0642`, `P0643`) | S3-5 contenus du puzzle, S3-6 paquet |

`lea-dev` tient le domaine, l'application, les gabarits et les gestes. `marc-dev` tient le gabarit commun, le
style, le contenu et les contrôles.

Si le sprint approche 2 millions de tokens générés, S3-3 passe au sprint 4. S3-4,
S3-5, S3-6 et S3-7 restent : ils portent les lignes et le plafond.

### S3-0 - Contrat de l'ordre, des tuiles et du trou

En tant qu'élève, je veux que les jeux à ordonner, à composer et à trou se lisent tous de la même façon.
Transverse.

- Un ADR fixe la forme de la réponse, les types de paquet et les gestes communs au glisser-déposer, au puzzle
  et au dénombrement. `theo-archi` dit s'il complète ou remplace `ADR-0008`.
- `Mecanique` déclare glisser-déposer (famille « ordonner »), puzzle (« composer ») et texte à trou
  (« choisir »). `MecaniqueTest` passe.
- `CatalogueYamlTest` refuse un paquet hors schéma, dont ceux qui enfreignent M4a, M5a, M5d ou M6a.
- `comparer-contenu.py` accepte un paquet neuf validé, et le changement de mécanique des 7 jeux de S3-3 sans
  changement de texte (R4). Un test le vérifie.

### S3-1 - Glisser-déposer

En tant qu'élève, je veux remettre des éléments dans l'ordre, afin de ranger des nombres, des mots, des étapes et
des événements.

- **Mécanique** : glisser-déposer (M5).
- **Lignes** : aucune à elle seule, voir S3-4.
- Des tests côté serveur vérifient E1 à E6, E8, les vies (V1 à V7, V9) et M5a à M5d, aux deux niveaux.
- G1 et G2 sont vérifiés par des tests d'acceptation, au doigt et au clavier (D8).
- Une partie compte 3 à 5 plateaux (E9), et l'écran de fin tient E10.
- Le contrôle d'écran couvre tous les états du plateau aux fenêtres d'`ADR-0009`, avec ses cas fautifs dans le
  même commit.
- Verdict de `nadia-prof` dans `squad/conformite/ecran-glisser-deposer.md`.

### S3-2 - Puzzle

En tant qu'élève, je veux construire un mot avec des tuiles, afin de l'écrire correctement.

- **Mécanique** : puzzle (M4).
- **Lignes** : aucune à elle seule, voir S3-5.
- Des tests côté serveur vérifient E1 à E6, E8, les vies et M4a, M4b et M4d, aux deux niveaux.
- Les emplacements d'un mot tiennent sur une ligne à 640 px (M4c), vérifié par le contrôle d'écran sur tous les
  mots servis.
- G1, G2 et D8 comme en S3-1.
- Verdict de `nadia-prof` dans `squad/conformite/ecran-puzzle.md`.

### S3-3 - Texte à trou

En tant qu'élève, je veux voir le mot que je choisis prendre sa place dans la phrase, afin de relire la phrase
entière.

- **Mécanique** : texte à trou (M6).
- **Lignes** : des lignes déjà couvertes, aucune nouvelle. Les entrées à choix des paquets `cp-mot-manquant`,
  `cp-pluriel`, `cm1-accord-sujet-verbe`, `cm1-accords-groupe-nominal`, `cm1-conjugaison-present`,
  `cm1-homophones` et `cm1-mots-de-liaison` changent de mécanique, sans changer un mot (R4).
- Des tests côté serveur vérifient M6a, M6b, M6e, E1 à E5 et les vies avec deux, trois et quatre propositions.
- Verdict de `nadia-prof` dans `squad/conformite/ecran-texte-a-trou.md`.

### S3-4 - Contenus à ordonner

En tant qu'élève, je veux de nouveaux exercices où je range.

- **Mécanique** : glisser-déposer. Contenu neuf (R9), relu plateau par plateau par `nadia-prof`.
- **Lignes** : des lignes déjà couvertes, aucune nouvelle. 6 entrées au CP, 8 au CM1.
- M5a à M5d sont tenus sur chaque plateau.
- Chaque paquet a un verdict dans `squad/conformite/`, et aucun test ne lui est dédié.

### S3-5 - Contenus du puzzle

En tant qu'élève, je veux de nouveaux exercices où j'écris un mot avec des tuiles.

- **Mécanique** : puzzle. Contenu neuf (R9).
- **Lignes** : 5 entrées au CP et 5 au CM1 sur des lignes déjà couvertes, aucune nouvelle.
- M4a à M4d sont tenus sur chaque mot.

### S3-6 - Dénombrer

En tant qu'élève de CP, je veux faire moi-même des paquets de dix, afin de compter une grande collection.

- **Mécanique** : la collection se groupe avec les gestes de S3-0, puis l'enfant choisit le nombre. Famille
  « choisir » (`DEC-0002`).
- **Lignes** : `MAT-CP-01`.
- N1 à N3 sont tenus : l'enfant marque les objets et forme les paquets de dix, les collections dépassent 20 et
  une partie dépasse 60, les nombres proposés visent les erreurs de comptage.
- Les objets sont dessinés en SVG (D10), et aucun paquet de dix n'est coupé par la largeur de l'écran.
- D4, D5, D8, G1 et G2 sont tenus aux fenêtres d'`ADR-0009`.
- Sections 1 à 4, plus les critères propres que `nadia-prof` écrit avant le code. Verdict dans
  `squad/conformite/ecran-denombrer.md`, puis la ligne passe à « couverte » avec son run et son verdict.

### S3-7 - Œuvres, époques et civilisations

En tant qu'élève de CM1, je veux situer une œuvre d'après ce que j'y vois.

- **Mécanique** : associer, pour classer.
- **Lignes** : `HDA-CM1-04`.
- Les images de « Images attendues pour `HDA-CM1-04` » sont au registre, et `ReproductionsLibresTest` passe.
- H5 à H12 sont tenus, avec M2l : image de 148 px de large au moins, 6 éléments au plus par plateau.
- Si H6 n'est pas tenu à la fin de l'étape 2, la ligne sort du sprint, l'objectif baisse d'une ligne et une
  entrée CM1 de S3-4 ou S3-5 s'ajoute pour le plafond.
- Verdict du paquet et de l'écran par `nadia-prof`, puis la ligne passe à « couverte » avec son run et son
  verdict.

### S3-8 - Réserves du sprint 2

En tant qu'élève, je veux que les défauts relevés sur mes jeux soient corrigés.

- **Lignes** : aucune nouvelle.
- `P0642` : aucune encre commune entre le mot et sa marque, sans perdre l'écart de `P0612` ni dépasser 551 px en
  paysage.
- `P0643` : deux paires trouvées se distinguent à 1024 x 640.
- `P0644` : espace insécable avant « : » dans la consigne, et un contrôle échoue sur une espace ordinaire.
- `P0650`, point 4 : les milliers de `cm1-mesures-associer` sont écrits avec une espace ; `nadia-prof` dit si la
  phrase de `cp-nature-mot-associer` change et juge le texte corrigé (R8).
- `P0415` : l'item 8 de `cp-decrire-une-oeuvre` porte sur un élément visible à la taille affichée ; si
  `nadia-prof` le refuse, l'item change d'œuvre (R2).
- `nadia-prof` rejoue les couples que les corrections de gabarit ou de style touchent (R14).

### Réserves et problèmes repris

| Sujet | Sprint 3 | Où | Qui |
|---|---|---|---|
| `P0642`, `P0643` | oui | S3-8 | `lea-dev` |
| `P0644`, `P0650` point 4 | oui | S3-8 | `marc-dev` |
| `P0415`, image trop sombre | oui : autre question, à défaut autre œuvre | S3-8 | `camille-po`, `marc-dev` |
| `P0502`, troisième œuvre coupée en portrait | proposition | hors développement | `ines-design` |
| `P0671`, processus arrêté sans preuve | oui | points de vigilance de `s03.md` | `sofia-sm` |
| `P0406`, ordre des jeux de saisie | oui : aucun critère ne dépend de l'ordre, il reste non contrôlé ; fiche à fermer en « abandonné » | hors développement | `camille-po` |
| `P0407`, « en l'etat » sans accent | oui | hors développement | `camille-po` |
| `P0103`, paquets sans validation | au sprint 4, sauf les sources de S3-5 et S3-7 | | `camille-po` |
| `PCL-R1`, `FRI-R3` | au sprint 4 : réserves non bloquantes sur des lignes couvertes | | `camille-po` |

### Hors développement

| Tâche | Qui | Quand |
|---|---|---|
| Faisabilité, et ADR de S3-0 | `theo-archi` | avant l'étape 1 |
| Design du glisser-déposer, du puzzle, du texte à trou et du dénombrement, et `P0502` | `ines-design` | avant l'étape 1 |
| Critères : compléments à M4, M5 et M6, critères propres au dénombrement, avis sur `FRA-CP-05` au puzzle et sur `MAT-CP-10` au glisser-déposer (pour le sprint 5) | `nadia-prof` | avant l'étape 1 |
| Relecture des textes | `relecteur-pedagogique` | avant le Done pédagogique |
| Liste des couples touchés (R14), puis audit d'écran (R12) | `nadia-prof` | avant la clôture |
| `P0406`, `P0407` | `camille-po` | pendant le sprint |
| Relevé de tokens et décision sur S3-3 | `sofia-sm` | avant son premier commit, dans `s03.md` |

### Paquets à ordonner et au puzzle

Identifiants de paquets neufs (R9). La source donne la matière première, pas un verdict. Chaque paquet a de quoi
remplir au moins 3 plateaux (E9).

| Paquet | Ce que l'enfant fait | Ligne | Source |
|---|---|---|---|
| `cp-ranger-nombres-glisser` | range des nombres | `MAT-CP-02` | `cp-ranger-nombres` |
| `cp-semaine-glisser` | range les jours | `MAT-CP-09` | `cp-semaine` |
| `cp-qlm-saisons-glisser` | range les mois et les saisons | `QLM-CP-13` | `cp-qlm-saisons` |
| `cp-frise-glisser` | range les moments de la journée | `QLM-CP-14` | `cp-frise-de-la-journee` |
| `cp-qlm-cycle-de-vie-glisser` | range les âges d'un être vivant | `QLM-CP-02` | `cp-qlm-cycle-de-vie` |
| `cp-qlm-hygiene-glisser` | range les étapes d'un geste d'hygiène | `QLM-CP-04` | `cp-qlm-hygiene` |
| `cp-mot-dicte-puzzle` | écrit un mot | `FRA-CP-09` | `cp-mot-dicte` |
| `cp-digraphes-puzzle` | écrit un mot à digraphe | `FRA-CP-04` | `cp-digraphe-du-son` |
| `cp-qlm-corps-puzzle` | écrit une partie du corps | `QLM-CP-03` | `cp-qlm-corps-sens` |
| `cp-figures-puzzle` | écrit le nom d'une figure dessinée | `MAT-CP-11` | `cp-figures-planes` |
| `cp-musique-instruments-puzzle` | écrit le nom d'un instrument | `MUS-CP-05` | `cp-musique-instruments` |
| `cm1-grands-nombres-glisser` | range des grands nombres | `MAT-CM1-01` | `cm1-grands-nombres` |
| `cm1-fractions-glisser` | range des fractions | `MAT-CM1-06` | `cm1-fractions` |
| `cm1-mesures-glisser` | range des mesures d'unités différentes | `MAT-CM1-08` | `cm1-mesures` |
| `cm1-periodes-glisser` | range les grandes périodes | `HG-CM1-01` | `cm1-histoire-geographie-situer-dans-le-temps` |
| `cm1-faits-dates-glisser` | range des faits | `HG-CM1-02` | `cm1-histoire-geographie-situer-dans-le-temps` |
| `cm1-sciences-developpement-glisser` | range les étapes du développement | `SCI-CM1-08` | `cm1-sciences-etapes-developpement` |
| `cm1-sciences-chaine-glisser` | range des chaînes d'au moins 4 maillons (M5a), à écrire : la source s'arrête à 3 | `SCI-CM1-17` | `cm1-sciences-chaine-alimentaire` |
| `cm1-phrase-ponctuee-glisser` | range les mots et la ponctuation d'une phrase | `FRA-CM1-10` | `cm1-reperes` |
| `cm1-anglais-puzzle` | écrit un mot anglais | `LVE-CM1-04` | `cm1-anglais` |
| `cm1-sciences-nutrition-puzzle` | écrit le nom d'une fonction du corps | `SCI-CM1-09` | `cm1-sciences-nutrition` |
| `cm1-sciences-phenomenes-puzzle` | écrit le nom d'un phénomène | `SCI-CM1-16` | `cm1-sciences-phenomenes` |
| `cm1-geographie-puzzle` | écrit un mot de géographie | `HG-CM1-11` | `cm1-histoire-geographie-nommer-en-geographie` |
| `cm1-emc-principes-puzzle` | écrit un principe de la République | `EMC-CM1-06` | `cm1-emc-principes-republique` |

Total : 24 entrées, 11 au CP et 13 au CM1. Un paquet refusé deux fois est remplacé par `camille-po`.

## Avant le démarrage du sprint 4

### Analyse des sessions : erreurs des agents

Demandée par l'utilisatrice, qui veut que les agents fassent moins d'erreurs, dont les commandes bash. Le sprint 4
ne démarre pas avant. Propriétaire : `sofia-sm`.

- Les appels d'outil en erreur des sessions des sprints 0 à 3 sont comptés par agent, par outil et par cause, avec
  la commande qui donne le compte. Un outil versionné suit `squad/outils/README.md`.
- Chaque cause retenue a une action, un propriétaire et une preuve attendue, écrits dans `s04.md`. Les causes non
  retenues sont listées avec leur compte.
- Le compte est tracé dans `squad/problemes/` et sert de base de comparaison à la clôture du sprint 4.

## Sprint 4 : réserves et points à soumettre

Contenu principal : voir « Sprint 4 ».

| Sujet | À faire | Critère | Qui |
|---|---|---|---|
| `P0881`, « À replacer » touche une lettre du mot | corriger | au moins 1 px vide entre l'encre du mot et celle de sa marque, puzzle compris ; le contrôle échoue sur « jeudi » et sur « j » ; `nadia-prof` rejoue les couples (R14) | `lea-dev` |
| `P0893`, tuiles du puzzle contre leur bordure | corriger | 2 px au moins entre le texte et la bordure dans tous les états, sans changer la taille d'une place (T4), places sur une ligne (M4c) ; `nadia-prof` rejoue le puzzle | `lea-dev` |
| Unités de `cm1-mesures-glisser` (point du relecteur) | corriger | MES-R1, dans `conformite/cm1-mesures-glisser.md` | `marc-dev`, puis `nadia-prof` (R8) |
| Bouts de `cp-semaine-glisser` et `cp-qlm-saisons-glisser` (point du relecteur) | corriger | SEM-R1 et SAI-R1, dans les fiches des deux paquets | `marc-dev`, puis `nadia-prof` (R8) |

## Sprint 4

**Objectif** :

- 127 lignes sur 138 couvertes (CP 57/59, CM1 70/79), soit 5 de plus : `FRA-CP-05`, `EMC-CP-04`, `QLM-CP-10`,
  `FRA-CM1-01`, `LVE-CM1-05` ;
- 4 entrées « droite graduée » validées, 2 au CP et 2 au CM1, et la moitié « droite numérique » de `MAT-CM1-06`
  servie ;
- aucune famille au-dessus de 70 % à la clôture, au CP comme au CM1 (`DEC-0003`).

Une ligne dont `nadia-prof` refuse la forme avant le code sort du sprint, et l'objectif baisse d'autant.

**Plafond de `DEC-0003`.** Le catalogue compte 81 jeux au CP, dont 56 « choisir » (69,1 %), et 84 au CM1, dont 58
(69,0 %). Entrées ajoutées par ce sprint :

| Niveau | « choisir » | « classer » | « situer » | Catalogue à la clôture | Part de « choisir » | Sans la droite graduée |
|---|---|---|---|---|---|---|
| CP | 2 | 1 | 2 | 86 | 67,4 % | 69,0 % |
| CM1 | 2 | 0 | 2 | 88 | 68,2 % | 69,8 % |

Toute autre entrée « choisir » demande une entrée d'une autre famille au même niveau.

### Ordre et répartition

| Étape | `lea-dev` | `marc-dev` |
|---|---|---|
| 0 | S4-0 contrat avec `theo-archi` | `comparer-contenu.py`, puis S4-6 ; S4-5 (`P0502`) |
| 1 | S4-3 : schéma, `choix.html`, contrôle | S4-3 : dessins et YAML de `FRA-CP-05` |
| 2 | S4-1 droite graduée | S4-4 contenus avec support |
| 3 | S4-5 (`P0881`, `P0893`) | S4-2 contenus de la droite |

`lea-dev` tient le domaine, l'application et les gestes. Après la fusion de `P0502`, elle tient seule
`recreo.css`, `ControleDesItemsTest`, `controle-ecran.js`, `ControleEcrans` et les gabarits. `marc-dev` tient
`catalogue.yaml`, `contenu/`, les dessins et ses outils.

**Repli** si le sprint approche 2 millions de tokens générés, dans cet ordre :

1. S4-1 et S4-2, droite graduée : aucune ligne nouvelle, et le plafond tient sans elles.
2. S4-5 et S4-6, réserves.
3. Dans S4-4, `FRA-CM1-01` puis `LVE-CM1-05`.

`FRA-CP-05` et les trois autres contenus du CP restent.

### S4-0 - Contrat de la droite et des images au choix

En tant qu'élève, je veux que la droite et les images au choix se jouent comme les autres jeux. Transverse.

- Un ADR fixe la forme de la réponse et le type de paquet de la droite graduée, et la façon de déclarer une image
  proposée au choix, qu'une œuvre du registre ne couvre pas.
- `Mecanique` déclare la droite graduée dans la famille « situer » (`DEC-0002`). `MecaniqueTest` passe.
- `CatalogueYamlTest` refuse un paquet hors schéma, dont ceux qui enfreignent M7a, M7b, M7f ou A2.
- `theo-archi` dit si un plateau à associer peut porter la scène dessinée de `QLM-CP-10` (S4-4).
- `comparer-contenu.py` accepte les paquets neufs validés et leurs images, et les seuls écarts de S4-6 : les textes
  de `PCL-R1` et le dessin `frise-soir-routine` de `FRI-R3` (`P1010`). Un test le vérifie. L'outil est étendu avant `FRI-R3`.
- `mvn verify` complet passe (`P0541`).

### S4-1 - Droite graduée

En tant qu'élève, je veux placer un nombre sur une droite, afin de voir où il se trouve parmi les autres.

- **Mécanique** : droite graduée (M7).
- **Lignes** : aucune à elle seule, voir S4-2.
- Des tests côté serveur vérifient E1 à E5, les vies (V1 à V7, V9), M7a, M7b et M7f, aux deux niveaux.
- M7c : appui, correction puis « Valider », au doigt et au clavier (D8), vérifié par des tests d'acceptation.
- M7e est vérifié sur le HTML servi.
- M7g à M7o : `criteres-prealables.md`, section 5 (M7), avec la vérification indiquée pour chacun.
- Le contrôle d'écran couvre tous les états aux fenêtres d'`ADR-0009`, avec ses cas fautifs dans le même commit.
- Verdict de `nadia-prof` dans `squad/conformite/ecran-droite-graduee.md`.

### S4-2 - Contenus de la droite

En tant qu'élève, je veux de nouveaux exercices où je situe un nombre.

- **Mécanique** : droite graduée. Contenu neuf (R9).
- **Lignes** : `MAT-CP-02`, `MAT-CM1-01`, déjà couvertes ; `MAT-CM1-06`, dont la mention de couverture partielle
  sort de la matrice.
- 2 entrées au CP, 2 au CM1, chacune avec au moins 7 valeurs différentes (M7f).
- M7p et M7q (`criteres-prealables.md`, section 5 (M7)).
- Chaque paquet a un verdict dans `squad/conformite/`, et aucun test ne lui est dédié.

### S4-3 - Lire un mot et choisir son image

En tant qu'élève de CP, je veux lire seul un mot et toucher son image, afin de montrer que je sais le décoder.

- **Mécanique** : choix, propositions en images. Famille « choisir ».
- **Lignes** : `FRA-CP-05`.
- Au moins 10 mots. A1 : un test échoue si un mot est écrit dans un autre jeu de CP. La consigne ne le fait pas
  lire par l'adulte avant la fin.
- A2 : 3 ou 4 images, les fausses avec un nom proche du mot. A3 : une image n'a qu'un nom, et son texte
  alternatif la décrit sans la nommer.
- A4 : l'indice découpe le mot en syllabes, l'explication le relit.
- Chaque image est un dessin du dépôt, déclaré comme le fixe l'ADR de S4-0. Le registre des droits ne couvre que les
  reproductions de `static/oeuvres/` (`P1010`).
- A5 à A9, mots retenus, images fausses et mots de réserve : `criteres-prealables.md`, section 10. `nadia-prof` voit les dessins avant le
  YAML (A7).
- Livre aussi, avant les contenus de S4-4, le code de `supportAnglais` et le contrôle de PO6 (`ADR-0016`), par `lea-dev`.
- Le contrôle d'écran couvre le couple. Verdict du paquet et de l'écran par `nadia-prof`, puis la ligne passe à
  « couverte » avec son run et son verdict.

### S4-4 - Contenus avec support

En tant qu'élève, je veux répondre à une question à partir d'un texte ou d'un dessin que je garde sous les yeux.

- **Mécanique** : quiz avec support (M8), servi par la carte-question du jeu à choix et ses `texteSupport`
  (`supportAnglais` pour l'anglais, `ADR-0016`), sans nouvelle mécanique. `QLM-CP-10` passe par associer sur une scène dessinée.
- **Lignes** : `EMC-CP-04`, `QLM-CP-10`, `FRA-CM1-01`, `LVE-CM1-05`. Contenu neuf (R9) : les paquets sans verdict
  donnent les faits, pas la forme (`P0103`).
- M8a à M8f (`criteres-prealables.md`, section 5 (M8)).
- `EMC-CP-04` : deux tâches, dire ce qui est différent ou pareil, et choisir la réaction. EC1 à EC6 (`criteres-prealables.md`, section 10).
- `QLM-CP-10` : PO1 à PO7, avec la carte-question admise en repli (`criteres-prealables.md`, section 10). Le repli ajoute une entrée
  « choisir » au CP à la place d'une entrée « classer ».
- `FRA-CM1-01` : LI1 à LI6 (`criteres-prealables.md`, section 10).
- `LVE-CM1-05` : AN1 à AN5 (`criteres-prealables.md`, section 10). Aucun second lexique n'est exigé.
- `FRA-CM1-01` porte la mention « restituer l'essentiel seul ; la longueur croissante n'est pas servie ».
- Chaque paquet a un verdict dans `squad/conformite/`, et aucun test ne lui est dédié. Chaque ligne passe à
  « couverte » avec son run et son verdict.

### S4-5 - Réserves d'écran

En tant qu'élève, je veux que les défauts d'affichage de mes jeux soient corrigés.

- **Lignes** : aucune nouvelle.
- `P0881` et `P0893` : critères dans « Sprint 4 : réserves et points à soumettre ».
- `P0502` : les trois œuvres tiennent sur une ligne sous 700 px (`conformite/design-s03.md`, section 6). Les images
  finissent à 753 px au plus à 640 x 1024, et le contrôle d'écran échoue sur la disposition à deux colonnes.
- `nadia-prof` rejoue les couples touchés (R14).

### S4-6 - Réserves de texte

En tant qu'élève, je veux des indices et des images qui m'aident à répondre.

- **Lignes** : aucune nouvelle.
- `PCL-R1` : chaque indice de `cp-plan-de-la-classe` dit où chercher sur le plan, sans le libellé de la zone
  (M10k).
- `FRI-R3` : le pictogramme du dîner de `cp-frise-de-la-journee` représente le repas du soir.
- MES-R1, SEM-R1 et SAI-R1 : voir « Sprint 4 : réserves et points à soumettre ».
- `nadia-prof` juge chaque texte et image corrigés (R8).

### Problèmes et réserves repris

| Sujet | Sprint 4 | Où | Qui |
|---|---|---|---|
| `P0502` | oui, à l'étape 0 | S4-5 | `marc-dev` |
| `P0881`, `P0893` | oui | S4-5 | `lea-dev` |
| `PCL-R1`, `FRI-R3` | oui | S4-6 | `marc-dev` |
| `P0103`, paquets sans validation | en partie : les sources de S4-3 et S4-4 ; les autres au sprint 5 | S4-3, S4-4 | `camille-po` |
| `P0860`, règle d'`ADR-0014` | oui : fiche à fermer sans nouvel ADR | hors développement | `theo-archi` |
| `P0902`, tableaux en double | oui | hors développement | `nadia-prof` |
| `P0751`, licence des six images | reste ouvert, ne bloque pas le sprint | hors développement | l'utilisatrice |
| `P0901`, mise en veille | réglée le 2026-12-31 | `s04.md` | l'utilisatrice |
| `P0904`, erreurs d'outil | oui | `s04.md` | `sofia-sm` |

### Hors développement

| Tâche | Qui | Quand |
|---|---|---|
| Faisabilité, et ADR de S4-0 | `theo-archi` | avant l'étape 1 |
| Design de la droite graduée, des images au choix et de la scène de `QLM-CP-10` | `ines-design` | avant l'étape 1 |
| Critères : compléments à M7, A1 à A4, avis sur `EMC-CP-04`, `QLM-CP-10`, `FRA-CM1-01`, `LVE-CM1-05` (second lexique exigé ou non) | `nadia-prof` | avant l'étape 1 |
| Outil de mesure des parts par famille, avec son test | `camille-po` | avant la clôture |
| Relevé de tokens et décision de repli | `sofia-sm` | avant l'étape 2, dans `s04.md` |
| Relecture des textes | `relecteur-pedagogique` | avant le Done pédagogique |
| Liste des couples touchés (R14), puis audit d'écran (R12) | `nadia-prof` | avant la clôture |

### Paquets neufs

La source donne la matière première, pas un verdict.

| Paquet | Ce que l'enfant fait | Ligne | Source |
|---|---|---|---|
| `cp-mot-image-choix` | lit un mot et choisit son image | `FRA-CP-05` | mots à écrire, absents des autres jeux de CP |
| `cp-droite-jusqu-a-20` | place un nombre de 0 à 10 ou de 10 à 20 | `MAT-CP-02` | `cp-comparer-nombres` |
| `cp-droite-dizaines` | place une dizaine de 0 à 100 | `MAT-CP-02` | `cp-ranger-nombres` |
| `cp-emc-differences-choix` | lit une courte scène entre deux enfants différents, dit ce qui est différent ou pareil, ou choisit la réaction | `EMC-CP-04` | `cp-emc-personnes-differentes`, sans verdict |
| `cp-qlm-position-associer` | regarde une scène et classe les objets par position | `QLM-CP-10` | `cp-qlm-vocabulaire-de-position`, sans verdict |
| `cm1-droite-entiers` | place un grand nombre | `MAT-CM1-01` | `cm1-grands-nombres` |
| `cm1-droite-fractions` | place une fraction | `MAT-CM1-06` | `cm1-fractions` |
| `cm1-lire-texte-choix` | lit un texte et choisit ce qu'il dit d'essentiel | `FRA-CM1-01` | `cm1-lire-et-restituer`, sans verdict |
| `cm1-anglais-message-choix` | lit une consigne, un message ou une description en anglais et répond en français | `LVE-CM1-05` | `cm1-anglais-lire-texte`, sans verdict |

Total : 9 entrées, 5 au CP et 4 au CM1.

## Sprint 5

**Objectif** :

- une page d'accueil qui mène à chaque jeu par la classe, par la matière ou par la liste de tous les jeux ;
- le CM2 ouvert (`DEC-0006`) : référentiel, matrice, critères et niveau dans le code, sans jeu CM2.

Aucune ligne nouvelle : la couverture reste à 127 sur 138 au CP et au CM1. Les jeux CM2 viennent plus tard, par
matière.

### Ordre et répartition

| Étape | Travail | Qui | Dépend de |
|---|---|---|---|
| 1 | Critères de l'accueil (S5-1) | `nadia-prof` | |
| 1 | Référentiel CM2 (S5-2) | `nadia-prof` | |
| 2 | Design de l'accueil, jugé par `nadia-prof` avant le code | `ines-design` | 1 |
| 3 | S5-1, accueil | `lea-dev` (parcours, écrans, style), `marc-dev` (données des matières, pictogrammes) | 2 |
| 3 | Critères du CM2 (S5-3) | `nadia-prof` | S5-2 |
| 3 | S5-4, matrice et outils | `camille-po` | S5-2 |
| 4 | S5-5, niveau CM2 dans le code, en parallèle de S5-1 | `marc-dev` | S5-3 |
| 4 | S5-6, problèmes ouverts | `yanis-qa`, `lea-dev` | S5-1 |

**Repli** si le sprint approche 2 millions de tokens générés : S5-5 puis S5-6 passent au sprint suivant. S5-1 et S5-2
restent.

### S5-1 - Page d'accueil

Demande de l'utilisatrice du 2027-01-01, qui prime sur la story et sur AC1 à AC14 là où ils la contredisent : le
parcours par matière tient sur `/matieres`, un accordéon fermé par matière, ses jeux groupés par classe ;
`/matieres/{matiere}` n'existe plus. Écarts : « Parcours », A-2 et A-5 (plus de liste filtrée par matière), AC7 (la
matière choisie n'est plus écrite en titre, son bandeau la porte).

En tant qu'élève, je veux trouver un jeu par ma classe ou par la matière, afin de ne pas le chercher dans la liste
entière. Transverse.

- **Lignes** : aucune. **Mécanique** : aucune.
- **Critères de `nadia-prof`** : AC1 à AC14 (`criteres-prealables.md`, section 11), en plus du tableau ci-dessous.
- **Parcours** : l'accueil propose trois entrées.
  - Par classe : classe, puis matière, puis jeu.
  - Par matière : matière, puis jeux groupés par classe, puis jeu.
  - Tous les jeux : la liste entière. Chaque jeu y montre sa classe.
- « Tous les jeux » est présent sur chaque écran de choix, et retire les filtres. Chaque écran de choix après l'accueil
  a aussi un retour à l'écran précédent. La liste entière n'a pas de bouton « Tous les jeux » : c'est son titre
  (AC10).
- Après une partie finie, arrêtée ou perdue, memory compris, « Les jeux » et « Arrêter la partie » mènent à `/`
  (AC11).
- **Titres** : les huit jeux de `P1163` changent de titre (AC9).
- Une classe ou une matière sans jeu n'est pas affichée, dans les deux parcours.
- **Repris de round-two** (`templates/accueil.html`, `matieres.yaml`, `static/images/matieres/`) : le bandeau par
  matière (pictogramme, mot, couleur), les libellés, leur ordre, et les jeux en cartes. Le parcours par matière est à
  créer.
- **Hors périmètre** : recherche, mémorisation du dernier choix, changement dans un jeu autre que la destination de
  ses liens de sortie (AC11) et les titres de `P1163`.

| Critère | Vérification |
|---|---|
| A-1. Chacun des trois parcours mène de `/` à la première question d'un jeu, au doigt | un test Playwright par parcours |
| A-2. Pour chaque couple (classe, matière) du catalogue, l'écran filtré liste ses jeux et eux seuls ; « Tous les jeux » liste tout le catalogue et rien d'autre | test sur le catalogue servi |
| A-3. Tout jeu du catalogue est atteignable par le parcours par classe et par le parcours par matière | test générique, sans identifiant de jeu, de classe ni de matière écrit en dur |
| A-4. Une classe sans jeu et une matière sans jeu dans une classe ne sont pas affichées | tests avec un catalogue fictif |
| A-5. « Tous les jeux » est sur chaque écran de choix sauf la liste entière, le retour sur chacun après l'accueil | test qui parcourt tous les écrans de choix |
| A-6. Une matière d'un paquet servi qui n'a pas de bandeau déclaré fait échouer le démarrage | test avec un paquet fictif |
| A-7. Aux fenêtres d'`ADR-0009`, aucun texte, pictogramme ou bouton coupé ni superposé, aucun débordement horizontal, sur tous les écrans de choix | contrôle d'écran en CI, avec son cas fautif dans le même commit |
| A-8. Done pédagogique | verdict de `nadia-prof` dans `squad/conformite/ecran-accueil.md` |
| A-9. Les titres de deux jeux d'une même classe diffèrent par un mot au moins, ponctuation et majuscules ignorées | test sur le catalogue servi |
| A-10. « Les jeux » de fin de partie, de partie perdue et de fin de memory, et « Arrêter la partie », mènent à `/` | test d'acceptation |

### S5-2 - Référentiel CM2

En tant qu'enseignante, je veux les compétences du CM2 avec leur source, afin de savoir ce que les jeux devront
couvrir.

- **Lignes** : il les crée. **Propriétaire** : `nadia-prof`.
- Avant d'écrire une ligne, elle vérifie sur les sites officiels quel texte est en vigueur pour le CM2 à l'année
  scolaire 2026-2027, matière par matière. Rien n'est cité de mémoire, ni repris des référentiels CM1 sans lecture du
  texte.
- Si un texte officiel est inaccessible, ou si sa date d'application au CM2 n'est pas établie, elle le dit, et la
  matière reste sans référentiel.

| Critère | Vérification |
|---|---|
| R-1. Un tableau par matière : titre du texte, référence de publication, adresse officielle, date d'application au CM2, date de consultation | lecture par `camille-po`, qui ouvre chaque adresse |
| R-2. Chaque ligne cite sa source : texte et partie ou page | relevé des lignes sans source : 0 |
| R-3. Un fichier `squad/programme/<matiere>/competences-cm2.md` par matière, codes `<PREFIXE>-CM2-NN` uniques | `totaux-couverture.py` (S5-4) |
| R-4. Chaque ligne est dite atteignable ou non couvrable, avec son motif | colonne remplie sur toutes les lignes |
| R-5. Si un texte trouvé change aussi le programme du CP ou du CM1, un problème est ouvert ; leurs référentiels ne changent pas dans ce sprint | `squad/problemes/` |

### S5-3 - Critères du CM2

En tant qu'élève de CM2, je veux des règles fixées pour mon âge avant que mes jeux soient écrits.

- **Lignes** : aucune. **Propriétaire** : `nadia-prof`.
- `criteres-prealables.md` dit pour le CM2 : la règle des vies (proposition de `DEC-0006` : celle du CM1, confirmée ou
  refusée avec motif), les bornes de plateau, la longueur des consignes, et pour chaque critère qui distingue CP et CM1, la valeur au CM2.
- **Vérification** : `camille-po` relève chaque critère qui nomme le CM1 et trouve sa valeur CM2.

Relevé du 2027-01-01, par `grep` de « CM1 » dans les sections 1 à 11 de `criteres-prealables.md`. « Section 12 » :
la valeur CM2 y est écrite.

| Critère qui nomme le CM1 | Valeur au CM2 (section 12) |
|---|---|
| V1 à V4, vies | celles du CM1 |
| C4, consigne | une phrase, 20 mots au plus |
| M1 à M8, niveaux des mécaniques | ouvertes |
| M2a, classer | 6 à 8 éléments, 2 à 4 catégories |
| M2b, relier | 6 paires au plus, au moins une cible en trop |
| M3a, memory | 6 à 8 paires |
| M4b, M4e, M4g, puzzle | définition ; 3 à 8 emplacements ; 1 ou 2 tuiles en trop, même son ou accent |
| M5a, ranger | 4 à 6 éléments ; phrase jusqu'à 7 |
| M7b, droite | 11 graduations au plus, deux repères au moins ; pas entier, 0,1 ou fraction ; 0,01 selon NV5 |
| M7p, droite en entiers | celle du CM1 |
| M7q, droite en fractions | 3 dénominateurs, un tiers hors nombre de parts ; bouts selon NV5 |
| M8d, support | seuil : le plus long support déjà joué au CM2 |
| R1, reprise | sans objet |
| R12, audit | règle des vies jouée aussi sur le premier jeu CM2 |

Aucun critère relevé n'est sans valeur CM2. Les sections 7 à 10 portent sur des lignes du CP et du CM1. M9, M10 et M11
ne nomment pas le CM1 ; la section 12 les ferme au CM2. Écarts entre la section 12 et le code : `P1173`.

### S5-4 - Matrice et outils au CM2

En tant que PO, je veux la couverture CM2 comptée avec celles du CP et du CM1.

- **Lignes** : toutes les lignes CM2, au statut « non couverte ». **Propriétaire** : `camille-po`.
- `matrice.md` porte chaque ligne du référentiel CM2, « non couvert » ou « non couvrable » dans la colonne d'état
  initial.
- `totaux-couverture.py` compte le CM2 à part et sort en erreur sur une ligne CM2 absente de la matrice ou du
  référentiel. Son test le vérifie avec des lignes CM2 fictives.
- `parts-familles.py` affiche les parts du CM2 sans leur appliquer de plafond tant que toutes les lignes CM2
  atteignables ne sont pas couvertes (`DEC-0006`). Son test le vérifie.
- **Vérification** : les deux tests, et les deux outils au code 0.

### S5-5 - Niveau CM2 dans le code

En tant que développeur, je veux que l'application accepte un jeu CM2, afin d'écrire les contenus sans toucher au code.

- **Lignes** : aucune. **Propriétaire** : `marc-dev`.
- Un paquet CM2 fictif se charge et se joue jusqu'à la fin, avec la règle des vies retenue en S5-3 : tests serveur.
- Avec un jeu CM2 fictif, le CM2 apparaît dans les deux parcours, après le CM1 ; au catalogue servi, il n'apparaît pas.
- Chaque endroit qui distingue les niveaux traite le CM2 selon S5-3. La liste de ces endroits est donnée avec la
  commande qui la produit.
- `comparer-contenu.py` traite le niveau CM2 ; son test le vérifie et l'outil sort au code 0.
- **Vérification** : run de CI vert.

### S5-6 - Problèmes ouverts

- **Lignes** : aucune.
- `P0905` (`yanis-qa`) : le test d'acceptation échoue quand la flèche droite est retirée de `recreo.js`, ou la mesure
  montre que le code est inutile. La fiche est résolue avec le test ou la mesure.
- `P1102` (`lea-dev`) : `ControleDesItemsTest.naviguer` nomme les requêtes sans fin et les réponses reçues, avec un cas
  fautif (feuille de style qui ne répond jamais). La cause reste à établir au dépassement suivant.

### Actions de la rétro S4

| Action | Propriétaire | Preuve attendue |
|---|---|---|
| Relire `powercfg` avant de lancer les agents ; ne lancer qu'avec le secteur à « jamais » ou un refus de l'utilisatrice | `sofia-sm` | la sortie dans `s05.md` |
| Sur un rouge intermittent, demander le rerun à l'utilisatrice et ne rien pousser d'autre que la correction | `sofia-sm` | la liste des runs, chaque rouge suivi d'un rerun ou de sa seule correction |
| Mettre dans chaque lancement de développeur : commiter avant toute vérification longue | `sofia-sm` | aucun agent arrêté avec des modifications non commitées |
| Lancer un jar par son chemin absolu dans le worktree (`P1081`) | `marc-dev`, `lea-dev` | chaque arrêt filtré sur le worktree |
| `P0905` et `P1102` | `yanis-qa`, `lea-dev` | S5-6 |

## Sprint 6

**Objectif** : les référentiels CP et CM1 de toutes les matières suivent les textes en vigueur en 2026-2027, et la
couverture est rejugée ligne par ligne. Demande de l'utilisatrice, avant tout jeu CM2. La couverture affichée baisse.

**Hors périmètre** : les jeux et leur contenu, dont `P1175` ; les référentiels CM2 ; les écrans et les noms de matières
affichés ; `P1173` F1 et F2, avant le premier paquet de droite CM2.

### Règles communes

| Code | Règle |
|---|---|
| G1 | Grain des référentiels CM2 : une ligne regroupe des objectifs du niveau. Chaque objectif du niveau est rattaché à une ligne et une seule. |
| G2 | Une ligne de l'écart « identique » ou « modifiée » garde son code. Son intitulé se limite à ce que le texte demande au niveau. Ligne scindée : la part déjà jouée garde le code, le reste va dans une ligne neuve. |
| G3 | Une ligne « déplacée » ou « absente » est retirée. Aucune ligne CE1 ou CE2 n'est créée. Une destination CM2 sans ligne au référentiel CM2 ouvre un problème. |
| G4 | Une ligne neuve prend le numéro libre suivant. Un code retiré n'est pas réutilisé. |
| G5 | Format du CM2 : « - [CODE] intitulé », puis « - Source : » (texte, partie, page), puis « - Atteignable : », « - Atteignable en partie : » ou « - Non couvrable : » avec son motif. |
| G6 | Un texte est lu dans l'exemplaire cité (adresse, SHA-256, date de lecture). Sans texte lu, pas de ligne : le lot le signale. |
| G7 | Un statut de l'écart est une entrée, pas un acquis : le lot qui s'en écarte écrit pourquoi. |
| G8 | « couverte » : les paquets validés et servis exercent toute la part de l'intitulé que le produit peut servir ; la part qu'il ne peut pas servir est nommée dans « Couvertures partielles ». « en cours » : une part servable manque. « non couverte » : aucun paquet ne sert l'intitulé. |
| G9 | Une ligne neuve qu'un paquet servi exerce sans que son YAML la cite est « non couverte » et portée à la liste « à rattacher ». |
| G10 | Le jeu d'une ligne retirée reste servi. Il est listé. |
| G11 | `paquets.md` garde les codes des YAML. Aucun YAML de contenu n'est modifié (`comparer-contenu.py`). |
| G12 | Une ligne partie au CM2 ne rend pas la ligne CM2 couverte. |

### Lots

Un lot par `nadia-prof`, sur sa branche `s06-ref-<lot>`. Les lots sont parallèles : aucun fichier n'est commun à deux
lots. Aucun lot n'écrit `matrice.md`, `paquets.md` ni `backlog.md`.

Chaque lot écrit ses référentiels, sous `squad/programme/`, et son rejugement
`squad/conformite/referentiels-s06-<lot>.md`, qui porte quatre tables :

1. « Codes retirés » et codes actifs. Retirés : code, intitulé, statut, destination, texte lu, sans puce
   « - [CODE] ». Actifs : code, gardé ou neuf, couverture selon G8, paquets, motif ;
2. objectif du texte, page, code qui le porte ;
3. « à revoir » (paquets et items à revoir ou à déplacer, avec leur destination) et « à rattacher » (G9) ;
4. le verdict de `nadia-prof` sur le lot.

| Story | Lot | Fichiers écrits, en plus de la fiche du lot | Lignes actuelles | Objectifs à rattacher |
|---|---|---|---|---|
| S6-1 | `francais` | `francais/competences-cp.md`, `francais/competences-cm1.md` | `FRA-CP`, `FRA-CM1` | 69 au CP, 94 au CM1 (la table 2 du CP a un rang de plus, un exemple de réussite signalé : `P1200`) |
| S6-2 | `maths` | `mathematiques/competences-cp.md`, `mathematiques/competences-cm1.md` | `MAT-CP`, `MAT-CM1` | 68, 129 |
| S6-3 | `qlm-sciences` | `questionner-le-monde/competences-cp.md`, `sciences-et-technologie/competences-cm1.md` | `QLM-CP`, `SCI-CM1` | 31 au CP (annexes 1 et 3), 38 au CM1 |
| S6-4 | `histoire-geo` | `histoire-geographie/competences-cm1.md` | `HG-CM1` | 22 au CM1 |
| S6-5 | `langues` | `langues-vivantes/competences-cp.md`, `langues-vivantes/competences-cm1.md` | `LVE-CP`, `LVE-CM1` | 35, 75 |
| S6-6 | `eps` | `education-physique-et-sportive/competences-cp.md`, `education-physique-et-sportive/competences-cm1.md` | `EPS-CP`, `EPS-CM1` | 26, 26 |
| S6-7 | `emc` | `enseignement-moral-et-civique/competences-cp.md`, `enseignement-moral-et-civique/competences-cm1.md` | `EMC-CP`, `EMC-CM1` | 16, 8 |
| S6-8 | `arts` | `arts-plastiques/competences-cp.md` et `competences-cm1.md`, `education-musicale/competences-cp.md` et `competences-cm1.md`, `histoire-des-arts/competences-cm1.md` | `ART`, `MUS`, `HDA` | non mesurés : relevés par le lot |

- `QLM` garde son dossier et ses codes. Les lignes neuves du CP, sciences comme espace et temps, sont des `QLM-CP-NN`.
- Un objectif porté par une ligne d'un autre lot (heure, masses, hygiène) est rattaché à ce code dans la table 2.
- S6-6 et S6-8 : le texte du cycle 3 ne sépare pas le CM1 du CM2, les lignes sont des attendus de cycle.
- S6-8 : aucun écart n'a été mesuré sur ces matières. Le lot lit les textes du cycle 2 et du cycle 3.

#### S6-1 à S6-8 - Référentiel d'un lot

En tant qu'enseignante, je veux les compétences du CP et du CM1 tirées du texte en vigueur, afin de savoir ce que les
jeux doivent couvrir. **Mécanique** : aucune.

| Critère | Vérification |
|---|---|
| R-1. En tête de chaque fichier, le tableau « Source » du CM2 : titre, publication, adresse officielle, exemplaire lu et SHA-256, application au niveau, date de consultation | `camille-po` ouvre chaque adresse d'exemplaire et compare l'empreinte |
| R-2. Chaque ligne cite un texte lu (G5, G6) | par fichier, autant de « Source : » que de lignes `- [` ; `camille-po` contrôle la page de 5 lignes par fichier, toutes si le fichier en a moins |
| R-3. Chaque objectif est rattaché à une ligne et une seule (G1) | la table 2 a le nombre de rangs du tableau des lots, sans code vide ni inconnu |
| R-4. Chaque ligne d'avant est dans la table 1, gardée ou retirée (G2, G3) ; aucun code réutilisé (G4) | `git show 70b5d6df:<ancien fichier>` comparé à la table 1 |
| R-5. Chaque ligne est dite atteignable ou non, avec son motif | aucune ligne sans cette rubrique |
| R-6. Chaque ligne gardée ou rattachée à un paquet a sa couverture jugée (G8, G9) | table 1 sans case vide, verdict en table 4 |

#### S6-9 - Outils

En tant que PO, je veux que les outils refusent une matrice qui contredit les référentiels. **Propriétaire** :
`marc-dev`, en parallèle des lots, avec l'accord de `camille-po` pour son outil. **Lignes** : aucune.
**Mécanique** : aucune. `theo-archi` écrit un ADR court qui reprend la règle des codes (`ADR-0081` de round-two).

| Critère | Vérification |
|---|---|
| T1. `totaux-couverture.py` lit la table « Codes retirés » et la liste « à revoir » ; un code retiré est accepté dans `paquets.md` et refusé dans la matrice ; un trou de numérotation est une erreur | un cas fautif par contrôle dans `totaux-couverture-test.py` |
| T2. Erreur sur une ligne de référentiel sans source, et sur un statut ou un intitulé de la matrice qui contredit le référentiel | idem |
| T3. Erreur quand le niveau d'un paquet diffère de celui du code qu'il cite | idem |
| T4. Les lignes restantes sont calculées ; la table manuelle est supprimée | idem |
| T5. La CI lance `totaux-couverture.py` sur `squad/programme/` (`P1190`), ajouté à `ci.yml` dans le commit de la matrice | `ci.yml` de ce commit, run vert |

#### S6-10 - Matrice et liste des jeux

En tant que PO, je veux la couverture comptée sur les référentiels neufs. **Propriétaire** : `camille-po`, seule à écrire
`matrice.md` et `paquets.md`, après la fusion des huit lots et de S6-9. **Lignes** : toutes les lignes CP et CM1.
**Mécanique** : aucune.

- `matrice.md` : lignes neuves à l'état initial « non couvert » ou « non couvrable » ; colonne round-three selon la
  table 1 de chaque lot ; table « Codes retirés » réunie ; section « Ce que compte la couverture CP et CM1 »
  réécrite ; table « Lignes restantes après round-two » supprimée.
- `squad/programme/jeux-a-revoir.md` : les listes « à revoir » et « à rattacher » réunies, `P1175` compris.
- `P1166`, `P1168` et `P1190` résolus ; `P1175` renvoie à la liste.

| Critère | Vérification |
|---|---|
| M-1. La matrice, les référentiels et les paquets concordent | `python squad/outils/camille-po/totaux-couverture.py` au code 0, en local et en CI |
| M-2. Les totaux écrits dans la matrice sont ceux de l'outil | comparaison des nombres à la sortie |
| M-3. Toute « couverte » cite un run de CI vert et un verdict | « Preuves de round-three » : le run de la tête assemblée et les huit fiches |
| M-4. Tout paquet servi d'une ligne retirée ou réduite est dans la liste | relevé des codes retirés dans `paquets.md`, comparé à la liste |
| M-5. Aucun jeu ni contenu modifié | `git diff --stat 0933860b -- adapters application domain bootstrap` vide (`P1176`) |
| M-6. CI verte | run de la tête finale de `round-three`, lien dans `s06.md` |

**Repli** si le sprint approche 2 millions de tokens générés : les lots S6-8, S6-6 puis S6-5 passent au sprint suivant,
S6-10 assemble les lots finis et nomme les matières restées sur l'ancien référentiel. Aucun jeu CM2 avant la fin des
huit lots.

## Sprint 7

**Objectif** : les premiers jeux du CM2, en mathématiques puis en français (`DEC-0009`), et le million sorti du CM1.

**Hors périmètre** : les lignes neuves du CP et du CM1 (`DEC-0009`) ; les autres jeux de `jeux-a-revoir.md` que ceux de
S7-8 ; `MAT-CM2-20` à `-48` et les lignes `FRA-CM2` absentes de S7-7 ; les autres matières du CM2, dont
l'histoire-géographie (`P1230`) et les langues (`P1241`) ; le memory au CM2, dont les paires viennent d'un contenu déjà
servi au CM2 (M3i) ; toute mécanique neuve ; `P1231`, `P1240`, `P1251`, `P1311`. `P1102` n'a pas de story : au prochain
dépassement, `lea-dev` recopie le message dans la fiche.

Le choix des matières et des lignes est un arbitrage de `camille-po` : les mathématiques débloquent `P1173` et la droite,
le français ouvre une deuxième matière.

### Ordre et répartition

| Étape | Travail | Qui | Dépend de | Problèmes |
|---|---|---|---|---|
| 1 | Faisabilité | `theo-archi` | | `P1490` à `P1499` |
| 2 | S7-2, critères préalables | `nadia-prof` | | `P1400` à `P1409` |
| 3 | S7-3, `P1173` F1 et F2 | `marc-dev` (ADR : `theo-archi`) | S7-2 | `P1410` à `P1419` |
| 3 | S7-4, nombres CM2 | `marc-dev` | S7-2 | `P1420` à `P1429` |
| 3 | S7-8, le million | `marc-dev` | S7-2 | `P1460` à `P1469` |
| 3 | S7-6, calcul CM2 | `lea-dev` | S7-2 | `P1440` à `P1449` |
| 4 | S7-5, droite CM2 | `lea-dev` | S7-3 | `P1430` à `P1439` |
| 5 | S7-7, français CM2 | `lea-dev` | S7-5 rendue, moins de 1,4 million de tokens | `P1450` à `P1459` |
| 6 | Relecture des textes | `relecteur-pedagogique` | par story | celle de la story |
| 6 | Verdicts texte puis écran | `nadia-prof` | relecture | celle de la story |
| 7 | Tests d'acceptation | `yanis-qa` | fusions | `P1480` à `P1489` |
| 8 | S7-9, matrice | `camille-po` | verdicts, CI verte | `P1470` à `P1479` |

S7-1 est livrée.

**Repli** si le sprint approche 2 millions de tokens générés : S7-7, puis S7-6, puis S7-8 passent au sprint suivant. Un
lot commencé se termine ou sort entier : aucun paquet sans verdict au catalogue. `sofia-sm` relève les tokens à chaque
lot rendu et ne lance pas un lot du repli au-delà de 1,4 million.

Taille visée : une trentaine de paquets. Repère : le sprint 3 a livré 26 paquets neufs et de la mécanique pour
1 309 751 tokens.

### Faisabilité

Mesures du 2027-01-01 sur `c181d394`, dans une copie jetable : 18 paquets CM2 fictifs joués par `ControleDesItemsTest`,
les deux refus de `P1173` levés. Un contenu réel n'est vérifié que par son propre passage en CI.

| Code | Constat | Conséquence |
|---|---|---|
| T-1 | Tiennent aux trois fenêtres : 11 graduations de 0 à 2 par 1/5, de 0 à 5 par 1/2, de 2,3 à 2,4 par 0,01, de 12,34 à 12,35 par 0,001 | ni gabarit ni style à changer pour S7-3 |
| T-2 | 11 graduations et un repère de 10 caractères (« 10 000 000 ») : colonnes de 47 px, refusées. Tiennent : 10 graduations avec « 100 000 000 » | au-delà de 9 caractères, 10 graduations au plus |
| T-3 | Une droite a 11 graduations et trois repères au plus (`ADR-0016`) | pas de quarts de 0 à 3 ; les centièmes couvrent un dixième, les millièmes un centième |
| T-4 | Relier un nombre à son nom en lettres : 4 paires tiennent ; 5 et 6 finissent entre 584 et 621 px en paysage pour 551 | 4 paires au plus avec ces noms. « 345 millions » et « 1 + 3/4 » tiennent à 6 |
| T-5 | Ranger 6 nombres de 9 chiffres, ou 6 décimaux de 6 caractères : tient avec une consigne d'une ligne en paysage, 563 px pour 551 avec deux | consigne d'une ligne |
| T-6 | Classer : un élément de plus de 20 caractères limite le plateau à 6 éléments (`QuestionAAssocier`), le minimum du CM2. Tiennent avec 3 et 4 catégories « complément circonstanciel de ... » | 6 éléments exactement. Ces plateaux sont exemptés du bas limite : `nadia-prof` juge le défilement |
| T-7 | Le puzzle affiche le résultat sans séparation entre les tuiles et M4g ne vise que l'orthographe | pas de puzzle de nombres en S7-4 |
| T-8 | Hors consigne et ponctuation, seule la droite rend insécable l'espace des milliers | U+00A0 dans les YAML des autres mécaniques, comme au CM1 |

Non mesurés : les grands nombres au choix, le puzzle et la remise en ordre de phrases en français, l'écran de fin, Safari.

**CI.** Le run de `6b9b4eb9` dure 24 min, dont 10 pour `ControleDesItemsTest`, avec 174 jeux servis. Trente de plus : 4 min
de plus si toute la durée suit le nombre de jeux. `ci.yml` ne fixe pas de délai. Un plateau à relier de 6 paires se mesure
dans 5 040 ordres : 57 s en local pour un paquet de 3 plateaux, 21 s à 4 paires. `P1102` est intermittent et sa cause n'est
pas établie : plus de navigations l'exposent davantage. Un run rouge de ce seul fait est relancé, après copie du message.

**Fusions**, une à la fois, dans cet ordre : S7-8, S7-3, S7-4, S7-5, S7-6. S7-6, écrite avant S7-5, attend sa fusion. S7-7 ne partage aucune ligne de la matrice et se
fusionne dès qu'elle est prête. S7-5 suit S7-4 : elles citent toutes deux `MAT-CM2-02`, `-05` et `-10`.

- Une fusion porte ensemble le YAML, son jeu en fin de `catalogue.yaml`, sa ligne dans `paquets.md` avec le verdict, et la
  colonne des paquets de `matrice.md`. Sinon `comparer-contenu.py` ou `totaux-couverture.py` échoue (`P1490`).
- `paquets.md` a une section par story.
- Avant d'être fusionnée, la branche intègre `round-three` : au conflit, les deux ajouts restent. Les deux outils sont
  relancés sur le résultat.

### Critères communs aux stories de contenu (S7-4 à S7-7)

| Critère | Vérification | Par, sortie attendue |
|---|---|---|
| C-1. Chaque ligne de la story a au moins un paquet CM2 servi qui la cite | `python squad/outils/camille-po/totaux-couverture.py` | `camille-po` : code 0, aucune ligne de la story sans paquet |
| C-2. Le paquet exerce ce que la ligne CM2 ajoute au CM1 (NV6) ; chaque part servable de l'intitulé a au moins un item | lecture du YAML, ligne par ligne | `nadia-prof` : verdict par paquet dans `squad/conformite/<paquet>.md`, avec les parts non servies |
| C-3. Un paquet n'entre au catalogue qu'après un verdict VALIDE ou VALIDE SOUS RESERVE, inscrit dans `paquets.md` | `python squad/outils/marc-dev/comparer-contenu.py` en CI | propriétaire de la story : lien du run vert |
| C-4. Les textes sont relus avant le verdict | relecture des YAML du lot | `relecteur-pedagogique` : liste des écarts, ou « aucun » |
| C-5. Bornes de plateau et consigne du CM2 (section 12) | tests génériques au chargement, en CI, sans test par paquet | propriétaire : run vert |
| C-6. Aux fenêtres d'`ADR-0009`, aucun item coupé ni superposé | `ControleDesItemsTest` | propriétaire : run vert |
| C-7. Écran jugé pour chaque couple mécanique et type d'item joué pour la première fois au CM2 ; vies jouées sur le premier jeu CM2 (R12) | partie jouée avec erreurs jusqu'à la fin | `nadia-prof` : verdict dans `squad/conformite/ecran-<mecanique>.md` |
| C-8. Des paquets CM2 du sprint, la moitié au plus est dans la famille « choisir » | `parts-familles.py` au catalogue final | `camille-po` : la ligne CM2 de la sortie |

### S7-2 - Critères préalables des premiers jeux CM2

En tant qu'élève de CM2, je veux que la règle de mes jeux soit fixée avant leur écriture. **Lignes** : `MAT-CM2-01` à
`-19`, `FRA-CM2` de S7-7, `MAT-CM1-01`. **Mécanique** : aucune.

| Critère | Vérification | Par, sortie attendue |
|---|---|---|
| Lecture de `MAT-CM2-04`, `-05`, `-09` et `-10` à la droite : bouts d'une droite en fractions supérieures à 1, part des nombres au-delà de 1, centièmes, millièmes, fractions à pas entier ou non, fraction décimale sur une droite à pas décimal (37/100 entre 0,3 et 0,4), dans les limites T-2 et T-3 | une règle chiffrée par cas, avec une droite acceptée et une refusée | `nadia-prof` : section neuve de `criteres-prealables.md` ; `marc-dev` confirme que chaque règle se teste |
| Ce qu'elle acceptera pour S7-4 à S7-7, et pour le remplacement des items de S7-8 | section commitée avant le premier commit de contenu | `camille-po` : ordre des commits par `git log` |

### S7-3 - `P1173` F1 et F2

En tant qu'élève de CM2, je veux placer des fractions supérieures à 1 et des centièmes sur une droite. **Lignes** :
`MAT-CM2-05`, `MAT-CM2-10`. **Mécanique** : droite graduée, sans niveau ni matière en dur hors des bornes.

`theo-archi` écrit un ADR court après S7-2 : `ADR-0016` impose à toute droite en fractions d'aller de 0 à 1. Le nouvel ADR
remplace cette règle au CM2 et arrive dans le commit du code et de ses tests. Le schéma des paquets ne change pas.

| Critère | Vérification | Par, sortie attendue |
|---|---|---|
| Chaque règle de S7-2 sur les droites : valeur limite acceptée et première refusée au CM2 (NV2, NV5), refus qui nomme le CM2 (NV4) | tests de `Paquet` et de `CatalogueYamlTest` | `marc-dev` : run vert |
| Le tiers de M7q compare le dénominateur au nombre de parts de l'unité, pas de la droite (`P1491`) | test : trois droites de 0 à 2, en quarts, en tiers et en cinquièmes, où chacune ne place que son dénominateur, sont refusées | `marc-dev` : run vert |
| Les bornes du CP et du CM1 ne changent pas | leurs tests inchangés ; paquets de droite servis inchangés par la branche de S7-3 | `yanis-qa` : diff des tests et des YAML de droite de `s07-droite-regles` |
| Une droite limite de chaque forme neuve tient aux fenêtres d'`ADR-0009` | contrôle d'écran sur un paquet fictif | `marc-dev` : run vert |
| `P1173` résolu | fiche mise à jour avec le run | `marc-dev` |

### S7-4 - Nombres du CM2

En tant qu'élève de CM2, je veux jouer avec les grands nombres, les fractions et les décimaux. **Lignes** :
`MAT-CM2-01` à `-10`, hors droite graduée. **Mécaniques** : choix, relier, classer, ranger, selon la rubrique
« Atteignable » de chaque ligne, sans puzzle (T-7). Critères C-1 à C-8. `MAT-CM2-01` et `-02` exercent le million.

### S7-5 - Droite graduée du CM2

En tant qu'élève de CM2, je veux situer des nombres sur une droite. **Lignes** : `MAT-CM2-02`, `-05`, `-10`.
**Mécanique** : droite graduée. Un paquet par ligne. Critères C-1 à C-7, et :

| Critère | Vérification | Par, sortie attendue |
|---|---|---|
| `-05` place des fractions supérieures à 1, `-10` des centièmes, selon S7-2 | lecture du YAML et chargement en CI | `nadia-prof` : verdict ; `lea-dev` : run vert |

### S7-6 - Calcul et opérations du CM2

En tant qu'élève de CM2, je veux m'entraîner au calcul. **Lignes** : `MAT-CM2-11` à `-19`. **Mécaniques** : choix,
relier. Critères C-1 à C-8. `-18` et `-19` vérifient le résultat, pas la technique posée.

### S7-7 - Grammaire, conjugaison et vocabulaire du CM2

En tant qu'élève de CM2, je veux travailler la phrase, les accords, les temps et les mots. **Lignes** : `FRA-CM2-18`,
`-19`, `-23`, `-24`, `-25`, `-27`, `-28`, `-30`, `-31`, `-32`, `-33`, `-34`. **Mécaniques** : choix, relier, classer,
ranger, puzzle, selon la rubrique « Atteignable ». Critères C-1 à C-8.

### S7-8 - Le million sort du CM1

En tant qu'élève de CM1, je veux des nombres de mon programme, jusqu'à 999 999. **Lignes** : `MAT-CM1-01` (`P1175`,
`P1210`) ; `SCI-CM1-17` (`P1500`, `P1404`). **Mécaniques** : choix, ranger, droite graduée, inchangées.

| Critère | Vérification | Par, sortie attendue |
|---|---|---|
| Les items « un million » à écrire et à lire, la comparaison à 1 000 000, le plateau 4 et la première droite des trois paquets sont remplacés, et eux seuls | diff des trois YAML | `yanis-qa` : diff ; aucun `1 000 000` ni « million » dans les paquets `cm1-grands-nombres*` et `cm1-droite-entiers` |
| `competence` des trois paquets ne dit plus « jusqu'au million » | lecture des trois YAML | `yanis-qa` : même relevé |
| `comparer-contenu.py` admet les écarts de `cm1-grands-nombres`, `competence` comprise, ceux de `cm1-sciences-chaine-alimentaire` au critère ci-dessous, et aucun autre. Les deux autres paquets, neufs, ne sont pas comparés à round-two : le diff de `yanis-qa` en tient lieu (`P1490`) | code 0 et test sur cas fautif | `marc-dev` : run vert |
| Items rejugés, sans item coupé aux trois fenêtres | verdict et `ControleDesItemsTest` | `nadia-prof` : trois fiches ; `marc-dev` : run vert |
| `cm1-sciences-chaine-alimentaire` : les textes F1 à F4 (`P1500` : indices des items 2, 4 et 9, distracteurs de l'item 9) et ceux de l'item 10 (`P1404` : indice et distracteurs) sont servis mot pour mot, tels que la section 15 de `criteres-prealables.md` les donne. Aucun autre champ ne change | diff du YAML ; `comparer-contenu.py`, qui lit le tableau de la section 15 après celui de la section 14, et son test sur cas fautif | `yanis-qa` : diff de six champs ; `marc-dev` : code 0 et run vert |
| Les items 2, 4, 9 et 10 sont rejugés, sans proposition ni indice coupé aux trois fenêtres | partie jouée avec erreurs ; `ControleDesItemsTest` | `nadia-prof` : verdict dans `conformite/cm1-sciences-chaine-alimentaire.md` ; `marc-dev` : run vert |

### S7-9 - Matrice du CM2

En tant que PO, je veux la couverture CM2 comptée. **Lignes** : celles des stories livrées. **Mécanique** : aucune.

| Critère | Vérification | Par, sortie attendue |
|---|---|---|
| `paquets.md` et `matrice.md` portent les paquets CM2, inscrits à chaque fusion ; `camille-po` y met les statuts de couverture ; une ligne « couverte » exerce toute sa part servable (G8) et cite un run vert et un verdict | `totaux-couverture.py` au code 0 | `camille-po` : sortie et lien du run |
| `jeux-a-revoir.md` ne liste plus les trois paquets du million ; `P1175` et `P1210` résolus | lecture | `yanis-qa` : les deux fiches et la liste |
| Le CM2 apparaît après le CM1 dans les parcours par classe et par matière | test d'acceptation sur le catalogue servi | `yanis-qa` : run vert |
| CI verte de la tête finale de `round-three` | run GitHub | `sofia-sm` : lien dans `s07.md` |

### S7-1 - Aucune réponse juste comptée fausse sur la chaîne alimentaire

Décision de l'utilisatrice du 2027-01-01 : juste après la clôture du sprint 6 (`P1220`). Périmètre étendu aux items
1, 2, 3, 4, 5 et 9, décision de l'utilisatrice : « oui, corrige les six ».

En tant qu'élève de CM1, je veux qu'aucune réponse juste ne soit comptée fausse. **Ligne** : `SCI-CM1-17`.
**Mécanique** : question à choix, inchangée.

| Critère | Vérification |
|---|---|
| Items 1, 2, 3, 4, 5 et 9 de `cm1-sciences-chaine-alimentaire` : seuls les distracteurs en cause changent, selon la section 14 de `criteres-prealables.md` | diff du YAML |
| `comparer-contenu.py` admet ces six écarts de plus avec round-two, et aucun autre (outil de `marc-dev`) | code 0 et test sur cas fautif |
| Aucune proposition n'est coupée ni superposée aux trois fenêtres | `ControleDesItemsTest` sur ce paquet |
| Les items sont rejugés | verdict de `nadia-prof` dans `squad/conformite/cm1-sciences-chaine-alimentaire.md` |
| CI verte | lien du run |

## Sprint 8

**Objectif** : 28 lignes neuves du CP et du CM1 en mathématiques et en français servies et « couvertes » (`DEC-0010`),
les dettes dues au sprint 8 soldées, sprint clos avant 15 h le 2027-01-02.

Aujourd'hui (`totaux-couverture.py`) : 12 lignes couvertes au CP sur 106 atteignables, 16 au CM1 sur 168. Objectif : 26 et
30. Aucune mécanique neuve, aucune image neuve.

### Stories

| Story | Lignes | Paquets, mécaniques | Propriétaire proposé | Problèmes |
|---|---|---|---|---|
| S8-1, un paquet neuf ne rougit plus la CI (`P1505`, A2) | aucune | aucune | `theo-archi` | `P1600` à `P1609` |
| S8-2, dettes : `P1443` et `P1450`, `P1402` et `P1423`, `P1504` | `MAT-CM2-03`, `-13` | aucune | `lea-dev`, `nadia-prof`, `relecteur-pedagogique` | `P1610` à `P1619` |
| S8-3, nombres et calcul du CP | `MAT-CP-12`, `-13`, `-15`, `-18`, `-19`, `-20`, `-21` | 7, ci-dessous | `marc-dev` | `P1620` à `P1629` |
| S8-4, nombres et calcul du CM1 | `MAT-CM1-14`, `-15`, `-21`, `-22`, `-26`, `-32`, `-33` | 7 | `marc-dev` | `P1630` à `P1639` |
| S8-5, français du CP | `FRA-CP-29`, `-31`, `-32`, `-33`, `-35`, `-36`, `-39` | 7 | `lea-dev` | `P1640` à `P1649` |
| S8-6, français du CM1 | `FRA-CM1-25`, `-27`, `-29`, `-31`, `-34`, `-40`, `-41` | 7 | `lea-dev` | `P1650` à `P1659` |
| S8-7, matrice | celles des stories livrées | aucune | `camille-po` | `P1660` à `P1669` |

`theo-archi` en faisabilité : `P1670` à `P1679`. `nadia-prof` en critères : `P1680` à `P1689`. `yanis-qa` : `P1690` à
`P1699`. `sofia-sm` : `P1700` à `P1709`.

Un paquet par ligne. Le memory n'en fait pas partie : ses paires viennent d'un contenu déjà servi au même niveau (M3i).

| Ligne | Mécanique (famille) | Ce que le paquet fait faire |
|---|---|---|
| `MAT-CP-12` | saisie (écrire) | suites de 1 en 1, 2 en 2, 10 en 10, et à rebours |
| `MAT-CP-13` | choix (choisir) | rang dans une file, « premier » à « vingtième », nombre d'éléments avant |
| `MAT-CP-15` | choix (choisir) | signe ou calcul qui convient, avec « + », « - », « = » |
| `MAT-CP-18` | relier (classer) | calcul et résultat, ajouter ou soustraire 10 à 90 |
| `MAT-CP-19` | relier (classer) | nombre et double, nombre pair et moitié |
| `MAT-CP-20` | saisie (écrire) | somme écrite par l'enfant, jusqu'à cent |
| `MAT-CP-21` | choix (choisir) | problèmes en deux étapes, nombres jusqu'à 30 |
| `MAT-CM1-14` | classer (classer) | multiples de 2, de 5, de 10 ; multiple ou diviseur |
| `MAT-CM1-15` | relier (classer) | fraction supérieure à 1 et somme, dans les deux sens ; encadrement |
| `MAT-CM1-21` | relier (classer) | fraction usuelle et écriture décimale |
| `MAT-CM1-22` | relier (classer) | décimal multiplié ou divisé par 10 |
| `MAT-CM1-26` | choix (choisir) | calcul avec parenthèses |
| `MAT-CM1-32` | saisie (écrire) | résultat d'un programme de calcul |
| `MAT-CM1-33` | choix (choisir) | règle d'une suite et terme suivant |
| `FRA-CP-29` | ranger (ordonner) | mots dans l'ordre alphabétique |
| `FRA-CP-31` | relier (classer) | synonymes et contraires |
| `FRA-CP-32` | classer (classer) | mots selon leur accent, accents nommés |
| `FRA-CP-33` | puzzle (composer) | mots avec c, g, s, et m devant m, b, p |
| `FRA-CP-35` | classer (classer) | déclarative, interrogative, impérative ; formes négative et exclamative |
| `FRA-CP-36` | classer (classer) | masculin, féminin |
| `FRA-CP-39` | relier (classer) | être et avoir au présent |
| `FRA-CM1-25` | choix (choisir) | sens d'un mot polysémique dans une phrase |
| `FRA-CM1-27` | relier (classer) | familles, préfixes, suffixes |
| `FRA-CM1-29` | choix (choisir) | types et formes de phrases |
| `FRA-CM1-31` | choix (choisir) | verbe conjugué et groupe sujet |
| `FRA-CM1-34` | classer (classer) | déterminants, conjonctions, adverbes |
| `FRA-CM1-40` | puzzle (composer) | participe passé avec être |
| `FRA-CM1-41` | choix (choisir) | passé composé à la forme négative, infinitif |

Répartition des 28 : choisir 9, classer 13, ordonner 1, composer 2, écrire 3. Au catalogue final, « choisir » passe de
67,4 à 61 % au CP et de 68,2 à 64,7 % au CM1 (plafond de 70 %, `DEC-0003`), si tous les paquets sont servis.

### Critères et vérifications

| Critère | Vérification | Par, sortie attendue |
|---|---|---|
| S8-1. Ajouter un paquet au catalogue ne fait échouer aucun test qui ne porte pas sur ce paquet : comptes non écrits en dur, ou tests à lancer listés dans `squad/README.md` | paquet fictif ajouté puis retiré, tests de `bootstrap` ; fusionné avant le premier commit de contenu | `theo-archi` : sortie des tests, `P1505` résolu ; `sofia-sm` : ordre des commits |
| S8-2. À la fin de partie, aucun deux-points après un calcul ni après un point ; le séparateur est choisi par `nadia-prof` | `associer.html`, partie jouée sur `cm2-double-moitie-associer` et `cm2-mots-sens-associer` | `lea-dev` : test d'écran vert ; `nadia-prof` : verdict dans `ecran-associer.md` |
| S8-2. Les intitulés de `MAT-CM2-03` et `-13` suivent le texte cité, dans `competences-cm2.md` et `matrice.md` | diff ; `totaux-couverture.py` | `nadia-prof` : `P1402` et `P1423` résolus ; `camille-po` : statut de `-13` |
| S8-2. Les items changés par `c06df2dc` sont relus | relecture | `relecteur-pedagogique` : liste des écarts, ou « aucun » ; `P1504` résolu |
| K-1. `nadia-prof` écrit ce qu'elle acceptera pour les 28 lignes avant le code : parts servables de chaque ligne et leur item | section neuve de `criteres-prealables.md`, commitée avant le contenu | `camille-po` : `git log` |
| K-2. Chaque ligne a au moins un paquet servi qui la cite | `python squad/outils/camille-po/totaux-couverture.py` | `camille-po` : code 0, aucune ligne livrée sans paquet |
| K-3. Chaque part servable de l'intitulé a au moins un item ; la part non servie est nommée (G8) | lecture du YAML | `nadia-prof` : verdict par paquet dans `conformite/<paquet>.md` |
| K-4. Textes relus avant le verdict, pour S8-3 à S8-6 | YAML du lot | `relecteur-pedagogique` : liste des écarts, ou « aucun » |
| K-5. Verdict VALIDE ou VALIDE SOUS RESERVE avant le catalogue | `comparer-contenu.py` en CI | propriétaire : run vert |
| K-6. Aux fenêtres d'`ADR-0009`, aucun item coupé ni superposé ; écran jugé pour tout couple mécanique et type d'item joué pour la première fois à ce niveau | `ControleDesItemsTest` ; partie jouée avec erreurs | propriétaire : run vert ; `nadia-prof` : `ecran-<mecanique>.md` |
| S8-7. Une ligne « couverte » cite un run vert et un verdict | `totaux-couverture.py`, `parts-familles.py` | `camille-po` : les deux sorties au code 0 et le lien du run |
| Les critères des stories livrées sont éprouvés, dont S8-1 et S8-2 | tests d'acceptation, après la matrice (A3) | `yanis-qa` : un résultat par critère |
| Done technique | CI de la tête finale de `round-three` | `sofia-sm` : lien dans `s08.md` |

### Ordre de repli

Lots, dans l'ordre de priorité : S8-3, S8-5, S8-4, S8-6. Sortent dans l'ordre S8-6, puis S8-4, puis S8-5. Un lot commencé
se termine ou sort entier. S8-1 et S8-2 restent.

| Heure du 2027-01-02, visée | Jalon | Si le jalon est manqué |
|---|---|---|
| 11 h 00 | faisabilité, critères préalables et S8-1 fusionnés | S8-6 n'est pas lancée |
| 12 h 15 | S8-3 et S8-5 fusionnées et poussées | S8-4 n'est pas lancée |
| 13 h 00 | dernière fusion de contenu, poussée | un lot sans verdict sort |
| 14 h 00 | matrice poussée, run du contenu vert | plus aucune correction hors CI rouge |

Deux runs de CI sont à la suite à la fin (contenu, puis tête finale), de 30 à 40 min chacun. Le repli vaut aussi à
1,4 million de tokens générés ; le sprint s'arrête à 2 millions.

### Hors périmètre

Les lignes CM2 restantes, dont `P1401` et `P1422` (`DEC-0010`) ; les lignes « en cours » du CP et du CM1 ; les lignes
qui demandent une image neuve ou un texte à comprendre ; le memory ; toute mécanique neuve ; `jeux-a-revoir.md` ;
`P1102`, `P1230`, `P1240`, `P1270`, `P1271`, `P1403`, `P1430`.

### Points de faisabilité pour `theo-archi`

| Code | Question |
|---|---|
| F1 | La saisie accepte-t-elle une réponse numérique au CP et au CM1 (`MAT-CP-20`, `MAT-CM1-32`), avec quel clavier ? |
| F2 | Ranger tient-il pour des mots (`FRA-CP-29`) et pour une phrase négative en étiquettes (`FRA-CM1-41`) ? |
| F3 | Classer et relier : bornes de plateau du CP et du CM1, longueur des libellés (`FRA-CP-35`, `FRA-CM1-27`, `-29`, `-34`) |
| F4 | Puzzle : un participe passé accordé (`FRA-CM1-40`) et des mots avec c, g, s (`FRA-CP-33`) ont-ils un seul assemblage accepté ? |
| F5 | Quels tests figent un compte (`P1505`), et que faut-il changer ? |
| F6 | Durée d'un run avec 242 jeux servis au lieu de 214 ; les deux runs de fin tiennent-ils avant 15 h ? |

### Faisabilité

Par `theo-archi`, le 2027-01-02. `Paquet.java` et `QuestionA*.java` sont dans `domain`. Les mécaniques sont celles de la
section 16 de `criteres-prealables.md`. Les longueurs servies sont le maximum relevé dans les YAML servis à `c76ffeaa`.

| Code | Réponse | Preuve |
|---|---|---|
| F1 | **Oui au CP. Oui au CM1 depuis `P1681`, pour un nombre seulement.** Clavier numérique si toutes les `formeDeReference` du paquet ne sont que des chiffres : écrire « 1000 », pas « 1 000 », qui est refusé au CM1. L'enfant peut taper l'espace. Ni virgule ni signe | `Paquet.java:50-57` ; `QuestionASaisir.java`, méthodes `clavierNumerique` et `normaliser` ; `saisie.html:54` |
| F2 | **Mots : oui**, type `rangement`, 3 à 5 éléments différents au CP, `debut` et `fin` obligatoires, pas d'élément en trop. **Phrase négative : oui** pour la négation, 4 à 7 étiquettes au CM1 dont une en trop au plus, mais sans énoncé : l'infinitif ne se demande pas. `FRA-CM1-41` passe en choix (`P1680`) | `Paquet.java:74-77` ; `LecturePlateaux.java`, méthodes `rangement` et `phrase` ; déjà servi : `cm2-negation-temps-composes-glisser` |
| F3 | **Oui, dans les bornes ci-dessous.** Trois types et deux formes font 5 catégories : des plateaux séparés | `Paquet.java:61-65`, `QuestionAAssocier.java:52-54` |
| F4 | **Oui, un seul assemblage est accepté** : la suite des textes doit être celle du YAML. Le code ne voit pas un second assemblage juste en français : c'est à la relecture (M4g) | `Suite.java`, méthode `juste` |
| F5 | `AcceptationTest` (droites et mots en images), `AccueilTest` (niveaux et matières du CM2), `TexteATrouTest` (jeux à trou). Corrigés | `P1505` |
| F6 | **37 à 46 min par run à 242 jeux**, estimés en proportion des 32,5 et 40,2 min mesurés à 214 jeux. Poussées à 13 h 00 et 14 h 00 au plus tard, les deux runs finissent vers 13 h 46 et 14 h 46. Un run rouge à la fin ne laisse pas le temps d'un autre avant 15 h | runs 53237689974 et 53231756129 ; `ControleDesItemsTest` prend 1 104 s sur 1 934 dans le premier |

Bornes de F3. Un élément a 20 caractères au plus ; avec un élément de 21 à 60, le plateau a 6 éléments au plus.

| Plateau | CP | CM1 |
|---|---|---|
| Classer | 2 ou 3 catégories, 4 à 6 éléments | 2 à 4 catégories, 6 à 8 éléments, donc 6 avec des phrases |
| Relier | 2 à 4 paires, plus une cible en trop | 2 à 6 paires, plus une cible en trop |
| Nom de catégorie le plus long servi | 18 caractères à 3 catégories, 22 à 2 | 26 à 4 catégories (28 au CM2) |
| Cible la plus longue servie | 2 caractères | 17 à 5 paires |

Le code ne borne ni un nom de catégorie ni une cible : au-delà de ces longueurs, `ControleDesItemsTest` décide. Un plateau
sans phrase, œuvre ni support doit tenir en entier au-dessus de 551 px en paysage.

Puzzle (F4) :

- CP : 2 à 5 tuiles, celle en trop comprise, une au plus. Le mot est donné par une image ou `texteAVoixHaute`.
- CM1 : un énoncé, 3 à 8 emplacements, 1 ou 2 tuiles en trop. Une tuile en trop n'a pas le texte d'une tuile à placer.
- Le chargement refuse un énoncé, un indice ou une consigne qui écrit le mot, **accents ignorés** : « arrive » est refusé
  quand le mot est « arrivé ». L'infinitif passe.

Tests à lancer pour un paquet neuf, en plus du contrôle d'écran de ses items (`squad/README.md`) :

- `PonctuationTest`, `JeuxJouablesTest` et `AccueilTest`, toujours. `JeuxJouablesTest` refuse au CP un paquet qui écrit un mot
  à lire de `mot-image`, comme « cabane » : changer le mot du paquet neuf.
- `ControleDesItemsTest#lesPlateauxVidesTiennentSansDefiler`, pour classer et relier.
- `ControleDesItemsTest#lesPlacesDUneSuiteOntLaMemeTailleEtLePlateauVideTient`, pour ranger et puzzle.
- `ControleDesItemsTest#lesQuestionsSansSupportTiennentSansDefiler`, pour un choix.

## Sprint 9

**Objectif** : 28 lignes neuves de plus au CP et au CM1, en mathématiques et en français, servies et « couvertes »
(`DEC-0010`). Les lignes « en cours » attendent la fin des lignes neuves.

Les 28 lignes du sprint 8 sont prises. Si elles sont toutes couvertes, le CP est à 26 sur 106 atteignables et le CM1 à
30 sur 168. Objectif : 36 et 48. Aucune mécanique neuve, aucune image neuve, aucun texte à comprendre.

Le sprint s'ouvre si le sprint 8 est clos avant 16 h le 2027-01-02, et se clôt à 18 h au plus tard. Aucune question
n'attend l'utilisatrice : un contenu qui en dépendrait est adapté, ou la part est nommée non servie.

### Stories

Un paquet par ligne, sans memory. En tant qu'élève, je veux m'exercer sur une compétence de mon niveau qui n'a pas encore
de jeu.

| Story | Lignes | Propriétaire proposé | Problèmes |
|---|---|---|---|
| S9-1, français du CP | `FRA-CP-13`, `-27`, `-28`, `-30`, `-34`, `-37`, `-38` | `lea-dev` | `P1710` à `P1719` |
| S9-2, nombres et calcul du CM1 | `MAT-CM1-13`, `-16`, `-17`, `-18`, `-19`, `-23`, `-24` | `marc-dev` | `P1720` à `P1729` |
| S9-3, grammaire du CM1 | `FRA-CM1-30`, `-32`, `-35`, `-36`, `-38`, `-39`, `-42` | `lea-dev` | `P1730` à `P1739` |
| S9-4, problèmes et mesures | `MAT-CP-14`, `-17`, `-23`, `MAT-CM1-28`, `-29`, `-31`, `-50` | `marc-dev` | `P1740` à `P1749` |
| S9-5, matrice | celles des stories livrées | `camille-po` | `P1750` à `P1759` |

`nadia-prof` en critères : `P1760` à `P1769`. `theo-archi` : `P1770` à `P1779`. `yanis-qa` : `P1780` à `P1789`.
`sofia-sm` : `P1790` à `P1799`.

Les mécaniques suivent la « Faisabilité » du sprint 8. `nadia-prof` peut les changer dans ses critères préalables, pour
une mécanique de la même liste.

| Ligne | Mécanique (famille) | Ce que le paquet fait faire | Part non servie |
|---|---|---|---|
| `FRA-CP-13` | choix (choisir) | lettre finale muette trouvée avec un mot de la même famille | la lecture à voix haute |
| `FRA-CP-27` | choix (choisir) | phrase qui convient à la personne à qui l'on parle | |
| `FRA-CP-28` | choix (choisir) | sens propre ou figuré d'un mot dans une phrase courte | |
| `FRA-CP-30` | classer (classer) | mots par thème, classe, famille ou forme, un plateau par critère | la justification |
| `FRA-CP-34` | choix (choisir) | phrase qui a sa majuscule, son point et un sens | |
| `FRA-CP-37` | choix (choisir) | groupe nominal et verbe bien accordés | |
| `FRA-CP-38` | relier (classer) | sujet et forme verbale fréquente | |
| `MAT-CM1-13` | choix (choisir) | comparer et convertir unités, dizaines, centaines, milliers | construire une collection |
| `MAT-CM1-16` | choix (choisir) | somme et différence de fractions de même dénominateur, ou multiple | |
| `MAT-CM1-17` | saisie (écrire) | un tiers de 12 billes, un quart de 100 mètres | |
| `MAT-CM1-18` | relier (classer) | fraction décimale, nombre décimal, écriture en lettres | |
| `MAT-CM1-19` | choix (choisir) | partie entière, arrondi, décomposition | |
| `MAT-CM1-23` | choix (choisir) | calcul mental sur un décimal, ajouter 8, 9, 19, 39 | |
| `MAT-CM1-24` | saisie (écrire) | multiplier par 4, 5, 8, distributivité | |
| `FRA-CM1-30` | choix (choisir) | reconnaître une tournure interrogative et passer à une autre | l'intonation |
| `FRA-CM1-32` | choix (choisir) | complément d'objet direct, indirect ou circonstanciel, par manipulation | |
| `FRA-CM1-35` | choix (choisir) | pronom sujet ou complément, et pronom qui remplace un groupe nominal | |
| `FRA-CM1-36` | classer (classer) | déterminant, nom noyau, épithète | |
| `FRA-CM1-38` | choix (choisir) | groupe nominal transformé en genre et en nombre | la justification rédigée |
| `FRA-CM1-39` | classer (classer) | même mot, nom ou verbe selon la phrase | |
| `FRA-CM1-42` | classer (classer) | marque de temps, marque de personne, radical | |
| `MAT-CP-14` | choix (choisir) | élément qui occupe un rang dans une suite écrite | |
| `MAT-CP-17` | saisie (écrire) | problèmes multiplicatifs en une étape, jusqu'à 30 | |
| `MAT-CP-23` | choix (choisir) | mètre, centimètre, longueurs de référence | |
| `MAT-CM1-28` | saisie (écrire) | problèmes « parties-tout » et « comparaison » | |
| `MAT-CM1-29` | choix (choisir) | problèmes multiplicatifs et de comparaison | |
| `MAT-CM1-31` | saisie (écrire) | égalité à trous, nombre inconnu écrit par une lettre, problèmes algébriques | |
| `MAT-CM1-50` | choix (choisir) | reconnaître la proportionnalité et résoudre | |

Répartition des 28 : choisir 17, classer 6, écrire 5. Au catalogue final, « choisir » est à 61,8 % au CP (68 sur 110) et à
63,3 % au CM1 (76 sur 120), sous le plafond de 70 % (`DEC-0003`), si les deux sprints sont servis en entier.

La saisie ne prend qu'un nombre en chiffres, sans virgule ni signe (F1 du sprint 8).

### Critères et vérifications

K-1 à K-6, S8-7, les critères éprouvés et le Done technique du sprint 8 valent ici, sur les lignes et les lots du
sprint 9. S'ajoutent :

| Critère | Vérification | Par, sortie attendue |
|---|---|---|
| K-7. Aucune ligne du sprint 9 n'est une ligne du sprint 8 ni une ligne déjà couverte | colonne des paquets de `matrice.md` avant inscription | `camille-po` : aucune ligne en double |
| K-8. Aucun énoncé ne demande de regarder un dessin ou de lire un texte de plus de deux phrases | lecture du YAML | `relecteur-pedagogique` : liste des écarts, ou « aucun » |
| K-9. Une réponse de saisie est un nombre en chiffres | chargement du paquet, `JeuxJouablesTest` | propriétaire : test vert |

### Réserve

Une ligne jugée non servable par `nadia-prof` est remplacée avant le code, au même niveau : `MAT-CM1-25` (choix),
`MAT-CM1-48` (classer), `MAT-CM1-49` (choix), `FRA-CM1-26` (choix), `FRA-CM1-37` (classer). Au CP, la ligne sort sans
remplacement.

### Ordre de repli

Lots, dans l'ordre de priorité : S9-1, S9-2, S9-3, S9-4. Sortent dans l'ordre S9-4, puis S9-3, puis S9-2. Un lot commencé
se termine ou sort entier. Trois lots sont lancés ; S9-4 ne l'est que si le premier jalon est tenu.

| Heure du 2027-01-02, visée | Jalon | Si le jalon est manqué |
|---|---|---|
| 14 h 30 | critères préalables fusionnés | S9-4 n'est pas lancée |
| 15 h 15 | S9-1 et S9-2 fusionnées et poussées | S9-3 n'est pas lancée |
| 16 h 00 | dernière fusion de contenu, poussée | un lot sans verdict sort |
| 17 h 00 | matrice poussée, run du contenu vert | plus aucune correction hors CI rouge |

Un run avec 270 jeux est estimé à 41 à 51 min, en proportion de F6. Le repli vaut aussi à 1,4 million de tokens générés ;
le sprint s'arrête à 2 millions.

### Hors périmètre

Les lignes CM2 ; les lignes « en cours » du CP et du CM1 ; les lignes qui demandent une image neuve, un dessin ou un texte à
comprendre ; le memory ; la droite graduée, que la faisabilité du sprint 8 n'a pas examinée ; toute mécanique neuve ;
`jeux-a-revoir.md`.

## Sprint 10

**Objectif** : 28 lignes neuves de plus au CP et au CM1 servies et « couvertes » (`DEC-0010`), dans toutes les matières.
Les lignes des sprints 8 et 9 sont prises. Si elles sont toutes couvertes, le CP passe de 36 à 47 sur 106 atteignables et
le CM1 de 48 à 65 sur 168. Mécaniques existantes, aucune image neuve, aucun texte à comprendre. Les lignes neuves
servables suffisent : aucune ligne « en cours ».

Contenu fusionné au plus tard à 16 h le 2027-01-02, sprint clos avant 18 h. Aucune question n'attend l'utilisatrice : un
contenu qui en dépendrait est adapté, ou la part est nommée non servie.

### Stories

Un paquet par ligne, sans memory. En tant qu'élève, je veux m'exercer sur une compétence de mon niveau qui n'a pas encore
de jeu.

| Story | Lignes | Propriétaire proposé | Problèmes |
|---|---|---|---|
| S10-1, mathématiques et français du CM1 | `MAT-CM1-25`, `-34`, `-48`, `-49`, `FRA-CM1-26`, `-28`, `-37` | `marc-dev` | `P1810` à `P1819` |
| S10-2, questionner le monde et EMC du CP | `QLM-CP-18`, `-20`, `-22`, `-24`, `-26`, `-28`, `EMC-CP-15` | `lea-dev` | `P1820` à `P1829` |
| S10-3, EMC du CP et du CM1 | `EMC-CP-16`, `-19`, `-20`, `-21`, `EMC-CM1-13`, `-14`, `-15` | `marc-dev` | `P1830` à `P1839` |
| S10-4, sciences, musique et grammaire du CM1 | `SCI-CM1-22`, `-24`, `-27`, `-29`, `-35`, `MUS-CM1-12`, `FRA-CM1-33` | `lea-dev` | `P1840` à `P1849` |
| S10-5, matrice | celles des stories livrées | `camille-po` | `P1850` à `P1859` |

Planning : `P1800` à `P1809`. `nadia-prof` en critères : `P1860` à `P1869`. `theo-archi` : `P1870` à `P1879`. `yanis-qa` :
`P1880` à `P1889`. `sofia-sm` : `P1890` à `P1899`.

Les mécaniques suivent la « Faisabilité » du sprint 8. `nadia-prof` peut les changer dans ses critères préalables, pour
une mécanique de la même liste. « Part non servie » reprend le référentiel.

| Ligne | Mécanique (famille) | Ce que le paquet fait faire | Part non servie |
|---|---|---|---|
| `MAT-CM1-25` | choix (choisir) | ordre de grandeur d'une somme, d'une différence, d'un produit | |
| `MAT-CM1-34` | relier (classer) | objet et longueur ou masse plausible, avec son unité | |
| `MAT-CM1-48` | classer (classer) | évènement impossible, possible ou certain ; issues d'un tirage ; une chance sur deux | |
| `MAT-CM1-49` | classer (classer) | comparer des issues et des évènements, équiprobabilité comprise | |
| `FRA-CM1-26` | choix (choisir) | sens d'un mot inconnu par sa formation et sa phrase | |
| `FRA-CM1-28` | puzzle (composer) | mot fréquent composé de radical, préfixe, suffixe | |
| `FRA-CM1-37` | classer (classer) | mots variables ou invariables, critère qui varie | |
| `QLM-CP-18` | classer (classer) | être vivant et milieu de vie | la sortie, le dessin d'observation |
| `QLM-CP-20` | classer (classer) | geste qui protège ou qui abîme, seul ou à plusieurs | le geste réel |
| `QLM-CP-22` | classer (classer) | aliments par catégorie et par origine | |
| `QLM-CP-24` | classer (classer) | moments de la journée d'un personnage | l'observation de sa propre journée |
| `QLM-CP-26` | choix (choisir) | structure du calendrier, emploi du temps, date | la roue des jours dessinée |
| `QLM-CP-28` | relier (classer) | lieu de l'école ou de la commune et son usage | les repères réels de l'enfant |
| `EMC-CP-15` | classer (classer) | droit et devoir qui va avec | |
| `EMC-CP-16` | choix (choisir) | réponse au besoin dit par un personnage | le besoin de l'enfant |
| `EMC-CP-19` | classer (classer) | situation dangereuse ou sûre | le comportement réel |
| `EMC-CP-20` | classer (classer) | à soi ou à tous, et raison d'en prendre soin | le soin réel |
| `EMC-CP-21` | choix (choisir) | règle d'intimité et adulte à qui parler | la conscience de soi |
| `EMC-CM1-13` | classer (classer) | exemples de civisme en classe, en ligne, pour l'environnement | |
| `EMC-CM1-14` | choix (choisir) | ce que la dignité demande dans une situation | |
| `EMC-CM1-15` | choix (choisir) | ce que ressent un personnage et ce que l'empathie permet | l'empathie de l'enfant |
| `SCI-CM1-22` | classer (classer) | se dissout ou non ; limite lue dans des mesures écrites | l'expérience |
| `SCI-CM1-24` | classer (classer) | transparent, translucide, opaque, sur des matériaux connus | l'observation réelle |
| `SCI-CM1-27` | choix (choisir) | même espèce ou non, d'après la descendance | |
| `SCI-CM1-29` | classer (classer) | fécondation interne ou externe, ovipare ou vivipare | |
| `SCI-CM1-35` | relier (classer) | contexte et réponse à un même besoin | |
| `MUS-CM1-12` | relier (classer) | mot du vocabulaire musical et ce qu'il désigne | l'emploi sur un extrait entendu |
| `FRA-CM1-33` | choix (choisir) | dire si l'on donne la nature ou la fonction d'un mot | |

Répartition des 28 : choisir 9, classer 18, composer 1. Si les sprints 8 à 10 sont servis en entier,
« choisir » est à 58,7 % au CP (71 sur 121) et à 59,9 % au CM1 (82 sur 137), sous le plafond de 70 % (`DEC-0003`).

### Critères et vérifications

K-1 à K-6 et le Done technique du sprint 8, S8-7, K-7 et K-8 du sprint 9 valent ici, sur les lignes et les lots du
sprint 10 ; K-7 compare aussi aux lignes du sprint 9. S'ajoutent :

| Critère | Vérification | Par, sortie attendue |
|---|---|---|
| K-10. Les réserves `EMC-1`, `EMC-3`, `EMC-4` et `EMC-8` et les interdits des rubriques d'atteinte sont tenus : aucune question sur la vie, le foyer ou les repas de l'enfant | lecture du YAML contre `competences-c*.md` | `relecteur-pedagogique` : liste des écarts, ou « aucun » |
| K-11. Chaque fait de sciences, d'EMC ou de questionner le monde a sa source citée en commentaire du YAML, ou figure dans le programme cité au référentiel | lecture du YAML | `nadia-prof` : verdict par paquet |

### Ordre de repli

Lots, dans l'ordre de priorité : S10-1, S10-2, S10-3, S10-4. Sortent dans l'ordre S10-4, puis S10-3, puis S10-2. Un lot
commencé se termine ou sort entier. Trois lots sont lancés ; S10-4 ne l'est que si le premier jalon est tenu. Une ligne
refusée par `nadia-prof` aux critères préalables sort sans remplacement.

| Heure du 2027-01-02, visée | Jalon | Si le jalon est manqué |
|---|---|---|
| 13 h 45 | critères préalables fusionnés | S10-4 n'est pas lancée |
| 14 h 45 | S10-1 et S10-2 rendues et relues | S10-3, si elle n'est pas lancée, ne l'est pas |
| 15 h 30 | verdicts de S10-1 et S10-2 | un lot sans relecture sort |
| 16 h 00 | dernière fusion de contenu, poussée | un lot sans verdict sort |
| 17 h 00 | run du contenu vert, matrice poussée | plus aucune correction hors CI rouge |

Un seul run de contenu, environ 45 min ; la marge avant 18 h en admet un second. Le repli vaut aussi à 1,4 million de
tokens générés ; le sprint s'arrête à 2 millions.

Le sprint 9 a la même heure de dernière fusion : `paquets.md`, `matrice.md` et `catalogue.yaml` sont communs, au conflit
les deux ajouts restent.

### Hors périmètre

Les lignes CM2 ; les lignes « en cours » du CP et du CM1 ; les lignes qui demandent une image neuve, un dessin ou un texte à
comprendre ; l'histoire-géographie, dont les faits et les dates allongent la relecture ; le memory ; toute mécanique
neuve ; `jeux-a-revoir.md`.

## Sprints suivants

| Sprint | Contenu |
|---|---|
| 4 | Voir « Sprint 4 » |
| 5 | Voir « Sprint 5 » |
| 6 | Voir « Sprint 6 » |
| 7 | Voir « Sprint 7 » |
| 8 | Voir « Sprint 8 » |
| 9 | Voir « Sprint 9 » |
| 10 | Voir « Sprint 10 » |
| 11 et suivants | Les lignes neuves du CP et du CM1, puis les lignes CM2 restantes (`DEC-0010`) ; les jeux de `jeux-a-revoir.md` au fil des sprints (`DEC-0008`) |

### Compléter `MAT-CM2-02`, `-04`, `-05` et `-10` (`P1401`, `P1422`)

En tant qu'élève de CM2, je veux lire un nombre ou une fraction sur un dessin, afin de travailler les deux sens. **Lignes** :
`MAT-CM2-02`, `-04`, `-05`, `-10`. **Mécanique** : question à choix avec image, existante. Faisabilité des dessins à
confirmer par `theo-archi` au planning.

| Critère | Vérification |
|---|---|
| `-02`, `-05`, `-10` : un paquet par ligne montre une graduation sur une demi-droite dessinée et demande son nombre | verdict de `nadia-prof` par paquet |
| `-04` : un paquet fait passer d'un dessin à une fraction et d'une fraction à un dessin, à parts égales et unité identifiable | verdict de `nadia-prof` |
| `-05` : placer une somme comme 1 + 3/4 : servi, ou dit non servable avec son motif dans `competences-cm2.md` | lecture |
| Aux fenêtres d'`ADR-0009`, aucun item coupé ni superposé | `ControleDesItemsTest` |
| `parts-familles.py` au code 0, CI verte | sortie et lien du run |

## Questions ouvertes

| Question | Pour | Avant |
|---|---|---|
| `MAT-CM1-12` : le tiers de reconnaissance de L3 peut-il être un second paquet à choix ? Un jeu n'a qu'une mécanique | `nadia-prof` | la story de `MAT-CM1-12` |
| `MAT-CM1-12` : quelle famille de `DEC-0002` ? | `camille-po` | la story de `MAT-CM1-12` |

`theo-archi`, au planning du sprint 5 : `MAT-CM1-12` est faisable avec 6 rangs au plus (8 rangs donnent 606 px en
paysage pour une limite de 551). Elle n'est pas prévue au sprint 5.

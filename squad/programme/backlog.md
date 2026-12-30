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

La ligne sort du sprint 2 : H6 demande 5 époques ou civilisations avec au moins deux images chacune, et le
registre `oeuvres-domaine-public.yaml` en remplit 3 (Japon, Temps modernes, XIXe siècle), plus une seule image
d'Égypte antique. Il manque au moins 3 images. Demande visée, 5 images, pour qu'un refus au titre de H8 ne
fasse pas retomber sous le minimum :

| Époque ou civilisation | Images | Ce qu'il faut |
|---|---|---|
| Égypte antique | 1 | un objet ou une peinture |
| Grèce antique | 2 | originaux grecs, par exemple des vases peints ; pas de copie romaine (H9) |
| Moyen Âge | 2 | par exemple une enluminure et une sculpture ou un vitrail |

Chaque image : reproduction CC0-1.0, œuvre anonyme antérieure à 1900 ou auteur mort avant 1900, fiche du
musée avec identifiant d'objet, attribution et date (`ReproductionsLibresTest`, H9), et un détail qui situe
l'œuvre, visible à 148 px de large (H8, M2l). Les œuvres précises ne sont pas choisies.

## Sprint 3

Contenu : ligne 3 de « Sprints suivants ».

**Plafond de `DEC-0003`**, au catalogue de `8bab0018` :

| Niveau | « choisir » | Hors « choisir » | Jeux | Part de « choisir » | Entrées hors « choisir » à ajouter avant la clôture du sprint 4 |
|---|---|---|---|---|---|
| CP | 55 | 14 (8 associer, 2 memory, 2 saisie, 2 désignation) | 69 | 79,7 % | 10 |
| CM1 | 58 | 12 (9 associer, 3 memory) | 70 | 82,9 % | 13 |

Le texte à trou et le quiz sont de la famille « choisir » (`DEC-0002`). Chaque jeu de ces deux formes relève le
nombre à ajouter : 7 entrées hors « choisir » pour 3 jeux « choisir » de plus.

### Réserves et problèmes repris

| Sujet | Attendu | Qui |
|---|---|---|
| `P0642`, marque qui touche le mot | correction, puis `nadia-prof` rejoue les couples à associer (R14) | `lea-dev` |
| `P0643`, paires non séparées en paysage | correction, puis `nadia-prof` rejoue le memory (R14) | `lea-dev` |
| `P0644`, espace avant « : » | correction | `marc-dev` |
| `FOA-R1`, `FRX-R1`, `SYN-A1`, `SYA-R1`, réserves non exigées des paquets à associer | texte accepté d'avance dans chaque fiche | `marc-dev` |
| `P0502`, troisième œuvre coupée en portrait | proposition | `ines-design` |
| `P0415`, image trop sombre | décision : autre question ou autre œuvre | `camille-po` |
| `P0406`, ordre des jeux de saisie | décision | `camille-po` |
| `P0407`, « en l'etat » sans accent | correction des référentiels | `camille-po` |
| `P0404`, durée des tests de `bootstrap` | suite de la mesure du sprint 2 | `yanis-qa` |
| `P0622`, citations d'`ADR-0007` dans le code | citer `ADR-0009` | un développeur |
| `P0650`, points de relecture | routage | `sofia-sm` |

## Sprints suivants

| Sprint | Contenu |
|---|---|
| 3 | Glisser-déposer, puzzle, texte à trou (M4, M5, M6) ; `MAT-CP-01` (N1 à N3) ; `HDA-CM1-04` une fois les images au registre (H5 à H9) |
| 4 | Droite graduée et quiz avec support (M7, M8), mesure du plafond de familles (`DEC-0003`) |
| 5 et suivants | Les lignes restantes, puis `MAT-CM1-12` si elle est faisable |

## Questions ouvertes

| Question | Pour | Avant |
|---|---|---|
| `MAT-CM1-12` : une mécanique peut-elle faire poser au moins 3 éléments sur un quadrillage, à axes verticaux et horizontaux, en tenant L1 et L4 ? | `theo-archi` | le planning du sprint 5 |

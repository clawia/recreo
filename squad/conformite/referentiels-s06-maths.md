# Référentiels du sprint 6 : mathématiques, CP et CM1

- **Juge** : `nadia-prof`, 2027-01-01, sprint s06, story S6-2
- **Objet** : [`competences-cp.md`](../programme/mathematiques/competences-cp.md),
  [`competences-cm1.md`](../programme/mathematiques/competences-cm1.md)
- **Règles** : G1 à G12 et R-1 à R-6, « Sprint 6 » de [`backlog.md`](../programme/backlog.md)
- **Entrée** : [`ecarts/mathematiques.md`](../programme/ecarts/mathematiques.md)
- **Textes lus** : ceux de la section « Source » de chaque référentiel
- **Paquets** : relus item par item dans le YAML, sur `32c3470c`. L'écran n'est pas rejoué : aucun jeu ne change

| Niveau | Avant | Gardées | Retirées | Neuves | Lignes | Couverte | En cours | Non couverte | dont non couvrables |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| CP | 11 | 11 | 0 | 19 | 30 | 0 | 11 | 19 | 3 |
| CM1 | 12 | 12 | 0 | 38 | 50 | 3 | 7 | 40 | 4 |

## 1. Codes

### Codes retirés

Aucun. Les 11 lignes du CP et les 12 du CM1 gardent leur code.

### Codes actifs, CP

| Code | Gardé ou neuf | Couverture | Paquets | Motif |
|---|---|---|---|---|
| MAT-CP-01 | gardé | en cours | cp-nombres-jusqu-a-100, cp-nombres-collections-associer, cp-nombres-collections-denombrer | servis : dénombrer par paquets de dix, lire, écrire en chiffres, dizaines et unités. Manque comparer deux collections. Part non servable : construire une collection |
| MAT-CP-02 | gardé | en cours | cp-comparer-nombres, cp-ranger-nombres, cp-ranger-nombres-glisser, cp-droite-jusqu-a-20, cp-droite-dizaines | servis : comparer, ordre croissant, droite de un en un jusqu'à 20. Manquent encadrer, intercaler et l'ordre décroissant |
| MAT-CP-03 | gardé | en cours | cp-additions-jusqu-a-10 | servies : les sommes jusqu'à 10, dans un sens. Manquent les sommes de 11 à 20 et l'égalité à trou (4 + ... = 12) |
| MAT-CP-04 | gardé | en cours | cp-soustractions | servies : des soustractions jusqu'à 10. Manquent l'ajout de 1 ou 2 et tout nombre au-delà de 10 (50 - 6) |
| MAT-CP-05 | gardé | en cours | cp-complements-10-saisie, cp-complements-10, cp-complements-10-associer, cp-complements-10-memory | servis : les compléments à 10. Manquent les nombres au-delà de 10 (74 et 6 font 80) |
| MAT-CP-06 | gardé | en cours | cp-problemes-additifs | servis : ajout et retrait, nombres jusqu'à 10, on cherche toujours ce qu'il y a à la fin. Manquent les nombres au-delà de 10 et la recherche d'une partie ou de la quantité de départ (exemples de la p. 9) |
| MAT-CP-07 | gardé | en cours | cp-monnaie | servis : valeur d'un ensemble et somme à constituer, jusqu'à 20 euros. Manquent comparer deux ensembles, plus cher et moins cher, rendre la monnaie |
| MAT-CP-08 | gardé | en cours | cp-comparer | servies : longueurs et masses, 12 items sur 18. Manquent près et loin, exercés par cp-qlm-position-associer qui ne cite pas la ligne (table 3). Les 6 items de contenance sont hors du niveau. Part non servable : superposer, soupeser, peser |
| MAT-CP-09 | gardé | en cours | cp-semaine, cp-semaine-glisser | servi : l'ordre des moments de la journée, 8 items sur 20 de cp-semaine. Manquent l'heure, l'horloge et les outils de mesure du temps. Les jours de la semaine relèvent de `QLM-CP-26` (table 3) |
| MAT-CP-10 | gardé | en cours | cp-deplacements-quadrillage | servi : avancer, reculer, aller à gauche ou à droite d'une case, sur une file de cases numérotées. Manquent le plan de la classe, tourner, et la suite de plusieurs instructions |
| MAT-CP-11 | gardé | en cours | cp-figures-planes, cp-figures-puzzle | servi : nommer une figure seule, tournée ou non. Manquent la figure dans un assemblage, l'objet de l'environnement et le mot disque |
| MAT-CP-12 | neuf | non couverte | - | aucun paquet |
| MAT-CP-13 | neuf | non couverte | - | aucun paquet |
| MAT-CP-14 | neuf | non couverte | - | aucun paquet |
| MAT-CP-15 | neuf | non couverte | - | cp-additions-jusqu-a-10 et cp-soustractions en exercent une part sans la citer (table 3) |
| MAT-CP-16 | neuf | non couverte | - | aucun paquet |
| MAT-CP-17 | neuf | non couverte | - | aucun paquet |
| MAT-CP-18 | neuf | non couverte | - | aucun paquet |
| MAT-CP-19 | neuf | non couverte | - | aucun paquet |
| MAT-CP-20 | neuf | non couverte | - | aucun paquet au-delà de 10 |
| MAT-CP-21 | neuf | non couverte | - | aucun paquet |
| MAT-CP-22 | neuf | non couverte | - | aucun paquet |
| MAT-CP-23 | neuf | non couverte | - | aucun paquet |
| MAT-CP-24 | neuf | non couverte | - | aucun paquet |
| MAT-CP-25 | neuf | non couverte | - | non couvrable |
| MAT-CP-26 | neuf | non couverte | - | aucun paquet |
| MAT-CP-27 | neuf | non couverte | - | aucun paquet |
| MAT-CP-28 | neuf | non couverte | - | non couvrable |
| MAT-CP-29 | neuf | non couverte | - | non couvrable |
| MAT-CP-30 | neuf | non couverte | - | aucun paquet |

### Codes actifs, CM1

| Code | Gardé ou neuf | Couverture | Paquets | Motif |
|---|---|---|---|---|
| MAT-CM1-01 | gardé | en cours | cm1-grands-nombres, cm1-grands-nombres-glisser, cm1-droite-entiers | servis : lire, écrire, décomposer, comparer, ordre croissant, placer. Manquent encadrer, intercaler et l'ordre décroissant |
| MAT-CM1-02 | gardé | en cours | cm1-tables-multiplication, cm1-tables-memory | servies : les tables de multiplication de 1 à 10. Manquent les tables d'addition et l'égalité à trou (7 × ... = 42) |
| MAT-CM1-03 | gardé | en cours | cm1-multiplications-divisions-10-100 | 12 items sur 25 : multiplier par 10 ou 100. Manquent multiplier par 1 000 et 7 × 30 ou 4 × 600. Les 13 divisions sont à revoir (table 3) |
| MAT-CM1-04 | gardé | couverte | cm1-multiplication-posee | 11 multiplications, facteurs à un, deux et trois chiffres. Part non servable : la technique posée |
| MAT-CM1-05 | gardé | couverte | cm1-division-posee | 11 divisions, diviseurs de 2 à 9, reste nul ou non. Part non servable : la technique posée |
| MAT-CM1-06 | gardé | en cours | cm1-fractions, cm1-fractions-associer, cm1-fractions-glisser, cm1-droite-fractions | servis : lire, écrire, interpréter, comparer, placer et repérer des fractions jusqu'à 1. Manquent les fractions supérieures à 1, ce que le CM1 ajoute (p. 5) |
| MAT-CM1-07 | gardé | couverte | cm1-problemes-etapes | problèmes additifs et mixtes, avec les quatre opérations. Tous en deux étapes, aucun en trois |
| MAT-CM1-08 | gardé | en cours | cm1-mesures, cm1-mesures-associer, cm1-mesures-glisser | servis : mm, cm, m, km, g, kg, t, ml, cl, L. Aucun item n'emploie dm, dam, hm, mg, cg, dg, dag, hg, dl, dal ou hl |
| MAT-CM1-09 | gardé | en cours | cm1-perimetre | servis : ce qu'est un périmètre, périmètre d'un carré ou d'un rectangle. Manquent les autres polygones et la recherche d'un côté à partir du périmètre. Part non servable : mesurer à la règle |
| MAT-CM1-10 | gardé | en cours | cm1-problemes-durees | servis : calculer une durée ou un horaire de fin. Manquent comparer deux durées et lire les instants sur une horloge |
| MAT-CM1-11 | gardé | non couverte | - | non couvrable |
| MAT-CM1-12 | gardé | non couverte | - | non couvrable |
| MAT-CM1-13 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-14 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-15 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-16 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-17 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-18 | neuf | non couverte | - | cm1-fractions et cm1-fractions-associer en exercent une part sans la citer (table 3) |
| MAT-CM1-19 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-20 | neuf | non couverte | - | cm1-fractions-glisser et cm1-droite-fractions en exercent une part sans la citer (table 3) |
| MAT-CM1-21 | neuf | non couverte | - | cm1-droite-fractions en exerce une part sans la citer (table 3) |
| MAT-CM1-22 | neuf | non couverte | - | aucun paquet n'a de nombre à virgule |
| MAT-CM1-23 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-24 | neuf | non couverte | - | aucun paquet au-delà des tables |
| MAT-CM1-25 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-26 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-27 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-28 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-29 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-30 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-31 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-32 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-33 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-34 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-35 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-36 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-37 | neuf | non couverte | - | aucun paquet ne montre une horloge |
| MAT-CM1-38 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-39 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-40 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-41 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-42 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-43 | neuf | non couverte | - | non couvrable |
| MAT-CM1-44 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-45 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-46 | neuf | non couverte | - | non couvrable |
| MAT-CM1-47 | neuf | non couverte | - | cm1-sciences-extraire-information en exerce une part sans la citer (table 3) |
| MAT-CM1-48 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-49 | neuf | non couverte | - | aucun paquet |
| MAT-CM1-50 | neuf | non couverte | - | aucun paquet |

### Comment la couverture est jugée

- Un objectif n'est jamais coupé entre deux lignes. Une ligne est « en cours » dès qu'une part servable d'un de ses
  objectifs, ou l'étendue de nombres que le texte fixe, n'est exercée par aucun paquet servi.
- `MAT-CM1-07` est « couverte » : chaque verbe de l'intitulé est exercé, et le texte du CM1 dit « deux ou trois étapes ».
- `MAT-CP-08` est « en cours » : près et loin sont dans l'intitulé, le produit peut les servir et aucun paquet qui cite la
  ligne ne les exerce (`P1312`). Un paquet « à rattacher » ne compte pas.

### Écarts avec la mesure (G7)

| Ligne | Mesure | Ici | Raison |
|---|---|---|---|
| MAT-CP-01 | identique | en cours | le texte demande aussi de comparer des collections |
| MAT-CP-06 | identique | en cours | le texte va jusqu'à cent (p. 9), nos problèmes s'arrêtent à 10 |
| MAT-CP-07 | identique | en cours | comparer deux ensembles et rendre la monnaie sont des objectifs (p. 26) |
| MAT-CP-09 | identique | en cours | ni l'heure ni l'horloge ne sont jouées. Les jours de la semaine quittent la ligne : S6-3 les porte à `QLM-CP-26`, d'après l'histoire-géographie |
| MAT-CM1-02 | identique | en cours | les faits numériques comprennent les tables d'addition (p. 7, et exemples de réussite du CM1) |
| MAT-CM1-08 | identique | en cours | onze unités du texte ne sont dans aucun item |
| MAT-CM1-10 | identique | en cours | le texte demande aussi de comparer des durées et de partir d'une horloge |
| MAT-CM1-11 | modifiée | garde le tracé | reconnaître et nommer les figures passe à `MAT-CM1-38`, qui est atteignable. Le code reste non couvrable, comme le disent `criteres-prealables.md` (section 7) et `MAT-CM2-35` |
| MAT-CM1-12 | identique | garde la construction | reconnaître un axe passe à `MAT-CM1-39`, qui est atteignable. Les conditions L1 à L4 ne changent pas |

### Ce qui dépend d'un autre lot

- Trois objectifs du CP (n° 60 à 62) sont rattachés à `QLM-CP-10` et `QLM-CP-11` : ces lignes doivent rester au lot S6-3.
- Réserve QS-R1 du lot S6-3 : les deux textes la permettent, aucune ligne `QLM-CP-31` n'est nécessaire.
  - `MAT-CP-08` nomme la comparaison des masses et les mots lourd et léger. Les deux objectifs de masse du programme de
    sciences (cycle 2, annexe 1, p. 3) y sont rattachables.
  - `MAT-CP-09` nomme les outils de mesure du temps : sablier, pendule, montre, réveil (histoire-géographie, cycle 2, p. 3).

## 2. Objectifs rattachés

Objectifs dans l'ordre du texte, apostrophes et points de suspension normalisés. Les 68 rangs du CP et les 129 du CM1 ont
été relus dans le PDF.

### CP

| N° | Objectif du texte | Page | Code |
|---:|---|---|---|
| 1 | Comparer et dénombrer des collections en les organisant | p. 4 | MAT-CP-01 |
| 2 | Construire des collections de cardinal donné | p. 4 | MAT-CP-01 |
| 3 | Connaitre la suite écrite et la suite orale des nombres jusqu'à cent | p. 4 | MAT-CP-12 |
| 4 | Connaitre et utiliser diverses représentations d'un nombre et passer de l'une à l'autre | p. 4 | MAT-CP-01 |
| 5 | Connaitre la valeur des chiffres en fonction de leur position (unités, dizaines) | p. 4 | MAT-CP-01 |
| 6 | Comparer, encadrer, intercaler des nombres entiers en utilisant les symboles =, < et > | p. 4 | MAT-CP-02 |
| 7 | Ordonner des nombres dans l'ordre croissant ou décroissant | p. 4 | MAT-CP-02 |
| 8 | Savoir placer des nombres sur une demi-droite graduée de un en un | p. 4 | MAT-CP-02 |
| 9 | Connaitre les nombres ordinaux jusqu'à « vingtième » | p. 4 | MAT-CP-13 |
| 10 | Comprendre et utiliser les nombres ordinaux | p. 4 | MAT-CP-13 |
| 11 | Repérer un rang ou une position dans une file orientée ou dans une liste d'objets ou de personnes | p. 5 | MAT-CP-13 |
| 12 | Faire le lien entre le rang d'un objet dans une liste et le nombre d'éléments qui le précèdent | p. 5 | MAT-CP-13 |
| 13 | Utiliser les nombres ordinaux dans le cadre de l'étude de suites de symboles, de formes, de lettres ou de nombres | p. 5 | MAT-CP-14 |
| 14 | Comprendre le sens de l'addition et de la soustraction | p. 5 | MAT-CP-06 |
| 15 | Comprendre et utiliser les symboles « + », « - » et « = » | p. 5 | MAT-CP-15 |
| 16 | Poser et effectuer des additions en colonnes | p. 5 | MAT-CP-16 |
| 17 | Comprendre le sens de la multiplication | p. 5 | MAT-CP-17 |
| 18 | Connaitre dans les deux sens les tables d'addition | p. 6 | MAT-CP-03 |
| 19 | Connaitre les doubles et les moitiés de nombres usuels | p. 6 | MAT-CP-19 |
| 20 | Ajouter ou soustraire 1 ou 2 à un nombre | p. 6 | MAT-CP-04 |
| 21 | Ajouter ou soustraire 10 à un nombre | p. 6 | MAT-CP-18 |
| 22 | Ajouter ou soustraire 20, 30, 40, 50, 60, 70, 80 ou 90 à un nombre | p. 6 | MAT-CP-18 |
| 23 | Trouver le complément d'un nombre à la dizaine supérieure | p. 6 | MAT-CP-05 |
| 24 | Ajouter un nombre inférieur à 9 à un nombre | p. 7 | MAT-CP-20 |
| 25 | Ajouter 9 à un nombre | p. 7 | MAT-CP-20 |
| 26 | Ajouter deux nombres inférieurs à 100 | p. 7 | MAT-CP-20 |
| 27 | Déterminer la moitié d'un nombre pair | p. 7 | MAT-CP-19 |
| 28 | Soustraire un nombre inférieur à 10 à un nombre entier de dizaines | p. 8 | MAT-CP-04 |
| 29 | Résoudre des problèmes additifs en une étape du type parties-tout | p. 9 | MAT-CP-06 |
| 30 | Résoudre des problèmes additifs en deux étapes (champ numérique inférieur ou égal à 30) | p. 9 | MAT-CP-21 |
| 31 | Résoudre des problèmes multiplicatifs en une étape (champ numérique inférieur ou égal à 30) | p. 9 | MAT-CP-17 |
| 32 | Utiliser le lexique spécifique associé aux longueurs | p. 25 | MAT-CP-08 |
| 33 | Comparer des objets selon leur longueur | p. 25 | MAT-CP-08 |
| 34 | Comparer des segments selon leur longueur | p. 25 | MAT-CP-22 |
| 35 | Savoir mesurer la longueur d'un segment en utilisant une règle graduée | p. 25 | MAT-CP-22 |
| 36 | Connaitre et utiliser les unités mètre et centimètre et les symboles associés (m et cm) | p. 25 et 26 | MAT-CP-23 |
| 37 | Connaitre quelques longueurs de référence | p. 26 | MAT-CP-23 |
| 38 | Savoir qu'un mètre est égal à cent centimètres | p. 26 | MAT-CP-23 |
| 39 | Utiliser le lexique associé aux masses | p. 26 | MAT-CP-08 |
| 40 | Comparer des objets selon leur masse | p. 26 | MAT-CP-08 |
| 41 | Utiliser le lexique spécifique lié à la monnaie | p. 26 | MAT-CP-07 |
| 42 | Comparer les valeurs de deux ensembles constitués de pièces de monnaie ou de deux ensembles constitués de pièces et de billets | p. 26 | MAT-CP-07 |
| 43 | Déterminer la valeur en euro d'un ensemble constitué de pièces et de billets | p. 26 | MAT-CP-07 |
| 44 | Constituer une somme d'argent donnée avec des pièces et des billets | p. 26 | MAT-CP-07 |
| 45 | Simuler des achats en manipulant des pièces et des billets fictifs. Rendre la monnaie | p. 26 | MAT-CP-07 |
| 46 | Lire sur une horloge à aiguilles une heure donnée en heures entières | p. 26 | MAT-CP-09 |
| 47 | Positionner les aiguilles d'une horloge correspondant à une heure donnée (uniquement des heures entières inférieures ou égales à douze) | p. 26 | MAT-CP-09 |
| 48 | Associer une heure à un moment de la journée | p. 26 | MAT-CP-09 |
| 49 | Reconnaitre les solides usuels suivants : cube, boule, cône, cylindre, pavé | p. 32 | MAT-CP-24 |
| 50 | Nommer un cube, un pavé et une boule | p. 32 | MAT-CP-24 |
| 51 | Décrire un cube ou un pavé en utilisant le terme « face ». Connaitre le nombre et la nature des faces d'un cube et d'un pavé | p. 32 | MAT-CP-24 |
| 52 | Construire des cubes et des pavés | p. 32 | MAT-CP-25 |
| 53 | Reconnaitre des formes planes (disque, carré, rectangle et triangle) dans un assemblage et dans son environnement proche | p. 32 | MAT-CP-11 |
| 54 | Nommer le disque, le carré, le rectangle et le triangle | p. 32 | MAT-CP-11 |
| 55 | Donner une première description du carré, du rectangle, du triangle en utilisant les termes « sommet » et « côté » | p. 32 | MAT-CP-26 |
| 56 | Repérer visuellement des alignements | p. 32 | MAT-CP-27 |
| 57 | Utiliser la règle pour repérer ou vérifier des alignements | p. 32 | MAT-CP-27 |
| 58 | Utiliser la règle comme instrument de tracé | p. 32 | MAT-CP-28 |
| 59 | Construire un carré, un rectangle, un triangle ou un assemblage de ces figures sur du papier quadrillé ou pointé | p. 32 | MAT-CP-28 |
| 60 | Connaitre et utiliser le vocabulaire lié aux positions relatives | p. 33 | QLM-CP-10 |
| 61 | Situer des personnes ou des objets les uns par rapport aux autres ou par rapport à d'autres repères dans la classe | p. 33 | QLM-CP-10 |
| 62 | Construire et utiliser des représentations de la classe pour localiser, mémoriser et communiquer un emplacement | p. 33 | QLM-CP-11 |
| 63 | Construire et reproduire des assemblages de solides à partir d'un modèle en trois dimensions ou de représentations planes | p. 33 | MAT-CP-25 |
| 64 | Se déplacer et décrire des déplacements dans la classe en s'orientant et en utilisant des repères | p. 33 | MAT-CP-10 |
| 65 | Construire et utiliser un plan de la classe pour communiquer un déplacement | p. 33 | MAT-CP-10 |
| 66 | Utiliser et produire une suite d'instructions qui codent un déplacement en utilisant un vocabulaire spatial précis | p. 33 | MAT-CP-10 |
| 67 | Collecter des données et présenter ces données sous forme d'un tableau ou d'un diagramme en barres | p. 37 | MAT-CP-29 |
| 68 | Construire et compléter un tableau à double entrée | p. 37 | MAT-CP-30 |

### CM1

| N° | Objectif du texte | Page | Code |
|---:|---|---|---|
| 1 | Comparer et dénombrer des collections en les organisant | p. 5 | MAT-CM1-13 |
| 2 | Construire des collections de cardinal donné | p. 5 | MAT-CM1-13 |
| 3 | Connaître et utiliser les relations entre les unités de numération | p. 5 | MAT-CM1-13 |
| 4 | Connaître la suite écrite et la suite orale des nombres jusqu'à 999 999 | p. 5 | MAT-CM1-01 |
| 5 | Connaître la valeur des chiffres en fonction de leur position dans un nombre | p. 5 | MAT-CM1-01 |
| 6 | Connaître et utiliser diverses représentations d'un nombre et passer de l'une à l'autre | p. 5 | MAT-CM1-01 |
| 7 | Comprendre et savoir utiliser les expressions « égal à », « supérieur à », « inférieur à », « compris entre ... et ... » | p. 5 | MAT-CM1-01 |
| 8 | Comparer, encadrer, intercaler des nombres entiers en utilisant les symboles =, < et > | p. 5 | MAT-CM1-01 |
| 9 | Ordonner des nombres dans l'ordre croissant ou décroissant | p. 5 | MAT-CM1-01 |
| 10 | Savoir placer des nombres et repérer des points sur une demi-droite graduée | p. 5 | MAT-CM1-01 |
| 11 | Savoir reconnaître les multiples de 2, de 5 et de 10 à partir de leur écriture chiffrée | p. 5 | MAT-CM1-14 |
| 12 | Savoir déterminer si un nombre entier donné est un multiple d'un nombre entier inférieur ou égal à 10 | p. 5 | MAT-CM1-14 |
| 13 | Savoir déterminer si un nombre entier inférieur ou égal à 10 est un diviseur d'un nombre entier donné | p. 5 | MAT-CM1-14 |
| 14 | Savoir interpréter, représenter, écrire et lire des fractions | p. 6 | MAT-CM1-06 |
| 15 | Savoir écrire une fraction supérieure à 1 comme la somme d'un entier et d'une fraction inférieure à 1 | p. 6 | MAT-CM1-15 |
| 16 | Savoir écrire la somme d'un entier et d'une fraction inférieure à 1 comme une unique fraction | p. 6 | MAT-CM1-15 |
| 17 | Savoir encadrer une fraction par deux nombres entiers consécutifs | p. 6 | MAT-CM1-15 |
| 18 | Savoir placer une fraction ou la somme d'un nombre entier et d'une fraction inférieure à un sur une demi-droite graduée | p. 6 | MAT-CM1-06 |
| 19 | Savoir repérer un point d'une demi-droite graduée par une fraction ou par la somme d'un nombre entier et d'une fraction | p. 6 | MAT-CM1-06 |
| 20 | Comparer des fractions | p. 6 | MAT-CM1-06 |
| 21 | Additionner et soustraire des fractions | p. 6 | MAT-CM1-16 |
| 22 | Déterminer une fraction d'une quantité ou d'une grandeur | p. 6 | MAT-CM1-17 |
| 23 | Interpréter, représenter, écrire et lire des fractions décimales | p. 6 | MAT-CM1-18 |
| 24 | Connaître et utiliser les relations entre unités simples, dixièmes et centièmes | p. 6 | MAT-CM1-19 |
| 25 | Placer une fraction décimale sur une demi-droite graduée et repérer un point d'une demi-droite graduée par une fraction décimale | p. 6 | MAT-CM1-20 |
| 26 | Écrire une fraction décimale supérieure à 1 comme la somme d'un nombre entier et d'une fraction décimale inférieure à 1 | p. 6 | MAT-CM1-19 |
| 27 | Écrire une fraction décimale supérieure à 1 comme la somme d'un nombre entier et de fractions décimales ayant un numérateur inférieur à 10 | p. 6 | MAT-CM1-19 |
| 28 | Comparer, encadrer, intercaler des fractions décimales en utilisant les symboles =, < et > | p. 6 | MAT-CM1-20 |
| 29 | Ordonner des fractions décimales dans l'ordre croissant ou décroissant | p. 6 | MAT-CM1-20 |
| 30 | Passer d'une écriture sous forme d'une fraction décimale ou d'une somme de fractions décimales à une écriture à virgule et réciproquement | p. 6 | MAT-CM1-18 |
| 31 | Interpréter, représenter, écrire et lire des nombres décimaux (écriture à virgule) | p. 6 | MAT-CM1-18 |
| 32 | Placer un nombre décimal en écriture à virgule sur une demi-droite graduée et repérer un point d'une demi-droite graduée par un nombre décimal | p. 6 | MAT-CM1-20 |
| 33 | Savoir donner la partie entière et l'arrondi à l'entier d'un nombre décimal | p. 6 | MAT-CM1-19 |
| 34 | Comparer, encadrer, intercaler, ordonner, par ordre croissant ou décroissant, des nombres décimaux donnés par leur écriture à virgule en utilisant les symboles =, < et > | p. 6 | MAT-CM1-20 |
| 35 | Connaître des faits numériques usuels relatifs aux nombres entiers | p. 7 | MAT-CM1-02 |
| 36 | Connaître quelques relations entre des fractions usuelles | p. 7 | MAT-CM1-21 |
| 37 | Connaître l'écriture décimale de fractions usuelles | p. 7 | MAT-CM1-21 |
| 38 | Ajouter ou soustraire un nombre entier inférieur à 10, d'unités, de dizaines, de centaines, de dixièmes ou de centièmes à un nombre décimal, lorsqu'il n'y a pas de retenue | p. 7 | MAT-CM1-23 |
| 39 | Multiplier un nombre entier par 10, 100 ou 1 000 | p. 7 | MAT-CM1-03 |
| 40 | Multiplier un nombre décimal par 10 | p. 7 | MAT-CM1-22 |
| 41 | Diviser un nombre décimal par 10 | p. 7 | MAT-CM1-22 |
| 42 | Ajouter ou soustraire 8, 9, 18, 19, 28, 29, 38 ou 39, à un nombre | p. 7 | MAT-CM1-23 |
| 43 | Multiplier un nombre entier inférieur à 10 par un nombre entier de dizaines ou de centaines | p. 7 | MAT-CM1-03 |
| 44 | Multiplier un nombre entier par 4 ou par 8 | p. 7 | MAT-CM1-24 |
| 45 | Multiplier un nombre entier par 5 | p. 7 | MAT-CM1-24 |
| 46 | Utiliser la distributivité de la multiplication par rapport à l'addition dans des cas simples | p. 7 | MAT-CM1-24 |
| 47 | Estimer le résultat d'une opération | p. 7 | MAT-CM1-25 |
| 48 | Savoir effectuer un calcul contenant des parenthèses | p. 7 | MAT-CM1-26 |
| 49 | Poser en colonnes et effectuer des additions et des soustractions de nombres décimaux | p. 7 | MAT-CM1-27 |
| 50 | Poser et effectuer des multiplications de deux nombres entiers | p. 7 | MAT-CM1-04 |
| 51 | Poser et effectuer des multiplications d'un nombre décimal par un nombre entier inférieur à 10 | p. 7 | MAT-CM1-27 |
| 52 | Poser et effectuer des divisions euclidiennes avec un diviseur à un chiffre | p. 7 | MAT-CM1-05 |
| 53 | Résoudre des problèmes additifs en une étape des types « parties-tout » et « comparaison » | p. 8 | MAT-CM1-28 |
| 54 | Résoudre des problèmes additifs en deux ou trois étapes | p. 8 | MAT-CM1-07 |
| 55 | Résoudre des problèmes multiplicatifs de type « parties-tout » en une étape | p. 8 | MAT-CM1-29 |
| 56 | Résoudre des problèmes de comparaison multiplicative | p. 8 | MAT-CM1-29 |
| 57 | Résoudre des problèmes mixtes en deux ou trois étapes | p. 8 | MAT-CM1-07 |
| 58 | Résoudre des problèmes de dénombrement | p. 8 | MAT-CM1-30 |
| 59 | Résoudre des problèmes d'optimisation | p. 8 | MAT-CM1-30 |
| 60 | Trouver le nombre manquant dans une égalité à trous | p. 9 | MAT-CM1-31 |
| 61 | Déterminer la valeur d'un nombre inconnu en utilisant un symbole ou une lettre pour le représenter | p. 9 | MAT-CM1-31 |
| 62 | Résoudre des problèmes algébriques | p. 9 | MAT-CM1-31 |
| 63 | Exécuter un programme de calcul | p. 9 | MAT-CM1-32 |
| 64 | Identifier et formuler une règle de calcul pour poursuivre une suite de nombres | p. 9 | MAT-CM1-33 |
| 65 | Identifier des régularités et poursuivre une suite de motifs évolutive | p. 9 | MAT-CM1-33 |
| 66 | Connaître et utiliser les unités de longueur du millimètre au kilomètre et les symboles associés | p. 17 | MAT-CM1-08 |
| 67 | Connaître les relations entre les unités de longueur | p. 17 | MAT-CM1-08 |
| 68 | Choisir une unité adaptée pour exprimer une longueur | p. 17 | MAT-CM1-34 |
| 69 | Comparer des longueurs | p. 17 | MAT-CM1-08 |
| 70 | Disposer de quelques longueurs de référence | p. 17 | MAT-CM1-34 |
| 71 | Estimer la longueur d'un objet ou d'une distance | p. 17 | MAT-CM1-34 |
| 72 | Savoir ce qu'est le périmètre d'une figure plane | p. 17 | MAT-CM1-09 |
| 73 | Déterminer le périmètre d'un polygone en utilisant une règle graduée | p. 17 | MAT-CM1-09 |
| 74 | Résoudre des problèmes mettant en jeu les longueurs des côtés d'un polygone et son périmètre | p. 17 | MAT-CM1-09 |
| 75 | Connaître et utiliser les unités de masse du milligramme au kilogramme et la tonne, et les symboles associés | p. 17 | MAT-CM1-08 |
| 76 | Connaître les relations entre les unités de masse | p. 17 | MAT-CM1-08 |
| 77 | Choisir une unité adaptée pour exprimer une masse | p. 17 | MAT-CM1-34 |
| 78 | Comparer des masses | p. 17 | MAT-CM1-08 |
| 79 | Disposer de quelques masses de référence | p. 17 | MAT-CM1-34 |
| 80 | Estimer la masse d'un objet | p. 17 | MAT-CM1-34 |
| 81 | Connaître et utiliser les unités de contenance du millilitre à l'hectolitre et les symboles associés | p. 17 | MAT-CM1-08 |
| 82 | Connaître les relations entre les unités de contenance | p. 17 | MAT-CM1-08 |
| 83 | Choisir une unité adaptée pour exprimer une contenance | p. 17 | MAT-CM1-34 |
| 84 | Comparer des contenances | p. 17 | MAT-CM1-08 |
| 85 | Comparer les aires de différentes figures planes | p. 17 | MAT-CM1-35 |
| 86 | Déterminer des aires | p. 17 | MAT-CM1-35 |
| 87 | Connaître et utiliser les centimètres carrés pour exprimer des aires | p. 17 | MAT-CM1-35 |
| 88 | Utiliser le lexique spécifique associé aux angles | p. 17 | MAT-CM1-36 |
| 89 | Comprendre et utiliser les notations des angles | p. 17 | MAT-CM1-36 |
| 90 | Comparer des angles | p. 17 | MAT-CM1-36 |
| 91 | Lire l'heure sur une horloge à aiguilles | p. 18 | MAT-CM1-37 |
| 92 | Positionner les aiguilles d'une horloge correspondant à une heure donnée en heure et minute | p. 18 | MAT-CM1-37 |
| 93 | Comparer et mesurer des durées écoulées entre deux instants affichés sur une horloge (instants et durées sont exprimés en heure et minute) | p. 18 | MAT-CM1-10 |
| 94 | Résoudre des problèmes à une ou deux étapes impliquant des durées | p. 18 | MAT-CM1-10 |
| 95 | Utiliser le vocabulaire géométrique approprié dans le contexte d'apprentissage des notions correspondantes | p. 20 | MAT-CM1-40 |
| 96 | Utiliser les outils géométriques usuels : règle, règle graduée, équerre et compas | p. 20 | MAT-CM1-11 |
| 97 | Connaître les codes usuels utilisés en géométrie | p. 20 | MAT-CM1-40 |
| 98 | Décrire et reconnaître un cercle et un disque comme un ensemble de points caractérisés par leur distance à un point donné | p. 20 | MAT-CM1-38 |
| 99 | Reconnaître et utiliser la notion de perpendicularité | p. 20 | MAT-CM1-40 |
| 100 | Reconnaître et utiliser la notion de parallélisme | p. 20 | MAT-CM1-40 |
| 101 | Reconnaître et nommer les figures suivantes en faisant référence à leur définition : triangle, triangle rectangle, triangle isocèle, triangle équilatéral, quadrilatère, carré, rectangle et losange | p. 20 | MAT-CM1-38 |
| 102 | Connaître les propriétés de parallélisme des côtés opposés, des égalités de longueurs et d'angles pour les figures usuelles : triangle rectangle, triangle isocèle, triangle équilatéral, carré, rectangle et losange | p. 20 | MAT-CM1-38 |
| 103 | Reproduire ou construire un carré, un rectangle, un triangle, un triangle rectangle ou un cercle ou des assemblages de ces figures sur tout support (papier quadrillé, pointé ou uni), avec une règle graduée, une équerre ou un compas | p. 20 | MAT-CM1-11 |
| 104 | Construire une figure géométrique composée de segments, de droites, de polygones usuels et de cercles | p. 20 | MAT-CM1-11 |
| 105 | Reconnaître si une figure possède un ou plusieurs axes de symétrie | p. 21 | MAT-CM1-39 |
| 106 | Compléter une figure pour la rendre symétrique par rapport à une droite donnée, horizontale ou verticale | p. 21 | MAT-CM1-12 |
| 107 | Construire, sur papier quadrillé, la figure symétrique d'une figure donnée par rapport à une droite horizontale ou verticale | p. 21 | MAT-CM1-12 |
| 108 | Nommer un cube, une boule, un pavé, un cône, une pyramide, un cylindre et un prisme droit | p. 21 | MAT-CM1-41 |
| 109 | Décrire un cube, un pavé, une pyramide et un prisme droit en faisant référence à des propriétés et en utilisant le vocabulaire approprié | p. 21 | MAT-CM1-41 |
| 110 | Connaître le nombre et la nature des faces d'un cube ou d'un pavé | p. 21 | MAT-CM1-41 |
| 111 | Connaître la nature des faces d'une pyramide | p. 21 | MAT-CM1-41 |
| 112 | Connaître la nature des faces d'un prisme droit | p. 21 | MAT-CM1-41 |
| 113 | Construire un cube, un pavé, une pyramide ou un prisme droit | p. 21 | MAT-CM1-43 |
| 114 | Reconnaître un patron d'un cube | p. 21 | MAT-CM1-42 |
| 115 | Construire un patron d'un cube | p. 21 | MAT-CM1-43 |
| 116 | Connaître et utiliser le vocabulaire lié aux déplacements | p. 21 | MAT-CM1-44 |
| 117 | Comprendre, utiliser et produire une suite d'instructions qui décrivent un déplacement en utilisant un vocabulaire spatial précis | p. 21 | MAT-CM1-44 |
| 118 | Résoudre des problèmes portant sur des assemblages de cubes | p. 21 | MAT-CM1-45 |
| 119 | Recueillir des données et produire un tableau, un diagramme en barres ou un ensemble de points dans un repère pour les présenter | p. 24 | MAT-CM1-46 |
| 120 | Lire et interpréter les données d'un tableau à simple ou double entrée, d'un diagramme en barres ou d'une courbe | p. 24 | MAT-CM1-47 |
| 121 | Résoudre des problèmes en une ou plusieurs étapes en utilisant les données d'un tableau à simple ou double entrée, d'un diagramme en barres ou d'une courbe | p. 24 | MAT-CM1-47 |
| 122 | Identifier des expériences aléatoires | p. 24 | MAT-CM1-48 |
| 123 | Identifier toutes les issues possibles lors d'une expérience aléatoire simple | p. 24 | MAT-CM1-48 |
| 124 | Comprendre et utiliser le vocabulaire approprié : « impossible », « possible », « certain », « probable », « peu probable », « une chance sur deux » | p. 24 | MAT-CM1-48 |
| 125 | Comparer des issues d'expériences aléatoires ou des évènements selon leur probabilité de réalisation | p. 24 | MAT-CM1-49 |
| 126 | Comprendre que ce n'est pas parce qu'il y a deux issues possibles que chacune a une chance sur deux de se réaliser | p. 24 | MAT-CM1-49 |
| 127 | Reconnaître des situations d'équiprobabilité | p. 24 | MAT-CM1-49 |
| 128 | Identifier une situation de proportionnalité | p. 26 | MAT-CM1-50 |
| 129 | Savoir résoudre un problème de proportionnalité | p. 26 | MAT-CM1-50 |

## 3. Jeux

### À revoir

Les numéros de ligne sont ceux du YAML.

| Paquet | Items | Motif | Destination |
|---|---|---|---|
| cp-comparer | 6 items « Où peut-on mettre le plus d'eau ? » ou « le moins d'eau ? », lignes 97, 101, 105, 109, 113 et 117 | les contenances ne sont pas au CP | CE2 (programme du cycle 2, p. 30), sans ligne chez nous |
| cp-figures-planes | 3 items dont la réponse est « un cercle », lignes 115, 145 et 157 | le CP nomme le disque. Le dessin montre bien un cercle, sans surface : le mot actuel est exact, c'est le dessin et le mot qui sont à changer ensemble | `MAT-CP-11` |
| cp-figures-puzzle | plateau « cercle », ligne 31 | même motif | `MAT-CP-11` |
| cp-deplacements-quadrillage | les 12 items | le texte se limite à la classe et à son plan (p. 32 et 33). Ici, un personnage avance sur des cases numérotées | `MAT-CP-10` |
| cp-droite-dizaines | le paquet entier | le texte demande une demi-droite graduée de un en un. Exercice exact, à garder en plus | `MAT-CP-02` |
| cm1-grands-nombres | « un million » à écrire (ligne 36) et à lire (ligne 65), et « Compare 999 999 et 1 000 000 » (ligne 103) | le CM1 s'arrête à 999 999 (`P1175`, `P1210`) | `MAT-CM2-01` et `MAT-CM2-02` |
| cm1-grands-nombres-glisser | plateau 4, ligne 33 | 1 000 000 est à ranger (`P1210`) | `MAT-CM2-02` |
| cm1-droite-entiers | première droite, ligne 12 | la droite finit à 1 000 000. Les trois nombres à placer, 200 000, 700 000 et 900 000, sont du CM1 (`P1210`) | `MAT-CM1-01`, droite à changer |
| cm1-multiplications-divisions-10-100 | 7 divisions par 100, lignes 92 à 116 | diviser par 100 n'est pas au CM1 | `MAT-CM2-12`, sur des nombres décimaux |
| cm1-multiplications-divisions-10-100 | 6 divisions par 10, lignes 68 à 88 | le CM1 divise un nombre décimal par 10. Un entier qui finit par 0 ne fait pas passer à la virgule | `MAT-CM1-22`, nombres à changer |
| cm1-perimetre | « Comment calcule-t-on le périmètre d'un carré ? », ligne 15 | aucune formule n'est à mémoriser (p. 17). L'élève peut établir la règle lui-même | `MAT-CM1-09`, à remplacer par une question de sens |

### À rattacher

Le paquet exerce la ligne sans que son YAML la cite (G9).

| Paquet | Items | Ligne | Part exercée |
|---|---|---|---|
| cp-additions-jusqu-a-10 | tous | MAT-CP-15 | lire le signe « + ». Le sens du signe « = » n'est pas exercé |
| cp-soustractions | tous | MAT-CP-15 | lire le signe « - » |
| cp-qlm-position-associer | le plateau près de la tente, loin de la tente | MAT-CP-08 | les mots près et loin, seule part servable qui manque à la ligne |
| cp-semaine | 12 items sur les jours : 1 à 4, 6 à 9 et 13 à 16 | QLM-CP-26 | nommer et ordonner les jours de la semaine |
| cp-semaine-glisser | les 5 plateaux | QLM-CP-26 | ordonner les jours de la semaine |
| cm1-fractions | « Une ficelle est partagée en 10 parts égales » (7/10) et « Dans 7/10 » | MAT-CM1-18 | interpréter une fraction décimale |
| cm1-fractions-associer | 4/10, quatre dixièmes | MAT-CM1-18 | lire une fraction décimale |
| cm1-fractions-glisser | plateau de 1/10 à 9/10 | MAT-CM1-20 | ordonner des fractions décimales |
| cm1-droite-fractions | droite en dixièmes, 3/10 et 7/10 | MAT-CM1-20 | placer une fraction décimale |
| cm1-droite-fractions | 1/2 sur les quarts, 1/5 et 4/5 sur les dixièmes, 1/3 sur les sixièmes | MAT-CM1-21 | relations entre des fractions usuelles |
| cm1-sciences-extraire-information | les 6 items avec un tableau | MAT-CM1-47 | lire un tableau à simple entrée. Ni tableau à double entrée, ni diagramme, ni courbe |

## 4. Verdict

**VALIDE SOUS RESERVE**, pour les deux référentiels et le rejugement des lignes.

- **RMA-R1** : le référentiel du CP repose sur un exemplaire qui n'est pas authentifié (`P1211`). Le PDF a été créé avant la
  signature de l'arrêté. Levée : une copie officielle ou académique comparée à celle-ci, page par page pour les pages 3 à
  9, 25, 26, 31 à 33 et 37.

Le CM1 est sans réserve. Aucun jeu n'est refusé : aucune erreur de fait n'a été trouvée dans les items relus, les motifs
ci-dessus sont des écarts de niveau.

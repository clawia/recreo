# Matrice de couverture CP, CM1 et CM2

Une ligne par compétence des référentiels `squad/programme/<matiere>/competences-{cp,cm1,cm2}.md`.
Les paquets et leurs verdicts sont dans [`paquets.md`](paquets.md). Les totaux sortent de
`python squad/outils/camille-po/totaux-couverture.py`.

- **round-two** : statut de `squad/programme/MATRICE-couverture.md` à `69d13a14`. Une ligne
  `couvert-valide` y devient « validé sous réserve » si au moins un de ses paquets validés l'est sous
  réserve, « validé » sinon. Les mentions de couverture partielle des lignes couvertes sont
  plus bas.
- **état initial** (CM2 et lignes neuves du CP et du CM1, sans round-two) : « non couvrable » si le référentiel le dit, « non couvert » sinon. Une
  ligne « atteignable en partie » est « non couvert » ; la part non servie est dans le référentiel.
- **round-three** : « couverte » demande un run de CI vert et un verdict de `nadia-prof`, tous deux
  cités.

## Ce que compte la couverture CP et CM1

Elle est comptée sur les référentiels réécrits au sprint 6 d'après les textes lus, cités en tête de chaque fichier. Elle
baisse par rapport aux référentiels d'avant : les lignes suivent les objectifs des textes, et « couverte » demande toute
la part de l'intitulé que le produit peut servir (G8 de [`backlog.md`](backlog.md), « Sprint 6 »). Les jeux qui ne
sont plus à leur niveau sont listés dans [`jeux-a-revoir.md`](jeux-a-revoir.md) et restent servis.

La colonne round-two garde le statut donné sur l'ancien référentiel : elle ne dit rien de l'intitulé actuel. Une ligne
neuve y a son état initial. Les lignes restantes sont calculées par `totaux-couverture.py`.

Réserves ouvertes sur les textes lus :

- Français : les pages citées n'ont pas été comparées au Bulletin officiel (fiche `francais`, verdict).

## Preuves de round-three

Sprint 6, pour les lignes CP et CM1 « couverte » hors celles des sprints 8 et 9 :

- **CI** : [run 53183856004](https://github.com/clawia/recreo/actions/runs/53183856004), vert sur `2a4e9cbc`, tête assemblée
  après la fusion des dix lots du sprint 6.
- **Couverture et référentiels** : verdicts de `nadia-prof` du 2027-01-01, VALIDE ou VALIDE SOUS RESERVE, dans les huit
  fiches : [français](../conformite/referentiels-s06-francais.md),
  [mathématiques](../conformite/referentiels-s06-maths.md),
  [questionner le monde et sciences](../conformite/referentiels-s06-qlm-sciences.md),
  [histoire-géographie](../conformite/referentiels-s06-histoire-geo.md),
  [langues vivantes](../conformite/referentiels-s06-langues.md), [EPS](../conformite/referentiels-s06-eps.md),
  [EMC](../conformite/referentiels-s06-emc.md), [arts](../conformite/referentiels-s06-arts.md). La couverture y est
  jugée sur le texte des items, aucun jeu n'a été rejoué.

Les verdicts de contenu des paquets sont dans [`paquets.md`](paquets.md). Les verdicts d'écran (R12), inchangés, sont
dans `squad/conformite/ecran-<mecanique>.md`, donnés aux sprints 1 à 4 sur les runs
[52564760166](https://github.com/clawia/recreo/actions/runs/52564760166),
[52655680622](https://github.com/clawia/recreo/actions/runs/52655680622),
[52857233993](https://github.com/clawia/recreo/actions/runs/52857233993) et
[53034482086](https://github.com/clawia/recreo/actions/runs/53034482086).

Sprint 8, pour les 28 lignes neuves : `MAT-CP-12`, `-13`, `-15`, `-18` à `-21`, `MAT-CM1-14`, `-15`, `-21`, `-22`,
`-26`, `-32`, `-33`, `FRA-CP-29`, `-31` à `-33`, `-35`, `-36`, `-39`, `FRA-CM1-25`, `-27`, `-29`, `-31`, `-34`, `-40`
et `-41` :

- **CI** : [run 53294094215](https://github.com/clawia/recreo/actions/runs/53294094215) sur `0e0b83b9`,
  vert.
- **Contenu** : verdicts de `nadia-prof` du 2027-01-02, VALIDE ou VALIDE SOUS RESERVE (`cp-rangs-choix`, `RAN-R1`), une
  fiche `squad/conformite/<paquet>.md` par paquet, citée dans [`paquets.md`](paquets.md).
- **Écran** : verdicts de `nadia-prof`, dans `squad/conformite/ecran-<mecanique>.md`.

Sprint 9, pour les 27 lignes neuves « couverte » : `MAT-CP-14`, `-17`, `-23`, `MAT-CM1-13`, `-16`, `-17`, `-19`,
`-23`, `-24`, `-28`, `-29`, `-31`, `-50`, `FRA-CP-13`, `-27`, `-28`, `-30`, `-34`, `-37`, `-38`, `FRA-CM1-30`, `-32`,
`-35`, `-36`, `-38`, `-39` et `-42` :

- **CI** : [run 53298593138](https://github.com/clawia/recreo/actions/runs/53298593138) sur `3430490e`,
  vert.
- **Contenu** : verdicts de `nadia-prof` du 2027-01-02, VALIDE, une fiche `squad/conformite/<paquet>.md` par paquet,
  citée dans [`paquets.md`](paquets.md).
- **Écran** : verdicts de `nadia-prof`, dans `squad/conformite/ecran-<mecanique>.md`.

Ligne « en cours » du sprint 9, une part servable de l'intitulé manquant :

| Identifiant | Part non servie |
|---|---|
| `MAT-CM1-18` | représenter par un dessin |

Sprint 10, pour les 27 lignes neuves « couverte » : `MAT-CM1-25`, `-34`, `-48`, `-49`, `FRA-CM1-26`, `-28`, `-33`,
`-37`, `QLM-CP-18`, `-20`, `-22`, `-24`, `-28`, `EMC-CP-15`, `-16`, `-19`, `-20`, `-21`, `EMC-CM1-13`, `-14`, `-15`,
`SCI-CM1-22`, `-24`, `-27`, `-29`, `-35` et `MUS-CM1-12` :

- **CI** : [run 53308362134](https://github.com/clawia/recreo/actions/runs/53308362134) sur `20bbf14b`, vert.
- **Contenu** : verdicts de `nadia-prof` du 2027-01-02, VALIDE, sans réserve, une fiche `squad/conformite/<paquet>.md`
  par paquet, citée dans [`paquets.md`](paquets.md).
- **Écran** : verdicts de `nadia-prof`, dans `squad/conformite/ecran-<mecanique>.md`.

Ligne « en cours » du sprint 10, une part servable de l'intitulé manquant :

| Identifiant | Part non servie |
|---|---|
| `QLM-CP-26` | la roue des jours dessinée |

Sprint 7, pour toutes les lignes CM2 « couverte » :

- **CI** : [run 53231756129](https://github.com/clawia/recreo/actions/runs/53231756129), vert sur `748afa4b`.
- **Contenu** : verdicts de `nadia-prof` du 2027-01-02, VALIDE ou VALIDE SOUS RESERVE, une fiche
  `squad/conformite/<paquet>.md` par paquet, citée dans [`paquets.md`](paquets.md).
- **Écran** : verdicts de `nadia-prof` du 2027-01-02 sur les couples joués pour la première fois au CM2, dans
  [associer](../conformite/ecran-associer.md), [choix](../conformite/ecran-choix.md),
  [droite graduée](../conformite/ecran-droite-graduee.md), [glisser-déposer](../conformite/ecran-glisser-deposer.md) et
  [texte à trou](../conformite/ecran-texte-a-trou.md).

Lignes CM2 « en cours », une part de l'intitulé n'étant pas servie :

| Identifiant | Part non servie |
|---|---|
| `MAT-CM2-02` | repérer un point sur la demi-droite (`P1401`) |
| `MAT-CM2-04` | représenter une fraction (`P1422`) |
| `MAT-CM2-05` | repérer un point sur la demi-droite, placer une somme comme 1 + 3/4 (`P1401`) |
| `MAT-CM2-10` | repérer un point sur la demi-droite (`P1401`) |

## Couvertures partielles

Lignes « couverte » dont une part n'est pas servie (G8).

| Identifiant | Mention |
|---|---|
| `MAT-CP-12` | suite écrite complétée ; la suite récitée à l'oral n'est pas servie |
| `MAT-CP-14` | lettres, nombres et formes écrites en mots ; les symboles dessinés ne sont pas servis |
| `MAT-CP-23` | unités et longueurs de référence ; mesurer avec une règle n'est pas servi |
| `FRA-CP-01` | le nombre de syllabes atteste le découpage ; le découpage dit à voix haute n'est pas entendu |
| `FRA-CP-12` | mot juste à choisir dans une phrase ; le réemploi à l'oral et à l'écrit n'est pas servi |
| `FRA-CP-13` | lettre muette trouvée à l'écrit ; la lecture à voix haute n'est pas servie |
| `FRA-CP-29` | mots à ranger ; manier un dictionnaire n'est pas servi |
| `FRA-CP-30` | regroupement seul ; la justification n'est pas servie |
| `ART-CP-10` | comparaison par le geste, le trait et la lumière, entre images ; dire la comparaison n'est pas servi |
| `EPS-CP-04` | connaissance de la règle de sécurité et de sa raison seule ; son respect en situation n'est pas servi |
| `EPS-CP-08` | exploration des règles seule ; les reformuler avec ses mots et les suivre en jeu ne sont pas servis |
| `EMC-CP-06` | connaissance de la règle et de son utilité seule ; son application en situation n'est pas servie |
| `MAT-CM1-04` | le résultat atteste le calcul ; la technique posée n'est ni montrée ni vérifiée |
| `MAT-CM1-05` | le résultat atteste le calcul ; la technique posée n'est ni montrée ni vérifiée |
| `MAT-CM1-13` | comparaison et relations entre unités ; construire une collection n'est pas servi |
| `MAT-CM1-28` | réponses entières ; les réponses à virgule ne sont pas servies |
| `MAT-CM1-33` | règle, nombre suivant et motifs écrits en lettres ; les motifs dessinés ne sont pas servis |
| `FRA-CM1-10` | phrase donnée à corriger ou à composer ; le texte de l'élève n'est pas servi |
| `FRA-CM1-25` | sens choisi dans une phrase ; l'emploi du mot dans ses propres phrases n'est pas servi |
| `FRA-CM1-29` | reconnaissance, effet et transformation à l'écrit ; la transformation dite à l'oral n'est pas servie |
| `FRA-CM1-30` | tournures à l'écrit ; l'intonation n'est pas servie |
| `FRA-CM1-38` | accord choisi ; la justification rédigée n'est pas servie |
| `EPS-CM1-09` | application d'une règle rappelée seule ; arbitrer et organiser en jeu ne sont pas servis |
| `EMC-CM1-03` | reconnaissance de la situation et de son motif seule ; le respect en situation n'est pas servi |
| `HDA-CM1-01` | œuvres visuelles seules ; l'œuvre écoutée n'est pas servie |
| `HDA-CM1-04` | classement seul ; l'argumentation n'est pas servie |
| `MAT-CM2-14` | le résultat atteste le calcul ; l'emploi de la distributivité n'est pas vérifié |
| `MAT-CM2-18` | le résultat atteste le calcul ; la technique posée n'est ni montrée ni vérifiée |
| `MAT-CM2-19` | le résultat atteste le calcul ; la technique posée n'est ni montrée ni vérifiée |
| `QLM-CP-18` | êtres vivants et milieux à classer ; la sortie et le dessin d'observation ne sont pas servis |
| `QLM-CP-20` | gestes à classer ; le geste réel n'est pas servi |
| `QLM-CP-24` | journée d'un personnage ; l'observation de sa propre journée n'est pas servie |
| `QLM-CP-28` | lieux et usages ; les repères réels de l'enfant ne sont pas servis |
| `EMC-CP-16` | besoin dit par un personnage ; le besoin de l'enfant n'est pas servi |
| `EMC-CP-19` | situations à classer ; le comportement réel n'est pas servi |
| `EMC-CP-20` | à une personne ou à tous ; le soin réel n'est pas servi |
| `EMC-CP-21` | règle, droit de dire non et adulte à qui parler ; la conscience de soi n'est pas servie |
| `EMC-CM1-15` | empathie d'un personnage ; celle de l'enfant n'est pas servie |
| `SCI-CM1-22` | dissolution et limite lue dans une mesure ; l'expérience n'est pas servie |
| `SCI-CM1-24` | matériaux connus ; l'observation réelle n'est pas servie |
| `MUS-CM1-12` | les huit mots reliés à leur sens ; l'emploi sur un extrait entendu n'est pas servi |

## Lignes non couvrables en round-two

118 lignes encore présentes, 51 en CP et 67 en CM1, sont marquées « non couvrable » dans la colonne
round-two. Le référentiel actuel fait foi : une ligne « non couvert » à l'état initial ou « non couvrable » en round-two
peut être atteignable aujourd'hui, et l'inverse.

## Lignes non couvrables et mécaniques de `main`

Réponses de `nadia-prof`, section 7 de `squad/conformite/criteres-prealables.md`.

- `MAT-CM1-12` : sous les conditions L1 à L4. Elle reste « non couvrable » tant que la question du
  [backlog](backlog.md) à `theo-archi` est sans réponse.
- `MAT-CM1-11`, `FRA-CM1-05`, `ART-CP-07` : non.

## Mathématiques CP

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| MAT-CP-01 | Comparer et dénombrer des collections en les organisant en dizaines, construire une collection, et lire, écrire et décomposer les nombres jusqu'à cent. | en cours | cp-nombres-jusqu-a-100, cp-nombres-collections-associer, cp-nombres-collections-denombrer | en cours |
| MAT-CP-02 | Comparer, encadrer, intercaler et ordonner des nombres jusqu'à cent avec les symboles =, < et >, dans l'ordre croissant ou décroissant, et les placer sur une demi-droite graduée de un en un. | validé sous réserve | cp-comparer-nombres, cp-ranger-nombres, cp-ranger-nombres-glisser, cp-droite-jusqu-a-20, cp-droite-dizaines | en cours |
| MAT-CP-03 | Connaitre dans les deux sens les tables d'addition (nombres de 0 à 10). | validé | cp-additions-jusqu-a-10 | en cours |
| MAT-CP-04 | Ajouter ou soustraire 1 ou 2 à un nombre, et soustraire un nombre inférieur à 10 à un nombre entier de dizaines. | validé sous réserve | cp-soustractions | en cours |
| MAT-CP-05 | Trouver le complément d'un nombre à la dizaine supérieure, à partir des compléments à 10. | validé | cp-complements-10-saisie, cp-complements-10, cp-complements-10-associer, cp-complements-10-memory | en cours |
| MAT-CP-06 | Comprendre le sens de l'addition et de la soustraction, et résoudre des problèmes additifs en une étape du type parties-tout. | validé sous réserve | cp-problemes-additifs | en cours |
| MAT-CP-07 | Utiliser le lexique de la monnaie, déterminer et comparer la valeur d'ensembles de pièces et de billets, constituer une somme, simuler un achat et rendre la monnaie. | validé | cp-monnaie | en cours |
| MAT-CP-08 | Comparer des objets selon leur longueur et selon leur masse, avec les mots long, court, près, loin, lourd et léger. | validé sous réserve | cp-comparer | en cours |
| MAT-CP-09 | Se repérer dans les moments de la journée, leur associer une heure, lire sur une horloge à aiguilles une heure entière et positionner les aiguilles, et connaitre des outils de mesure du temps (sablier, pendule, montre, réveil). | validé sous réserve | cp-semaine, cp-semaine-glisser | en cours |
| MAT-CP-10 | Se déplacer et décrire des déplacements dans la classe, avec des repères, un plan et une suite d'instructions. | en cours | cp-deplacements-quadrillage | en cours |
| MAT-CP-11 | Reconnaitre le disque, le carré, le rectangle et le triangle dans un assemblage et dans son environnement proche, et les nommer. | validé sous réserve | cp-figures-planes, cp-figures-puzzle | en cours |
| MAT-CP-12 | Connaitre la suite écrite et la suite orale des nombres jusqu'à cent : compter de un en un, de deux en deux, de dix en dix, et à rebours de un en un. | non couvert | cp-suites-nombres-saisie | couverte |
| MAT-CP-13 | Connaitre et utiliser les nombres ordinaux jusqu'à « vingtième », repérer un rang dans une file ou une liste, et le relier au nombre d'éléments qui précèdent. | non couvert | cp-rangs-choix | couverte |
| MAT-CP-14 | Trouver le symbole, la forme, la lettre ou le nombre qui occupe un rang donné dans une suite. | non couvert | cp-suites-rang-choix | couverte |
| MAT-CP-15 | Comprendre et utiliser les symboles « + », « - » et « = ». | non couvert | cp-signes-calcul-choix | couverte |
| MAT-CP-16 | Poser et effectuer des additions en colonnes. | non couvert | - | non couverte |
| MAT-CP-17 | Comprendre le sens de la multiplication et résoudre des problèmes multiplicatifs en une étape (nombres jusqu'à 30). | non couvert | cp-problemes-multiplicatifs-saisie | couverte |
| MAT-CP-18 | Ajouter ou soustraire 10, 20, 30, ..., 90 à un nombre. | non couvert | cp-dizaines-relier | couverte |
| MAT-CP-19 | Connaitre les doubles et les moitiés de nombres usuels, et déterminer la moitié d'un nombre pair. | non couvert | cp-doubles-moities-relier | couverte |
| MAT-CP-20 | Ajouter à un nombre un nombre inférieur à 10, et ajouter deux nombres inférieurs à 100. | non couvert | cp-sommes-saisie | couverte |
| MAT-CP-21 | Résoudre des problèmes additifs en deux étapes (nombres jusqu'à 30). | non couvert | cp-problemes-deux-etapes-choix | couverte |
| MAT-CP-22 | Comparer des segments selon leur longueur, et mesurer un segment avec une règle graduée. | non couvert | - | non couverte |
| MAT-CP-23 | Connaitre et utiliser le mètre et le centimètre (m et cm), savoir qu'un mètre est égal à cent centimètres, et connaitre quelques longueurs de référence. | non couvert | cp-metre-centimetre-choix | couverte |
| MAT-CP-24 | Reconnaitre le cube, la boule, le cône, le cylindre et le pavé, nommer le cube, le pavé et la boule, et décrire les faces d'un cube ou d'un pavé. | non couvert | - | non couverte |
| MAT-CP-25 | Construire des cubes, des pavés et des assemblages de solides, d'après un modèle ou une représentation. | non couvrable | - | non couverte |
| MAT-CP-26 | Décrire un carré, un rectangle ou un triangle avec les mots « sommet » et « côté ». | non couvert | - | non couverte |
| MAT-CP-27 | Repérer des alignements à l'œil, et les repérer ou les vérifier à la règle. | non couvert | - | non couverte |
| MAT-CP-28 | Tracer à la règle, et construire un carré, un rectangle, un triangle ou un assemblage de ces figures sur papier quadrillé ou pointé. | non couvrable | - | non couverte |
| MAT-CP-29 | Collecter des données et les présenter dans un tableau ou un diagramme en barres. | non couvrable | - | non couverte |
| MAT-CP-30 | Construire et compléter un tableau à double entrée. | non couvert | - | non couverte |

## Français CP

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| FRA-CP-01 | Segmenter un mot en syllabes orales. | validé sous réserve | cp-syllabes, cp-syllabes-associer | couverte |
| FRA-CP-03 | Identifier un son (phonème) dans un mot entendu. | validé | cp-son-dans-mot | couverte |
| FRA-CP-04 | Décoder et encoder les correspondances entre graphèmes et phonèmes étudiées : 12 à 15 en fin de période 1, 25 à 30 en milieu d'année. | validé sous réserve | cp-digraphe-du-son, cp-le-bon-son, cp-lettre-du-son, cp-voyelle-du-son, cp-digraphes-puzzle | en cours |
| FRA-CP-05 | Déchiffrer des syllabes, des mots puis des phrases, selon les correspondances étudiées. | non couvert | cp-assemblage-syllabique, cp-mot-image-choix | en cours |
| FRA-CP-06 | Lire à voix haute des syllabes, des mots, des phrases puis un texte adapté (30 mots par minute sans préparation et 50 après préparation en fin d'année), en tenant compte de la ponctuation et avec un début d'expressivité. | non couvrable | - | non couverte |
| FRA-CP-07 | Lire et comprendre seul un texte narratif, informatif ou prescriptif d'une dizaine de lignes, et en dégager le sens global. | validé | cp-texte-narratif | en cours |
| FRA-CP-08 | Copier des syllabes, des mots puis trois ou quatre phrases sans erreur et de façon lisible, avec des stratégies de copie et une relecture. | non couvrable | - | non couverte |
| FRA-CP-09 | Encoder des syllabes puis des mots, et écrire sous la dictée des mots réguliers fréquents, des mots à lettres muettes et des phrases. | validé | cp-mot-dicte, cp-mot-dicte-puzzle | en cours |
| FRA-CP-10 | Comprendre le singulier et le pluriel (plusieurs, plus qu'un), et la marque s du nom. | validé | cp-pluriel, cp-pluriel-associer, cp-pluriel-memory | couverte |
| FRA-CP-11 | Constituer des corpus par classe de mots : noms, verbes, déterminants, adjectifs, pronoms personnels. | validé | cp-nature-mot, cp-nature-mot-associer | en cours |
| FRA-CP-12 | Enrichir en contexte le vocabulaire appris au cycle 1, le mémoriser et le réemployer. | validé sous réserve | cp-mot-manquant | couverte |
| FRA-CP-13 | S'appuyer sur le sens des mots, ou sur un mot de la même famille, pour lire et expliquer une lettre finale muette (chat, chaton). | non couvert | cp-lettre-muette-choix | couverte |
| FRA-CP-14 | Reconnaître les mots fréquents et réguliers mémorisés. | non couvert | - | non couverte |
| FRA-CP-15 | Repérer un mot inconnu dans un texte et chercher son sens. | non couvert | - | non couverte |
| FRA-CP-16 | Se repérer dans la chaine anaphorique : relier un nom à un pronom ou à un autre nom de sens équivalent qui le reprend. | non couvert | - | non couverte |
| FRA-CP-17 | Comprendre ce qu'un texte laisse implicite (inférences simples). | non couvert | - | non couverte |
| FRA-CP-18 | Justifier sa réponse par un retour au texte. | non couvert | - | non couverte |
| FRA-CP-19 | Devenir lecteur : lire 5 à 10 œuvres complètes, choisir un livre, relier ses lectures entre elles et à son expérience, fréquenter des lieux de lecture. | non couvrable | - | non couverte |
| FRA-CP-20 | Repérer et reconnaître des types de personnages. | non couvert | - | non couverte |
| FRA-CP-21 | Écrire en cursive les graphèmes étudiés et les enchainer avec fluidité dans des syllabes, des mots et des phrases. | non couvrable | - | non couverte |
| FRA-CP-22 | Écrire des graphèmes, des syllabes, des mots puis quelques phrases, avec l'aide du professeur, à partir de mots connus et déchiffrés. | non couvert | - | non couverte |
| FRA-CP-23 | Produire des écrits courts d'une à cinq lignes, dont des textes transformés, en les préparant, en les relisant et en les améliorant. | non couvrable | - | non couverte |
| FRA-CP-24 | Comprendre un message entendu de quelques minutes et en mémoriser quelques informations importantes. | non couvert | - | non couverte |
| FRA-CP-25 | Rapporter, raconter, décrire ou expliquer à l'oral, s'écouter pour reformuler, et dire un texte mémorisé ou préparé. | non couvrable | - | non couverte |
| FRA-CP-26 | Participer à un échange en respectant les règles, en écoutant les autres et en donnant son avis. | non couvrable | - | non couverte |
| FRA-CP-27 | Percevoir la différence entre deux niveaux de langue et choisir le plus adapté à la situation. | non couvert | cp-niveaux-de-langue-choix | couverte |
| FRA-CP-28 | Être sensible aux différents sens d'un mot, au sens propre et au sens figuré. | non couvert | cp-sens-des-mots-choix | couverte |
| FRA-CP-29 | Commencer à utiliser l'ordre alphabétique pour chercher dans un dictionnaire adapté. | non couvert | cp-alphabet-ranger | couverte |
| FRA-CP-30 | Regrouper des mots par thème, par classe grammaticale, par famille ou par ressemblance de forme, et justifier le classement. | non couvert | cp-regrouper-classer | couverte |
| FRA-CP-31 | Trouver des synonymes et des antonymes. | non couvert | cp-synonymes-contraires-associer | couverte |
| FRA-CP-32 | Identifier et nommer les accents. | non couvert | cp-accents-classer | couverte |
| FRA-CP-33 | Connaître la valeur de s, c et g et la forme de certains graphèmes selon la lettre qui suit (an ou am, en ou em, on ou om, in ou im). | non couvert | cp-valeur-lettres-puzzle | couverte |
| FRA-CP-34 | S'approprier la phrase simple et ses trois marqueurs : majuscule initiale, ponctuation finale forte et sens. | non couvert | cp-phrase-bien-ecrite-choix | couverte |
| FRA-CP-35 | Reconnaître les trois types de phrases (déclarative, interrogative, impérative) à l'aide de la ponctuation, et les formes négative et exclamative. | non couvert | cp-types-phrases-classer | couverte |
| FRA-CP-36 | Comprendre le masculin et le féminin. | non couvert | cp-genre-classer | couverte |
| FRA-CP-37 | Comprendre que des éléments de la phrase fonctionnent ensemble (sujet et verbe ; déterminant, nom et adjectif), et repérer les marques régulières de genre et de nombre de la chaine d'accords. | non couvert | cp-accords-choix | couverte |
| FRA-CP-38 | S'initier à la relation entre le sujet et le verbe, et observer les formes verbales fréquentes et régulières. | non couvert | cp-sujet-verbe-associer | couverte |
| FRA-CP-39 | Conjuguer être et avoir au présent de l'indicatif. | non couvert | cp-etre-avoir-associer | couverte |

## Questionner le monde CP

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| QLM-CP-01 | Distinguer ce qui est vivant, ce qui n'est pas vivant et ce qui est élaboré par des êtres vivants (nid, lait, laine). | validé sous réserve | cp-qlm-vivant-non-vivant, cp-qlm-vivant-associer | en cours |
| QLM-CP-02 | Justifier qu'un être est vivant par un critère simple : il bouge, grandit, se reproduit, se nourrit, perçoit ce qui l'entoure. | validé sous réserve | cp-qlm-cycle-de-vie, cp-qlm-cycle-de-vie-glisser | en cours |
| QLM-CP-03 | Nommer les parties du corps, les principales articulations et quelques os. | validé sous réserve | cp-qlm-corps-sens, cp-qlm-corps-puzzle | en cours |
| QLM-CP-04 | Identifier des règles d'hygiène de vie et les relier à la santé : sommeil, aliments variés, activité physique régulière, repos, lavage des mains et du corps, brossage des dents, limitation des temps d'écran. | validé | cp-qlm-hygiene, cp-qlm-hygiene-glisser | en cours |
| QLM-CP-05 | Reconnaître l'état solide ou liquide de l'eau, en particulier dans la nature. | validé sous réserve | cp-qlm-etats-eau | couverte |
| QLM-CP-06 | Reconnaître qu'un objet technique est fabriqué par des êtres humains, et relier un objet au matériau brut dont il vient. | validé sous réserve | cp-qlm-matiere, cp-qlm-matiere-associer | en cours |
| QLM-CP-07 | Identifier des activités de la vie quotidienne qui font appel à un objet technique, et le besoin auquel il répond. | validé | cp-qlm-objet-technique | en cours |
| QLM-CP-08 | Connaître des règles pour un usage responsable du numérique, et les risques associés. | validé sous réserve | cp-qlm-objets-numeriques | couverte |
| QLM-CP-09 | Mener une démarche d'investigation simple : observer, questionner, expérimenter, dire ce qu'on a trouvé. | non couvrable | - | non couverte |
| QLM-CP-10 | Utiliser le vocabulaire de position pour situer des éléments les uns par rapport aux autres (devant, derrière, à gauche, à droite, au-dessus, au-dessous, à côté). | non couvert | cp-qlm-vocabulaire-de-position, cp-qlm-position-associer | en cours |
| QLM-CP-11 | Se repérer sur un plan de la classe, de l'école ou de l'environnement proche : y situer un lieu ou un objet, y suivre un trajet. | validé sous réserve | cp-plan-de-la-classe | en cours |
| QLM-CP-12 | Distinguer les continents et les océans, et situer la France, sur un planisphère ou un globe. | non couvert | cp-qlm-situer-la-france | non couverte |
| QLM-CP-13 | Nommer et ordonner les mois de l'année et les saisons, et donner des caractéristiques de chaque saison. | validé | cp-qlm-saisons, cp-qlm-saisons-glisser | en cours |
| QLM-CP-14 | Situer des événements les uns par rapport aux autres sur une frise chronologique simple (avant, après, en même temps). | validé sous réserve | cp-frise-de-la-journee, cp-frise-glisser | couverte |
| QLM-CP-17 | Lire une température en degrés Celsius sur un thermomètre à liquide. | non couvert | - | non couverte |
| QLM-CP-18 | Décrire un environnement proche : nommer des êtres vivants qu'on y trouve et leur milieu de vie (sol, mare). | non couvert | cp-qlm-milieux-classer | couverte |
| QLM-CP-19 | Constater des modifications de l'environnement proche dues à des activités humaines. | non couvert | - | non couverte |
| QLM-CP-20 | Identifier des gestes simples qui protègent l'environnement proche de l'école, et savoir qu'on peut agir seul ou ensemble. | non couvert | cp-qlm-proteger-nature-classer | couverte |
| QLM-CP-21 | Développer un rapport sensible à la nature. | non couvrable | - | non couverte |
| QLM-CP-22 | Nommer les catégories d'aliments (fruits et légumes, viandes, poissons et œufs, produits laitiers, féculents et céréales, matières grasses, boissons) et leur origine. | non couvert | cp-qlm-aliments-classer | couverte |
| QLM-CP-23 | Repérer ce qui permet un mouvement du corps, et distinguer une articulation qui tourne d'une articulation qui se plie. | non couvert | - | non couverte |
| QLM-CP-24 | Observer un rythme d'activité quotidien : sommeil, activité physique, activité intellectuelle, repos. | non couvert | cp-qlm-rythme-journee-classer | couverte |
| QLM-CP-25 | Expliquer l'alternance du jour et de la nuit par la rotation de la Terre. | non couvert | - | non couverte |
| QLM-CP-26 | Connaître la structure du calendrier (année, mois, semaine, jour, heure) et se servir de ses représentations (calendrier, emploi du temps, roue des jours). | non couvert | cp-qlm-calendrier-choix | en cours |
| QLM-CP-27 | Comprendre que le temps passé ne revient pas, et se repérer dans la vie d'une personne et entre les générations. | non couvert | - | non couverte |
| QLM-CP-28 | Connaître l'usage des lieux de l'école, et identifier des repères de son quartier ou de sa commune. | non couvert | cp-qlm-lieux-relier | couverte |
| QLM-CP-29 | Comprendre comment et pourquoi passer du globe au planisphère. | non couvert | - | non couverte |
| QLM-CP-30 | Savoir que le monde est peuplé, et localiser les grands foyers de peuplement. | non couvert | - | non couverte |

## Langues vivantes CP

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| LVE-CP-01 | Comprendre à l'oral les consignes de classe, des mots familiers et des expressions très courantes, et y réagir par un geste ou une action. | non couvrable | - | non couverte |
| LVE-CP-02 | Reproduire un modèle oral court, en prononçant de manière compréhensible les mots et les formules mémorisés. | non couvrable | - | non couverte |
| LVE-CP-03 | Se présenter à l'oral, donner des informations très simples sur soi, les autres et sa journée, et répondre brièvement à une question. | non couvrable | - | non couverte |
| LVE-CP-06 | Être sensibilisé à une ressemblance ou à une différence culturelle (drapeaux, spécialités culinaires, fêtes calendaires). | validé | cp-anglais-culture | en cours |
| LVE-CP-07 | Nommer, décrire et dénombrer très simplement des personnes, des objets et des lieux, et les situer dans l'espace et dans le temps. | non couvrable | - | non couverte |
| LVE-CP-08 | Échanger très simplement : saluer, remercier, poser une question, donner une consigne, dire une émotion ou un souhait, signaler qu'on n'a pas compris. | non couvrable | - | non couverte |
| LVE-CP-09 | Aider une autre personne et animer un jeu collectif avec des mots isolés, des expressions simples et des gestes. | non couvrable | - | non couverte |

## Arts plastiques CP

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| ART-CP-01 | Représenter le monde environnant ou donner forme à son imaginaire, par le dessin et dans d'autres domaines (collage, modelage, sculpture, photographie). | non couvrable | - | non couverte |
| ART-CP-02 | Employer divers outils, dont numériques, pour représenter, et tenir compte de l'influence des outils, des supports, des matériaux et des gestes. | non couvrable | - | non couverte |
| ART-CP-03 | S'approprier par les sens la matière, le support et la couleur, observer les effets de ses gestes et de ses outils, et tirer parti du hasard. | non couvrable | - | non couverte |
| ART-CP-04 | Exprimer sa sensibilité et son imagination en expérimentant les effets des couleurs, des matériaux et des supports. | non couvrable | - | non couverte |
| ART-CP-06 | Exprimer ses émotions devant une œuvre ou une production, entendre et respecter celles des autres. | non couvrable | - | non couverte |
| ART-CP-07 | Raconter ou témoigner par des productions plastiques, et articuler le texte et l'image. | non couvrable | - | non couverte |
| ART-CP-08 | Transformer ou restructurer des images ou des objets. | non couvrable | - | non couverte |
| ART-CP-09 | Repérer les éléments du langage plastique dans une production : couleurs, formes, matières, support. | validé | cp-decrire-une-oeuvre | en cours |
| ART-CP-10 | Comparer quelques œuvres d'art. | validé | cp-arts-oeuvres-familles, cp-rapprocher-deux-oeuvres | couverte |
| ART-CP-12 | Mener à terme une production, seul ou en groupe, avec inventivité, en partageant l'espace et les outils, et la donner à voir. | non couvrable | - | non couverte |
| ART-CP-13 | S'exprimer devant un groupe sur sa production, sur celle de ses pairs et sur l'art. | non couvrable | - | non couverte |
| ART-CP-14 | Choisir parmi les images rencontrées, relier son univers visuel à la culture artistique et s'ouvrir à la diversité des pratiques. | non couvrable | - | non couverte |
| ART-CP-15 | S'approprier quelques œuvres de domaines et d'époques variés, et connaître diverses formes artistiques de représentation du monde. | non couvert | - | non couverte |

## Éducation musicale CP

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| MUS-CP-01 | Reproduire un modèle mélodique ou rythmique, chanter une mélodie simple avec une intonation juste, et une comptine ou un chant par imitation. | non couvrable | - | non couverte |
| MUS-CP-02 | Interpréter un chant avec expressivité (phrasé, articulation du texte), en respectant ses phrases musicales. | non couvrable | - | non couverte |
| MUS-CP-03 | Mobiliser son corps pour interpréter : respiration, articulation, posture. | non couvrable | - | non couverte |
| MUS-CP-04 | Décrire et comparer des éléments sonores de toute nature, et repérer leurs points communs et leurs contrastes. | non couvrable | - | non couverte |
| MUS-CP-06 | Comparer des musiques et identifier des ressemblances et des différences. | non couvrable | - | non couverte |
| MUS-CP-07 | Exprimer ses émotions, ses sentiments et ses préférences, écouter et respecter l'avis des autres. | non couvrable | - | non couverte |
| MUS-CP-08 | Expérimenter les paramètres du son et inventer une organisation simple à partir d'éléments sonores. | non couvrable | - | non couverte |
| MUS-CP-09 | Imaginer des représentations graphiques ou corporelles de la musique. | non couvrable | - | non couverte |
| MUS-CP-10 | Respecter les conditions d'une écoute attentive et les règles d'une production musicale collective. | non couvrable | - | non couverte |
| MUS-CP-11 | Connaître un lexique élémentaire de la musique et de la voix : timbre, hauteur, intensité, durée, tempo, formes simples ; fort, doux, aigu, grave, parlé, chanté. | validé sous réserve | cp-musique-vocabulaire | en cours |
| MUS-CP-12 | Repérer une organisation simple : récurrence d'une mélodie, d'un motif rythmique, d'un thème. | non couvrable | - | non couverte |
| MUS-CP-13 | Connaître quelques grandes œuvres du patrimoine et des repères simples dans l'espace et le temps. | non couvrable | - | non couverte |

## Éducation physique et sportive CP

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| EPS-CP-01 | Partir à un signal, courir vite et longtemps, franchir des obstacles horizontaux, sauter et lancer de manière variée. | non couvrable | - | non couverte |
| EPS-CP-02 | Explorer et utiliser des outils de mesure concrets pour repérer un résultat et ses progrès. | non couvrable | - | non couverte |
| EPS-CP-03 | Se déplacer en équilibre sur une surface réduite, en ligne droite sur un engin qui roule ou glisse, et dans l'eau. | non couvrable | - | non couverte |
| EPS-CP-04 | Connaître et respecter les règles pour ne pas se mettre en danger, selon l'activité et le lieu de pratique. | validé sous réserve | cp-eps-regles-de-securite | couverte |
| EPS-CP-05 | Explorer des actions artistiques, l'espace scénique et la posture d'artiste, et reproduire un enchaînement. | non couvrable | - | non couverte |
| EPS-CP-06 | Apprécier et décrire une prestation à l'aide d'un vocabulaire approprié. | non couvrable | - | non couverte |
| EPS-CP-07 | Se situer pour agir seul ou à plusieurs : reconnaître partenaires et adversaires, et les rôles dans une équipe. | non couvrable | - | non couverte |
| EPS-CP-08 | Connaître les règles d'un jeu collectif simple. | validé sous réserve | cp-eps-regles-jeu-collectif | couverte |
| EPS-CP-09 | Explorer les interactions dans le jeu : accepter de jouer avec les autres, et la victoire comme la défaite. | non couvrable | - | non couverte |
| EPS-CP-12 | Repérer des éléments visibles pour se situer dans un espace connu, sur le terrain, un plan ou une photographie. | non couvert | - | non couverte |
| EPS-CP-13 | Explorer de nouveaux équilibres : rouler vers l'avant, sauter le corps droit, se renverser, se déplacer sur un support vertical. | non couvrable | - | non couverte |
| EPS-CP-14 | Maîtriser des actions d'opposition simples et explorer toute la zone de jeu. | non couvrable | - | non couverte |

## Enseignement moral et civique CP

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| EMC-CP-01 | Comprendre ses émotions et ses sentiments, leur origine et leurs manifestations : joie, tristesse, peur, colère, dégoût, surprise. | validé sous réserve | cp-emc-emotions-autrui | en cours |
| EMC-CP-02 | Comprendre qu'un manquement à une règle a des conséquences pour son auteur et pour celui qui le subit, et que tous les manquements n'ont pas la même gravité. | validé sous réserve | cp-emc-permis-interdit | en cours |
| EMC-CP-03 | Savoir à quel adulte de l'école s'adresser selon son besoin. | validé sous réserve | cp-emc-exclusion | en cours |
| EMC-CP-06 | S'approprier les règles de l'école : les connaître, en comprendre le sens et l'utilité. | validé sous réserve | cp-emc-regles-de-vie | couverte |
| EMC-CP-08 | Identifier le drapeau français et reconnaître La Marseillaise, comme symboles de la République. | validé | cp-emc-symboles | en cours |
| EMC-CP-10 | Savoir que les enfants ont des droits (Convention internationale des droits de l'enfant, 1989). | validé sous réserve | cp-emc-droits-enfant | couverte |
| EMC-CP-12 | Participer à une discussion réglée : écouter, poser des questions, distinguer ce qu'un autre dit ou fait de ses propres réactions et jugements. | non couvrable | - | non couverte |
| EMC-CP-13 | Identifier le rôle des différents adultes de l'école et les respecter. | validé | cp-emc-roles-ecole-commune | en cours |
| EMC-CP-15 | Savoir que les droits de l'élève à l'école, comme la sécurité physique ou le droit d'apprendre, impliquent des devoirs. | non couvert | cp-emc-droits-devoirs-classer | couverte |
| EMC-CP-16 | Trouver une réponse appropriée à un besoin exprimé. | non couvert | cp-emc-besoins-choix | couverte |
| EMC-CP-17 | Consolider sa confiance en soi et acquérir une estime de soi. | non couvrable | - | non couverte |
| EMC-CP-18 | Développer son autonomie, prendre des initiatives et faire des choix sans craindre de se tromper. | non couvrable | - | non couverte |
| EMC-CP-19 | Identifier les risques et les dangers de son environnement immédiat et adopter un comportement adapté. | non couvert | cp-emc-dangers-classer | couverte |
| EMC-CP-20 | Respecter les équipements de la collectivité, condition du partage de biens communs. | non couvert | cp-emc-biens-communs-classer | couverte |
| EMC-CP-21 | Avoir conscience de son intégrité, connaître et respecter les règles élémentaires de l'intimité personnelle. | non couvert | cp-emc-intimite-choix | couverte |

## Mathématiques CM1

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| MAT-CM1-01 | Lire, écrire et décomposer les nombres entiers jusqu'à 999 999, les comparer, encadrer, intercaler et ordonner, et les placer et les repérer sur une demi-droite graduée. | validé sous réserve | cm1-grands-nombres, cm1-grands-nombres-glisser, cm1-droite-entiers | en cours |
| MAT-CM1-02 | Connaître des faits numériques usuels relatifs aux nombres entiers, dont les tables d'addition et de multiplication. | validé | cm1-tables-multiplication, cm1-tables-memory | en cours |
| MAT-CM1-03 | Multiplier un nombre entier par 10, 100 ou 1 000, et un nombre entier inférieur à 10 par un nombre entier de dizaines ou de centaines. | validé | cm1-multiplications-divisions-10-100 | en cours |
| MAT-CM1-04 | Poser et effectuer des multiplications de deux nombres entiers. | validé | cm1-multiplication-posee | couverte |
| MAT-CM1-05 | Poser et effectuer des divisions euclidiennes avec un diviseur à un chiffre. | validé sous réserve | cm1-division-posee | couverte |
| MAT-CM1-06 | Interpréter, représenter, lire, écrire et comparer des fractions, y compris supérieures à 1, et les placer et les repérer sur une demi-droite graduée. | validé | cm1-fractions, cm1-fractions-associer, cm1-fractions-glisser, cm1-droite-fractions | en cours |
| MAT-CM1-07 | Résoudre des problèmes additifs ou mixtes en deux ou trois étapes. | validé | cm1-problemes-etapes | couverte |
| MAT-CM1-08 | Connaître et utiliser les unités de longueur (du millimètre au kilomètre), de masse (du milligramme à la tonne) et de contenance (du millilitre à l'hectolitre), leurs symboles et leurs relations, et comparer des mesures. | validé sous réserve | cm1-mesures, cm1-mesures-associer, cm1-mesures-glisser | en cours |
| MAT-CM1-09 | Savoir ce qu'est le périmètre d'une figure plane, déterminer celui d'un polygone avec une règle graduée, et résoudre des problèmes liant les côtés d'un polygone et son périmètre. | validé sous réserve | cm1-perimetre | en cours |
| MAT-CM1-10 | Comparer et mesurer des durées entre deux instants affichés sur une horloge, et résoudre des problèmes de durées en une ou deux étapes, en heures et minutes. | validé sous réserve | cm1-problemes-durees | en cours |
| MAT-CM1-11 | Utiliser la règle, l'équerre et le compas pour reproduire ou construire des figures planes et leurs assemblages. | non couvrable | - | non couverte |
| MAT-CM1-12 | Compléter une figure pour la rendre symétrique, et construire sur papier quadrillé la figure symétrique d'une figure, par rapport à une droite horizontale ou verticale. | non couvrable | - | non couverte |
| MAT-CM1-13 | Comparer, dénombrer et construire des collections en les organisant, et utiliser les relations entre les unités de numération. | non couvert | cm1-unites-numeration-choix | couverte |
| MAT-CM1-14 | Reconnaître les multiples de 2, de 5 et de 10, et dire si un nombre est un multiple ou un diviseur d'un autre (multiple ou diviseur de 10 au plus). | non couvert | cm1-multiples-diviseurs-classer | couverte |
| MAT-CM1-15 | Passer d'une fraction supérieure à 1 à la somme d'un entier et d'une fraction inférieure à 1, dans les deux sens, et encadrer une fraction par deux entiers consécutifs. | non couvert | cm1-fractions-sommes-relier | couverte |
| MAT-CM1-16 | Additionner et soustraire des fractions. | non couvert | cm1-fractions-calculs-choix | couverte |
| MAT-CM1-17 | Déterminer une fraction d'une quantité ou d'une grandeur (un tiers de 12 billes, un quart de 100 mètres). | non couvert | cm1-fraction-quantite-saisie | couverte |
| MAT-CM1-18 | Interpréter, représenter, lire et écrire des fractions décimales et des nombres décimaux, et passer d'une écriture à l'autre. | non couvert | cm1-ecritures-decimales-relier | en cours |
| MAT-CM1-19 | Utiliser les relations entre unités, dixièmes et centièmes, décomposer une fraction décimale supérieure à 1, et donner la partie entière et l'arrondi à l'entier d'un nombre décimal. | non couvert | cm1-partie-entiere-arrondi-choix | couverte |
| MAT-CM1-20 | Comparer, encadrer, intercaler et ordonner des fractions décimales et des nombres décimaux, et les placer et les repérer sur une demi-droite graduée. | non couvert | - | non couverte |
| MAT-CM1-21 | Connaître quelques relations entre des fractions usuelles et l'écriture décimale de fractions usuelles. | non couvert | cm1-fractions-decimales-relier | couverte |
| MAT-CM1-22 | Multiplier et diviser un nombre décimal par 10. | non couvert | cm1-decimaux-fois-dix-relier | couverte |
| MAT-CM1-23 | Ajouter ou soustraire à un nombre décimal des unités, dizaines, centaines, dixièmes ou centièmes sans retenue, et ajouter ou soustraire 8, 9, 18, 19, 28, 29, 38 ou 39 à un nombre. | non couvert | cm1-calcul-mental-decimaux-choix | couverte |
| MAT-CM1-24 | Multiplier un nombre entier par 4, par 5 ou par 8, et utiliser la distributivité de la multiplication dans des cas simples. | non couvert | cm1-multiplier-4-5-8-saisie | couverte |
| MAT-CM1-25 | Estimer le résultat d'une opération. | non couvert | cm1-ordre-grandeur-choix | couverte |
| MAT-CM1-26 | Effectuer un calcul contenant des parenthèses. | non couvert | cm1-calculs-parentheses-choix | couverte |
| MAT-CM1-27 | Poser et effectuer des additions et des soustractions de nombres décimaux, et des multiplications d'un nombre décimal par un entier inférieur à 10. | non couvert | - | non couverte |
| MAT-CM1-28 | Résoudre des problèmes additifs en une étape, des types « parties-tout » et « comparaison ». | non couvert | cm1-problemes-additifs-saisie | couverte |
| MAT-CM1-29 | Résoudre des problèmes multiplicatifs de type « parties-tout » en une étape et des problèmes de comparaison multiplicative. | non couvert | cm1-problemes-multiplicatifs-choix | couverte |
| MAT-CM1-30 | Résoudre des problèmes de dénombrement et des problèmes d'optimisation. | non couvert | - | non couverte |
| MAT-CM1-31 | Trouver le nombre manquant dans une égalité à trous, trouver un nombre inconnu représenté par un symbole ou une lettre, et résoudre des problèmes algébriques. | non couvert | cm1-egalites-inconnues-saisie | couverte |
| MAT-CM1-32 | Exécuter un programme de calcul. | non couvert | cm1-programmes-calcul-saisie | couverte |
| MAT-CM1-33 | Trouver la règle d'une suite de nombres ou de motifs, et la poursuivre. | non couvert | cm1-suites-regles-choix | couverte |
| MAT-CM1-34 | Choisir une unité adaptée, connaître quelques longueurs et masses de référence, et estimer une longueur, une distance ou une masse. | non couvert | cm1-longueurs-masses-relier | couverte |
| MAT-CM1-35 | Comparer et déterminer des aires, et les exprimer en centimètres carrés. | non couvert | - | non couverte |
| MAT-CM1-36 | Utiliser le lexique et les notations des angles, et comparer des angles. | non couvert | - | non couverte |
| MAT-CM1-37 | Lire l'heure sur une horloge à aiguilles et positionner les aiguilles, en heures et minutes. | non couvert | - | non couverte |
| MAT-CM1-38 | Reconnaître et nommer les figures planes d'après leur définition et leurs propriétés (triangles particuliers, quadrilatère, carré, rectangle, losange, cercle et disque). | non couvert | - | non couverte |
| MAT-CM1-39 | Reconnaître si une figure possède un ou plusieurs axes de symétrie. | non couvert | - | non couverte |
| MAT-CM1-40 | Connaître le vocabulaire et les codes usuels de la géométrie, et reconnaître des droites perpendiculaires et parallèles. | non couvert | - | non couverte |
| MAT-CM1-41 | Nommer et décrire des solides (cube, boule, pavé, cône, pyramide, cylindre, prisme droit), et connaître le nombre et la nature de leurs faces. | non couvert | - | non couverte |
| MAT-CM1-42 | Reconnaître un patron d'un cube. | non couvert | - | non couverte |
| MAT-CM1-43 | Construire un cube, un pavé, une pyramide ou un prisme droit, et un patron d'un cube. | non couvrable | - | non couverte |
| MAT-CM1-44 | Connaître le vocabulaire des déplacements, et comprendre, utiliser et produire une suite d'instructions qui décrit un déplacement. | non couvert | - | non couverte |
| MAT-CM1-45 | Résoudre des problèmes portant sur des assemblages de cubes. | non couvert | - | non couverte |
| MAT-CM1-46 | Recueillir des données et les présenter dans un tableau, un diagramme en barres ou un ensemble de points dans un repère. | non couvrable | - | non couverte |
| MAT-CM1-47 | Lire et interpréter un tableau à simple ou double entrée, un diagramme en barres ou une courbe, et résoudre des problèmes avec ces données. | non couvert | - | non couverte |
| MAT-CM1-48 | Identifier une expérience aléatoire et toutes ses issues possibles, et employer les mots impossible, possible, certain, probable, peu probable et une chance sur deux. | non couvert | cm1-hasard-classer | couverte |
| MAT-CM1-49 | Comparer des issues ou des évènements selon leur probabilité, reconnaître une situation d'équiprobabilité, et comprendre que deux issues possibles n'ont pas toujours une chance sur deux chacune. | non couvert | cm1-probabilites-comparer-classer | couverte |
| MAT-CM1-50 | Identifier une situation de proportionnalité et résoudre un problème de proportionnalité entre des grandeurs. | non couvert | cm1-proportionnalite-choix | couverte |

## Français CM1

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| FRA-CM1-01 | Lire sans effort un texte d'une page, silencieusement ou à voix haute. | non couvert | cm1-lire-et-restituer, cm1-lire-texte-choix | non couverte |
| FRA-CM1-02 | Comprendre seul un texte ou un document simple : repérer les informations explicites, pointer des informations implicites et répondre à des questions. | validé | cm1-comprehension | en cours |
| FRA-CM1-03 | Repérer à qui ou à quoi renvoie un pronom dans un texte. | validé | cm1-substituts | couverte |
| FRA-CM1-04 | Écrire des textes variés et cohérents (raconter, expliquer, donner son avis, imaginer une suite), en s'aidant d'un brouillon. | non couvrable | - | non couverte |
| FRA-CM1-05 | Améliorer tout ou partie de son texte à partir des pistes du professeur ou de ses pairs. | non couvrable | - | non couverte |
| FRA-CM1-06 | Repérer le sujet et son nom noyau, et accorder le verbe aux temps étudiés (présent, imparfait, futur, passé composé), y compris quand le temps ou le sujet change. | validé sous réserve | cm1-accord-sujet-verbe | en cours |
| FRA-CM1-07 | Maîtriser les variations régulières en genre et en nombre du nom, de l'adjectif et du déterminant, et la chaîne d'accords du groupe nominal. | validé sous réserve | cm1-accords-groupe-nominal | couverte |
| FRA-CM1-09 | Conjuguer au présent, à l'imparfait, au futur et au passé composé être, avoir, les verbes des premier et deuxième groupes, et faire, aller, dire, venir, pouvoir, voir, vouloir, prendre. | validé sous réserve | cm1-conjugaison-present | en cours |
| FRA-CM1-10 | Exercer sa vigilance sur les codes de l'écrit : majuscules et ponctuation. | validé sous réserve | cm1-reperes, cm1-phrase-ponctuee-glisser | couverte |
| FRA-CM1-11 | Comprendre et utiliser les notions de synonymie et d'antonymie. | validé sous réserve | cm1-antonymes, cm1-synonymes, cm1-synonymes-associer, cm1-antonymes-memory | couverte |
| FRA-CM1-13 | Lire à voix haute un texte court préparé, à 110 mots par minute en moyenne, avec aisance et expressivité, en respectant la ponctuation et les groupes de sens. | non couvrable | - | non couverte |
| FRA-CM1-14 | Mémoriser de plus en plus de mots fréquents et irréguliers. | non couvert | - | non couverte |
| FRA-CM1-15 | Distinguer un extrait de théâtre, un poème et un texte narratif, et repérer les caractéristiques principales des genres. | non couvert | - | non couverte |
| FRA-CM1-16 | Donner la nature et la source d'un document, et repérer des informations dans un document composite. | non couvert | - | non couverte |
| FRA-CM1-17 | S'approprier une œuvre : la relier à une œuvre lue en classe, à ses expériences et à ses connaissances, varier ses lectures et persévérer. | non couvrable | - | non couverte |
| FRA-CM1-18 | Se construire une culture littéraire à partir d'œuvres complètes : héroïnes et héros, merveilleux et étrange, autres vies, morale, poésie, rapport aux autres. | non couvrable | - | non couverte |
| FRA-CM1-19 | Copier et produire des textes à la main, avec des stratégies de copie. | non couvrable | - | non couverte |
| FRA-CM1-20 | Écrire pour réfléchir, apprendre et mémoriser : trier des informations, expliquer un point de vue, reformuler une leçon, appliquer une règle. | non couvrable | - | non couverte |
| FRA-CM1-21 | Écouter et comprendre un message, un texte ou un média entendu, reconnaître le genre de discours et dire sa sensibilité. | non couvrable | - | non couverte |
| FRA-CM1-22 | Produire un oral clair et organisé, et faire vivre un texte par une lecture expressive devant un public. | non couvrable | - | non couverte |
| FRA-CM1-23 | Participer à un échange en respectant les codes de la communication, en ajustant son propos, et porter un regard critique sur l'oral produit. | non couvrable | - | non couverte |
| FRA-CM1-24 | Approfondir le vocabulaire du cycle 2, mémoriser des mots et des expressions de toutes les disciplines, et les employer à bon escient. | non couvert | - | non couverte |
| FRA-CM1-25 | Employer à bon escient un mot polysémique dans différentes disciplines. | non couvert | cm1-mots-disciplines-choix | couverte |
| FRA-CM1-26 | Chercher le sens d'un mot inconnu à l'aide de sa formation et du contexte. | non couvert | cm1-mot-inconnu-choix | couverte |
| FRA-CM1-27 | Établir des relations de forme et de sens entre les mots. | non couvert | cm1-formation-mots-associer | couverte |
| FRA-CM1-28 | Écrire correctement les mots fréquents en s'appuyant sur les régularités et sur la formation des mots. | non couvert | cm1-mots-composer-puzzle | couverte |
| FRA-CM1-29 | Identifier les trois types de phrases (déclaratif, interrogatif, impératif) et les formes négative et exclamative, comprendre leurs effets et passer de l'un à l'autre. | non couvert | cm1-types-phrases-choix | couverte |
| FRA-CM1-30 | Distinguer et produire différentes tournures de l'interrogation, avec le point d'interrogation. | non couvert | cm1-interrogation-choix | couverte |
| FRA-CM1-31 | Identifier le verbe conjugué et le groupe sujet, dont ses différents types (pronom personnel, groupe nominal, plusieurs noms). | non couvert | cm1-verbe-sujet-choix | couverte |
| FRA-CM1-32 | Distinguer le complément d'objet, direct ou indirect, du groupe circonstanciel, à l'aide des manipulations (déplacer, supprimer, remplacer, ajouter, encadrer). | non couvert | cm1-complements-choix | couverte |
| FRA-CM1-33 | Se familiariser avec les notions de nature et de fonction. | non couvert | cm1-nature-fonction-choix | couverte |
| FRA-CM1-34 | Identifier et nommer les déterminants (articles, possessifs, démonstratifs), les conjonctions de coordination et les adverbes fréquents. | non couvert | cm1-classes-mots-classer | couverte |
| FRA-CM1-35 | Distinguer les pronoms personnels sujets et compléments, et remplacer un groupe nominal par le pronom qui convient. | non couvert | cm1-pronoms-choix | couverte |
| FRA-CM1-36 | Repérer un groupe nominal, nommer ses éléments et son nom noyau, et aborder l'épithète. | non couvert | cm1-groupe-nominal-classer | couverte |
| FRA-CM1-37 | Identifier les classes de mots qui varient, leurs critères de variation (genre, nombre, personne, temps) et les variations des déterminants. | non couvert | cm1-variables-invariables-classer | couverte |
| FRA-CM1-38 | Repérer le nom noyau qui commande l'accord, transformer le genre et le nombre d'un groupe nominal et justifier les variations. | non couvert | cm1-accords-transformer-choix | couverte |
| FRA-CM1-39 | Distinguer les variations du verbe de celles du nom (tu élèves, des élèves). | non couvert | cm1-nom-ou-verbe-classer | couverte |
| FRA-CM1-40 | Accorder le participe passé avec le sujet quand l'auxiliaire est être. | non couvert | cm1-participe-etre-puzzle | couverte |
| FRA-CM1-41 | Connaître la composition du passé composé, retrouver l'infinitif du verbe et le mettre à la forme négative en plaçant bien la négation. | non couvert | cm1-passe-compose-choix | couverte |
| FRA-CM1-42 | Identifier dans la terminaison la marque de temps et la marque de personne, et repérer les variations du radical de certains verbes du premier groupe. | non couvert | cm1-marques-verbe-classer | couverte |

## Histoire-géographie CM1

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| HG-CM1-01 | Situer le Moyen Âge sur une frise chronologique (476-1492) et y identifier la période du XIe au XIIIe siècle. | validé | cm1-histoire-geographie-situer-dans-le-temps, cm1-periodes-glisser | en cours |
| HG-CM1-02 | Ordonner des événements étudiés au CM1, d'un thème à l'autre, et les organiser sur une frise chronologique. | validé | cm1-histoire-geographie-situer-dans-le-temps, cm1-faits-dates-glisser | en cours |
| HG-CM1-05 | Nommer François Ier, Henri IV et Louis XIV et situer leurs règnes sur une frise chronologique. | validé | cm1-histoire-geographie-nommer-en-histoire, cm1-histoire-geographie-situer-dans-le-temps | en cours |
| HG-CM1-06 | Associer François Ier au mécénat et à la Renaissance, Henri IV à la pacification du royaume (édit de Nantes) et Louis XIV à l'affirmation de son pouvoir absolu (Versailles). | validé | cm1-histoire-geographie-nommer-en-histoire | en cours |
| HG-CM1-07 | Situer et ordonner les événements marquants de l'année 1789 (États généraux, prise de la Bastille, abolition des privilèges, Déclaration des droits de l'homme et du citoyen, marche des femmes à Versailles) et savoir qu'ils mettent fin à la monarchie absolue et à l'Ancien Régime. | validé | cm1-histoire-geographie-nommer-en-histoire, cm1-histoire-geographie-situer-dans-le-temps | en cours |
| HG-CM1-09 | Localiser et nommer les aires régionales sur un planisphère. | non couvert | cm1-histoire-geographie-carte-et-planisphere | non couverte |
| HG-CM1-12 | Identifier les principaux modes de transport de personnes et leurs infrastructures, et associer un mode de déplacement à la distance et à la durée du trajet. | validé | cm1-histoire-geographie-nommer-en-geographie, cm1-geographie-puzzle | en cours |
| HG-CM1-13 | Identifier la provenance des principaux aliments consommés, distinguer un produit agricole d'un produit transformé et connaître la chaîne de production d'un aliment. | validé | cm1-histoire-geographie-nommer-en-geographie, cm1-geographie-puzzle | en cours |
| HG-CM1-14 | Comprendre un document (texte, carte, image) : identifier sa nature, sa date et son auteur, et en extraire une information. | validé | cm1-histoire-geographie-lire-un-document | en cours |
| HG-CM1-15 | Décrire les cadres de la vie au Moyen Âge : la seigneurie, la paroisse et les fonctions d'un château. | non couvert | - | non couverte |
| HG-CM1-16 | Décrire les modes de vie des seigneurs, des paysannes et des paysans, et des habitants des villes. | non couvert | - | non couverte |
| HG-CM1-17 | Connaître le rôle de l'Église au Moyen Âge (assistance, enseignement) et différencier l'art roman de l'art gothique. | non couvert | - | non couverte |
| HG-CM1-18 | Décrire la société d'Ancien Régime, divisée en trois ordres (clergé, noblesse, tiers état) et composée surtout de paysans, et le rôle des femmes à la cour de Versailles. | non couvert | - | non couverte |
| HG-CM1-19 | Connaître les progrès techniques qui ont permis la navigation au grand large et situer les voyages de Christophe Colomb (1492) et de Magellan (1519-1522). | non couvert | - | non couverte |
| HG-CM1-20 | Localiser les premiers empires coloniaux en Amérique et citer des conséquences des conquêtes sur les populations amérindiennes. | non couvert | - | non couverte |
| HG-CM1-21 | Connaître la traite des esclaves entre l'Afrique et l'Amérique et les conditions de vie des esclaves dans une plantation. | non couvert | - | non couverte |
| HG-CM1-22 | Connaître les échanges commerciaux avec les colonies et nommer quelques denrées qui en sont issues. | non couvert | - | non couverte |
| HG-CM1-23 | Décrire le contexte social, économique et intellectuel du royaume de France en 1789 et citer des idées des Lumières. | non couvert | - | non couverte |
| HG-CM1-24 | Citer les principaux droits énoncés dans la Déclaration des droits de l'homme et du citoyen et reconnaître les nouveaux principes d'organisation de la société. | non couvert | - | non couverte |
| HG-CM1-25 | Décrire la diversité des pratiques alimentaires dans le monde et les différences entre un pays riche et un pays en développement. | non couvert | - | non couverte |
| HG-CM1-26 | Identifier des manifestations de l'inégal accès à l'eau, à la santé ou à l'éducation dans le monde. | non couvert | - | non couverte |
| HG-CM1-27 | Identifier la diversité des usages d'Internet. | non couvert | - | non couverte |
| HG-CM1-28 | Savoir qu'Internet fonctionne grâce à un réseau de câbles, continentaux et sous-marins, et de satellites qui relient les aires régionales. | non couvert | - | non couverte |
| HG-CM1-29 | Décrire l'inégal accès à Internet dans le monde et en France. | non couvert | - | non couverte |
| HG-CM1-30 | Écrire en histoire et en géographie, raconter et réaliser une production graphique (carte, schéma). | non couvrable | - | non couverte |

## Langues vivantes CM1

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| LVE-CM1-01 | Comprendre à l'oral les consignes de classe, un message court sur un sujet familier et le fil d'une histoire simple. | non couvrable | - | non couverte |
| LVE-CM1-02 | Prendre part à une conversation simple : saluer, poser une question et y répondre, donner une consigne, dire une émotion, faire clarifier un point, prendre congé. | non couvrable | - | non couverte |
| LVE-CM1-03 | Parler en continu en phrases simples et juxtaposées : se présenter, présenter les autres, décrire, raconter, dire ses goûts. | non couvrable | - | non couverte |
| LVE-CM1-04 | Reconnaître à l'écrit des mots de l'environnement proche et des thèmes culturels ou disciplinaires travaillés en classe. | validé sous réserve | cm1-anglais, cm1-anglais-memory, cm1-anglais-puzzle | couverte |
| LVE-CM1-05 | Lire et comprendre un message, une consigne ou une description courts et simples, en s'appuyant sur les mots familiers. | non couvert | cm1-anglais-lire-texte, cm1-anglais-message-choix | couverte |
| LVE-CM1-06 | Écrire des mots et des expressions isolés pour nommer, caractériser et dénombrer, pour parler de ses activités et pour donner la date du jour. | non couvert | cm1-anglais-ecrire-mots | non couverte |
| LVE-CM1-07 | Identifier une ressemblance ou une différence culturelle, et la signaler par un geste ou une formule simple. | validé sous réserve | cm1-anglais | en cours |
| LVE-CM1-08 | Prononcer de manière compréhensible les mots et les expressions mémorisés. | non couvrable | - | non couverte |
| LVE-CM1-09 | Reconnaître à l'écrit des mots et des verbes des activités quotidiennes, et des mots de la famille, du caractère, des fournitures scolaires et des ustensiles de cuisine. | non couvert | - | non couverte |
| LVE-CM1-10 | Reconnaître la nature d'un document à sa mise en forme (bande dessinée, carte postale, publicité, poème, chanson) et en tirer des informations simples grâce au titre et aux images. | non couvert | - | non couverte |
| LVE-CM1-11 | Comprendre les étapes et les ingrédients d'une recette illustrée, et suivre une consigne à l'impératif affirmatif. | non couvert | - | non couverte |
| LVE-CM1-12 | Lire les nombres écrits en lettres, en s'appuyant sur leur terminaison et leur composition. | non couvert | - | non couverte |
| LVE-CM1-13 | Repérer dans des phrases simples l'affirmation, la négation et quelques connecteurs. | non couvert | - | non couverte |
| LVE-CM1-14 | Copier des mots et des textes courts, et écrire sous la dictée des mots connus. | non couvrable | - | non couverte |
| LVE-CM1-15 | Écrire quelques phrases d'après un modèle : se présenter, donner des informations sur soi et son environnement, dire ses goûts et son accord, rédiger un courrier court. | non couvrable | - | non couverte |
| LVE-CM1-16 | Traduire une consigne simple pour aider un camarade à la comprendre. | non couvert | - | non couverte |
| LVE-CM1-17 | Dire le besoin d'une autre personne, attirer l'attention sur une information, accueillir et participer à un travail collectif, avec des mots simples et des gestes. | non couvrable | - | non couverte |

## Arts plastiques CM1

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| ART-CM1-01 | Représenter le monde environnant ou donner forme à son imaginaire dans divers domaines (dessin, collage, modelage, sculpture, photographie, vidéo). | non couvrable | - | non couverte |
| ART-CM1-02 | Donner une valeur expressive à l'écart entre sa représentation et la réalité, et à l'autonomie de son geste. | non couvrable | - | non couverte |
| ART-CM1-03 | Expérimenter les qualités physiques des matériaux et les effets du geste et de l'instrument. | non couvrable | - | non couverte |
| ART-CM1-04 | Inventer, fabriquer, transformer ou détourner un objet, associer des éléments divers et travailler en volume. | non couvrable | - | non couverte |
| ART-CM1-05 | Reconnaître des modalités de présentation d'une production ou d'une œuvre (cadre, socle, lieu, place du spectateur) et leur effet. | non couvrable | - | non couverte |
| ART-CM1-06 | Choisir, organiser et mobiliser des gestes, des outils et des matériaux selon les effets qu'ils produisent. | non couvrable | - | non couverte |
| ART-CM1-07 | Repérer dans une œuvre le rôle de la matière et de la couleur dans l'effet qu'elle produit. | non couvert | - | non couverte |
| ART-CM1-08 | Décrire une œuvre d'art étudiée, ses productions et celles de ses pairs avec un vocabulaire spécifique. | non couvert | cm1-arts-decrire-une-oeuvre-lexique | non couverte |
| ART-CM1-09 | Exprimer avec justesse ses émotions devant une réalisation ou une œuvre. | non couvrable | - | non couverte |
| ART-CM1-10 | Mettre sa pratique en relation avec celle des artistes et justifier les choix qui mènent de son intention à sa réalisation. | non couvrable | - | non couverte |
| ART-CM1-11 | Rechercher une expression personnelle en s'éloignant des stéréotypes. | non couvrable | - | non couverte |
| ART-CM1-12 | Utiliser des outils informatiques de travail de l'image et de recherche d'information au service de sa pratique. | non couvrable | - | non couverte |
| ART-CM1-13 | Raconter ou témoigner par des images fixes ou animées, en deux ou trois dimensions. | non couvrable | - | non couverte |
| ART-CM1-14 | Mener un projet, seul ou en groupe : outils et compétences nécessaires, étapes, contraintes, part de chacun, place du spectateur. | non couvrable | - | non couverte |
| ART-CM1-15 | Repérer des a priori et des stéréotypes culturels et artistiques pour les dépasser. | non couvrable | - | non couverte |
| ART-CM1-16 | Identifier quelques caractéristiques qui inscrivent une œuvre dans une aire géographique ou culturelle et dans un temps. | non couvert | - | non couverte |
| ART-CM1-17 | Proposer d'une œuvre une compréhension personnelle argumentée. | non couvrable | - | non couverte |
| ART-CM1-18 | Distinguer des catégories d'images et leurs procédés : dessinée, peinte, photographiée, filmée ; artistique, scientifique ou documentaire. | non couvert | - | non couverte |

## Éducation musicale CM1

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| MUS-CM1-01 | Reproduire et interpréter un modèle mélodique et rythmique, mémoriser un chant, le chanter par cœur avec une intonation juste et soutenir un bref moment en solo. | non couvrable | - | non couverte |
| MUS-CM1-02 | Tenir sa partie dans un bref moment de polyphonie. | non couvrable | - | non couverte |
| MUS-CM1-03 | Interpréter un chant avec expressivité, en mobilisant son corps ou des instruments, et identifier ses difficultés. | non couvrable | - | non couverte |
| MUS-CM1-04 | Décrire et comparer des éléments sonores de contextes, d'aires et de temps différents. | non couvrable | - | non couverte |
| MUS-CM1-05 | Repérer une organisation simple dans un extrait (répétition, thème) et en déduire une forme : couplet et refrain, ABA. | non couvrable | - | non couverte |
| MUS-CM1-06 | Connaître les principales caractéristiques de l'orchestre symphonique. | non couvrable | - | non couverte |
| MUS-CM1-07 | Associer une œuvre écoutée à des connaissances d'autres domaines, et la situer dans une aire et un temps. | non couvrable | - | non couverte |
| MUS-CM1-08 | Expérimenter les paramètres du son, inventer une organisation simple à partir de sources sonores et l'interpréter. | non couvrable | - | non couverte |
| MUS-CM1-09 | Imaginer des représentations graphiques pour organiser une succession de sons. | non couvrable | - | non couverte |
| MUS-CM1-10 | Exprimer ses goûts au-delà du ressenti immédiat, argumenter un jugement sur une musique, écouter et respecter le point de vue des autres. | non couvrable | - | non couverte |
| MUS-CM1-11 | Identifier et nommer des ressemblances et des différences dans deux extraits musicaux. | non couvrable | - | non couverte |
| MUS-CM1-12 | Connaître un vocabulaire simple pour décrire la musique et le son : nuances, tempo, caractère, hauteur, timbre, durée, intensité, interprétation. | non couvert | cm1-musique-vocabulaire-relier | couverte |
| MUS-CM1-13 | Argumenter un choix d'interprétation collective et respecter les règles du travail musical collectif. | non couvrable | - | non couverte |

## Éducation physique et sportive CM1

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| EPS-CM1-01 | Courir vite, longtemps, en relais et en franchissant des obstacles, sauter et lancer avec une course d'élan réduite. | non couvrable | - | non couverte |
| EPS-CM1-02 | Accepter le déséquilibre dans l'eau et s'y déplacer de différentes façons, en équilibre horizontal. | non couvrable | - | non couverte |
| EPS-CM1-03 | Se déplacer de manière coordonnée sur une paroi verticale, et circuler ou glisser avec un moyen de locomotion. | non couvrable | - | non couverte |
| EPS-CM1-04 | S'orienter dans un espace partiellement connu à l'aide de repères simples et variés. | non couvrable | - | non couverte |
| EPS-CM1-05 | Enrichir ses actions artistiques et un enchaînement mémorisé, se coordonner dans l'espace scénique et se présenter en artiste. | non couvrable | - | non couverte |
| EPS-CM1-06 | Apprécier une prestation avec précision et donner des conseils. | non couvrable | - | non couverte |
| EPS-CM1-07 | Mener un projet d'action individuel ou collectif et orienter ses déplacements vers la cible. | non couvrable | - | non couverte |
| EPS-CM1-08 | Coordonner plusieurs actions d'opposition. | non couvrable | - | non couverte |
| EPS-CM1-09 | Faire respecter les règles du jeu et coopérer dans l'organisation du jeu. | validé sous réserve | cm1-eps-roles | couverte |
| EPS-CM1-10 | Agir en sécurité pour soi et pour les autres dans des situations simples. | validé sous réserve | cm1-eps-effets-activite | en cours |
| EPS-CM1-11 | Mesurer avec précision une action motrice, sans porter de jugement de valeur. | non couvrable | - | non couverte |
| EPS-CM1-12 | Construire de nouveaux équilibres : rouler vers l'arrière, varier les positions en l'air, se déplacer renversé, se suspendre. | non couvrable | - | non couverte |

## Enseignement moral et civique CM1

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| EMC-CM1-02 | Identifier une atteinte à la personne d'autrui, y compris les cyberviolences et le harcèlement en ligne, connaître la règle et le droit, et savoir alerter. | validé | cm1-emc-atteinte-autrui | en cours |
| EMC-CM1-03 | Identifier une situation où l'égalité n'est pas respectée ou une discrimination, et respecter l'autre dans sa diversité (croyances, convictions). | validé | cm1-emc-respect-differences | couverte |
| EMC-CM1-04 | Connaître les règles de civilité en société, identifier les incivilités et comprendre pourquoi elles nuisent à la vie en commun. | validé | cm1-emc-regles-vie-collective | en cours |
| EMC-CM1-06 | Comprendre la notion d'égalité en droit et la notion de fraternité, valeur et principe de la République. | validé | cm1-emc-principes-republique, cm1-emc-principes-puzzle | couverte |
| EMC-CM1-10 | Connaître la signification du mot « démocratie » et le fonctionnement du suffrage direct. | validé | cm1-emc-vote-election | en cours |
| EMC-CM1-11 | Interroger une information trouvée en ligne : sa source, son émetteur, son récepteur, le lien entre le texte et l'image. | validé sous réserve | cm1-emc-fait-opinion, cm1-emc-fait-opinion-associer | en cours |
| EMC-CM1-12 | S'engager et prendre en charge une part de la vie collective et de l'environnement. | non couvrable | - | non couverte |
| EMC-CM1-13 | Définir le civisme comme l'action en fonction du bien public et dans le respect des règles, et en reconnaître des exemples en classe, à l'école, dans la vie quotidienne, en ligne et pour l'environnement. | non couvert | cm1-emc-civisme-classer | couverte |
| EMC-CM1-14 | Comprendre ce qu'implique le principe de dignité de la personne humaine. | non couvert | cm1-emc-dignite-choix | couverte |
| EMC-CM1-15 | Comprendre ce qu'implique et permet l'empathie. | non couvert | cm1-emc-empathie-choix | couverte |

## Histoire des arts CM1

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| HDA-CM1-01 | Décrire une œuvre en identifiant ses principales caractéristiques techniques et formelles avec un lexique simple et adapté. | non couvert | cm1-hda-decrire-lexique, cm1-hda-decrire-associer | couverte |
| HDA-CM1-02 | Dégager d'une œuvre, par l'observation, ses caractéristiques formelles, dont les formes géométriques et leur agencement dans une façade, un tableau, un pavement ou un tapis. | non couvert | cm1-hda-caracteristiques-techniques | non couverte |
| HDA-CM1-03 | Identifier les matériaux d'une œuvre et la manière dont l'artiste leur a donné forme. | non couvert | cm1-hda-materiaux-mise-en-forme | non couverte |
| HDA-CM1-04 | Situer une œuvre dans une période et une aire géographique à partir de quelques grandes caractéristiques. | non couvert | cm1-hda-epoque-civilisation, cm1-hda-epoques-civilisations-associer | couverte |
| HDA-CM1-05 | Relier des caractéristiques d'une œuvre d'art à des usages et au contexte historique et culturel de sa création. | validé | cm1-histoire-des-arts-relier-contexte | couverte |
| HDA-CM1-06 | Constituer un premier « musée imaginaire » d'œuvres, classé par époques. | non couvert | cm1-hda-reperes-patrimoine | non couverte |
| HDA-CM1-07 | Exprimer un ressenti et un avis argumenté sur ce que représente ou exprime une œuvre. | non couvrable | - | non couverte |
| HDA-CM1-08 | Dégager d'une forme artistique des éléments de sens. | non couvrable | - | non couverte |
| HDA-CM1-09 | Se repérer dans un musée ou un lieu d'art en lisant un plan et des indications. | non couvert | cm1-hda-musee-reperes-regles | non couverte |
| HDA-CM1-11 | Observer et identifier dans une œuvre des personnages mythologiques ou religieux, des objets, des types d'espaces, des éclairages. | non couvert | - | non couverte |
| HDA-CM1-12 | Lire la fiche signalétique ou le cartel d'une œuvre pour l'identifier. | non couvert | - | non couverte |
| HDA-CM1-13 | Mettre en relation des œuvres entre elles et avec un fait historique, une époque, une aire géographique ou un texte étudiés. | non couvert | - | non couverte |
| HDA-CM1-14 | Mettre en relation un texte connu et ses illustrations ou transpositions de diverses époques. | non couvert | - | non couverte |
| HDA-CM1-15 | Mettre en relation des œuvres ou des objets mobiliers avec des usages et des modes de vie. | non couvert | - | non couverte |
| HDA-CM1-16 | Identifier la marque des arts du passé et du présent dans son environnement. | non couvrable | - | non couverte |
| HDA-CM1-17 | Résumer une action représentée en image, sur scène ou à l'écran, et en caractériser les personnages. | non couvrable | - | non couverte |
| HDA-CM1-18 | Caractériser un morceau de musique en termes simples. | non couvrable | - | non couverte |
| HDA-CM1-19 | Savoir quel comportement demande un lieu d'art et quelle est la fonction de ses principaux acteurs. | non couvert | - | non couverte |
| HDA-CM1-20 | Connaître des métiers de la conservation, de la restauration et de la diffusion, et savoir que le patrimoine est fragile. | non couvert | - | non couverte |
| HDA-CM1-21 | Effectuer une recherche pour préparer une sortie culturelle. | non couvrable | - | non couverte |

## Sciences et technologie CM1

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| SCI-CM1-02 | Distinguer un mélange homogène d'un mélange hétérogène, et séparer les constituants d'un mélange par tamisage, décantation ou filtration. | validé sous réserve | cm1-sciences-melanges, cm1-sciences-melanges-associer | en cours |
| SCI-CM1-06 | Classer quelques espèces en groupes emboîtés d'après leurs attributs, et en déduire des liens de parenté. | validé | cm1-sciences-classer-etres-vivants | en cours |
| SCI-CM1-07 | Relier la croissance d'un animal à la nourriture tirée d'autres êtres vivants, et identifier les besoins des végétaux pour produire leur matière. | validé sous réserve | cm1-sciences-regimes-alimentaires, cm1-sciences-regimes-associer | en cours |
| SCI-CM1-08 | Décrire les étapes du développement des animaux, de la fécondation à la naissance. | validé sous réserve | cm1-sciences-etapes-developpement, cm1-sciences-developpement-glisser | en cours |
| SCI-CM1-12 | Identifier les fonctions des composants, des formes et des matériaux d'un objet technique, ses sous-ensembles, et la solution choisie pour chaque fonction. | validé sous réserve | cm1-sciences-objet-technique | en cours |
| SCI-CM1-13 | Repérer les évolutions d'un objet selon le contexte : historique, géographique, économique, culturel, technologique, développement durable. | validé sous réserve | cm1-sciences-evolution-objet-technique | en cours |
| SCI-CM1-14 | Connaître des règles pour un usage responsable du numérique, et les risques associés. | validé sous réserve | cm1-sciences-usages-numeriques | couverte |
| SCI-CM1-17 | Définir un écosystème par ses êtres vivants, leur milieu et leurs relations, et représenter les liens alimentaires par un réseau. | validé sous réserve | cm1-sciences-chaine-alimentaire, cm1-sciences-chaine-glisser | en cours |
| SCI-CM1-18 | Envisager les conséquences d'une action humaine sur un réseau alimentaire. | validé | cm1-sciences-activite-humaine, cm1-sciences-environnement-activite-humaine | en cours |
| SCI-CM1-19 | Mener une démarche d'investigation : formuler une hypothèse, proposer une expérience pour la tester, interpréter le résultat et communiquer sa démarche. | non couvrable | - | non couverte |
| SCI-CM1-20 | Interpréter les données d'un document scientifique (texte, tableau, graphique, diagramme, schéma), et passer d'un mode de représentation à un autre. | validé | cm1-sciences-extraire-information | en cours |
| SCI-CM1-21 | Comparer et mesurer des masses avec une balance, en tenant compte de la masse du récipient. | non couvert | - | non couverte |
| SCI-CM1-22 | Savoir que certains solides se dissolvent dans l'eau, et qu'au-delà d'une certaine quantité ils ne se dissolvent plus. | non couvert | cm1-sciences-dissolution-classer | couverte |
| SCI-CM1-23 | Mesurer la distance et la durée du déplacement d'un objet. | non couvert | - | non couverte |
| SCI-CM1-24 | Classer des matériaux selon qu'ils sont transparents, translucides ou opaques. | non couvert | cm1-sciences-lumiere-classer | couverte |
| SCI-CM1-25 | Distinguer ombre propre et ombre portée, et relier la position et la taille d'une ombre à celles de la source et de l'objet. | non couvert | - | non couverte |
| SCI-CM1-26 | Nommer les phases de la Lune. | non couvert | - | non couverte |
| SCI-CM1-27 | Définir une espèce comme un ensemble d'individus interféconds. | non couvert | cm1-sciences-espece-choix | couverte |
| SCI-CM1-28 | Identifier une espèce avec une clé de détermination. | non couvert | - | non couverte |
| SCI-CM1-29 | Relier le type de fécondation, interne ou externe, au mode de reproduction ovipare ou vivipare d'un animal. | non couvert | cm1-sciences-reproduction-classer | couverte |
| SCI-CM1-30 | Exploiter des mesures météorologiques (température, pluie, vent), et décrire leurs variations selon le moment et la saison. | non couvert | - | non couverte |
| SCI-CM1-31 | Localiser le cerveau et savoir qu'il intervient dans la perception, le mouvement, le langage, la mémoire, les émotions et les rêves. | non couvert | - | non couverte |
| SCI-CM1-32 | Comprendre que notre perception peut être différente de la réalité physique. | non couvert | - | non couverte |
| SCI-CM1-33 | Connaître des stratégies pour fixer son attention et pour mémoriser. | non couvert | - | non couverte |
| SCI-CM1-34 | Identifier les changements du corps à la puberté, et savoir qu'ils sont normaux et n'arrivent pas au même âge pour tous. | non couvert | - | non couverte |
| SCI-CM1-35 | Comparer les réponses à un même besoin dans différents contextes (boire à table, à l'école, en randonnée). | non couvert | cm1-sciences-besoins-relier | couverte |
| SCI-CM1-36 | Représenter par un croquis les éléments et le fonctionnement d'un objet technique. | non couvrable | - | non couverte |
| SCI-CM1-37 | Traduire un programme simple en langage naturel. | non couvert | - | non couverte |
| SCI-CM1-38 | Utiliser un programme pour agir sur le comportement d'un objet technique. | non couvert | - | non couverte |

## Mathématiques CM2

| Identifiant | Compétence | état initial | Paquets sources | round-three |
|---|---|---|---|---|
| MAT-CM2-01 | Lire, écrire et décomposer les nombres entiers jusqu'à 999 999 999, et connaître la valeur de chaque chiffre selon sa position. | non couvert | cm2-grands-nombres, cm2-grands-nombres-associer | couverte |
| MAT-CM2-02 | Comparer, encadrer, intercaler et ordonner des nombres entiers jusqu'à 999 999 999, les placer et les repérer sur une demi-droite graduée. | non couvert | cm2-comparer-entiers, cm2-entiers-glisser, cm2-droite-grands-nombres | en cours |
| MAT-CM2-03 | Trouver des multiples et des diviseurs d'un nombre entier (critères de divisibilité par 2, 5 et 10 ; des diviseurs d'un nombre jusqu'à 100 ; tous les diviseurs d'un nombre jusqu'à 30 ; diviseurs communs à deux nombres jusqu'à 30 ; multiples communs à deux nombres inférieurs à 15). | non couvert | cm2-multiples-diviseurs, cm2-multiples-diviseurs-classer | couverte |
| MAT-CM2-04 | Interpréter, représenter, lire et écrire des fractions, et passer d'une fraction supérieure à 1 à la somme d'un entier et d'une fraction inférieure à 1, dans les deux sens. | non couvert | cm2-fractions-ecrire, cm2-fractions-entier-associer | en cours |
| MAT-CM2-05 | Comparer des fractions, les encadrer entre deux entiers consécutifs, les placer et les repérer sur une demi-droite graduée. | non couvert | cm2-fractions-comparer, cm2-fractions-glisser, cm2-droite-fractions | en cours |
| MAT-CM2-06 | Additionner et soustraire des fractions. | non couvert | cm2-fractions-calculer | couverte |
| MAT-CM2-07 | Calculer le produit d'un entier et d'une fraction, et une fraction d'une quantité ou d'une grandeur (deux tiers de 12 euros, trois quarts de 100 mètres). | non couvert | cm2-fractions-quantites-associer | couverte |
| MAT-CM2-08 | Interpréter, lire et écrire des fractions décimales et des nombres décimaux, et passer d'une écriture à l'autre. | non couvert | cm2-fractions-decimales-associer | couverte |
| MAT-CM2-09 | Utiliser les relations entre unités, dixièmes, centièmes et millièmes, et donner la partie entière et l'arrondi à l'entier d'un nombre décimal. | non couvert | cm2-decimaux-unites | couverte |
| MAT-CM2-10 | Comparer, encadrer, intercaler et ordonner des fractions décimales et des nombres décimaux, les placer et les repérer sur une demi-droite graduée. | non couvert | cm2-decimaux-comparer, cm2-decimaux-glisser, cm2-droite-decimaux | en cours |
| MAT-CM2-11 | Retrouver de mémoire des faits numériques : tables d'addition et de multiplication, moitié des nombres impairs jusqu'à 15, relations entre fractions usuelles, écriture décimale de fractions usuelles. | non couvert | cm2-faits-numeriques-associer | couverte |
| MAT-CM2-12 | Multiplier et diviser un nombre décimal par 10, 100 ou 1 000. | non couvert | cm2-decimaux-10-100-1000-associer | couverte |
| MAT-CM2-13 | Calculer mentalement : ajouter un entier à un décimal, soustraire un entier d'un décimal sans retenue, ajouter deux décimaux inférieurs à 10 à un chiffre au plus après la virgule, ajouter ou soustraire 8, 9, 18, 19, ..., 98, 99 à un nombre. | non couvert | cm2-calcul-mental-associer | couverte |
| MAT-CM2-14 | Multiplier entre eux des nombres entiers de dizaines, de centaines ou de milliers, utiliser la distributivité dans des cas simples, diviser un entier par 4 ou par 8. | non couvert | cm2-calcul-reflechi-associer | couverte |
| MAT-CM2-15 | Calculer le double et la moitié d'un nombre décimal dans des cas simples, et multiplier un nombre décimal par 5 ou par 50. | non couvert | cm2-double-moitie-associer | couverte |
| MAT-CM2-16 | Estimer le résultat d'une opération. | non couvert | cm2-estimer-choix | couverte |
| MAT-CM2-17 | Effectuer un calcul contenant une ou deux paires de parenthèses. | non couvert | cm2-parentheses-choix | couverte |
| MAT-CM2-18 | Poser et effectuer la multiplication d'un nombre décimal par un nombre entier. | non couvert | cm2-multiplication-decimale-choix | couverte |
| MAT-CM2-19 | Poser et effectuer une division décimale par un diviseur à un chiffre, avec un dividende entier ou décimal. | non couvert | cm2-division-decimale-choix | couverte |
| MAT-CM2-20 | Résoudre des problèmes additifs en une ou plusieurs étapes et des problèmes mixtes en plusieurs étapes. | non couvert | - | non couverte |
| MAT-CM2-21 | Résoudre des problèmes multiplicatifs de type « parties-tout » en une étape et des problèmes de comparaison multiplicative. | non couvert | - | non couverte |
| MAT-CM2-22 | Résoudre des problèmes de dénombrement, d'optimisation, et des problèmes préparant à l'utilisation d'algorithmes. | non couvert | - | non couverte |
| MAT-CM2-23 | Trouver le nombre manquant dans une égalité à trous et résoudre des problèmes algébriques. | non couvert | - | non couverte |
| MAT-CM2-24 | Exécuter ou produire un programme de calcul. | non couvert | - | non couverte |
| MAT-CM2-25 | Trouver la règle d'une suite de nombres ou de motifs, la poursuivre, et trouver le nombre d'éléments d'une étape donnée. | non couvert | - | non couverte |
| MAT-CM2-26 | Convertir des longueurs, des masses et des contenances en s'appuyant sur les relations entre les unités, sans tableau de conversion. | non couvert | - | non couverte |
| MAT-CM2-27 | Comparer et déterminer des aires, dont celle d'un carré ou d'un rectangle. | non couvert | - | non couverte |
| MAT-CM2-28 | Connaître et utiliser le centimètre carré, le décimètre carré et le mètre carré, et convertir une aire d'une unité à une autre. | non couvert | - | non couverte |
| MAT-CM2-29 | Nommer, noter et comparer des angles, et savoir qu'un angle droit mesure 90 degrés. | non couvert | - | non couverte |
| MAT-CM2-30 | Construire un angle égal à la somme de deux angles ou multiple d'un angle donné, et la moitié d'un angle par pliage. | non couvrable | - | non couverte |
| MAT-CM2-31 | Lire l'heure sur une horloge à aiguilles et positionner les aiguilles, en heures, minutes et secondes. | non couvert | - | non couverte |
| MAT-CM2-32 | Comparer et mesurer des durées en heures, minutes et secondes, et résoudre des problèmes de durées en une ou plusieurs étapes. | non couvert | - | non couverte |
| MAT-CM2-33 | Reconnaître des droites perpendiculaires et parallèles, et connaître le vocabulaire, les notations et les codes usuels de la géométrie. | non couvert | - | non couverte |
| MAT-CM2-34 | Reconnaître et nommer les figures planes d'après leur définition et leurs propriétés (triangles particuliers, carré, rectangle, losange, trapèze, pentagone, hexagone, cercle et disque). | non couvert | - | non couverte |
| MAT-CM2-35 | Utiliser la règle, l'équerre et le compas pour reproduire ou construire des figures et leurs assemblages. | non couvrable | - | non couverte |
| MAT-CM2-36 | Élaborer un programme de construction. | non couvrable | - | non couverte |
| MAT-CM2-37 | Construire, sur papier quadrillé, la figure symétrique d'une figure par rapport à une droite verticale, horizontale ou à une diagonale du quadrillage. | non couvrable | - | non couverte |
| MAT-CM2-38 | Nommer et décrire des solides (cube, boule, pavé, cône, pyramide, cylindre, prisme droit) avec le vocabulaire approprié, à partir d'une représentation en perspective. | non couvert | - | non couverte |
| MAT-CM2-39 | Reconnaître un patron d'un cube et un patron d'un pavé. | non couvert | - | non couverte |
| MAT-CM2-40 | Construire un patron d'un cube. | non couvrable | - | non couverte |
| MAT-CM2-41 | Comprendre, utiliser et produire une suite d'instructions qui décrit un déplacement, avec un vocabulaire spatial précis. | non couvert | - | non couverte |
| MAT-CM2-42 | Résoudre des problèmes portant sur des assemblages de cubes. | non couvert | - | non couverte |
| MAT-CM2-43 | Recueillir des données et les présenter dans un tableau, un diagramme en barres ou un ensemble de points dans un repère. | non couvrable | - | non couverte |
| MAT-CM2-44 | Lire et interpréter un tableau, un diagramme en barres, un diagramme circulaire ou une courbe, et résoudre des problèmes en une ou deux étapes avec ces données. | non couvert | - | non couverte |
| MAT-CM2-45 | Identifier les issues d'une expérience aléatoire simple et celles qui réalisent un évènement, et exprimer une probabilité sous la forme « a chances sur b ». | non couvert | - | non couverte |
| MAT-CM2-46 | Comparer des probabilités dans des cas simples et comprendre que le résultat d'un lancer ne dépend pas des lancers précédents. | non couvert | - | non couverte |
| MAT-CM2-47 | Recenser dans un tableau ou un arbre les issues d'une expérience aléatoire en deux étapes, pour déterminer des probabilités. | non couvert | - | non couverte |
| MAT-CM2-48 | Identifier une situation de proportionnalité et résoudre un problème de proportionnalité entre des grandeurs, par un raisonnement de linéarité. | non couvert | - | non couverte |

## Français CM2

| Identifiant | Compétence | état initial | Paquets sources | round-three |
|---|---|---|---|---|
| FRA-CM2-01 | Lire à voix haute un texte long, après préparation, avec fluidité (120 mots par minute en moyenne) et expressivité. | non couvrable | - | non couverte |
| FRA-CM2-02 | Lire seul des textes de plus en plus longs et complexes, et en restituer l'essentiel, informations explicites et implicites. | non couvert | - | non couverte |
| FRA-CM2-03 | Reconnaître et nommer les principaux genres littéraires à l'aide de critères. | non couvert | - | non couverte |
| FRA-CM2-04 | Reconnaître et nommer les éléments d'un document composite et leurs caractéristiques. | non couvert | - | non couverte |
| FRA-CM2-05 | Rapprocher deux documents de genres différents et combiner leurs informations, avec des inférences, pour répondre à des questions. | non couvert | - | non couverte |
| FRA-CM2-06 | S'approprier une œuvre : la relier à une autre œuvre ou référence culturelle et à ses expériences personnelles, et persévérer dans sa lecture. | non couvrable | - | non couverte |
| FRA-CM2-07 | Se construire une culture littéraire à partir d'œuvres complètes : héroïnes et héros, merveilleux et étrange, autres vies, morale, poésie, rapport aux autres. | non couvrable | - | non couverte |
| FRA-CM2-08 | Copier et produire des textes à la main de manière fluide, avec des stratégies de copie. | non couvrable | - | non couverte |
| FRA-CM2-09 | Écrire pour réfléchir, apprendre et mémoriser : comparer deux documents, expliquer un point de vue, reformuler une leçon, appliquer une règle. | non couvrable | - | non couverte |
| FRA-CM2-10 | Produire des écrits variés et cohérents : décrire, faire dialoguer, nuancer un avis, imaginer une suite. | non couvrable | - | non couverte |
| FRA-CM2-11 | Préparer son texte au brouillon et l'améliorer à partir de remarques. | non couvrable | - | non couverte |
| FRA-CM2-12 | Écouter et comprendre un message, un texte ou un média entendu, et reconnaître le genre de discours. | non couvrable | - | non couverte |
| FRA-CM2-13 | Produire un oral clair et organisé pour raconter, expliquer ou argumenter, et faire vivre un texte par une lecture expressive devant un public. | non couvrable | - | non couverte |
| FRA-CM2-14 | Participer à un échange en respectant les codes de la communication, en ajustant son propos, et porter un regard critique sur l'oral produit. | non couvrable | - | non couverte |
| FRA-CM2-15 | Acquérir un vocabulaire précis dans différents univers de référence. | non couvert | - | non couverte |
| FRA-CM2-16 | Comprendre un mot inconnu à l'aide du contexte et de sa formation. | non couvert | - | non couverte |
| FRA-CM2-17 | Utiliser des dictionnaires. | non couvert | - | non couverte |
| FRA-CM2-18 | Comprendre les différents sens d'un mot polysémique selon le contexte. | non couvert | cm2-mots-sens-associer | couverte |
| FRA-CM2-19 | Approfondir les relations de forme et de sens entre les mots : radical, préfixe, suffixe, synonyme, antonyme, homonyme. | non couvert | cm2-relations-mots-choix | couverte |
| FRA-CM2-20 | Réemployer à l'oral et à l'écrit le vocabulaire étudié, dont les mots polysémiques. | non couvrable | - | non couverte |
| FRA-CM2-21 | Écrire correctement les mots fréquents en s'appuyant sur les régularités et la formation des mots. | non couvert | - | non couverte |
| FRA-CM2-22 | Identifier et transformer les types de phrases (déclaratif, interrogatif, impératif) et leurs formes (négative, exclamative), dans des corpus plus complexes qu'au CM1. | non couvert | - | non couverte |
| FRA-CM2-23 | Identifier dans la phrase simple le groupe sujet, dont le sujet inversé dans des cas simples, le groupe verbal et le groupe circonstanciel. | non couvert | cm2-groupes-phrase-choix | couverte |
| FRA-CM2-24 | Différencier l'attribut du sujet du complément d'objet, et le complément d'objet direct du complément d'objet indirect. | non couvert | cm2-attribut-objet-classer | couverte |
| FRA-CM2-25 | Différencier les compléments circonstanciels de temps, de lieu et de cause. | non couvert | cm2-circonstanciels-classer | couverte |
| FRA-CM2-26 | Distinguer la nature (ou classe grammaticale) d'un mot ou d'un groupe de sa fonction. | non couvert | - | non couverte |
| FRA-CM2-27 | Identifier la nature des mots, dont les prépositions et les conjonctions de subordination. | non couvert | cm2-nature-mots-classer | couverte |
| FRA-CM2-28 | Reconnaître les pronoms personnels sujets et compléments, et leurs variations en personne, en nombre et selon la fonction. | non couvert | cm2-pronoms-classer | couverte |
| FRA-CM2-29 | Analyser le groupe nominal : adjectif, complément du nom, et différence entre épithète et attribut du sujet. | non couvert | - | non couverte |
| FRA-CM2-30 | Distinguer la phrase simple de la phrase complexe en repérant les verbes conjugués. | non couvert | cm2-phrase-simple-complexe-classer | couverte |
| FRA-CM2-31 | Repérer les classes de mots qui varient et réaliser les accords dans le groupe nominal. | non couvert | cm2-accords-nom-choix | couverte |
| FRA-CM2-32 | Accorder le verbe avec son sujet, y compris inversé, et l'attribut avec le sujet. | non couvert | cm2-accord-sujet-attribut-trou | couverte |
| FRA-CM2-33 | Conjuguer au passé simple et au plus-que-parfait être, avoir, les verbes des premier et deuxième groupes, et faire, aller, dire, venir, pouvoir, voir, vouloir, prendre. | non couvert | cm2-passe-simple-trou | couverte |
| FRA-CM2-34 | Connaître la composition des temps composés (passé composé, plus-que-parfait) et les mettre à la forme négative en plaçant bien la négation. | non couvert | cm2-negation-temps-composes-glisser | couverte |
| FRA-CM2-35 | Accorder le participe passé avec le sujet quand l'auxiliaire est être, et avec le complément d'objet direct pour les verbes étudiés quand l'auxiliaire est avoir. | non couvert | - | non couverte |
| FRA-CM2-36 | Identifier la marque de temps et la marque de personne d'un verbe conjugué, et les variations du radical de certains verbes des premier et troisième groupes. | non couvert | - | non couverte |

## Sciences et technologie CM2

| Identifiant | Compétence | état initial | Paquets sources | round-three |
|---|---|---|---|---|
| SCI-CM2-01 | Distinguer les matériaux fabriqués ou transformés par l'être humain de ceux disponibles dans la nature. | non couvert | - | non couverte |
| SCI-CM2-02 | Différencier les états solide, liquide et gazeux, les identifier dans la nature, en particulier pour l'eau, et savoir qu'un changement d'état est réversible. | non couvert | - | non couverte |
| SCI-CM2-03 | Comparer et mesurer des masses, et convertir des unités usuelles (tonne, quintal, kilogramme, gramme, milligramme). | non couvert | - | non couverte |
| SCI-CM2-04 | Mesurer le volume d'un liquide, et celui d'un solide par déplacement de liquide. | non couvert | - | non couverte |
| SCI-CM2-05 | Séparer les constituants d'un mélange par tamisage, décantation ou filtration. | non couvert | - | non couverte |
| SCI-CM2-06 | Savoir qu'un solide peut se dissoudre dans l'eau, se récupérer par évaporation, et que la masse totale se conserve. | non couvert | - | non couverte |
| SCI-CM2-07 | Identifier le mouvement rectiligne ou circulaire d'un objet, en précisant le point de vue. | non couvert | - | non couverte |
| SCI-CM2-08 | Mesurer une distance et une durée lors d'un déplacement, et convertir des unités de distance et de temps. | non couvert | - | non couverte |
| SCI-CM2-09 | Identifier l'énergie de pesanteur, l'énergie cinétique et l'énergie électrique, par exemple dans une éolienne ou une centrale hydro-électrique. | non couvert | - | non couverte |
| SCI-CM2-10 | Réaliser un dispositif de conversion d'énergie. | non couvrable | - | non couverte |
| SCI-CM2-11 | Classer des objets transparents, translucides ou opaques, distinguer ombre propre et ombre portée, et relier la position d'une ombre à celle de la source. | non couvert | - | non couverte |
| SCI-CM2-12 | Nommer les phases de la Lune. | non couvert | - | non couverte |
| SCI-CM2-13 | Réaliser un circuit électrique à une boucle avec une pile, un interrupteur et une ou deux lampes, et mettre en évidence la circulation du courant. | non couvert | - | non couverte |
| SCI-CM2-14 | Connaître des règles de sécurité électrique. | non couvert | - | non couverte |
| SCI-CM2-15 | Distinguer les niveaux d'organisation d'un être vivant : organisme, appareil, organe. | non couvert | - | non couverte |
| SCI-CM2-16 | Classer quelques espèces en groupes emboîtés d'après leurs attributs, pour montrer des liens de parenté. | non couvert | - | non couverte |
| SCI-CM2-17 | Déterminer une espèce avec une clé de détermination. | non couvert | - | non couverte |
| SCI-CM2-18 | Savoir que la biodiversité a changé, d'après les fossiles, et placer des espèces sur une échelle des temps. | non couvert | - | non couverte |
| SCI-CM2-19 | Expliquer le besoin de matière pour grandir et la variation des besoins alimentaires selon la croissance et l'activité. | non couvert | - | non couverte |
| SCI-CM2-20 | Localiser la transformation des aliments dans l'appareil digestif et identifier le rôle du sang dans l'approvisionnement des organes. | non couvert | - | non couverte |
| SCI-CM2-21 | Citer des comportements alimentaires et des règles d'hygiène favorables à la santé. | non couvert | - | non couverte |
| SCI-CM2-22 | Identifier l'origine biologique d'une transformation alimentaire (pain, yaourt) et les étapes de la production d'un aliment. | non couvert | - | non couverte |
| SCI-CM2-23 | Identifier les étapes du cycle de vie d'une plante à fleurs et d'un animal, et les formes associées. | non couvert | - | non couverte |
| SCI-CM2-24 | Nommer des organes reproducteurs et identifier les changements du corps à la puberté, en lien avec la capacité à se reproduire. | non couvert | - | non couverte |
| SCI-CM2-25 | Relier des besoins à des objets techniques, repérer l'évolution d'un objet selon les contextes et citer des détournements d'usage. | non couvert | - | non couverte |
| SCI-CM2-26 | Distinguer un besoin des fonctions techniques, associer une solution à une fonction et identifier les sous-ensembles d'un objet. | non couvert | - | non couverte |
| SCI-CM2-27 | Identifier les matériaux d'un objet et choisir un matériau selon ses propriétés et une contrainte. | non couvert | - | non couverte |
| SCI-CM2-28 | Représenter un objet par un croquis et décrire son fonctionnement par un schéma. | non couvrable | - | non couverte |
| SCI-CM2-29 | Rechercher des solutions à un problème technique et les comparer, en tenant compte d'une contrainte et des énergies disponibles. | non couvert | - | non couverte |
| SCI-CM2-30 | Identifier les étapes du cycle de vie d'un objet technique et raisonner sur leurs conséquences pour l'environnement. | non couvert | - | non couverte |
| SCI-CM2-31 | Organiser en équipe la réalisation d'une maquette et vérifier qu'elle répond au problème. | non couvrable | - | non couverte |
| SCI-CM2-32 | Identifier la chaîne d'information et la chaîne d'action d'un objet programmable, ses capteurs et ses actionneurs. | non couvert | - | non couverte |
| SCI-CM2-33 | Coder un algorithme simple, comprendre un programme et le critiquer d'après le comportement de l'objet. | non couvert | - | non couverte |
| SCI-CM2-34 | Situer la Terre dans le système solaire. | non couvert | - | non couverte |
| SCI-CM2-35 | Distinguer la météorologie du climat et exploiter des mesures météorologiques. | non couvert | - | non couverte |
| SCI-CM2-36 | Identifier des indices de l'activité interne ou externe de la Terre, et des ressources naturelles liées à cette activité. | non couvert | - | non couverte |
| SCI-CM2-37 | Identifier un risque naturel et les modalités de prévention associées. | non couvert | - | non couverte |
| SCI-CM2-38 | Caractériser un écosystème : milieu, êtres vivants, relations entre espèces, et facteurs qui expliquent leur répartition. | non couvert | - | non couverte |
| SCI-CM2-39 | Représenter les liens alimentaires par des chaînes formant un réseau, et savoir la place des végétaux, leurs besoins et l'origine de la matière des animaux. | non couvert | - | non couverte |
| SCI-CM2-40 | Identifier des répercussions positives et négatives des actions humaines sur l'environnement proche. | non couvert | - | non couverte |
| SCI-CM2-41 | S'impliquer dans un projet d'éducation au développement durable. | non couvrable | - | non couverte |
| SCI-CM2-42 | Mener une démarche scientifique : question, hypothèse, expérience, interprétation, compte rendu. | non couvrable | - | non couverte |
| SCI-CM2-43 | Exploiter un document constitué de divers supports et passer d'une représentation à une autre. | non couvert | - | non couverte |
| SCI-CM2-44 | Identifier une source fiable, chercher une preuve et distinguer une croyance d'un savoir scientifique. | non couvert | - | non couverte |

## Histoire-géographie CM2

| Identifiant | Compétence | état initial | Paquets sources | round-three |
|---|---|---|---|---|
| HG-CM2-01 | Situer chronologiquement de grandes périodes historiques, ordonner des faits et les situer dans une époque ou une période donnée. | non couvert | - | non couverte |
| HG-CM2-02 | Situer les régimes et les changements politiques entre la Révolution et le centenaire de la République fêté en 1892 (1830, 1848, 1870) et reconnaître les symboles républicains mis en scène. | non couvert | - | non couverte |
| HG-CM2-03 | Savoir ce que change l'école primaire au temps de Jules Ferry : gratuite, laïque et obligatoire. | non couvert | - | non couverte |
| HG-CM2-04 | Savoir que les libertés et les droits d'aujourd'hui (expression, culte, vote, droits des femmes) ont été conquis peu à peu, et identifier des devoirs du citoyen. | non couvert | - | non couverte |
| HG-CM2-05 | Savoir qu'un nouveau processus de colonisation s'engage au XIXe siècle. | non couvert | - | non couverte |
| HG-CM2-06 | Identifier les énergies majeures de l'âge industriel, le charbon puis le pétrole, et le rôle des machines. | non couvert | - | non couverte |
| HG-CM2-07 | Décrire le travail à la mine, à l'usine, à l'atelier et au grand magasin. | non couvert | - | non couverte |
| HG-CM2-08 | Décrire la ville industrielle et ce que l'industrialisation y change. | non couvert | - | non couverte |
| HG-CM2-09 | Décrire le monde rural à l'âge industriel et ce qui y change. | non couvert | - | non couverte |
| HG-CM2-10 | Situer les deux guerres mondiales dans le temps, en Europe et dans le monde, et identifier les traces qu'elles ont laissées (lieux de mémoire, commémorations). | non couvert | - | non couverte |
| HG-CM2-11 | Savoir ce que sont la Résistance, la France combattante et la collaboration, et connaître le génocide des Juifs et les persécutions d'autres populations. | non couvert | - | non couverte |
| HG-CM2-12 | Savoir que des pays européens autrefois en guerre sont rassemblés dans l'Union européenne, et ordonner quelques étapes de sa construction. | non couvert | - | non couverte |
| HG-CM2-13 | Nommer et localiser de grands repères géographiques, situer des lieux les uns par rapport aux autres et à différentes échelles. | non couvert | - | non couverte |
| HG-CM2-14 | Identifier les modes et les réseaux de transport des déplacements quotidiens, en France et dans un autre lieu du monde. | non couvert | - | non couverte |
| HG-CM2-15 | Distinguer des types de mobilités de ville en ville, en France, en Europe et dans le monde, et reconnaître les aménagements qu'elles demandent. | non couvert | - | non couverte |
| HG-CM2-16 | Relier les déplacements au développement durable : pollution, moyens de transport, nouvelles mobilités. | non couvert | - | non couverte |
| HG-CM2-17 | Identifier les infrastructures matérielles qui font fonctionner l'Internet et comprendre qu'il est un réseau. | non couvert | - | non couverte |
| HG-CM2-18 | Identifier des usages de l'Internet et constater que l'accès est inégal en France et dans le monde. | non couvert | - | non couverte |
| HG-CM2-19 | Identifier ce qui favorise la place de la nature en ville : espaces verts, circulations douces, berges, corridors verts, biodiversité. | non couvert | - | non couverte |
| HG-CM2-20 | Savoir ce que devient un déchet recyclé, au-delà du tri. | non couvert | - | non couverte |
| HG-CM2-21 | Reconnaître les caractéristiques d'un écoquartier et les acteurs qui décident de son aménagement. | non couvert | - | non couverte |
| HG-CM2-22 | Comprendre le sens général d'un document, l'identifier et en extraire une information pour répondre à une question. | non couvert | - | non couverte |
| HG-CM2-23 | Connaître et employer un lexique historique et géographique approprié. | non couvert | - | non couverte |
| HG-CM2-24 | Poser des questions, formuler des hypothèses, vérifier et justifier. | non couvrable | - | non couverte |
| HG-CM2-25 | Trouver, sélectionner et exploiter des informations dans une ressource numérique, et identifier cette ressource. | non couvrable | - | non couverte |
| HG-CM2-26 | Écrire, s'exprimer à l'oral et réaliser des productions graphiques en histoire et en géographie. | non couvrable | - | non couverte |
| HG-CM2-27 | Coopérer dans un groupe pour une production commune. | non couvrable | - | non couverte |

## Langues vivantes CM2

| Identifiant | Compétence | état initial | Paquets sources | round-three |
|---|---|---|---|---|
| LVE-CM2-01 | Comprendre à l'oral des mots familiers, les consignes de classe, un message court et le fil d'une histoire simple. | non couvrable | - | non couverte |
| LVE-CM2-02 | Comprendre des mots familiers et des phrases très simples. | non couvert | - | non couverte |
| LVE-CM2-03 | Comprendre des textes courts et simples accompagnés d'un document visuel (consigne, correspondance, recette, texte informatif, fiction) et y prélever une information. | non couvert | - | non couverte |
| LVE-CM2-04 | Reproduire un modèle oral, lire un texte bref à voix haute, se présenter, décrire, raconter une histoire courte. | non couvrable | - | non couverte |
| LVE-CM2-05 | Écrire des mots et des expressions mémorisés, et renseigner un questionnaire simple. | non couvert | - | non couverte |
| LVE-CM2-06 | Copier des mots et des textes courts, et écrire sous la dictée des expressions connues. | non couvrable | - | non couverte |
| LVE-CM2-07 | Produire quelques phrases sur soi, les autres ou un personnage, et rédiger un courrier court d'après un modèle. | non couvrable | - | non couverte |
| LVE-CM2-08 | Établir un contact social, demander et donner un renseignement, dialoguer sur des sujets familiers. | non couvrable | - | non couverte |
| LVE-CM2-09 | Posséder un répertoire de mots sur la personne et la vie quotidienne : corps, vêtements, portrait, environnement urbain, développement durable. | non couvert | - | non couverte |
| LVE-CM2-10 | Connaître des repères géographiques, historiques et culturels des pays ou régions de la langue étudiée. | non couvert | - | non couverte |
| LVE-CM2-11 | Connaître des contes, des légendes, des héroïnes et des héros de la langue étudiée. | non couvert | - | non couverte |
| LVE-CM2-12 | Reconnaître et employer quelques structures simples mémorisées : verbe et sujet, temps, articles, possessifs, pluriel, prépositions, ordre des mots, question et négation. | non couvert | - | non couverte |
| LVE-CM2-13 | Percevoir et reproduire les sons, l'accent, le rythme et l'intonation, et les relier à la graphie. | non couvrable | - | non couverte |

## Arts plastiques CM2

| Identifiant | Compétence | état initial | Paquets sources | round-three |
|---|---|---|---|---|
| ART-CM2-01 | Choisir, organiser et mobiliser des gestes, des outils et des matériaux selon les effets qu'ils produisent. | non couvrable | - | non couverte |
| ART-CM2-02 | Représenter le monde environnant ou donner forme à son imaginaire dans divers domaines (dessin, collage, modelage, sculpture, photographie, vidéo). | non couvrable | - | non couverte |
| ART-CM2-03 | Rechercher une expression personnelle en s'éloignant des stéréotypes. | non couvrable | - | non couverte |
| ART-CM2-04 | Utiliser des outils informatiques de travail de l'image et de recherche d'information au service de sa pratique. | non couvrable | - | non couverte |
| ART-CM2-05 | Raconter ou témoigner par des images fixes ou animées, en deux ou trois dimensions. | non couvrable | - | non couverte |
| ART-CM2-06 | Inventer, fabriquer, transformer ou détourner un objet, et travailler en volume. | non couvrable | - | non couverte |
| ART-CM2-07 | Mener un projet, seul ou en groupe : étapes, outils, contraintes, part de chacun, place du spectateur. | non couvrable | - | non couverte |
| ART-CM2-08 | Décrire une œuvre d'art étudiée avec un vocabulaire spécifique. | non couvert | - | non couverte |
| ART-CM2-09 | Justifier les choix qui mènent de son intention à sa réalisation. | non couvrable | - | non couverte |
| ART-CM2-10 | Exprimer avec justesse ses émotions devant une réalisation ou une œuvre. | non couvrable | - | non couverte |
| ART-CM2-11 | Repérer des a priori et des stéréotypes culturels et artistiques pour les dépasser. | non couvrable | - | non couverte |
| ART-CM2-12 | Identifier quelques caractéristiques qui inscrivent une œuvre dans une aire géographique ou culturelle et dans un temps. | non couvert | - | non couverte |
| ART-CM2-13 | Proposer d'une œuvre une compréhension personnelle argumentée. | non couvrable | - | non couverte |
| ART-CM2-14 | Distinguer des catégories d'images et leurs procédés : dessinée, peinte, photographiée, filmée ; artistique, scientifique ou documentaire. | non couvert | - | non couverte |
| ART-CM2-15 | Reconnaître des modalités de présentation d'une œuvre (cadre, socle, lieu, place du spectateur) et leur effet. | non couvert | - | non couverte |
| ART-CM2-16 | Repérer dans une œuvre le rôle de la matière, du geste, de l'outil et de la couleur. | non couvert | - | non couverte |

## Éducation musicale CM2

| Identifiant | Compétence | état initial | Paquets sources | round-three |
|---|---|---|---|---|
| MUS-CM2-01 | Reproduire et interpréter un modèle mélodique et rythmique, avec une intonation juste. | non couvrable | - | non couverte |
| MUS-CM2-02 | Mémoriser un chant, le chanter par cœur et soutenir un bref moment en solo. | non couvrable | - | non couverte |
| MUS-CM2-03 | Interpréter un chant avec expressivité, en mobilisant son corps ou des instruments, et identifier ses difficultés. | non couvrable | - | non couverte |
| MUS-CM2-04 | Tenir sa partie dans un bref moment de polyphonie. | non couvrable | - | non couverte |
| MUS-CM2-05 | Décrire et comparer des éléments sonores de contextes, d'aires et de temps différents. | non couvrable | - | non couverte |
| MUS-CM2-06 | Identifier et nommer des ressemblances et des différences dans deux extraits musicaux. | non couvrable | - | non couverte |
| MUS-CM2-07 | Repérer une organisation simple dans un extrait (répétition, thème) et en déduire une forme : couplet et refrain, ABA. | non couvrable | - | non couverte |
| MUS-CM2-08 | Associer une œuvre écoutée à des connaissances d'autres domaines, et la situer dans une aire et un temps. | non couvrable | - | non couverte |
| MUS-CM2-09 | Connaître les principales caractéristiques de l'orchestre symphonique. | non couvert | - | non couverte |
| MUS-CM2-10 | Expérimenter les paramètres du son et en imaginer des utilisations. | non couvrable | - | non couverte |
| MUS-CM2-11 | Imaginer des représentations graphiques pour organiser une succession de sons. | non couvrable | - | non couverte |
| MUS-CM2-12 | Inventer une organisation simple à partir de sources sonores et l'interpréter. | non couvrable | - | non couverte |
| MUS-CM2-13 | Exprimer ses goûts au-delà du ressenti immédiat, écouter et respecter le point de vue des autres. | non couvrable | - | non couverte |
| MUS-CM2-14 | Argumenter un jugement sur une musique ou un choix d'interprétation collective. | non couvrable | - | non couverte |

## Éducation physique et sportive CM2

| Identifiant | Compétence | état initial | Paquets sources | round-three |
|---|---|---|---|---|
| EPS-CM2-01 | Réaliser des efforts et enchaîner des actions motrices pour aller plus vite, plus longtemps, plus haut, plus loin. | non couvrable | - | non couverte |
| EPS-CM2-02 | Combiner une course, un saut et un lancer pour la meilleure performance cumulée. | non couvrable | - | non couverte |
| EPS-CM2-03 | Mesurer, enregistrer, comparer et classer des performances, et les représenter par un graphique. | non couvrable | - | non couverte |
| EPS-CM2-04 | Assumer les rôles de chronométreur et d'observateur. | non couvrable | - | non couverte |
| EPS-CM2-05 | Réaliser un parcours dans plusieurs environnements inhabituels. | non couvrable | - | non couverte |
| EPS-CM2-06 | Connaître et respecter les règles de sécurité propres à chaque environnement. | non couvert | - | non couverte |
| EPS-CM2-07 | Identifier la personne à alerter ou la procédure à suivre en cas de problème. | non couvert | - | non couverte |
| EPS-CM2-08 | Valider l'attestation du savoir-nager en sécurité (ASNS). | non couvrable | - | non couverte |
| EPS-CM2-09 | Réaliser en petit groupe une séquence acrobatique et une séquence artistique. | non couvrable | - | non couverte |
| EPS-CM2-10 | Filmer une prestation pour la faire évoluer, respecter celles des autres et accepter de se produire. | non couvrable | - | non couverte |
| EPS-CM2-11 | S'organiser tactiquement pour gagner le duel ou le match et maintenir son engagement. | non couvrable | - | non couverte |
| EPS-CM2-12 | Comprendre, respecter et faire respecter des règles et des règlements. | non couvert | - | non couverte |
| EPS-CM2-13 | Tenir les rôles de joueur, d'arbitre et d'observateur, respecter chacun et accepter le résultat. | non couvrable | - | non couverte |
| EPS-CM2-14 | Apprendre par l'action, l'observation et la répétition, avec des outils numériques pour modifier ses actions. | non couvrable | - | non couverte |
| EPS-CM2-15 | Connaître des principes d'une bonne hygiène de vie. | non couvert | - | non couverte |
| EPS-CM2-16 | Évaluer son activité physique quotidienne et adapter l'intensité de son effort à ses possibilités. | non couvrable | - | non couverte |
| EPS-CM2-17 | Situer des performances à l'échelle de la performance humaine. | non couvert | - | non couverte |
| EPS-CM2-18 | Comprendre et respecter l'environnement des pratiques physiques et sportives. | non couvert | - | non couverte |

## Enseignement moral et civique CM2

| Identifiant | Compétence | état initial | Paquets sources | round-three |
|---|---|---|---|---|
| EMC-CM2-01 | Connaître les conditions d'acquisition de la nationalité française et le lien entre nationalité et citoyenneté. | non couvert | - | non couverte |
| EMC-CM2-02 | Distinguer les droits civils, dont bénéficie toute personne, des droits politiques du citoyen majeur. | non couvert | - | non couverte |
| EMC-CM2-03 | Connaître le rôle politique des citoyennes et des citoyens et les grandes étapes de l'élaboration d'une loi. | non couvert | - | non couverte |
| EMC-CM2-04 | Connaître les devoirs du citoyen et de toute personne résidant en France : respecter les lois, contribuer aux dépenses publiques, respecter les droits des autres. | non couvert | - | non couverte |
| EMC-CM2-05 | Comprendre qu'un devoir peut être moral : voter, prendre soin de l'espace public et de l'environnement. | non couvert | - | non couverte |
| EMC-CM2-06 | Connaître et comprendre les symboles républicains (drapeau, hymne, devise, Marianne) et la fête nationale du 14 juillet. | non couvert | - | non couverte |
| EMC-CM2-07 | Savoir que la République française est membre de l'Union européenne, et reconnaître le drapeau et l'hymne européens. | non couvert | - | non couverte |
| EMC-CM2-08 | Connaître des droits fondamentaux et les textes qui les instituent : Déclaration de 1789, Déclaration universelle de 1948, Charte de l'Union européenne de 2000. | non couvert | - | non couverte |
| EMC-CM2-09 | Identifier des droits politiques, économiques et sociaux : suffrage universel, emploi, santé, enseignement public gratuit, culture. | non couvert | - | non couverte |
| EMC-CM2-10 | Comprendre que les droits fondamentaux s'exercent dans le cadre de la loi, par l'exemple de la liberté d'expression. | non couvert | - | non couverte |
| EMC-CM2-11 | Connaître le droit de vivre dans un environnement équilibré et respectueux de la santé, et la Charte de l'environnement. | non couvert | - | non couverte |
| EMC-CM2-12 | Comprendre pourquoi une information fiable et vérifiée compte en démocratie, et reconnaître une désinformation. | non couvert | - | non couverte |
| EMC-CM2-13 | Comprendre qu'un préjugé ou un stéréotype nourrit les discriminations. | non couvert | - | non couverte |
| EMC-CM2-14 | Reconnaître les atteintes aux personnes (racisme, antisémitisme, sexisme, xénophobie, homophobie, harcèlement), savoir que la loi les sanctionne et qu'un témoin peut les signaler. | non couvert | - | non couverte |
| EMC-CM2-15 | Comprendre que le respect des croyances est assuré, que leur expression est limitée par la loi et que l'école protège la liberté de conscience des élèves. | non couvert | - | non couverte |
| EMC-CM2-16 | Savoir que nul ne peut être discriminé pour ses croyances ou ses convictions, ni les imposer aux autres. | non couvert | - | non couverte |
| EMC-CM2-17 | Participer à un débat réglé, argumenter et coopérer à un projet. | non couvrable | - | non couverte |

## Histoire des arts CM2

| Identifiant | Compétence | état initial | Paquets sources | round-three |
|---|---|---|---|---|
| HDA-CM2-01 | Décrire une œuvre en identifiant ses principales caractéristiques techniques et formelles avec un lexique simple et adapté. | non couvert | - | non couverte |
| HDA-CM2-02 | Identifier les matériaux d'une œuvre et la manière dont l'artiste leur a donné forme. | non couvert | - | non couverte |
| HDA-CM2-03 | Retrouver des formes géométriques et comprendre leur agencement dans une façade, un tableau, un pavement ou un tapis. | non couvert | - | non couverte |
| HDA-CM2-04 | Observer et identifier dans une œuvre des personnages mythologiques ou religieux, des objets, des types d'espaces, des éclairages. | non couvert | - | non couverte |
| HDA-CM2-05 | Lire la fiche signalétique ou le cartel d'une œuvre pour l'identifier. | non couvert | - | non couverte |
| HDA-CM2-06 | Situer une œuvre dans une période et une aire géographique à partir de quelques grandes caractéristiques. | non couvert | - | non couverte |
| HDA-CM2-07 | Mettre en relation des œuvres entre elles et avec un fait historique, une époque, une aire géographique ou un texte étudiés. | non couvert | - | non couverte |
| HDA-CM2-08 | Mettre en relation un texte connu et ses illustrations ou transpositions de diverses époques. | non couvert | - | non couverte |
| HDA-CM2-09 | Mettre en relation des œuvres ou des objets mobiliers avec des usages et des modes de vie. | non couvert | - | non couverte |
| HDA-CM2-10 | Identifier la marque des arts du passé et du présent dans son environnement. | non couvrable | - | non couverte |
| HDA-CM2-11 | Exprimer un ressenti et un avis devant une œuvre, étayés par une première analyse. | non couvrable | - | non couverte |
| HDA-CM2-12 | Résumer une action représentée en image, sur scène ou à l'écran, et en caractériser les personnages. | non couvrable | - | non couverte |
| HDA-CM2-13 | Dégager d'une forme artistique des éléments de sens. | non couvrable | - | non couverte |
| HDA-CM2-14 | Caractériser un morceau de musique en termes simples. | non couvrable | - | non couverte |
| HDA-CM2-15 | Se repérer dans un musée ou un lieu d'art en lisant un plan et des indications. | non couvert | - | non couverte |
| HDA-CM2-16 | Savoir quel comportement demande un lieu d'art et quelle est la fonction de ses principaux acteurs. | non couvert | - | non couverte |
| HDA-CM2-17 | Connaître des métiers de la conservation, de la restauration et de la diffusion, et savoir que le patrimoine est fragile. | non couvert | - | non couverte |
| HDA-CM2-18 | Effectuer une recherche pour préparer une sortie culturelle. | non couvrable | - | non couverte |

## Codes retirés

38 lignes retirées au sprint 6 (G3). Un code retiré n'est pas réutilisé (`ADR-0017`). Le texte lu pour chaque retrait est dans la fiche du lot, `squad/conformite/referentiels-s06-<lot>.md`.

| Identifiant | Intitulé retiré | Statut | Destination | Lot |
|---|---|---|---|---|
| ART-CP-05 | Reconnaître et nommer les couleurs, distinguer les couleurs primaires de celles obtenues par mélange. | absente | aucune | arts |
| ART-CP-11 | Nommer quelques outils, supports et gestes du travail plastique (pinceau, craie, argile, esquisse). | déplacée | cycle 3 : `ART-CM1-14`, `ART-CM2-07` | arts |
| EMC-CP-04 | Reconnaître que les personnes sont différentes et qu'aucune différence ne justifie de traiter quelqu'un moins bien. | déplacée | CE1 | emc |
| EMC-CP-05 | Employer les formules de politesse et de respect dans les échanges (saluer, remercier, demander, écouter sans couper). | déplacée | CE1, et la politesse au CM1 : EMC-CM1-04 | emc |
| EMC-CP-07 | Distinguer une règle qui vaut pour tous d'un simple souhait, et reconnaître qu'une loi s'impose à tous. | déplacée | CM2 : EMC-CM2-04 | emc |
| EMC-CP-09 | Connaître la devise de la République et donner un exemple concret de liberté, d'égalité et de fraternité. | déplacée | CE1, approfondie au CE2 | emc |
| EMC-CP-11 | Participer à une décision collective par un vote et accepter le résultat du vote. | déplacée | CE2 | emc |
| EMC-CP-14 | Connaître les gestes d'alerte les plus simples et savoir donner l'alerte (prévenir un adulte, numéro d'urgence). | déplacée | CE1 | emc |
| EPS-CP-10 | Reconnaître les effets de l'effort sur son corps (essoufflement, cœur qui bat vite, chaleur, soif). | déplacée | CE2, en sciences ; sixième, en EPS | eps |
| EPS-CP-11 | Connaître quelques règles d'échauffement, d'hydratation et de récupération autour de l'effort. | déplacée | sixième pour l'échauffement ; aucune pour l'hydratation et la récupération | eps |
| FRA-CP-02 | Localiser une syllabe dans un mot (début / milieu / fin). | déplacée | cycle 1, sans ligne | francais |
| LVE-CP-04 | Reconnaître à l'écrit des mots familiers déjà rencontrés à l'oral, dans les champs lexicaux du cycle 2 (nombres, couleurs, animaux, corps, école, famille). | déplacée | CE2, sans ligne créée (G3) | langues |
| LVE-CP-05 | Copier des mots isolés et des expressions courtes. | déplacée | CE2, sans ligne créée (G3) | langues |
| MUS-CP-05 | Identifier quelques instruments de musique et les familles auxquelles ils appartiennent (cordes, vents, percussions). | déplacée | cycle 3 : `MUS-CM1-06`, `MUS-CM2-09` | arts |
| QLM-CP-15 | Comparer des modes de vie d'autrefois et d'aujourd'hui à partir d'objets et d'images du quotidien. | déplacée | CE1 et CE2, sans ligne créée (G3) | qlm-sciences |
| QLM-CP-16 | Comparer des modes de vie ici et ailleurs (habitat, alimentation, école, déplacements). | déplacée | CE1, sans ligne créée (G3). CM1 pour l'alimentation : lot S6-4 | qlm-sciences |
| EMC-CM1-01 | Identifier et nommer l'émotion d'une personne dans une situation donnée, et distinguer ce que l'on ressent de ce que l'on fait. | déplacée | CP : EMC-CP-01, et CE1 | emc |
| EMC-CM1-05 | Reconnaître les symboles de la République française et dire ce qu'ils représentent (drapeau, devise, Marianne, hymne, fête nationale). | déplacée | CE1, et CM2 : EMC-CM2-06 | emc |
| EMC-CM1-07 | Distinguer un droit d'un devoir, et connaître quelques droits et devoirs de l'élève et de l'enfant. | déplacée | CP : EMC-CP-10 et EMC-CP-15, et CM2 : EMC-CM2-04 | emc |
| EMC-CM1-08 | Distinguer une règle d'une loi, et identifier ce que la loi autorise, interdit et protège. | déplacée | CM2 : EMC-CM2-03, EMC-CM2-04 et EMC-CM2-10 | emc |
| EMC-CM1-09 | Identifier le rôle de quelques institutions proches (mairie, conseil municipal, école) et à qui s'adresser selon la situation. | déplacée | CE2 | emc |
| FRA-CM1-08 | Distinguer et utiliser correctement les principaux homophones grammaticaux (`et/est`, `son/sont`, `a/à`...). | absente | aucune | francais |
| FRA-CM1-12 | Utiliser à bon escient des mots de liaison simples pour structurer un texte court. | déplacée | CE1, sans ligne | francais |
| HDA-CM1-10 | Rendre compte de la visite d'un lieu de conservation ou de la rencontre avec un métier du patrimoine. | absente | aucune ; les métiers sont dans `HDA-CM1-20`, neuve | arts |
| HG-CM1-03 | Identifier les traces d'une occupation ancienne du territoire et ce que les Gaulois, les Grecs et les Romains y ont laissé. | déplacée | CE1, CE2 et sixième | histoire-geo |
| HG-CM1-04 | Identifier les grands mouvements et déplacements de populations du IVe au Xe siècle et leurs effets sur le territoire. | absente | aucune | histoire-geo |
| HG-CM1-08 | Identifier le passage de la Révolution à l'Empire et ce que Napoléon Bonaparte y change. | déplacée | CM2, sans ligne au référentiel CM2 (`P1230`) | histoire-geo |
| HG-CM1-10 | Situer son lieu de vie à différentes échelles (commune, département, région, France, Europe, monde). | déplacée | CP et CM2, sans ligne propre au référentiel CM2 (`P1230`) | histoire-geo |
| HG-CM1-11 | Identifier les caractéristiques d'un lieu de vie et le distinguer d'un autre (espace urbain, espace périurbain, espace rural). | déplacée | CE1 et CE2 | histoire-geo |
| SCI-CM1-01 | Décrire les états de la matière et les changements d'état (solide, liquide, gaz ; fusion, solidification, vaporisation, condensation). | déplacée | `SCI-CM2-02` | qlm-sciences |
| SCI-CM1-03 | Décrire le mouvement d'un objet par sa trajectoire et par sa vitesse, par rapport à un point de repère donné. | déplacée | `SCI-CM2-07` pour la trajectoire ; sixième pour la vitesse | qlm-sciences |
| SCI-CM1-04 | Identifier des sources et des formes d'énergie, et un exemple de conversion d'une forme à une autre. | absente | Aucune dans le texte de 2026. `SCI-CM2-09` en porte une part jusqu'à l'été 2027 (texte de 2023) | qlm-sciences |
| SCI-CM1-05 | Identifier un signal et une information dans quelques objets du quotidien (feu tricolore, panneau, alarme, écran). | absente | Aucune | qlm-sciences |
| SCI-CM1-09 | Nommer les grandes fonctions de nutrition du corps humain (digestion, respiration, circulation) et l'organe principal de chacune. | déplacée | `SCI-CM2-20` ; CE2 pour le rythme respiratoire | qlm-sciences |
| SCI-CM1-10 | Relier l'alimentation, l'activité physique, le sommeil et l'hygiène au bon fonctionnement du corps. | déplacée | `QLM-CP-04`, CE1, CE2, `SCI-CM2-19` et `SCI-CM2-21` | qlm-sciences |
| SCI-CM1-11 | Identifier les principales familles de matériaux et choisir un matériau d'après une propriété (résistance, isolation, souplesse, imperméabilité). | déplacée | `SCI-CM2-27` | qlm-sciences |
| SCI-CM1-15 | Situer la Terre dans le système solaire et relier les mouvements de la Terre au jour, à la nuit et aux saisons. | déplacée | `QLM-CP-25` pour le jour et la nuit, `SCI-CM2-34` pour le système solaire, sixième pour la cause des saisons | qlm-sciences |
| SCI-CM1-16 | Identifier quelques phénomènes géologiques et météorologiques (séisme, éruption, tempête, inondation) et les risques associés. | déplacée | `SCI-CM2-36` et `SCI-CM2-37` | qlm-sciences |

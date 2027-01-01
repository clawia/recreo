# Matrice de couverture CP, CM1 et CM2

Une ligne par compétence des référentiels `squad/programme/<matiere>/competences-{cp,cm1,cm2}.md`.
Les paquets et leurs verdicts sont dans [`paquets.md`](paquets.md). Les totaux sortent de
`python squad/outils/camille-po/totaux-couverture.py`.

- **round-two** : statut de `squad/programme/MATRICE-couverture.md` à `69d13a14`. Une ligne
  `couvert-valide` y devient « validé sous réserve » si au moins un de ses paquets validés l'est sous
  réserve, « validé » sinon. Les mentions de couverture partielle des lignes couvertes sont
  plus bas.
- **état initial** (CM2, sans round-two) : « non couvrable » si le référentiel le dit, « non couvert » sinon. Une
  ligne « atteignable en partie » est « non couvert » ; la part non servie est dans le référentiel.
- **round-three** : « couverte » demande un run de CI vert et un verdict de `nadia-prof`, tous deux
  cités.

## Ce que compte la couverture CP et CM1

Elle est comptée sur les référentiels du projet, qui ne citent aucun texte officiel. Les programmes de la plupart des
matières ont été remplacés (`P1166`, `P1168`, arrêtés cités là). L'écart avec nos lignes est mesuré dans `ecarts/synthese.md` : « couverte »
ne dit pas que la ligne figure au programme en vigueur, ni que ce programme est couvert.

| Niveau | Lignes « couverte » d'une matière au programme remplacé | Lignes « couverte » d'une matière sans remplacement connu |
|---|---|---|
| CP | 51 : français 10, mathématiques 10, questionner le monde 14, EMC 12, EPS 4, langue vivante 1 | 6 : arts plastiques 4, musique 2 |
| CM1 | 67 : français 10, mathématiques 10, sciences 19, histoire-géographie 12, EMC 11, langue vivante 3, EPS 2 | 3 : histoire des arts 3 |

Écarts déjà relevés au CM1, liste partielle : nombres décimaux, algèbre, aires et angles, probabilités,
proportionnalité et passé composé n'ont aucune ligne (`P1166`) ; `SCI-CM1-15` demande les saisons, que le texte de 2023
place en sixième (`P1168`). Les référentiels CM2 citent leurs textes.

## Preuves de round-three

Sprint 1, pour toutes les lignes « couverte » :

- **CI** : [run 52564760166](https://github.com/clawia/recreo/actions/runs/52564760166), vert sur `9b73c921`.
- **Texte** (R1) : `python squad/outils/marc-dev/comparer-contenu.py`, 117 paquets, 0 écart avec `69d13a14`
  hors corrections admises.
- **Couples** (R12), verdicts de `nadia-prof` du 2026-12-29 (`21cda96b`), VALIDE ou VALIDE SOUS RESERVE :
  [`ecran-choix.md`](../conformite/ecran-choix.md) pour le choix ;
  [`ecran-saisie.md`](../conformite/ecran-saisie.md) pour `FRA-CP-09` et le second jeu de `MAT-CP-05` ;
  [`ecran-designation.md`](../conformite/ecran-designation.md) pour `QLM-CP-11` et `QLM-CP-14`.
- **Paquets repris** (R15) : les 117 paquets « validé » ou « validé sous réserve », 59 au CP et 58 au CM1.

`MAT-CP-10` est « en cours » : son paquet est repris, la part non servie en round-two reste à faire.

Sprint 2, pour `QLM-CP-16` et `HDA-CM1-01`, et pour les exercices à associer et au memory ajoutés à des lignes
déjà « couverte » :

- **CI** : [run 52655680622](https://github.com/clawia/recreo/actions/runs/52655680622), vert sur `8bab0018`.
- **Texte** : un verdict de `nadia-prof` par paquet neuf, cité dans [`paquets.md`](paquets.md).
- **Couples** (R12), verdicts de `nadia-prof` du 2026-12-30 (`a1d4ea83`), sur `8bab0018` :
  [`ecran-associer.md`](../conformite/ecran-associer.md), VALIDE ou VALIDE SOUS RESERVE ;
  [`ecran-memory.md`](../conformite/ecran-memory.md), VALIDE SOUS RESERVE.

Sprint 3, pour `MAT-CP-01` et `HDA-CM1-04`, et pour les exercices à ordonner et au puzzle ajoutés à des lignes
déjà « couverte » :

- **CI** : [run 52857233993](https://github.com/clawia/recreo/actions/runs/52857233993), vert sur `4d4cc7e5`.
- **Texte** : un verdict de `nadia-prof` par paquet neuf, cité dans [`paquets.md`](paquets.md).
- **Couples** (R12), verdicts de `nadia-prof` du 2026-12-30, VALIDE ou VALIDE SOUS RESERVE :
  [`ecran-denombrer.md`](../conformite/ecran-denombrer.md) pour `MAT-CP-01`, sur `9a60ee68` ;
  [`ecran-associer.md`](../conformite/ecran-associer.md) pour `HDA-CM1-04`, sur `9a60ee68` ;
  [`ecran-glisser-deposer.md`](../conformite/ecran-glisser-deposer.md), sur `9a60ee68` ;
  [`ecran-puzzle.md`](../conformite/ecran-puzzle.md), sur `9a60ee68` et `18c52de4`.

Sprint 4, pour `FRA-CP-05`, `EMC-CP-04`, `QLM-CP-10`, `FRA-CM1-01` et `LVE-CM1-05`, et pour les exercices à la
droite graduée de `MAT-CP-02`, `MAT-CM1-01` et `MAT-CM1-06` :

- **CI** : [run 53034482086](https://github.com/clawia/recreo/actions/runs/53034482086), vert sur `bd84c02c`.
- **Texte** : un verdict de `nadia-prof` par paquet neuf, cité dans [`paquets.md`](paquets.md).
- **Couples** (R12), verdicts de `nadia-prof` du 2026-12-31, VALIDE, sur `01bd2df1` (support en anglais : `bd84c02c`) :
  [`ecran-choix.md`](../conformite/ecran-choix.md) pour `FRA-CP-05`, `EMC-CP-04`, `FRA-CM1-01` et `LVE-CM1-05` ;
  [`ecran-associer.md`](../conformite/ecran-associer.md) pour `QLM-CP-10` ;
  [`ecran-droite-graduee.md`](../conformite/ecran-droite-graduee.md) pour la droite.

## Couvertures partielles

Lignes « couverte » dont une part n'est pas servie (R7). Mention reprise de la ligne correspondante de la
matrice de `round-two`, accents rétablis.

| Identifiant | Mention |
|---|---|
| `MAT-CP-09` | moitié « se repérer dans la journée, la semaine » seule ; « lire l'heure pleine sur une horloge » reste non couvert |
| `LVE-CP-06` | découverte culturelle seule, en français ; aucune compétence linguistique n'est servie |
| `MUS-CP-11` | vocabulaire musical seul (refrain, couplet, pulsation, silence), sur le mot écrit ; aucune compétence auditive, vocale ni corporelle n'est servie, et les familles d'instruments restent non couvertes |
| `EPS-CP-04` | connaissance de la règle de sécurité seule ; son respect en situation n'est pas servi |
| `EPS-CP-08` | connaissance de la règle seule ; la tenue du rôle en situation reste non couverte |
| `EPS-CP-10` | connaissance des effets de l'effort seule ; ce produit ne reçoit aucun corps en mouvement et n'observe aucun effet réel sur l'enfant qui joue |
| `EPS-CP-11` | connaissance des règles qui entourent l'effort seule ; ce produit n'observe ni échauffement, ni boisson, ni repos réels |
| `EMC-CP-05` | connaissance des formules seule ; leur emploi en situation n'est pas servi. Ce produit vérifie ce qu'un enfant sait, jamais ce qu'il fait. |
| `EMC-CP-06` | connaissance de la règle et de ce à quoi elle sert seule ; sa mise en œuvre en situation n'est pas servie. Ce produit vérifie ce qu'un enfant sait, jamais ce qu'il fait. |
| `MAT-CM1-04` | le résultat atteste le calcul ; la technique posée elle-même - disposition, retenues, produits partiels - n'est ni montrée ni vérifiée par le produit. |
| `MAT-CM1-05` | le résultat atteste le calcul ; la technique posée elle-même - disposition, retenues, produits partiels - n'est ni montrée ni vérifiée par le produit. |
| `FRA-CM1-01` | restituer l'essentiel seul ; la longueur croissante n'est pas servie. |
| `HG-CM1-01` | ordre et identification des cinq grandes périodes par la lecture seule ; le placement sur une frise reste non couvert. |
| `HG-CM1-14` | document textuel seul ; carte et image restent non couvertes |
| `LVE-CM1-07` | découverte culturelle seule, en français ; aucune compétence linguistique n'est servie |
| `EPS-CM1-10` | connaissances qui entourent la pratique physique seules ; aucune activité physique, aucun geste et aucune performance ne sont servis par ce produit |
| `EMC-CM1-10` | connaissance du vote et de la représentation seule ; participer à une décision collective reste non couvrable |
| `SCI-CM1-06` | raisonnement sur un caractère, item par item ; le tri d'une collection entière reste non couvert |
| `SCI-CM1-20` | document textuel et tableau seuls ; le schéma et le graphique restent non couverts. |

## Lignes restantes après round-two

Vingt lignes atteignables. « Paquet sans verdict » : le YAML existe, hors catalogue, sans fiche.

| Identifiant | Ce qui manque |
|---|---|
| MAT-CP-01 | partielle : « dénombrer » non servi (paquet validé pour lire, écrire, décomposer) |
| MAT-CP-10 | partielle : « se repérer et se déplacer » non servi (paquet validé pour décrire) |
| FRA-CP-05 | paquet sans verdict |
| QLM-CP-10 | paquet sans verdict |
| QLM-CP-12 | paquet sans verdict |
| QLM-CP-16 | paquet sans verdict |
| EMC-CP-04 | paquet sans verdict |
| FRA-CM1-01 | paquet sans verdict |
| LVE-CM1-05 | paquet sans verdict |
| LVE-CM1-06 | paquet sans verdict |
| HG-CM1-09 | paquet sans verdict |
| HG-CM1-10 | paquet sans verdict |
| ART-CM1-07 | aucun paquet, image d'œuvre requise |
| ART-CM1-08 | paquet sans verdict |
| HDA-CM1-01 | paquet sans verdict |
| HDA-CM1-02 | paquet sans verdict |
| HDA-CM1-03 | paquet sans verdict |
| HDA-CM1-04 | paquet sans verdict |
| HDA-CM1-06 | paquet sans verdict |
| HDA-CM1-09 | paquet sans verdict |

## Lignes non couvrables en round-two

71 lignes, 33 en CP et 38 en CM1, marquées « non couvrable » dans la colonne round-two.

## Lignes non couvrables et mécaniques de `main`

Réponses de `nadia-prof`, section 7 de `squad/conformite/criteres-prealables.md`.

- `MAT-CM1-12` : sous les conditions L1 à L4. Elle reste « non couvrable » tant que la question du
  [backlog](backlog.md) à `theo-archi` est sans réponse.
- `MAT-CM1-11`, `FRA-CM1-05`, `ART-CP-07` : non.

Sur des lignes restantes, à lui soumettre : le glisser-déposer pour `MAT-CP-01` (dénombrer des objets)
et `MAT-CP-10` (se déplacer sur un quadrillage).

## Mathématiques CP

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| MAT-CP-01 | Dénombrer, lire, écrire et décomposer les nombres jusqu'à 100. | en cours | cp-nombres-jusqu-a-100, cp-nombres-collections-associer, cp-nombres-collections-denombrer | couverte |
| MAT-CP-02 | Comparer et ranger des nombres jusqu'à 100 (`<`, `>`, `=`). | validé sous réserve | cp-comparer-nombres, cp-ranger-nombres, cp-ranger-nombres-glisser, cp-droite-jusqu-a-20, cp-droite-dizaines | couverte |
| MAT-CP-03 | Calcul mental - additions dans la limite de 10 (puis 20). | validé | cp-additions-jusqu-a-10 | couverte |
| MAT-CP-04 | Calcul mental - soustractions dans la limite de 10. | validé sous réserve | cp-soustractions | couverte |
| MAT-CP-05 | Compléments à 10. | validé | cp-complements-10-saisie, cp-complements-10, cp-complements-10-associer, cp-complements-10-memory | couverte |
| MAT-CP-06 | Résoudre des problèmes simples d'addition/soustraction en situation (1 étape). | validé sous réserve | cp-problemes-additifs | couverte |
| MAT-CP-07 | Reconnaître et utiliser la monnaie (pièces/billets simples) dans des problèmes concrets. | validé | cp-monnaie | couverte |
| MAT-CP-08 | Comparer des longueurs, des masses, des contenances (sans instrument gradué). | validé sous réserve | cp-comparer | couverte |
| MAT-CP-09 | Se repérer dans la journée, la semaine ; lire l'heure pleine sur une horloge. | validé sous réserve | cp-semaine, cp-semaine-glisser | couverte |
| MAT-CP-10 | Se repérer et décrire des déplacements sur un quadrillage simple. | en cours | cp-deplacements-quadrillage | en cours |
| MAT-CP-11 | Reconnaître et nommer quelques figures planes (carré, rectangle, triangle, cercle). | validé sous réserve | cp-figures-planes, cp-figures-puzzle | couverte |

## Français CP

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| FRA-CP-01 | Dénombrer les syllabes orales d'un mot (segmentation syllabique). | validé sous réserve | cp-syllabes, cp-syllabes-associer | couverte |
| FRA-CP-02 | Localiser une syllabe dans un mot (début / milieu / fin). | validé | cp-position-syllabe | couverte |
| FRA-CP-03 | Identifier un son (phonème) dans un mot. | validé | cp-son-dans-mot | couverte |
| FRA-CP-04 | Associer les graphèmes aux phonèmes (voyelles, consonnes simples, puis digraphes `ch`, `ou`, `on`...). | validé sous réserve | cp-digraphe-du-son, cp-le-bon-son, cp-lettre-du-son, cp-voyelle-du-son, cp-digraphes-puzzle | couverte |
| FRA-CP-05 | Décoder un mot régulier inconnu par assemblage syllabique. | non couvert | cp-assemblage-syllabique, cp-mot-image-choix | couverte |
| FRA-CP-06 | Lire à voix haute un texte court et simple avec fluidité croissante. | non couvrable | - | non couverte |
| FRA-CP-07 | Comprendre un texte narratif très court (questions explicites : qui, où, quoi). | validé | cp-texte-narratif | couverte |
| FRA-CP-08 | Copier un mot, une phrase courte sans erreur, en respectant l'espacement. | non couvrable | - | non couverte |
| FRA-CP-09 | Écrire de manière autonome un mot simple en respectant les correspondances graphème/phonème connues. | validé | cp-mot-dicte, cp-mot-dicte-puzzle | couverte |
| FRA-CP-10 | Reconnaître et utiliser les marques du pluriel les plus fréquentes (`-s`). | validé | cp-pluriel, cp-pluriel-associer, cp-pluriel-memory | couverte |
| FRA-CP-11 | Distinguer les principaux types de mots (nom, verbe) dans une phrase très simple. | validé | cp-nature-mot, cp-nature-mot-associer | couverte |
| FRA-CP-12 | Utiliser des mots précis pour désigner des objets, actions, sensations du quotidien. | validé sous réserve | cp-mot-manquant | couverte |

## Questionner le monde CP

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| QLM-CP-01 | Distinguer les êtres vivants des objets et de la matière inerte sur des exemples du quotidien. | validé sous réserve | cp-qlm-vivant-non-vivant, cp-qlm-vivant-associer | couverte |
| QLM-CP-02 | Identifier ce qui caractérise un être vivant : il naît, se nourrit, grandit, a des petits, meurt. | validé sous réserve | cp-qlm-cycle-de-vie, cp-qlm-cycle-de-vie-glisser | couverte |
| QLM-CP-03 | Nommer les principales parties du corps humain et les cinq sens. | validé sous réserve | cp-qlm-corps-sens, cp-qlm-corps-puzzle | couverte |
| QLM-CP-04 | Connaître quelques règles d'hygiène de vie (sommeil, alimentation, hygiène du corps) et leur effet sur la santé. | validé | cp-qlm-hygiene, cp-qlm-hygiene-glisser | couverte |
| QLM-CP-05 | Reconnaître les états de l'eau (solide, liquide) et les changements d'état observables. | validé sous réserve | cp-qlm-etats-eau | couverte |
| QLM-CP-06 | Identifier de quelle matière un objet est fait et trier des matériaux selon une propriété simple. | validé sous réserve | cp-qlm-matiere, cp-qlm-matiere-associer | couverte |
| QLM-CP-07 | Identifier la fonction d'un objet technique du quotidien et nommer ses parties. | validé | cp-qlm-objet-technique | couverte |
| QLM-CP-08 | Reconnaître les objets numériques du quotidien et quelques règles simples de leur usage. | validé sous réserve | cp-qlm-objets-numeriques | couverte |
| QLM-CP-09 | Mener une démarche d'investigation simple : observer, questionner, expérimenter, dire ce qu'on a trouvé. | non couvrable | - | non couverte |
| QLM-CP-10 | Utiliser le vocabulaire de position pour décrire l'espace proche (devant/derrière, gauche/droite, au-dessus/au-dessous, près/loin). | non couvert | cp-qlm-vocabulaire-de-position, cp-qlm-position-associer | couverte |
| QLM-CP-11 | Situer un lieu ou un objet sur un plan simple de la classe, de l'école ou du quartier. | validé sous réserve | cp-plan-de-la-classe | couverte |
| QLM-CP-12 | Situer la France et quelques espaces étudiés sur une carte ou sur un globe. | non couvert | cp-qlm-situer-la-france | non couverte |
| QLM-CP-13 | Nommer et ordonner les mois de l'année et les saisons. | validé | cp-qlm-saisons, cp-qlm-saisons-glisser | couverte |
| QLM-CP-14 | Situer des événements les uns par rapport aux autres sur une frise chronologique simple (avant, après, en même temps). | validé sous réserve | cp-frise-de-la-journee, cp-frise-glisser | couverte |
| QLM-CP-15 | Comparer des modes de vie d'autrefois et d'aujourd'hui à partir d'objets et d'images du quotidien. | validé | cp-qlm-autrefois-aujourdhui | couverte |
| QLM-CP-16 | Comparer des modes de vie ici et ailleurs (habitat, alimentation, école, déplacements). | non couvert | cp-qlm-modes-de-vie, cp-qlm-modes-de-vie-associer | couverte |

## Langues vivantes CP

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| LVE-CP-01 | Comprendre à l'oral les consignes de classe et des expressions très courantes. | non couvrable | - | non couverte |
| LVE-CP-02 | Reproduire un modèle oral : un mot, une formule de politesse, une comptine. | non couvrable | - | non couverte |
| LVE-CP-03 | Se présenter oralement et répondre à une question simple sur soi. | non couvrable | - | non couverte |
| LVE-CP-04 | Reconnaître à l'écrit des mots familiers déjà rencontrés à l'oral, dans les champs lexicaux du cycle 2 (nombres, couleurs, animaux, corps, école, famille). | non couvrable | - | non couverte |
| LVE-CP-05 | Copier des mots isolés et des expressions courtes. | non couvrable | - | non couverte |
| LVE-CP-06 | Découvrir quelques aspects culturels des pays de la langue étudiée (fêtes, lieux, vie quotidienne). | validé | cp-anglais-culture | couverte |

## Arts plastiques CP

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| ART-CP-01 | Représenter le monde environnant ou donner forme à son imaginaire en explorant plusieurs domaines (dessin, peinture, collage, modelage). | non couvrable | - | non couverte |
| ART-CP-02 | Employer divers outils, supports et matériaux pour représenter un objet, un paysage ou un personnage. | non couvrable | - | non couverte |
| ART-CP-03 | Observer les effets produits par les gestes et les outils sur la matière et les nommer (frotter, gratter, tracer, superposer). | non couvrable | - | non couverte |
| ART-CP-04 | Exprimer une émotion ou une sensation par le choix des couleurs, des formes et des matières. | non couvrable | - | non couverte |
| ART-CP-05 | Reconnaître et nommer les couleurs, distinguer les couleurs primaires de celles obtenues par mélange. | validé | cp-arts-couleurs | couverte |
| ART-CP-06 | Dire ce que l'on ressent devant une image ou une œuvre et écouter ce que d'autres en disent. | non couvrable | - | non couverte |
| ART-CP-07 | Raconter une histoire ou un événement par une suite d'images. | non couvrable | - | non couverte |
| ART-CP-08 | Transformer une image existante (découpage, ajout, association) pour en modifier le sens. | non couvrable | - | non couverte |
| ART-CP-09 | Décrire une œuvre : dire ce qu'on y voit (sujet, couleurs, formes, matériaux). | validé | cp-decrire-une-oeuvre | couverte |
| ART-CP-10 | Reconnaître quelques œuvres déjà rencontrées et les rapprocher les unes des autres. | validé | cp-arts-oeuvres-familles, cp-rapprocher-deux-oeuvres | couverte |
| ART-CP-11 | Nommer quelques outils, supports et gestes du travail plastique (pinceau, craie, argile, esquisse). | validé | cp-arts-outils | couverte |

## Éducation musicale CP

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| MUS-CP-01 | Chanter une comptine ou une chanson par cœur en respectant la hauteur et le rythme. | non couvrable | - | non couverte |
| MUS-CP-02 | Interpréter un chant avec d'autres en tenant sa place dans le groupe. | non couvrable | - | non couverte |
| MUS-CP-03 | Mobiliser son corps pour interpréter : frapper une pulsation, marquer un rythme simple. | non couvrable | - | non couverte |
| MUS-CP-04 | Repérer et nommer quelques caractéristiques d'un son entendu (fort/doux, aigu/grave, court/long, lent/rapide). | non couvrable | - | non couverte |
| MUS-CP-05 | Identifier quelques instruments de musique et les familles auxquelles ils appartiennent (cordes, vents, percussions). | validé sous réserve | cp-musique-instruments, cp-musique-instruments-puzzle | couverte |
| MUS-CP-06 | Comparer deux extraits musicaux et dire ce qui les distingue. | non couvrable | - | non couverte |
| MUS-CP-07 | Dire ce que l'on ressent en écoutant une musique et écouter ce que d'autres en disent. | non couvrable | - | non couverte |
| MUS-CP-08 | Explorer des sons avec sa voix, son corps ou des objets et les organiser en une production sonore courte. | non couvrable | - | non couverte |
| MUS-CP-09 | Imaginer et coder une organisation simple de sons (plus fort, plus vite, silence). | non couvrable | - | non couverte |
| MUS-CP-10 | Respecter les règles de l'écoute et de la production collective (silence, tour de parole, entrée à un signal). | non couvrable | - | non couverte |
| MUS-CP-11 | Nommer quelques repères du vocabulaire musical rencontré (refrain, couplet, pulsation, silence). | validé sous réserve | cp-musique-vocabulaire | couverte |

## Éducation physique et sportive CP

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| EPS-CP-01 | Courir, sauter et lancer pour réaliser une performance et la mesurer (temps, distance). | non couvrable | - | non couverte |
| EPS-CP-02 | Comparer sa performance à la précédente et dire si elle progresse. | non couvrable | - | non couverte |
| EPS-CP-03 | Se déplacer en s'adaptant au milieu (dans l'eau, sur un engin roulant, sur un parcours d'équilibre). | non couvrable | - | non couverte |
| EPS-CP-04 | Connaître et respecter les règles de sécurité propres à l'activité et au lieu de pratique. | validé sous réserve | cp-eps-regles-de-securite | couverte |
| EPS-CP-05 | Mobiliser son corps pour exprimer une intention devant des spectateurs (danse, ronde, acrobatie). | non couvrable | - | non couverte |
| EPS-CP-06 | Regarder la prestation des autres et en dire quelque chose avec des mots respectueux. | non couvrable | - | non couverte |
| EPS-CP-07 | Tenir un rôle dans un jeu collectif (attaquant, défenseur, arbitre). | non couvrable | - | non couverte |
| EPS-CP-08 | Connaître et respecter les règles d'un jeu collectif simple. | validé sous réserve | cp-eps-regles-jeu-collectif | couverte |
| EPS-CP-09 | Accepter le résultat d'une rencontre, gagner et perdre sans agressivité. | non couvrable | - | non couverte |
| EPS-CP-10 | Reconnaître les effets de l'effort sur son corps (essoufflement, cœur qui bat vite, chaleur, soif). | validé sous réserve | cp-eps-corps-effort | couverte |
| EPS-CP-11 | Connaître quelques règles d'échauffement, d'hydratation et de récupération autour de l'effort. | validé sous réserve | cp-eps-corps-effort | couverte |

## Enseignement moral et civique CP

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| EMC-CP-01 | Identifier et nommer les émotions d'autrui dans une situation simple (joie, tristesse, colère, peur). | validé sous réserve | cp-emc-emotions-autrui | couverte |
| EMC-CP-02 | Distinguer ce qui est permis de ce qui est interdit dans les relations entre élèves (moquerie, insulte, violence). | validé sous réserve | cp-emc-permis-interdit | couverte |
| EMC-CP-03 | Reconnaître une situation de moquerie répétée ou d'exclusion et savoir à quel adulte en parler. | validé sous réserve | cp-emc-exclusion | couverte |
| EMC-CP-04 | Reconnaître que les personnes sont différentes et qu'aucune différence ne justifie de traiter quelqu'un moins bien. | non couvert | cp-emc-personnes-differentes, cp-emc-differences-choix | couverte |
| EMC-CP-05 | Employer les formules de politesse et de respect dans les échanges (saluer, remercier, demander, écouter sans couper). | validé sous réserve | cp-emc-formules-de-politesse | couverte |
| EMC-CP-06 | Connaître les règles de vie de la classe et de l'école et dire à quoi elles servent. | validé sous réserve | cp-emc-regles-de-vie | couverte |
| EMC-CP-07 | Distinguer une règle qui vaut pour tous d'un simple souhait, et reconnaître qu'une loi s'impose à tous. | validé sous réserve | cp-emc-regle-souhait-loi | couverte |
| EMC-CP-08 | Reconnaître et nommer les symboles de la République française (drapeau tricolore, Marianne, La Marseillaise, la fête nationale). | validé | cp-emc-symboles | couverte |
| EMC-CP-09 | Connaître la devise de la République et donner un exemple concret de liberté, d'égalité et de fraternité. | validé sous réserve | cp-emc-devise | couverte |
| EMC-CP-10 | Identifier les principaux droits de l'enfant (être protégé, être soigné, aller à l'école, jouer). | validé sous réserve | cp-emc-droits-enfant | couverte |
| EMC-CP-11 | Participer à une décision collective par un vote et accepter le résultat du vote. | non couvrable | - | non couverte |
| EMC-CP-12 | Prendre part à un échange réglé sur une question simple : donner son avis, écouter celui des autres, en changer si on est convaincu. | non couvrable | - | non couverte |
| EMC-CP-13 | Identifier quelques rôles et services de l'école et de la commune (directeur, mairie, pompiers, médecin). | validé | cp-emc-roles-ecole-commune | couverte |
| EMC-CP-14 | Connaître les gestes d'alerte les plus simples et savoir donner l'alerte (prévenir un adulte, numéro d'urgence). | validé | cp-emc-alerte | couverte |

## Mathématiques CM1

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| MAT-CM1-01 | Lire, écrire, décomposer et comparer les nombres entiers jusqu'au million. | validé sous réserve | cm1-grands-nombres, cm1-grands-nombres-glisser, cm1-droite-entiers | couverte |
| MAT-CM1-02 | Calcul mental - tables de multiplication (jusqu'à ×10), rappel automatisé. | validé | cm1-tables-multiplication, cm1-tables-memory | couverte |
| MAT-CM1-03 | Calcul mental - multiplications et divisions simples (multiples de 10, 100). | validé | cm1-multiplications-divisions-10-100 | couverte |
| MAT-CM1-04 | Effectuer une multiplication posée d'un nombre à 2-3 chiffres par un nombre à 1-2 chiffres. | validé | cm1-multiplication-posee | couverte |
| MAT-CM1-05 | Effectuer une division euclidienne simple (quotient et reste) par un diviseur à 1 chiffre. | validé sous réserve | cm1-division-posee | couverte |
| MAT-CM1-06 | Notion de fraction simple (unités fractionnaires, fractions inférieures à 1) et repérage sur une droite numérique. | validé | cm1-fractions, cm1-fractions-associer, cm1-fractions-glisser, cm1-droite-fractions | couverte |
| MAT-CM1-07 | Résoudre des problèmes à plusieurs étapes mobilisant les 4 opérations. | validé | cm1-problemes-etapes | couverte |
| MAT-CM1-08 | Convertir des unités de longueur, masse, contenance dans le système métrique. | validé sous réserve | cm1-mesures, cm1-mesures-associer, cm1-mesures-glisser | couverte |
| MAT-CM1-09 | Calculer un périmètre de figures usuelles (carré, rectangle). | validé sous réserve | cm1-perimetre | couverte |
| MAT-CM1-10 | Résoudre des problèmes de durées (calcul d'une durée, d'un horaire d'arrivée). | validé sous réserve | cm1-problemes-durees | couverte |
| MAT-CM1-11 | Reconnaître, nommer et tracer des figures planes (carré, rectangle, triangle, cercle) avec outils (règle, équerre, compas). | non couvrable | - | non couverte |
| MAT-CM1-12 | Reconnaître et utiliser la notion de symétrie axiale simple. | non couvrable | - | non couverte |

## Français CM1

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| FRA-CM1-01 | Lire silencieusement un texte de longueur croissante et en restituer l'essentiel. | non couvert | cm1-lire-et-restituer, cm1-lire-texte-choix | couverte |
| FRA-CM1-02 | Comprendre un texte narratif ou documentaire (questions explicites et implicites, inférences simples). | validé | cm1-comprehension | couverte |
| FRA-CM1-03 | Repérer les substituts d'un personnage (pronoms, groupes nominaux) dans un texte. | validé | cm1-substituts | couverte |
| FRA-CM1-04 | Rédiger un texte narratif court et cohérent (quelques phrases, temps du récit respecté). | non couvrable | - | non couverte |
| FRA-CM1-05 | Relire et corriger son texte à l'aide de repères simples (majuscules, ponctuation). | non couvrable | - | non couverte |
| FRA-CM1-06 | Accorder le verbe avec son sujet (cas fréquents, temps simples : présent, futur, imparfait). | validé sous réserve | cm1-accord-sujet-verbe | couverte |
| FRA-CM1-07 | Accorder en genre et en nombre dans le groupe nominal (déterminant/nom/adjectif). | validé sous réserve | cm1-accords-groupe-nominal | couverte |
| FRA-CM1-08 | Distinguer et utiliser correctement les principaux homophones grammaticaux (`et/est`, `son/sont`, `a/à`...). | validé sous réserve | cm1-homophones | couverte |
| FRA-CM1-09 | Conjuguer les verbes fréquents au présent, futur et imparfait de l'indicatif. | validé sous réserve | cm1-conjugaison-present | couverte |
| FRA-CM1-10 | Repérer et corriger la majuscule et la ponctuation dans une phrase donnée (majuscule initiale, point final, majuscule au nom propre, point d'interrogation d'une question). | validé sous réserve | cm1-reperes, cm1-phrase-ponctuee-glisser | couverte |
| FRA-CM1-11 | Utiliser des synonymes et antonymes pour préciser ou nuancer un propos. | validé sous réserve | cm1-antonymes, cm1-synonymes, cm1-synonymes-associer, cm1-antonymes-memory | couverte |
| FRA-CM1-12 | Utiliser à bon escient des mots de liaison simples pour structurer un texte court. | validé | cm1-mots-de-liaison | couverte |

## Histoire-géographie CM1

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| HG-CM1-01 | Situer et ordonner les grandes périodes historiques sur une frise (Préhistoire, Antiquité, Moyen Âge, Temps modernes, époque contemporaine). | validé | cm1-histoire-geographie-situer-dans-le-temps, cm1-periodes-glisser | couverte |
| HG-CM1-02 | Situer un fait dans un siècle ou un millénaire et ordonner des faits les uns par rapport aux autres. | validé | cm1-histoire-geographie-situer-dans-le-temps, cm1-faits-dates-glisser | couverte |
| HG-CM1-03 | Identifier les traces d'une occupation ancienne du territoire et ce que les Gaulois, les Grecs et les Romains y ont laissé. | validé | cm1-histoire-geographie-nommer-en-histoire, cm1-histoire-traces-associer | couverte |
| HG-CM1-04 | Identifier les grands mouvements et déplacements de populations du IVe au Xe siècle et leurs effets sur le territoire. | validé | cm1-histoire-geographie-nommer-en-histoire | couverte |
| HG-CM1-05 | Nommer et situer dans le temps quelques rois qui ont marqué la construction du royaume (Louis IX, François Ier, Henri IV, Louis XIV). | validé | cm1-histoire-geographie-nommer-en-histoire, cm1-histoire-geographie-situer-dans-le-temps | couverte |
| HG-CM1-06 | Associer chacun de ces rois à un fait ou à une réalisation qui le caractérise (la croisade, la Renaissance, l'édit de Nantes, Versailles). | validé | cm1-histoire-geographie-nommer-en-histoire | couverte |
| HG-CM1-07 | Situer les événements majeurs de la Révolution française (1789, l'abolition des privilèges, la Déclaration des droits de l'homme et du citoyen, la fin de la monarchie). | validé | cm1-histoire-geographie-nommer-en-histoire, cm1-histoire-geographie-situer-dans-le-temps | couverte |
| HG-CM1-08 | Identifier le passage de la Révolution à l'Empire et ce que Napoléon Bonaparte y change. | validé | cm1-histoire-geographie-nommer-en-histoire | couverte |
| HG-CM1-09 | Se repérer sur une carte de France et sur un planisphère (océans, continents, quelques repères physiques, quelques grandes villes). | non couvert | cm1-histoire-geographie-carte-et-planisphere | non couverte |
| HG-CM1-10 | Situer son lieu de vie à différentes échelles (commune, département, région, France, Europe, monde). | non couvert | cm1-histoire-geographie-echelles-du-lieu-de-vie | non couverte |
| HG-CM1-11 | Identifier les caractéristiques d'un lieu de vie et le distinguer d'un autre (espace urbain, espace périurbain, espace rural). | validé | cm1-histoire-geographie-nommer-en-geographie, cm1-geographie-puzzle | couverte |
| HG-CM1-12 | Décrire comment on se loge, on travaille, on se cultive et on se déplace dans un espace urbain et dans un espace touristique. | validé | cm1-histoire-geographie-nommer-en-geographie, cm1-geographie-puzzle | couverte |
| HG-CM1-13 | Identifier d'où viennent l'eau, l'énergie et les aliments consommés, et les étapes de leur acheminement. | validé | cm1-histoire-geographie-nommer-en-geographie, cm1-geographie-puzzle | couverte |
| HG-CM1-14 | Comprendre un document (texte, carte, image) : identifier sa nature, sa date et son auteur, et en extraire une information. | validé | cm1-histoire-geographie-lire-un-document | couverte |

## Langues vivantes CM1

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| LVE-CM1-01 | Écouter et comprendre un message oral simple ou un court récit. | non couvrable | - | non couverte |
| LVE-CM1-02 | Prendre part à une conversation simple : saluer, se présenter, demander et donner une information. | non couvrable | - | non couverte |
| LVE-CM1-03 | Parler en continu : décrire, raconter ou présenter en quelques phrases. | non couvrable | - | non couverte |
| LVE-CM1-04 | Lire et comprendre des mots et des expressions familiers dans les champs lexicaux du cycle 3. | validé sous réserve | cm1-anglais, cm1-anglais-memory, cm1-anglais-puzzle | couverte |
| LVE-CM1-05 | Lire et comprendre un texte court et simple (consigne, message, courte description). | non couvert | cm1-anglais-lire-texte, cm1-anglais-message-choix | couverte |
| LVE-CM1-06 | Écrire des mots et des expressions mémorisés (légender une image, renseigner une fiche). | non couvert | cm1-anglais-ecrire-mots | non couverte |
| LVE-CM1-07 | Découvrir quelques aspects culturels des pays de la langue étudiée. | validé sous réserve | cm1-anglais | couverte |

## Arts plastiques CM1

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| ART-CM1-01 | Représenter le monde environnant ou donner forme à son imaginaire en explorant plusieurs domaines (dessin, collage, modelage, sculpture, photographie). | non couvrable | - | non couverte |
| ART-CM1-02 | Utiliser un procédé de représentation (ressemblance, écart, transformation) pour rendre compte d'un sujet. | non couvrable | - | non couverte |
| ART-CM1-03 | Expérimenter l'effet des couleurs, des supports, des outils et des gestes sur une représentation. | non couvrable | - | non couverte |
| ART-CM1-04 | Fabriquer un objet ou une construction en volume et adapter sa réalisation à l'espace où elle sera vue. | non couvrable | - | non couverte |
| ART-CM1-05 | Prendre en compte le lieu et le spectateur dans la présentation d'une production (accrochage, mise en espace). | non couvrable | - | non couverte |
| ART-CM1-06 | Choisir et employer une matière, un outil ou un geste en fonction de l'effet plastique recherché. | non couvrable | - | non couverte |
| ART-CM1-07 | Repérer, dans une œuvre observée, les effets produits par la matière, la couleur, le geste et le support. | non couvert | - | non couverte |
| ART-CM1-08 | Décrire une œuvre d'art avec un lexique élémentaire (support, format, matière, couleur, sujet, composition). | non couvert | cm1-arts-decrire-une-oeuvre-lexique | non couverte |
| ART-CM1-09 | Exprimer ce qu'on perçoit d'une œuvre, formuler un avis et écouter celui des autres. | non couvrable | - | non couverte |
| ART-CM1-10 | Établir un lien entre sa propre production et des œuvres d'artistes rencontrées. | non couvrable | - | non couverte |

## Éducation musicale CM1

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| MUS-CM1-01 | Chanter un chant mémorisé en respectant la justesse, le rythme et les nuances. | non couvrable | - | non couverte |
| MUS-CM1-02 | Interpréter un chant à plusieurs voix ou en canon, en tenant sa partie dans un ensemble. | non couvrable | - | non couverte |
| MUS-CM1-03 | Mobiliser son corps et sa voix pour interpréter (posture, respiration, articulation). | non couvrable | - | non couverte |
| MUS-CM1-04 | Décrire et comparer des éléments sonores d'une œuvre écoutée (timbre, hauteur, durée, intensité, tempo). | non couvrable | - | non couverte |
| MUS-CM1-05 | Repérer l'organisation d'une œuvre écoutée (thème, couplet et refrain, répétition, contraste). | non couvrable | - | non couverte |
| MUS-CM1-06 | Identifier la famille et le timbre d'un instrument entendu. | non couvrable | - | non couverte |
| MUS-CM1-07 | Situer une œuvre écoutée dans le temps, dans une aire géographique ou dans un genre musical. | non couvrable | - | non couverte |
| MUS-CM1-08 | Imaginer et réaliser une production sonore avec sa voix, son corps ou des objets sonores. | non couvrable | - | non couverte |
| MUS-CM1-09 | Utiliser un codage simple pour représenter une organisation sonore, et la réaliser. | non couvrable | - | non couverte |
| MUS-CM1-10 | Exprimer et justifier un avis sur une musique écoutée, et écouter celui des autres. | non couvrable | - | non couverte |

## Éducation physique et sportive CM1

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| EPS-CM1-01 | Réaliser une performance mesurée en course, en saut ou en lancer, et la comparer à ses résultats précédents. | non couvrable | - | non couverte |
| EPS-CM1-02 | Se déplacer dans l'eau sur une distance donnée en assurant sa propre sécurité. | non couvrable | - | non couverte |
| EPS-CM1-03 | Adapter ses déplacements à un milieu inhabituel (grimper, s'équilibrer, se déplacer en milieu naturel) en respectant les règles de sécurité. | non couvrable | - | non couverte |
| EPS-CM1-04 | Suivre un itinéraire à l'aide d'un plan ou d'une carte et y retrouver des repères. | non couvrable | - | non couverte |
| EPS-CM1-05 | Composer et présenter devant les autres une courte chorégraphie ou un enchaînement acrobatique. | non couvrable | - | non couverte |
| EPS-CM1-06 | Observer la prestation d'un camarade et lui formuler un retour simple et respectueux. | non couvrable | - | non couverte |
| EPS-CM1-07 | Conduire un affrontement collectif : se placer, coopérer avec ses partenaires et atteindre un but commun. | non couvrable | - | non couverte |
| EPS-CM1-08 | Conduire un affrontement interindividuel : adapter ses actions à celles de l'adversaire. | non couvrable | - | non couverte |
| EPS-CM1-09 | Tenir les rôles d'arbitre, d'observateur ou de marqueur dans un jeu, et en appliquer les règles. | validé sous réserve | cm1-eps-roles | couverte |
| EPS-CM1-10 | Connaître les effets de l'activité physique sur le corps (échauffement, essoufflement, récupération, hydratation) et les règles de sécurité qui l'entourent. | validé sous réserve | cm1-eps-effets-activite | couverte |

## Enseignement moral et civique CM1

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| EMC-CM1-01 | Identifier et nommer l'émotion d'une personne dans une situation donnée, et distinguer ce que l'on ressent de ce que l'on fait. | validé sous réserve | cm1-emc-emotion-ressentir-agir | couverte |
| EMC-CM1-02 | Reconnaître ce qui porte atteinte à la personne d'autrui (moquerie, insulte, mise à l'écart, harcèlement) et savoir à qui s'adresser. | validé | cm1-emc-atteinte-autrui | couverte |
| EMC-CM1-03 | Identifier ce qu'interdit le respect d'autrui dans ses différences (apparence, origine, convictions, situation de handicap). | validé | cm1-emc-respect-differences | couverte |
| EMC-CM1-04 | Connaître les règles de la vie collective à l'école et dire à quoi elles servent. | validé | cm1-emc-regles-vie-collective | couverte |
| EMC-CM1-05 | Reconnaître les symboles de la République française et dire ce qu'ils représentent (drapeau, devise, Marianne, hymne, fête nationale). | validé sous réserve | cm1-emc-symboles | couverte |
| EMC-CM1-06 | Comprendre le sens des principes de la République : liberté, égalité, fraternité, laïcité, refus des discriminations. | validé | cm1-emc-principes-republique, cm1-emc-principes-puzzle | couverte |
| EMC-CM1-07 | Distinguer un droit d'un devoir, et connaître quelques droits et devoirs de l'élève et de l'enfant. | validé sous réserve | cm1-emc-droit-devoir | couverte |
| EMC-CM1-08 | Distinguer une règle d'une loi, et identifier ce que la loi autorise, interdit et protège. | validé | cm1-emc-regle-loi | couverte |
| EMC-CM1-09 | Identifier le rôle de quelques institutions proches (mairie, conseil municipal, école) et à qui s'adresser selon la situation. | validé sous réserve | cm1-emc-institutions | couverte |
| EMC-CM1-10 | Comprendre le sens du vote et de la représentation (délégué de classe, élection, suffrage universel). | validé | cm1-emc-vote-election | couverte |
| EMC-CM1-11 | Distinguer un fait d'une opinion, et vérifier l'origine d'une information avant de la partager. | validé sous réserve | cm1-emc-fait-opinion, cm1-emc-fait-opinion-associer | couverte |
| EMC-CM1-12 | S'engager dans un projet collectif de la classe ou de l'école et y tenir son rôle. | non couvrable | - | non couverte |

## Histoire des arts CM1

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| HDA-CM1-01 | Décrire une œuvre d'art en employant un lexique simple et adapté (support, format, matière, couleur, sujet). | non couvert | cm1-hda-decrire-lexique, cm1-hda-decrire-associer | couverte |
| HDA-CM1-02 | Dégager d'une œuvre observée ses principales caractéristiques techniques et formelles. | non couvert | cm1-hda-caracteristiques-techniques | non couverte |
| HDA-CM1-03 | Identifier les matériaux d'une œuvre et la manière dont l'artiste leur a donné forme. | non couvert | cm1-hda-materiaux-mise-en-forme | non couverte |
| HDA-CM1-04 | Associer une œuvre à une époque et à une civilisation à partir d'éléments observés. | non couvert | cm1-hda-epoque-civilisation, cm1-hda-epoques-civilisations-associer | couverte |
| HDA-CM1-05 | Relier les caractéristiques d'une œuvre d'art à des usages et au contexte historique et culturel de sa création. | validé | cm1-histoire-des-arts-relier-contexte | couverte |
| HDA-CM1-06 | Identifier quelques œuvres et quelques repères majeurs du patrimoine, et les situer sur une frise. | non couvert | cm1-hda-reperes-patrimoine | non couverte |
| HDA-CM1-07 | Donner un avis argumenté sur ce qu'une œuvre représente ou exprime. | non couvrable | - | non couverte |
| HDA-CM1-08 | Proposer une interprétation simple d'une œuvre et en discuter avec d'autres. | non couvrable | - | non couverte |
| HDA-CM1-09 | Se repérer dans un musée, un lieu d'art ou un site patrimonial, et en respecter les règles. | non couvert | cm1-hda-musee-reperes-regles | non couverte |
| HDA-CM1-10 | Rendre compte de la visite d'un lieu de conservation ou de la rencontre avec un métier du patrimoine. | non couvrable | - | non couverte |

## Sciences et technologie CM1

| Identifiant | Compétence | round-two | Paquets sources | round-three |
|---|---|---|---|---|
| SCI-CM1-01 | Décrire les états de la matière et les changements d'état (solide, liquide, gaz ; fusion, solidification, vaporisation, condensation). | validé | cm1-sciences-etats-matiere, cm1-sciences-etats-associer | couverte |
| SCI-CM1-02 | Distinguer un mélange homogène d'un mélange hétérogène et identifier un moyen de séparer les constituants d'un mélange. | validé sous réserve | cm1-sciences-melanges, cm1-sciences-melanges-associer | couverte |
| SCI-CM1-03 | Décrire le mouvement d'un objet par sa trajectoire et par sa vitesse, par rapport à un point de repère donné. | validé sous réserve | cm1-sciences-mouvement | couverte |
| SCI-CM1-04 | Identifier des sources et des formes d'énergie, et un exemple de conversion d'une forme à une autre. | validé | cm1-sciences-energie | couverte |
| SCI-CM1-05 | Identifier un signal et une information dans quelques objets du quotidien (feu tricolore, panneau, alarme, écran). | validé sous réserve | cm1-sciences-signal-information | couverte |
| SCI-CM1-06 | Classer des êtres vivants d'après un caractère commun observable, et repérer la diversité des espèces d'un milieu. | validé | cm1-sciences-classer-etres-vivants | couverte |
| SCI-CM1-07 | Identifier les besoins des êtres vivants pour se nourrir et distinguer les régimes alimentaires (herbivore, carnivore, omnivore). | validé sous réserve | cm1-sciences-regimes-alimentaires, cm1-sciences-regimes-associer | couverte |
| SCI-CM1-08 | Ordonner les étapes du développement d'un être vivant (naissance, croissance, reproduction, vieillissement, mort). | validé sous réserve | cm1-sciences-etapes-developpement, cm1-sciences-developpement-glisser | couverte |
| SCI-CM1-09 | Nommer les grandes fonctions de nutrition du corps humain (digestion, respiration, circulation) et l'organe principal de chacune. | validé | cm1-sciences-nutrition, cm1-sciences-nutrition-puzzle | couverte |
| SCI-CM1-10 | Relier l'alimentation, l'activité physique, le sommeil et l'hygiène au bon fonctionnement du corps. | validé | cm1-sciences-corps | couverte |
| SCI-CM1-11 | Identifier les principales familles de matériaux et choisir un matériau d'après une propriété (résistance, isolation, souplesse, imperméabilité). | validé sous réserve | cm1-sciences-familles-materiaux | couverte |
| SCI-CM1-12 | Identifier la fonction d'un objet technique, nommer ses composants et décrire son fonctionnement. | validé sous réserve | cm1-sciences-objet-technique | couverte |
| SCI-CM1-13 | Repérer l'évolution d'un objet technique au cours du temps et ce qui a changé dans sa fabrication ou dans son usage. | validé sous réserve | cm1-sciences-evolution-objet-technique | couverte |
| SCI-CM1-14 | Connaître quelques règles d'usage d'un environnement numérique (identification, courriel, recherche d'une information, protection de ses données). | validé sous réserve | cm1-sciences-usages-numeriques | couverte |
| SCI-CM1-15 | Situer la Terre dans le système solaire et relier les mouvements de la Terre au jour, à la nuit et aux saisons. | validé | cm1-sciences-terre-jour-nuit-saisons, cm1-sciences-terre | couverte |
| SCI-CM1-16 | Identifier quelques phénomènes géologiques et météorologiques (séisme, éruption, tempête, inondation) et les risques associés. | validé | cm1-sciences-phenomenes, cm1-sciences-phenomenes-puzzle | couverte |
| SCI-CM1-17 | Décrire un milieu proche : les êtres vivants qui le peuplent et les relations alimentaires qui les relient (chaîne alimentaire). | validé sous réserve | cm1-sciences-chaine-alimentaire, cm1-sciences-chaine-glisser | couverte |
| SCI-CM1-18 | Identifier un effet de l'activité humaine sur l'environnement et un geste de préservation des ressources. | validé | cm1-sciences-activite-humaine, cm1-sciences-environnement-activite-humaine | couverte |
| SCI-CM1-19 | Mener une démarche d'investigation : formuler une hypothèse, proposer une expérience pour la tester, interpréter le résultat et communiquer sa démarche. | non couvrable | - | non couverte |
| SCI-CM1-20 | Extraire une information d'un document scientifique (texte, tableau, schéma, graphique) et la restituer. | validé | cm1-sciences-extraire-information | couverte |

## Mathématiques CM2

| Identifiant | Compétence | état initial | Paquets sources | round-three |
|---|---|---|---|---|
| MAT-CM2-01 | Lire, écrire et décomposer les nombres entiers jusqu'à 999 999 999, et connaître la valeur de chaque chiffre selon sa position. | non couvert | - | non couverte |
| MAT-CM2-02 | Comparer, encadrer, intercaler et ordonner des nombres entiers jusqu'à 999 999 999, les placer et les repérer sur une demi-droite graduée. | non couvert | - | non couverte |
| MAT-CM2-03 | Trouver des multiples et des diviseurs d'un nombre entier (critères de divisibilité par 2, 5 et 10 ; diviseurs d'un nombre jusqu'à 100 ; diviseurs communs à deux nombres jusqu'à 30 ; multiples communs à deux nombres inférieurs à 15). | non couvert | - | non couverte |
| MAT-CM2-04 | Interpréter, représenter, lire et écrire des fractions, et passer d'une fraction supérieure à 1 à la somme d'un entier et d'une fraction inférieure à 1, dans les deux sens. | non couvert | - | non couverte |
| MAT-CM2-05 | Comparer des fractions, les encadrer entre deux entiers consécutifs, les placer et les repérer sur une demi-droite graduée. | non couvert | - | non couverte |
| MAT-CM2-06 | Additionner et soustraire des fractions. | non couvert | - | non couverte |
| MAT-CM2-07 | Calculer le produit d'un entier et d'une fraction, et une fraction d'une quantité ou d'une grandeur (deux tiers de 12 euros, trois quarts de 100 mètres). | non couvert | - | non couverte |
| MAT-CM2-08 | Interpréter, lire et écrire des fractions décimales et des nombres décimaux, et passer d'une écriture à l'autre. | non couvert | - | non couverte |
| MAT-CM2-09 | Utiliser les relations entre unités, dixièmes, centièmes et millièmes, et donner la partie entière et l'arrondi à l'entier d'un nombre décimal. | non couvert | - | non couverte |
| MAT-CM2-10 | Comparer, encadrer, intercaler et ordonner des fractions décimales et des nombres décimaux, les placer et les repérer sur une demi-droite graduée. | non couvert | - | non couverte |
| MAT-CM2-11 | Retrouver de mémoire des faits numériques : tables d'addition et de multiplication, moitié des nombres impairs jusqu'à 15, relations entre fractions usuelles, écriture décimale de fractions usuelles. | non couvert | - | non couverte |
| MAT-CM2-12 | Multiplier et diviser un nombre décimal par 10, 100 ou 1 000. | non couvert | - | non couverte |
| MAT-CM2-13 | Ajouter ou soustraire mentalement : un entier et un décimal, deux décimaux inférieurs à 10 à un chiffre après la virgule, ou 8, 9, 18, 19, ..., 98, 99 à un nombre. | non couvert | - | non couverte |
| MAT-CM2-14 | Multiplier entre eux des nombres entiers de dizaines, de centaines ou de milliers, utiliser la distributivité dans des cas simples, diviser un entier par 4 ou par 8. | non couvert | - | non couverte |
| MAT-CM2-15 | Calculer le double et la moitié d'un nombre décimal dans des cas simples, et multiplier un nombre décimal par 5 ou par 50. | non couvert | - | non couverte |
| MAT-CM2-16 | Estimer le résultat d'une opération. | non couvert | - | non couverte |
| MAT-CM2-17 | Effectuer un calcul contenant une ou deux paires de parenthèses. | non couvert | - | non couverte |
| MAT-CM2-18 | Poser et effectuer la multiplication d'un nombre décimal par un nombre entier. | non couvert | - | non couverte |
| MAT-CM2-19 | Poser et effectuer une division décimale par un diviseur à un chiffre, avec un dividende entier ou décimal. | non couvert | - | non couverte |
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
| FRA-CM2-18 | Comprendre les différents sens d'un mot polysémique selon le contexte. | non couvert | - | non couverte |
| FRA-CM2-19 | Approfondir les relations de forme et de sens entre les mots : radical, préfixe, suffixe, synonyme, antonyme, homonyme. | non couvert | - | non couverte |
| FRA-CM2-20 | Réemployer à l'oral et à l'écrit le vocabulaire étudié, dont les mots polysémiques. | non couvrable | - | non couverte |
| FRA-CM2-21 | Écrire correctement les mots fréquents en s'appuyant sur les régularités et la formation des mots. | non couvert | - | non couverte |
| FRA-CM2-22 | Identifier et transformer les types de phrases (déclaratif, interrogatif, impératif) et leurs formes (négative, exclamative), dans des corpus plus complexes qu'au CM1. | non couvert | - | non couverte |
| FRA-CM2-23 | Identifier dans la phrase simple le groupe sujet, dont le sujet inversé dans des cas simples, le groupe verbal et le groupe circonstanciel. | non couvert | - | non couverte |
| FRA-CM2-24 | Différencier l'attribut du sujet du complément d'objet, et le complément d'objet direct du complément d'objet indirect. | non couvert | - | non couverte |
| FRA-CM2-25 | Différencier les compléments circonstanciels de temps, de lieu et de cause. | non couvert | - | non couverte |
| FRA-CM2-26 | Distinguer la nature (ou classe grammaticale) d'un mot ou d'un groupe de sa fonction. | non couvert | - | non couverte |
| FRA-CM2-27 | Identifier la nature des mots, dont les prépositions et les conjonctions de subordination. | non couvert | - | non couverte |
| FRA-CM2-28 | Reconnaître les pronoms personnels sujets et compléments, et leurs variations en personne, en nombre et selon la fonction. | non couvert | - | non couverte |
| FRA-CM2-29 | Analyser le groupe nominal : adjectif, complément du nom, et différence entre épithète et attribut du sujet. | non couvert | - | non couverte |
| FRA-CM2-30 | Distinguer la phrase simple de la phrase complexe en repérant les verbes conjugués. | non couvert | - | non couverte |
| FRA-CM2-31 | Repérer les classes de mots qui varient et réaliser les accords dans le groupe nominal. | non couvert | - | non couverte |
| FRA-CM2-32 | Accorder le verbe avec son sujet, y compris inversé, et l'attribut avec le sujet. | non couvert | - | non couverte |
| FRA-CM2-33 | Conjuguer au passé simple et au plus-que-parfait être, avoir, les verbes des premier et deuxième groupes, et faire, aller, dire, venir, pouvoir, voir, vouloir, prendre. | non couvert | - | non couverte |
| FRA-CM2-34 | Connaître la composition des temps composés (passé composé, plus-que-parfait) et les mettre à la forme négative en plaçant bien la négation. | non couvert | - | non couverte |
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

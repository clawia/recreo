# Référentiels du sprint 6 : questionner le monde CP, sciences et technologie CM1

- **Juge** : `nadia-prof`, 2027-01-01, sprint s06 (S6-3)
- **Objet** : `squad/programme/questionner-le-monde/competences-cp.md` et
  `squad/programme/sciences-et-technologie/competences-cm1.md`
- **Source** : annexes 1 et 2 de l'arrêté du 5 juin 2026, annexe 3 de l'arrêté du 22 avril 2026. Adresses et empreintes
  en tête des deux référentiels
- **Jeux relus** : les YAML servis à `32c3470c`, item par item, pour la couverture seule. Aucun écran n'est rejoué. Les
  faits ne sont pas revérifiés, sauf celui de `P1220`
- **Verdict** : **VALIDE SOUS RESERVE**, section 4

| Niveau | Lignes avant | Gardées | Retirées | Neuves | Lignes après | Atteignables | Couvertes | En cours | Non couvertes |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| CP | 16 | 14 | 2 | 14 | 28 | 26 | 3 | 9 | 16 |
| CM1 | 20 | 11 | 9 | 18 | 29 | 27 | 1 | 9 | 19 |

## 1. Codes retirés et codes actifs

### Codes retirés

Les pages sans autre mention sont celles de l'annexe 2. L'annexe 4 est celle de l'arrêté du 22 avril 2026
(histoire-géographie, cycle 3), lue dans l'exemplaire cité par `programme/ecarts/questionner-le-monde.md`.

| Code | Intitulé | Statut | Destination | Texte lu |
|---|---|---|---|---|
| QLM-CP-15 | Comparer des modes de vie d'autrefois et d'aujourd'hui à partir d'objets et d'images du quotidien. | déplacée | CE1 et CE2, sans ligne créée (G3) | Annexe 3, p. 4 (passé proche et lointain, traces du passé) et p. 5 (vie quotidienne à la Préhistoire et à Rome) |
| QLM-CP-16 | Comparer des modes de vie ici et ailleurs (habitat, alimentation, école, déplacements). | déplacée | CE1, sans ligne créée (G3). CM1 pour l'alimentation : lot S6-4 | Annexe 3, p. 7 (les êtres humains vivent dans des milieux différents) ; annexe 4, p. 11 (se nourrir) |
| SCI-CM1-01 | Décrire les états de la matière et les changements d'état (solide, liquide, gaz ; fusion, solidification, vaporisation, condensation). | déplacée | `SCI-CM2-02` | p. 6 |
| SCI-CM1-03 | Décrire le mouvement d'un objet par sa trajectoire et par sa vitesse, par rapport à un point de repère donné. | déplacée | `SCI-CM2-07` pour la trajectoire ; sixième pour la vitesse | p. 6 et 8 |
| SCI-CM1-04 | Identifier des sources et des formes d'énergie, et un exemple de conversion d'une forme à une autre. | absente | Aucune dans le texte de 2026. `SCI-CM2-09` en porte une part jusqu'à l'été 2027 (texte de 2023) | p. 4, 5 et 17 : aucun objectif du CM1 |
| SCI-CM1-05 | Identifier un signal et une information dans quelques objets du quotidien (feu tricolore, panneau, alarme, écran). | absente | Aucune | p. 5 : les signaux du CM1 sont la lumière |
| SCI-CM1-09 | Nommer les grandes fonctions de nutrition du corps humain (digestion, respiration, circulation) et l'organe principal de chacune. | déplacée | `SCI-CM2-20` ; CE2 pour le rythme respiratoire | p. 15 ; annexe 1, p. 10 |
| SCI-CM1-10 | Relier l'alimentation, l'activité physique, le sommeil et l'hygiène au bon fonctionnement du corps. | déplacée | `QLM-CP-04`, CE1, CE2, `SCI-CM2-19` et `SCI-CM2-21` | Annexe 1, p. 9 et 10 ; p. 15 |
| SCI-CM1-11 | Identifier les principales familles de matériaux et choisir un matériau d'après une propriété (résistance, isolation, souplesse, imperméabilité). | déplacée | `SCI-CM2-27` | p. 18 |
| SCI-CM1-15 | Situer la Terre dans le système solaire et relier les mouvements de la Terre au jour, à la nuit et aux saisons. | déplacée | `QLM-CP-25` pour le jour et la nuit, `SCI-CM2-34` pour le système solaire, sixième pour la cause des saisons | Annexe 3, p. 3 ; p. 6 et 8 |
| SCI-CM1-16 | Identifier quelques phénomènes géologiques et météorologiques (séisme, éruption, tempête, inondation) et les risques associés. | déplacée | `SCI-CM2-36` et `SCI-CM2-37` | p. 12 |

Chaque destination CM2 a une ligne au référentiel CM2. Aucune n'en devient couverte (G12).

### Codes actifs

Règle appliquée pour G8 : ce que le texte nomme, que le produit peut servir et qu'aucun item ne demande est une part qui
manque. La ligne est alors « en cours ».

| Code | Gardé ou neuf | Couverture | Paquets | Motif |
|---|---|---|---|---|
| QLM-CP-01 | gardé | en cours | cp-qlm-vivant-non-vivant, cp-qlm-vivant-associer | Vivant et non vivant sont servis. Manque ce qui est élaboré par des êtres vivants. |
| QLM-CP-02 | gardé | en cours | cp-qlm-cycle-de-vie, cp-qlm-cycle-de-vie-glisser | Croissance, reproduction et alimentation sont servies. Manquent la mobilité et la perception. |
| QLM-CP-03 | gardé | en cours | cp-qlm-corps-sens, cp-qlm-corps-puzzle | Les parties du corps sont servies. Parmi les articulations, seul le genou est nommé ; aucun os. |
| QLM-CP-04 | gardé | en cours | cp-qlm-hygiene, cp-qlm-hygiene-glisser | Sommeil, aliments variés, mains, corps et dents sont servis. Manquent l'activité physique régulière et la limitation des temps d'écran. |
| QLM-CP-05 | gardé | couverte | cp-qlm-etats-eau | Glace, neige, pluie, verglas, banquise, flaque : items 1 à 3, 5, 6 et 9 à 11. |
| QLM-CP-06 | gardé | en cours | cp-qlm-matiere, cp-qlm-matiere-associer | L'enfant nomme la matière d'un objet. Manquent le matériau brut dont il vient et le tri entre objet technique et objet naturel. |
| QLM-CP-07 | gardé | en cours | cp-qlm-objet-technique | Items 1 à 5 : à quoi sert l'objet. Manque le sens inverse, d'une activité (s'habiller, se déplacer) vers l'objet. |
| QLM-CP-08 | gardé | couverte | cp-qlm-objets-numeriques | Items 7 à 11 : aide d'un adulte, oreilles, yeux, soin de l'appareil. Le texte ne nomme aucune règle. |
| QLM-CP-09 | gardé | non couverte | - | Non couvrable. |
| QLM-CP-10 | gardé | en cours | cp-qlm-position-associer | Trois paires du texte sont servies. Manque « à côté ». Le plateau « près / loin » reste juste, le texte ne le nomme pas. `cp-qlm-vocabulaire-de-position` cite aussi la ligne : non validé, absent du catalogue. |
| QLM-CP-11 | gardé | en cours | cp-plan-de-la-classe | Le plan de la classe est servi. Manquent le plan de l'école ou du quartier, et un trajet. |
| QLM-CP-12 | gardé | non couverte | - | `cp-qlm-situer-la-france` cite la ligne : non validé, absent du catalogue. |
| QLM-CP-13 | gardé | en cours | cp-qlm-saisons, cp-qlm-saisons-glisser | Mois et saisons sont ordonnés. Seuls l'hiver et l'été ont une caractéristique demandée (items 7 et 8). |
| QLM-CP-14 | gardé | couverte | cp-frise-de-la-journee, cp-frise-glisser | Avant, après et en même temps sont tous demandés. |
| QLM-CP-17 | neuf | non couverte | - | Aucun paquet. |
| QLM-CP-18 | neuf | non couverte | - | Aucun paquet. |
| QLM-CP-19 | neuf | non couverte | - | Aucun paquet. |
| QLM-CP-20 | neuf | non couverte | - | Aucun paquet. |
| QLM-CP-21 | neuf | non couverte | - | Non couvrable. |
| QLM-CP-22 | neuf | non couverte | - | Aucun paquet. |
| QLM-CP-23 | neuf | non couverte | - | Aucun paquet. |
| QLM-CP-24 | neuf | non couverte | - | Aucun paquet. |
| QLM-CP-25 | neuf | non couverte | - | Aucun paquet du CP. |
| QLM-CP-26 | neuf | non couverte | - | Voir « À rattacher ». |
| QLM-CP-27 | neuf | non couverte | - | Voir « À rattacher ». |
| QLM-CP-28 | neuf | non couverte | - | Aucun paquet. |
| QLM-CP-29 | neuf | non couverte | - | Aucun paquet. |
| QLM-CP-30 | neuf | non couverte | - | Aucun paquet. |
| SCI-CM1-02 | gardé | en cours | cm1-sciences-melanges, cm1-sciences-melanges-associer | Homogène, hétérogène, filtration (items 7 et 11) et décantation (item 10) sont servis. Manque le tamisage d'un mélange de solides. |
| SCI-CM1-06 | gardé | en cours | cm1-sciences-classer-etres-vivants | L'attribut commun est servi. Manquent les groupes emboîtés et les liens de parenté. |
| SCI-CM1-07 | gardé | en cours | cm1-sciences-regimes-alimentaires, cm1-sciences-regimes-associer | Items 9 et 10 : la nourriture construit le corps. Manquent les besoins des végétaux et la lecture de mesures de croissance. |
| SCI-CM1-08 | gardé | en cours | cm1-sciences-etapes-developpement, cm1-sciences-developpement-glisser | Seule la naissance est servie (items 5, 6 et 10). Manquent la fécondation et le développement de l'embryon. |
| SCI-CM1-12 | gardé | en cours | cm1-sciences-objet-technique | Items 5 à 10 : fonction d'un composant. Manquent les formes, les matériaux et les sous-ensembles. |
| SCI-CM1-13 | gardé | en cours | cm1-sciences-evolution-objet-technique | Contextes historique et technologique seuls. Manquent les contextes géographique, économique et culturel, et le développement durable. |
| SCI-CM1-14 | gardé | couverte | cm1-sciences-usages-numeriques | Les 12 items portent sur un usage responsable et ses risques. |
| SCI-CM1-17 | gardé | en cours | cm1-sciences-chaine-alimentaire, cm1-sciences-chaine-glisser | Les chaînes et l'effet d'une disparition sont servis. Manquent la définition de l'écosystème et le réseau. |
| SCI-CM1-18 | gardé | en cours | cm1-sciences-environnement-activite-humaine | Items 1 à 3 : effet sur l'espèce touchée. Manque l'effet sur les autres espèces du réseau. `cm1-sciences-activite-humaine` cite aussi la ligne : non validé, absent du catalogue. |
| SCI-CM1-19 | gardé | non couverte | - | Non couvrable. |
| SCI-CM1-20 | gardé | en cours | cm1-sciences-extraire-information | Texte et tableau sont servis. Manquent le graphique, le diagramme, le schéma et le passage d'une représentation à une autre. |
| SCI-CM1-21 | neuf | non couverte | - | Aucun paquet. Les jeux de mesures convertissent des unités, sans balance. |
| SCI-CM1-22 | neuf | non couverte | - | Voir « À rattacher ». |
| SCI-CM1-23 | neuf | non couverte | - | Voir « À rattacher ». |
| SCI-CM1-24 | neuf | non couverte | - | Aucun paquet. |
| SCI-CM1-25 | neuf | non couverte | - | Aucun paquet. |
| SCI-CM1-26 | neuf | non couverte | - | Aucun paquet. |
| SCI-CM1-27 | neuf | non couverte | - | Aucun paquet. |
| SCI-CM1-28 | neuf | non couverte | - | Aucun paquet. |
| SCI-CM1-29 | neuf | non couverte | - | Aucun paquet. |
| SCI-CM1-30 | neuf | non couverte | - | Aucun paquet. |
| SCI-CM1-31 | neuf | non couverte | - | Aucun paquet. |
| SCI-CM1-32 | neuf | non couverte | - | Aucun paquet. |
| SCI-CM1-33 | neuf | non couverte | - | Aucun paquet. |
| SCI-CM1-34 | neuf | non couverte | - | Aucun paquet. |
| SCI-CM1-35 | neuf | non couverte | - | Aucun paquet. |
| SCI-CM1-36 | neuf | non couverte | - | Non couvrable. |
| SCI-CM1-37 | neuf | non couverte | - | Aucun paquet. |
| SCI-CM1-38 | neuf | non couverte | - | Aucun paquet. |

Pour « Couvertures partielles » de la matrice : aucune mention pour les quatre lignes « couverte ». `SCI-CM1-06` et
`SCI-CM1-20` sortent de cette table, qui porte sur les lignes « couverte ».

Écarts avec les fiches `programme/ecarts/` (G7) :

- `QLM-CP-08` : la fiche ne gardait que la limitation des temps d'écran. Cet objectif est porté par `QLM-CP-04`, et un
  objectif n'a qu'une ligne (G1). La ligne garde l'usage responsable du numérique, écrit dans les principes du cycle
  (annexe 1, p. 3), comme `SCI-CM1-14`.
- `QLM-CP-14` : la fiche y comptait aussi le temps passé et son irréversibilité. Aucun paquet ne sert cette part, elle
  est dans `QLM-CP-27` (G2).
- `QLM-CP-10` : la fiche la disait identique. L'intitulé perd « près / loin » et gagne « à côté », nommé p. 6.
- `QLM-CP-13` : la fiche la disait identique. L'intitulé ajoute les caractéristiques des saisons, demandées p. 3.
- `SCI-CM1-12` : la fiche y comptait les croquis. Ils sont dans `SCI-CM1-36`, non couvrable (G2).
- `SCI-CM1-20` : la fiche la disait identique. L'intitulé ajoute le diagramme et le passage d'une représentation à une
  autre, écrits p. 3.

## 2. Objectifs du texte

Un objectif a un seul code. La dernière colonne dit quand une autre ligne en détaille une part.

### CP, 31 objectifs

| N° | Objectif du texte | Page | Code | Part détaillée ailleurs |
|---:|---|---|---|---|
| 1 | Comparer les masses de différents objets. | annexe 1, p. 3 | MAT-CP-08 | |
| 2 | Utiliser le vocabulaire associé aux masses. | annexe 1, p. 3 | MAT-CP-08 | |
| 3 | Lire la valeur de la température avec un thermomètre à liquide. | annexe 1, p. 3 | QLM-CP-17 | |
| 4 | Reconnaitre et identifier les états solides et liquides de l'eau. | annexe 1, p. 4 | QLM-CP-05 | |
| 5 | Caractériser et justifier à l'aide de critères simples ce qui est vivant, non vivant ou élaboré par des êtres vivants. | annexe 1, p. 5 | QLM-CP-01 | justifier : QLM-CP-02 |
| 6 | Observer son environnement proche : décrire les êtres vivants qui y vivent et les caractéristiques du milieu de vie. | annexe 1, p. 5 | QLM-CP-18 | |
| 7 | Se repérer dans son environnement proche. | annexe 1, p. 5 | QLM-CP-11 | |
| 8 | Constater quelques modifications de l'environnement proche par des activités humaines. | annexe 1, p. 6 | QLM-CP-19 | |
| 9 | Identifier et mettre en œuvre quelques gestes simples favorables à la protection de l'environnement proche de l'école. | annexe 1, p. 6 | QLM-CP-20 | |
| 10 | Développer un rapport sensible à la nature. | annexe 1, p. 6 | QLM-CP-21 | |
| 11 | Prendre conscience des possibilités d'agir, tant individuellement que collectivement, pour protéger l'environnement. | annexe 1, p. 6 | QLM-CP-20 | |
| 12 | Découvrir et nommer les catégories d'aliments et leur origine, en utilisant le vocabulaire associé. | annexe 1, p. 8 | QLM-CP-22 | |
| 13 | Décrire le schéma corporel et nommer les principales articulations et quelques os associés du squelette, en enrichissant le vocabulaire anatomique. | annexe 1, p. 8 | QLM-CP-03 | |
| 14 | Repérer sur soi et sur une maquette simple les éléments permettant la réalisation d'un mouvement corporel. | annexe 1, p. 8 | QLM-CP-23 | |
| 15 | Observer son rythme d'activité quotidien (sommeil, activité physique, activité intellectuelle, repos et relaxation). | annexe 1, p. 9 | QLM-CP-24 | |
| 16 | Identifier quelques règles d'hygiène de vie au quotidien et les relier à sa santé (sommeil, variété alimentaire, activité physique régulière, repos, lavage des mains et du corps, brossage des dents, limitation des temps d'écran). | annexe 1, p. 9 | QLM-CP-04 | |
| 17 | Identifier qu'un objet technique est obtenu par intervention des êtres humains. | annexe 1, p. 10 | QLM-CP-06 | |
| 18 | Identifier des activités de la vie quotidienne faisant appel à des objets techniques répondant à un besoin. | annexe 1, p. 10 | QLM-CP-07 | |
| 19 | Observer des manifestations naturelles du temps. | annexe 3, p. 3 | QLM-CP-13 | jour et nuit : QLM-CP-25 |
| 20 | Connaitre la structure du calendrier grégorien. | annexe 3, p. 3 | QLM-CP-26 | noms et ordre des mois : QLM-CP-13 |
| 21 | Découvrir différentes représentations du temps : linéaire et cyclique. | annexe 3, p. 3 | QLM-CP-26 | |
| 22 | Connaitre des outils de mesure du temps. | annexe 3, p. 3 | MAT-CP-09 | |
| 23 | Connaitre les notions d'antériorité, de simultanéité, de postériorité. | annexe 3, p. 3 | QLM-CP-14 | |
| 24 | Comprendre la représentation du temps passé et son irréversibilité. | annexe 3, p. 3 | QLM-CP-27 | |
| 25 | Connaitre les éléments d'organisation de la classe et de l'école. | annexe 3, p. 6 | QLM-CP-10 | usage des lieux : QLM-CP-28 |
| 26 | Comprendre que l'espace se représente. | annexe 3, p. 6 | QLM-CP-11 | |
| 27 | Explorer les locaux de l'école pour s'y repérer. | annexe 3, p. 6 | QLM-CP-11 | |
| 28 | Identifier les différents repères autour de l'école, du quartier ou de la commune. | annexe 3, p. 6 | QLM-CP-28 | |
| 29 | Identifier la différence entre continents et océans. | annexe 3, p. 6 | QLM-CP-12 | |
| 30 | Comprendre comment et pourquoi passer du globe au planisphère. | annexe 3, p. 6 | QLM-CP-29 | |
| 31 | Comprendre que le monde est peuplé. | annexe 3, p. 6 | QLM-CP-30 | |

### CM1, 38 objectifs (annexe 2)

| N° | Objectif du texte | Page | Code | Part détaillée ailleurs |
|---:|---|---|---|---|
| 1 | Comparer les masses de différents objets à l'aide d'un dispositif simple qui peut être conçu par les élèves. | p. 4 | SCI-CM1-21 | |
| 2 | Mesurer la masse d'un solide ou d'un liquide à l'aide d'une balance, en tarant la balance le cas échéant. | p. 4 | SCI-CM1-21 | |
| 3 | Distinguer des mélanges homogènes et des mélanges hétérogènes. | p. 4 | SCI-CM1-02 | |
| 4 | Séparer les constituants d'un mélange de solides ou d'un mélange solide-liquide par tamisage, décantation, filtration. | p. 4 | SCI-CM1-02 | |
| 5 | Constater que certains solides peuvent se dissoudre dans l'eau. | p. 4 | SCI-CM1-22 | |
| 6 | Observer le phénomène de saturation lors du mélange d'un solide dans l'eau et en rendre compte quantitativement. | p. 4 | SCI-CM1-22 | |
| 7 | Mesurer une distance lors du déplacement d'un objet. | p. 4 | SCI-CM1-23 | |
| 8 | Mesurer une durée, comme intervalle entre deux instants, lors du déplacement d'un objet. | p. 4 | SCI-CM1-23 | |
| 9 | Observer et classer des matériaux selon qu'ils sont transparents, opaques à la lumière ou translucides. | p. 5 | SCI-CM1-24 | |
| 10 | Produire expérimentalement une ombre à l'aide d'un objet opaque et distinguer ombre propre et ombre portée. | p. 5 | SCI-CM1-25 | |
| 11 | Produire des ombres et associer leurs positions et leurs tailles à celles de la source lumineuse et de l'objet opaque. | p. 5 | SCI-CM1-25 | |
| 12 | Observer, schématiser et nommer les phases de la Lune. | p. 5 | SCI-CM1-26 | |
| 13 | Définir une espèce comme un ensemble d'individus interféconds. | p. 10 | SCI-CM1-27 | |
| 14 | Réaliser une classification en groupes emboités à partir d'un petit nombre d'espèces possédant des attributs identifiés, puis en déduire les liens de parenté. | p. 10 | SCI-CM1-06 | |
| 15 | Identifier des espèces en utilisant une clé de détermination. | p. 10 | SCI-CM1-28 | |
| 16 | Décrire les étapes du développement des animaux de la fécondation à la naissance. | p. 11 | SCI-CM1-08 | |
| 17 | Mettre en relation le type de fécondation (interne ou externe) avec le mode de reproduction ovipare et vivipare des animaux. | p. 11 | SCI-CM1-29 | |
| 18 | Définir un écosystème comme un ensemble d'êtres vivants, leur milieu de vie et leurs relations. | p. 11 | SCI-CM1-17 | |
| 19 | Relier la production de matière par les animaux à leur consommation de nourriture provenant d'autres êtres vivants. | p. 11 | SCI-CM1-07 | |
| 20 | Expérimenter pour identifier les besoins des végétaux et les relier à leur capacité à produire de la matière organique. | p. 11 | SCI-CM1-07 | |
| 21 | Représenter par un réseau les liens alimentaires entre les êtres vivants. | p. 11 | SCI-CM1-17 | |
| 22 | Envisager les conséquences d'une action humaine sur un réseau alimentaire. | p. 11 | SCI-CM1-18 | |
| 23 | Réaliser et exploiter des mesures météorologiques en utilisant des capteurs (thermomètre, pluviomètre, anémomètre). | p. 11 | SCI-CM1-30 | |
| 24 | Caractériser à partir de données physiques les variations météorologiques de son espace de vie au cours du temps (journée, semaine, mois, saison). | p. 11 | SCI-CM1-30 | |
| 25 | Localiser le cerveau et l'identifier comme un organe impliqué dans différentes fonctions. | p. 14 | SCI-CM1-31 | |
| 26 | Comprendre quelques mécanismes perceptifs et comment notre perception du monde peut être différente de sa réalité physique. | p. 14 | SCI-CM1-32 | |
| 27 | Déterminer des stratégies pour focaliser son attention sur une tâche identifiée et/ou mémoriser une information. | p. 14 | SCI-CM1-33 | |
| 28 | Décrire et identifier les changements morphologiques du corps au moment de la puberté. | p. 15 | SCI-CM1-34 | |
| 29 | Comprendre que la puberté se produit à des âges différents selon les individus, qu'elle n'a pas les mêmes effets et que ces changements sont normaux. | p. 15 | SCI-CM1-34 | |
| 30 | Repérer les évolutions d'un objet dans différents contextes (historique, géographique, économique, culturel, technologique, dans le cadre du développement durable). | p. 17 | SCI-CM1-13 | |
| 31 | Comparer des réponses à des besoins dans différents contextes. | p. 17 | SCI-CM1-35 | |
| 32 | Identifier les fonctions assurées par les différents composants ou formes ou matériaux d'un objet technique. | p. 17 | SCI-CM1-12 | |
| 33 | Associer les solutions technologiques aux fonctions techniques. | p. 17 | SCI-CM1-12 | |
| 34 | Représenter graphiquement à l'aide de croquis à main levée les éléments d'un objet technique. | p. 17 | SCI-CM1-36 | |
| 35 | Identifier les sous-ensembles constituant un objet technique. | p. 17 | SCI-CM1-12 | |
| 36 | Décrire à l'aide d'un croquis le fonctionnement d'un objet technique. | p. 17 | SCI-CM1-36 | |
| 37 | Traduire un programme simple en langage naturel. | p. 17 | SCI-CM1-37 | |
| 38 | Utiliser un programme pour agir sur le comportement d'un objet technique. | p. 17 | SCI-CM1-38 | |

`QLM-CP-08`, `QLM-CP-09`, `SCI-CM1-14`, `SCI-CM1-19` et `SCI-CM1-20` n'apparaissent pas ici : elles viennent des
principes du cycle, pas d'un objectif du niveau.

## 3. Jeux à revoir et à rattacher

Les items sont numérotés dans l'ordre du YAML. Tous ces jeux restent servis (G10).

### À revoir

| Paquet | Ligne citée | Items | Pourquoi | Destination |
|---|---|---|---|---|
| cp-qlm-autrefois-aujourdhui | QLM-CP-15, retirée | tous | Modes de vie du passé | CE1 (annexe 3, p. 4) |
| cp-qlm-modes-de-vie-associer | QLM-CP-16, retirée | tous | Modes de vie ailleurs | CE1 (annexe 3, p. 7) ; CM1 pour l'alimentation (annexe 4, p. 11) |
| cp-qlm-corps-sens | QLM-CP-03 | 1 à 5 et 14 | Organes des sens | CE1, chez les animaux (annexe 1, p. 6) |
| cp-qlm-etats-eau | QLM-CP-05 | 7, 8, 13 et 14 | Changement d'état | CE1 (annexe 1, p. 4) |
| cp-qlm-etats-eau | QLM-CP-05 | 4 et 12 | Jus et lait : le CP s'en tient à l'eau | CE2, états des liquides en général (annexe 1, p. 5) |
| cp-qlm-matiere | QLM-CP-06 | 7 à 11 | Choix d'une matière selon une propriété | `SCI-CM2-27` |
| cp-qlm-matiere-associer | QLM-CP-06 | tous | Nomme la matière, sans le matériau brut | Reste au CP, à compléter |
| cp-qlm-objet-technique | QLM-CP-07 | 6 à 11 | Parties d'un objet | CE1 (annexe 1, p. 11) |
| cp-qlm-objets-numeriques | QLM-CP-08 | 1 à 6 | Reconnaître un objet numérique, recharger sa batterie | CE2 (annexe 1, p. 11) |
| cp-qlm-cycle-de-vie-glisser | QLM-CP-02 | plateaux 2 à 4 | Formes larvaires, étapes de vie d'une plante | CE2 (annexe 1, p. 7) |
| cm1-sciences-etats-matiere | SCI-CM1-01, retirée | tous | États et changements d'état | `SCI-CM2-02` |
| cm1-sciences-etats-associer | SCI-CM1-01, retirée | tous | États de la matière | `SCI-CM2-02` |
| cm1-sciences-melanges | SCI-CM1-02 | 8 | Évaporation | `SCI-CM2-06` |
| cm1-sciences-melanges | SCI-CM1-02 | 9 | Aimant : technique absente du texte | À remplacer par un tamisage |
| cm1-sciences-mouvement | SCI-CM1-03, retirée | 1 à 6 | Trajectoire et point de repère | `SCI-CM2-07` |
| cm1-sciences-mouvement | SCI-CM1-03, retirée | 7 à 12 | Vitesse | Sixième (p. 8) |
| cm1-sciences-energie | SCI-CM1-04, retirée | tous | Absent du texte de 2026 | `SCI-CM2-09`, jusqu'à l'été 2027 |
| cm1-sciences-signal-information | SCI-CM1-05, retirée | tous | Absent du texte | Aucune |
| cm1-sciences-classer-etres-vivants | SCI-CM1-06 | 3, 6, 8, 9 et 11 | Milieu de vie ou vol, pas un attribut du corps | À remplacer par un attribut |
| cm1-sciences-regimes-alimentaires | SCI-CM1-07 | 1 à 7 | Régimes alimentaires | CE1 (annexe 1, p. 6) |
| cm1-sciences-regimes-alimentaires | SCI-CM1-07 | 8 et 11 | Énergie tirée de la nourriture | `SCI-CM2-19` |
| cm1-sciences-regimes-associer | SCI-CM1-07 | tous | Régimes alimentaires | CE1 (annexe 1, p. 6) |
| cm1-sciences-etapes-developpement | SCI-CM1-08 | 1 à 4, 7 à 9 et 11 | Après la naissance | CE2 pour la croissance (annexe 1, p. 7) ; vieillissement et mort absents du texte |
| cm1-sciences-developpement-glisser | SCI-CM1-08 | tous | Commence à la naissance, à l'œuf déjà pondu ou à la graine | CE2 pour la plante et le têtard (annexe 1, p. 7) |
| cm1-sciences-nutrition | SCI-CM1-09, retirée | tous | Digestion, respiration, circulation | `SCI-CM2-20` ; la respiration est au CE2 (annexe 1, p. 10) |
| cm1-sciences-nutrition-puzzle | SCI-CM1-09, retirée | tous | Idem | Idem |
| cm1-sciences-corps | SCI-CM1-10, retirée | tous | Hygiène de vie et apports des aliments | `QLM-CP-04`, CE1 (annexe 1, p. 9), `SCI-CM2-21` |
| cm1-sciences-familles-materiaux | SCI-CM1-11, retirée | tous | Choix d'un matériau | `SCI-CM2-27` |
| cm1-sciences-objet-technique | SCI-CM1-12 | 1 à 4 | À quoi sert l'objet | CP, `QLM-CP-07` |
| cm1-sciences-terre-jour-nuit-saisons | SCI-CM1-15, retirée | 3 à 6 et 12 | Jour et nuit | CP, `QLM-CP-25`, à réécrire pour un enfant qui lit peu |
| cm1-sciences-terre-jour-nuit-saisons | SCI-CM1-15, retirée | 1 et 2 | Système solaire | `SCI-CM2-34` |
| cm1-sciences-terre-jour-nuit-saisons | SCI-CM1-15, retirée | 7 à 11 | Cause des saisons | Sixième (p. 8) |
| cm1-sciences-phenomenes | SCI-CM1-16, retirée | tous | Phénomènes et risques naturels | `SCI-CM2-36` et `SCI-CM2-37` |
| cm1-sciences-phenomenes-puzzle | SCI-CM1-16, retirée | tous | Idem | `SCI-CM2-36` |
| cm1-sciences-chaine-alimentaire | SCI-CM1-17 | 1 | **Erreur de fait** : le mulot mange aussi des glands (`P1220`) | À corriger en premier |
| cm1-sciences-chaine-glisser | SCI-CM1-17 | tous | Chaîne simple | CE2 (annexe 1, p. 7), ou à étendre en réseau |
| cm1-sciences-environnement-activite-humaine | SCI-CM1-18 | 4 à 12 | Sol, climat, éclairage, gestes de préservation : sans réseau alimentaire | `SCI-CM2-40` |
| cm1-sciences-extraire-information | SCI-CM1-20 | 1 à 6 | La lecture du tableau reste au niveau, son thème non (régimes, états) | Thèmes du CM1 : météorologie, croissance, dissolution |

### À rattacher

| Paquet | Ligne citée | Ligne neuve exercée | Part exercée |
|---|---|---|---|
| cp-semaine | MAT-CP-09 | QLM-CP-26 | Jours de la semaine, items 1 à 4, 6 à 9 et 13 à 16 |
| cp-semaine-glisser | MAT-CP-09 | QLM-CP-26 | Jours de la semaine, tous les plateaux |
| cp-qlm-cycle-de-vie-glisser | QLM-CP-02 | QLM-CP-27 | Âges de la vie, plateaux 1 et 5 |
| cm1-sciences-melanges | SCI-CM1-02 | SCI-CM1-22 | Le sel dissous passe à travers le filtre, item 8 |
| cm1-problemes-durees | MAT-CM1-10 | SCI-CM1-23 | Durée d'un trajet entre deux instants, items 5 et 11 |

Aucun de ces rattachements ne suffit à couvrir la ligne neuve.

## 4. Verdict

**VALIDE SOUS RESERVE.**

Vérifié :

- Les pages du CP (annexe 1, p. 2 à 6 et 8 à 10) et du CM1 (annexe 2, p. 2 à 5, 10, 11, 14, 15 et 17) ont été lues dans
  les PDF du ministère et comparées à la copie de Vive les SVT : mêmes objectifs, mêmes pages (`P1221`).
- Les destinations situées sur d'autres pages (annexe 1, p. 7 et 11 ; annexe 2, p. 6, 8, 12 et 18) n'ont été lues que
  dans cette copie.
- L'annexe 3 téléchargée au ministère a l'empreinte du fichier fourni par l'utilisatrice.

Réserves :

| Code | Réserve | Levée par |
|---|---|---|
| QS-R1 | Trois objectifs du CP sont portés par `MAT-CP-08` (masses, objectifs 1 et 2) et `MAT-CP-09` (outils de mesure du temps, objectif 22). À la fusion, ces deux lignes doivent exister et nommer les masses, leur vocabulaire et les outils (sablier, pendule, montre, réveil). Sinon, une ligne `QLM-CP-31` les prend. | lot S6-2, contrôle de `camille-po` à S6-10 |
| QS-R2 | `cm1-sciences-chaine-alimentaire`, item 1, compte fausse une réponse juste (`P1220`). Le jeu est servi. | correction du YAML, hors de ce sprint |

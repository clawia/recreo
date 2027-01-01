# Référentiels du sprint 6 : langues vivantes

- **Juge** : `nadia-prof`, 2027-01-01, sprint s06 (S6-5)
- **Objet** : `squad/programme/langues-vivantes/competences-cp.md` et `competences-cm1.md`
- **Source** : annexes 1 et 2 de l'arrêté du 26 février 2026, adresses et empreintes en tête des deux référentiels
- **Jeux relus** : les 5 YAML servis, à `32c3470c`, pour la couverture seule. Aucun écran n'est rejoué, les faits des
  jeux ne sont pas revérifiés
- **Verdict** : **VALIDE SOUS RESERVE**, section 4

| Niveau | Lignes avant | Gardées | Retirées | Neuves | Lignes après | Atteignables | Couvertes | En cours |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| CP | 6 | 4 | 2 | 3 | 7 | 1 | 0 | 1 |
| CM1 | 7 | 7 | 0 | 10 | 17 | 10 | 2 | 1 |

## 1. Codes retirés et codes actifs

### Codes retirés

| Code | Intitulé | Statut | Destination | Texte lu |
|---|---|---|---|---|
| LVE-CP-04 | Reconnaître à l'écrit des mots familiers déjà rencontrés à l'oral, dans les champs lexicaux du cycle 2 (nombres, couleurs, animaux, corps, école, famille). | déplacée | CE2, sans ligne créée (G3) | Annexe 1, p. 26 : la compréhension de l'écrit commence au CE2. Avant, l'élève est exposé à l'écrit « sans pour autant qu'une approche explicite soit proposée » |
| LVE-CP-05 | Copier des mots isolés et des expressions courtes. | déplacée | CE2, sans ligne créée (G3) | Annexe 1, p. 28 : les premiers jalons de l'expression écrite sont posés au CE2 |

Aucun paquet ne cite ces deux codes. Aucun code du CM1 n'est retiré.

### Codes actifs

| Code | Gardé ou neuf | Couverture | Paquets | Motif |
|---|---|---|---|---|
| LVE-CP-01 | gardé | non couverte | - | Non couvrable. Réunit les 11 objectifs de compréhension de l'oral. |
| LVE-CP-02 | gardé | non couverte | - | Non couvrable. Les formules de politesse passent à `LVE-CP-08`, où le texte les place. |
| LVE-CP-03 | gardé | non couverte | - | Non couvrable. L'intitulé ajoute les autres et la journée, demandés p. 13. |
| LVE-CP-06 | gardé | en cours | cp-anglais-culture | Les fêtes sont servies (items 2, 5 et 8), la cuisine par un seul item (11). Manquent deux parts servables : faire trouver une ressemblance ou une différence, et les drapeaux. Aucun des 12 items ne fait comparer (`P1240`). |
| LVE-CP-07 | neuf | non couverte | - | Non couvrable. |
| LVE-CP-08 | neuf | non couverte | - | Non couvrable. |
| LVE-CP-09 | neuf | non couverte | - | Non couvrable. |
| LVE-CM1-01 | gardé | non couverte | - | Non couvrable. Réunit les 14 objectifs de compréhension de l'oral. |
| LVE-CM1-02 | gardé | non couverte | - | Non couvrable. L'intitulé ajoute la consigne, l'émotion et la clarification, demandées p. 10 et 11. |
| LVE-CM1-03 | gardé | non couverte | - | Non couvrable. |
| LVE-CM1-04 | gardé | couverte | cm1-anglais, cm1-anglais-memory, cm1-anglais-puzzle | 15 mots : maison, chambre, rue, ville, ami et chien pour l'environnement proche, paysage et conte pour les thèmes de classe. Ligne scindée (G2), le reste du lexique est dans `LVE-CM1-09`. |
| LVE-CM1-05 | gardé | couverte | cm1-anglais-message-choix | 3 consignes, 3 messages et 4 descriptions. `cm1-anglais-lire-texte` cite aussi la ligne : non validé, absent du catalogue, il ne compte pas. Documents illustrés et recettes sont dans `LVE-CM1-10` et `LVE-CM1-11`. |
| LVE-CM1-06 | gardé | non couverte | - | `cm1-anglais-ecrire-mots` cite la ligne : non validé, absent du catalogue. `cm1-anglais-puzzle` fait composer 5 mots sans citer la ligne : voir « À rattacher ». |
| LVE-CM1-07 | gardé | en cours | cm1-anglais | Items 16 à 25 : reconnaître un fait propre à un pays. Aucun ne fait identifier une ressemblance ou une différence, ce que le texte demande et que le produit peut servir (`P1240`). |
| LVE-CM1-08 | neuf | non couverte | - | Non couvrable. |
| LVE-CM1-09 | neuf | non couverte | - | Aucun paquet. |
| LVE-CM1-10 | neuf | non couverte | - | Aucun paquet. |
| LVE-CM1-11 | neuf | non couverte | - | Aucun paquet ne la cite : voir « À rattacher ». |
| LVE-CM1-12 | neuf | non couverte | - | Aucun paquet. |
| LVE-CM1-13 | neuf | non couverte | - | Aucun paquet ne la cite : voir « À rattacher ». |
| LVE-CM1-14 | neuf | non couverte | - | Non couvrable. |
| LVE-CM1-15 | neuf | non couverte | - | Non couvrable. |
| LVE-CM1-16 | neuf | non couverte | - | Aucun paquet. |
| LVE-CM1-17 | neuf | non couverte | - | Non couvrable. |

Pour « Couvertures partielles » de la matrice : aucune mention pour `LVE-CM1-04` et `LVE-CM1-05`. `LVE-CP-06` et
`LVE-CM1-07` sortent de cette table, qui porte sur les lignes « couverte ».

Écarts avec `ecarts/langues-vivantes.md` (G7) :

- `LVE-CM1-04` : l'écart disait que le texte ne nomme pas les mots du paysage et du conte. L'objectif de la page 14
  comprend les « thématiques culturelles et disciplinaires travaillées en classe », et la page 2 demande de solliciter
  l'imaginaire au cycle 3. Ces mots restent admis.
- L'écart rattachait certains objectifs à deux lignes, ou à une ligne d'une autre activité langagière. Chacun suit ici
  l'activité où le texte le place, sauf les réponses courtes du CP, portées par `LVE-CP-03`.
- `LVE-CP-06` n'a aucun objectif d'apprentissage : le texte n'en parle que dans l'introduction de la médiation (p. 29).
  Elle est gardée parce que l'écart la dit « modifiée » (G2).
- Le numéro du Bulletin officiel cité par l'écart n'a pas été retrouvé dans un texte lu. Les référentiels citent le
  Journal officiel.

## 2. Objectifs du texte

Les entrées marquées A1+ en entier ne sont pas comptées, comme dans l'écart. Les pages sont celles des PDF lus.

### CP : 35 objectifs

| N° | Objectif du texte | Page | Code |
|---:|---|---|---|
| 1 | Repérer quelques mots du champ lexical de la prise de contact ou des salutations. | p. 4 | LVE-CP-01 |
| 2 | Reconnaitre les pronoms interrogatifs usuels. | p. 4 | LVE-CP-01 |
| 3 | Reconnaitre les pronoms personnels sujets (je, tu), compléments (moi, toi) et les déterminants possessifs (mon, ton). | p. 5 | LVE-CP-01 |
| 4 | Identifier les verbes permettant d'exprimer le gout et le dégout, ainsi que quelques adjectifs. | p. 5 | LVE-CP-01 |
| 5 | Identifier l'humeur de ses interlocuteurs (tristesse, joie, colère). | p. 5 | LVE-CP-01 |
| 6 | Repérer les mots simples et familiers accompagnés de visuels (famille et environnement immédiat). | p. 5 | LVE-CP-01 |
| 7 | Reconnaitre certaines lettres de l'alphabet et les chiffres. | p. 5 | LVE-CP-01 |
| 8 | Reconnaitre des mots simples en s'appuyant sur les indices visuels et sonores. | p. 6 | LVE-CP-01 |
| 9 | Reconnaitre les mots familiers pour parler de soi, de sa sphère immédiate et des thématiques travaillées en classe. | p. 6 | LVE-CP-01 |
| 10 | Reconnaitre quelques formes courantes de l'impératif afin de réagir à des consignes et instructions simples. | p. 6 | LVE-CP-01 |
| 11 | Agir en suivant les indications données par des verbes d'action. | p. 6 | LVE-CP-01 |
| 12 | Réaliser les spécificités phonologiques essentielles de la langue apprise. | p. 12 | LVE-CP-02 |
| 13 | Prononcer correctement des mots isolés et mémorisés. | p. 12 | LVE-CP-02 |
| 14 | Parler de soi ou de son environnement familier en s'appuyant sur des supports visuels. | p. 12 | LVE-CP-02 |
| 15 | Nommer, caractériser, dénombrer très simplement des personnes, des objets, des lieux. | p. 13 | LVE-CP-07 |
| 16 | Situer dans l'espace les personnes, les objets et les lieux. | p. 13 | LVE-CP-07 |
| 17 | Situer dans le temps : exprimer le jour et des repères temporels très simples. | p. 13 | LVE-CP-07 |
| 18 | Exprimer simplement des informations sur soi et sur les autres. | p. 13 | LVE-CP-03 |
| 19 | Donner des informations simples sur des activités quotidiennes, des habitudes. | p. 13 | LVE-CP-03 |
| 20 | Poser quelques questions simples à l'aide des pronoms interrogatifs. | p. 19 | LVE-CP-08 |
| 21 | Donner quelques consignes ou ordres simples ritualisés. | p. 19 | LVE-CP-08 |
| 22 | Utiliser les réponses courtes. | p. 19 | LVE-CP-03 |
| 23 | Exprimer son ressenti et ses souhaits de manière très simple en utilisant une gestuelle ou des expressions du visage. | p. 19 | LVE-CP-08 |
| 24 | Exprimer des sentiments ou des émotions en utilisant des mots isolés ou des expressions très simples. | p. 19 | LVE-CP-08 |
| 25 | Indiquer très simplement à un interlocuteur que l'on n'a pas compris. | p. 19 | LVE-CP-08 |
| 26 | Connaitre et prononcer de manière compréhensible quelques lettres de l'alphabet pour épeler un mot très simple. | p. 19 | LVE-CP-08 |
| 27 | Utiliser des formules de salutation très simples et adaptées à son interlocuteur. | p. 20 | LVE-CP-08 |
| 28 | Utiliser des formules de politesse variées. | p. 20 | LVE-CP-08 |
| 29 | Relancer une conversation ou un bref échange par des questions élémentaires. | p. 20 | LVE-CP-08 |
| 30 | Utiliser des expressions très courantes pour clore une conversation. | p. 20 | LVE-CP-08 |
| 31 | Mobiliser le champ lexical des besoins élémentaires à l'aide de mots isolés. | p. 29 | LVE-CP-09 |
| 32 | Utiliser quelques expressions indiquant ce que l'on veut montrer à l'aide de gestes. | p. 30 | LVE-CP-09 |
| 33 | Utiliser des consignes élémentaires accompagnées de gestes, pour animer un travail collectif. | p. 30 | LVE-CP-09 |
| 34 | Exprimer sa compréhension ou son accord par des expressions simples accompagnées de gestes. | p. 30 | LVE-CP-09 |
| 35 | Utiliser des expressions simples accompagnées de gestes pour demander à des personnes si elles sont d'accord. | p. 30 | LVE-CP-09 |

### CM1 : 75 objectifs

| N° | Objectif du texte | Page | Code |
|---:|---|---|---|
| 1 | Repérer les lettres de l'alphabet et les chiffres pour réaliser une tâche. | p. 4 | LVE-CM1-01 |
| 2 | Repérer les champs lexicaux et les repères spatiotemporels simples. | p. 4 | LVE-CM1-01 |
| 3 | Identifier une question, une affirmation, une exclamation en reconnaissant des intonations de phrases. | p. 4 | LVE-CM1-01 |
| 4 | Reconnaitre quelques structures et formes grammaticales simples appartenant à un répertoire mémorisé. | p. 4 | LVE-CM1-01 |
| 5 | Repérer quelques mots du champ lexical de la prise de contact ou des salutations. | p. 5 | LVE-CM1-01 |
| 6 | Repérer des mots simples et familiers. | p. 5 | LVE-CM1-01 |
| 7 | Reconnaitre les pronoms interrogatifs usuels. | p. 5 | LVE-CM1-01 |
| 8 | Déterminer de qui on parle en s'appuyant sur les pronoms personnels et les adjectifs possessifs. | p. 5 | LVE-CM1-01 |
| 9 | Identifier les verbes et les adjectifs de gout et de dégout pour réaliser une tâche. | p. 5 | LVE-CM1-01 |
| 10 | Identifier l'humeur des interlocuteurs (tristesse, joie, colère). | p. 5 | LVE-CM1-01 |
| 11 | Reconnaitre quelques formes courantes de l'impératif à travers des consignes de classe, des instructions de jeu ou des étapes de recette. | p. 5 | LVE-CM1-01 |
| 12 | Identifier les auxiliaires modaux pour exprimer au présent l'autorisation, la capacité ou l'incapacité. | p. 5 | LVE-CM1-01 |
| 13 | Relever quelques prépositions permettant des repérages dans l'espace et les verbes d'action associés. | p. 5 | LVE-CM1-01 |
| 14 | Reconnaitre quelques mots simples du champ lexical de l'environnement proche. | p. 5 | LVE-CM1-01 |
| 15 | Réaliser les spécificités phonologiques essentielles de la langue étudiée. | p. 7 | LVE-CM1-08 |
| 16 | Prononcer correctement des mots isolés et mémorisés. | p. 7 | LVE-CM1-08 |
| 17 | Exprimer simplement des informations sur soi et sur les autres. | p. 7 | LVE-CM1-03 |
| 18 | Donner des informations simples sur des activités quotidiennes, des habitudes. | p. 7 | LVE-CM1-03 |
| 19 | Nommer, caractériser, dénombrer simplement des personnes, des objets, des lieux. | p. 7 | LVE-CM1-03 |
| 20 | Situer dans l'espace les personnes, les objets et les lieux. | p. 7 | LVE-CM1-03 |
| 21 | Situer dans le temps : exprimer une date ou des repères temporels simples. | p. 7 | LVE-CM1-03 |
| 22 | Reproduire un modèle oral court en suivant la trame d'une histoire répétitive. | p. 8 | LVE-CM1-03 |
| 23 | Donner simplement des informations sur son environnement proche, des personnes ou des activités. | p. 8 | LVE-CM1-03 |
| 24 | Utiliser des articles et des adjectifs démonstratifs. | p. 8 | LVE-CM1-03 |
| 25 | Utiliser « et » ou « ou » pour juxtaposer des énoncés simples. | p. 8 | LVE-CM1-03 |
| 26 | Exprimer ses gouts de façon simple. | p. 8 | LVE-CM1-03 |
| 27 | Poser quelques questions simples à l'aide d'une gamme réduite de pronoms interrogatifs. | p. 10 | LVE-CM1-02 |
| 28 | Donner quelques consignes ou ordres ritualisés. | p. 10 | LVE-CM1-02 |
| 29 | Mobiliser l'expression simple de l'autorisation. | p. 10 | LVE-CM1-02 |
| 30 | Utiliser les réponses courtes. | p. 10 | LVE-CM1-02 |
| 31 | Mobiliser l'expression de sentiments ou d'émotions dans le cadre de situations ritualisées. | p. 10 | LVE-CM1-02 |
| 32 | Connaitre et mobiliser quelques onomatopées typiques. | p. 10 | LVE-CM1-02 |
| 33 | Maitriser la prononciation des lettres de l'alphabet. | p. 11 | LVE-CM1-02 |
| 34 | Indiquer simplement qu'il a compris ou pas. | p. 11 | LVE-CM1-02 |
| 35 | Mobiliser des formules toutes faites pour demander le sens d'un mot. | p. 11 | LVE-CM1-02 |
| 36 | Répéter la plupart des consignes simples en lien avec la communication de classe. | p. 11 | LVE-CM1-02 |
| 37 | Utiliser des formules d'adresse élémentaires pour ouvrir un échange. | p. 11 | LVE-CM1-02 |
| 38 | Utiliser des termes élémentaires pour clore une conversation. | p. 11 | LVE-CM1-02 |
| 39 | Utiliser quelques formules de politesse élémentaires. | p. 11 | LVE-CM1-02 |
| 40 | Utiliser quelques formules toutes faites de relance ou de ponctuation. | p. 11 | LVE-CM1-02 |
| 41 | Relancer par des questions élémentaires en mettant le ton. | p. 11 | LVE-CM1-02 |
| 42 | Reconnaitre des informations simples et familières en s'appuyant sur les indices visuels et le titre. | p. 14 | LVE-CM1-10 |
| 43 | Comprendre les informations d'un texte en s'appuyant sur les mots familiers. | p. 14 | LVE-CM1-05 |
| 44 | Repérer les chiffres et les nombres en prenant appui sur les suffixes et la composition. | p. 14 | LVE-CM1-12 |
| 45 | Reconnaitre quelques mots des champs lexicaux qui permettent de parler de son environnement proche. | p. 14 | LVE-CM1-04 |
| 46 | Reconnaitre quelques mots du champ lexical des activités quotidiennes. | p. 14 | LVE-CM1-09 |
| 47 | Identifier la nature de différents textes en prenant appui sur leur mise en forme (bande-dessinée, carte postale, publicité, poème, chanson). | p. 14 | LVE-CM1-10 |
| 48 | Reconnaitre quelques mots du champ lexical de la famille et des traits de caractère simples. | p. 14 | LVE-CM1-09 |
| 49 | Reconnaitre quelques verbes du champ lexical des activités quotidiennes. | p. 14 | LVE-CM1-09 |
| 50 | Repérer quelques exemples d'organisation de la phrase simple (affirmative, négative). | p. 14 | LVE-CM1-13 |
| 51 | Repérer quelques connecteurs simples dans des énoncés simples. | p. 14 | LVE-CM1-13 |
| 52 | Comprendre le lexique simple des fournitures scolaires ou des ustensiles de cuisine. | p. 14 | LVE-CM1-09 |
| 53 | Comprendre les étapes d'une recette ou les ingrédients à sélectionner. | p. 14 | LVE-CM1-11 |
| 54 | Reconnaitre l'impératif à la forme affirmative et adapter son geste. | p. 14 | LVE-CM1-11 |
| 55 | Copier dans son cahier des éléments écrits au tableau ou prélevés dans un texte court. | p. 16 | LVE-CM1-14 |
| 56 | Retranscrire quelques mots entendus. | p. 16 | LVE-CM1-14 |
| 57 | Nommer, caractériser, dénombrer très simplement des personnes, des objets, des lieux, à l'écrit. | p. 16 | LVE-CM1-06 |
| 58 | Situer dans le temps : exprimer la date du jour, à l'écrit. | p. 16 | LVE-CM1-06 |
| 59 | Se présenter brièvement à l'écrit en juxtaposant quelques phrases simples. | p. 16 | LVE-CM1-15 |
| 60 | Exprimer simplement des informations sur soi, son environnement proche, des personnes ou des activités, à l'écrit. | p. 16 | LVE-CM1-15 |
| 61 | Utiliser quelques blocs lexicaux très simples pour écrire un courrier à un proche. | p. 16 | LVE-CM1-15 |
| 62 | Exprimer simplement ses gouts, à l'écrit. | p. 16 | LVE-CM1-15 |
| 63 | Faire part simplement de son accord ou de son désaccord, à l'écrit. | p. 16 | LVE-CM1-15 |
| 64 | Mobiliser quelques champs lexicaux, bien que peu étendus, en lien avec ses propres activités. | p. 16 | LVE-CM1-06 |
| 65 | Recopier sans erreur un court texte ou une liste de mots dans un contexte de médiation. | p. 18 | LVE-CM1-14 |
| 66 | Copier sous la dictée quelques mots très courants déjà connus dans un contexte de médiation. | p. 18 | LVE-CM1-14 |
| 67 | Avoir recours à la traduction pour aider un camarade dans la compréhension d'une consigne. | p. 18 | LVE-CM1-16 |
| 68 | Informer ou marquer par un geste ou des formules des différences culturelles. | p. 18 | LVE-CM1-07 |
| 69 | Mobiliser le champ lexical des besoins élémentaires, pour dire le besoin d'une tierce personne. | p. 19 | LVE-CM1-17 |
| 70 | Utiliser quelques verbes de perception. | p. 19 | LVE-CM1-17 |
| 71 | Utiliser quelques termes permettant de situer une information. | p. 19 | LVE-CM1-17 |
| 72 | Joindre le geste à la parole pour identifier ou souligner une information. | p. 19 | LVE-CM1-17 |
| 73 | Utiliser des formules d'adresse élémentaires ou toutes faites pour accueillir. | p. 19 | LVE-CM1-17 |
| 74 | Donner quelques consignes ou ordres simples ritualisés, dans un travail collectif. | p. 19 | LVE-CM1-17 |
| 75 | Dire ou demander si on a compris. | p. 19 | LVE-CM1-17 |

## 3. À revoir et à rattacher

### À revoir

| Paquet | Items | Constat | Destination |
|---|---|---|---|
| cp-anglais-culture | 1 à 12 | Reconnaître un pays ou un détail, sans comparaison. Il manque des items qui font trouver une ressemblance ou une différence, et des drapeaux | `LVE-CP-06` |
| cm1-anglais | 19 à 24 | Drapeau, fêtes et vie quotidienne : la matière convient, la question est à tourner vers une ressemblance ou une différence | `LVE-CM1-07` |
| cm1-anglais | 16, 17, 18 et 25 | Capitales et monuments : des repères, ni ressemblance ni différence | `LVE-CM2-10`, dont le texte vaut jusqu'à l'été 2027. Sinon, les garder dans ce jeu |

Une comparaison ne prend jamais la France pour norme et ne prête aucun trait à tout un peuple.

### À rattacher

| Paquet | Items | Ligne | Part exercée |
|---|---|---|---|
| cm1-anglais-puzzle | les 5 plateaux | `LVE-CM1-06` | composer un mot. L'expression et la date ne sont pas servies. Ligne gardée, traitée comme une ligne neuve de G9 : le YAML ne la cite pas |
| cm1-anglais-message-choix | 1, 2 et 3 | `LVE-CM1-11` | comprendre une consigne à l'impératif affirmatif, dont le verbe est traduit sous le texte. La recette n'est pas servie |
| cm1-anglais-message-choix | 1, 2 et 3 | `LVE-CM1-13` | la négation « not » (1 et 3) et le connecteur « then » (2), traduits sous le texte |

## 4. Verdict

**VALIDE SOUS RESERVE**.

- Chaque ligne cite une page lue. Chaque objectif a une ligne et une seule.
- **LAN-R1** : `LVE-CP-06` et `LVE-CM1-07` passent de « couverte » à « en cours ». La réserve se lève quand un jeu validé
  fait identifier une ressemblance ou une différence culturelle à chaque niveau, avec des drapeaux au CP (`P1240`).
- Au CP, `LVE-CP-06` est la seule ligne atteignable : le reste du programme est oral.

# Texte : cp-emc-differences-choix

- **Juge** : `nadia-prof`, 2026-12-31, sprint s04
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-emc-differences-choix.yaml`, `a450473e`
- **Source** : contenu neuf (R9), relu item par item. Écran : `ecran-choix.md`
- **Critères** : `criteres-prealables.md` (section 3, EC1 à EC6, M8c, M8e)
- **Verdict** : **VALIDE**, après un premier refus sur `f688e7dc` (`P1047`). EMD-R1 levée le 2026-12-31 (R8)
- **Couverture** : `EMC-CP-04`

## Réserve levée

- **EMD-R1** (EC3), item 7 : la bonne réponse est la seule gentille par son ton, car les deux réponses fausses sont des
  moqueries. Ce défaut vient de mon propre texte. `distracteurs` acceptés d'avance : "attendre qu'il enlève ses lunettes",
  "lui dire qu'elles sont bizarres". Recopiés mot pour mot, rien d'autre n'a changé.

## Motifs du premier refus, levés

- **EMD-1** (C1), items 2, 3 et 4 : une réponse fausse peut être vraie. Le texte ne dit rien de la taille de Zoé et de
  Paul, ni des cheveux de Léa et de Tom. Hugo et Nina peuvent avoir chacun leur corde. L'enfant qui se trompe ne peut pas
  comprendre pourquoi.
- **EMD-2** (C3), item 2 : "le livre" est la seule réponse sans "leur". Item 4 : "ce qu'ils dessinent" aussi.
- **EMD-3** (C5), item 2 : la fille parle tout bas et le garçon très fort.
- **EMD-4** (EC3), item 7 : "aller jouer avec d'autres enfants" est défendable. EC3 interdit d'en faire une réponse fausse.
- **EMD-5** (C3), items 5 à 10 : la bonne réponse est la plus courte des trois, six fois sur six. Choisir la plus courte
  suffit.
- **EMD-6** (C1), items 5 à 10 : "Que peut faire Aya ?" admet les trois réponses, car elle peut faire les trois. La
  question doit dire pour qui.

## Textes acceptés d'avance

Un champ absent du tableau ne change pas. Recopiés dans `24127701`, comparés au YAML par script : aucun écart, sauf
l'espace insécable devant "?", qui est correcte. L'item 7 est repris par EMD-R1.

| Item | Champ | Texte |
|---|---|---|
| 2 | `texteSupport` | "Zoé et Paul lisent le même livre. Zoé est grande et parle fort. Paul est petit et parle tout bas." |
| 2 | `bonneReponse` | "leur livre" |
| 3 | `texteSupport` | "Hugo est grand. Nina est petite. Ils jouent au même jeu, avec la même corde." |
| 4 | `texteSupport` | "Léa a les cheveux courts et des lunettes. Tom a les cheveux longs, sans lunettes. Ils ont le même ballon rouge." |
| 4 | `bonneReponse` | "leur ballon" |
| 5 | `enonce` | "Que peut faire Aya pour Tom ?" |
| 5 | `bonneReponse` | "l'écouter jusqu'au bout" |
| 5 | `distracteurs` | "parler à sa place", "raconter sa propre histoire" |
| 6 | `enonce` | "Que peut faire Hugo pour Nina ?" |
| 6 | `distracteurs` | "la laisser regarder", "la prendre seulement s'il manque un joueur" |
| 7 | `enonce` | "Que peut faire Zoé pour Sam ?" |
| 7 | `distracteurs` | "rire de ses lunettes", "lui dire qu'elles sont bizarres" |
| 8 | `enonce` | "Que peut faire Paul pour Maya ?" |
| 9 | `enonce` | "Que peut faire Jade pour Noé ?" |
| 9 | `distracteurs` | "rire avec les autres", "conseiller à Noé de se taire" |
| 10 | `enonce` | "Que peut faire Max pour Lina ?" |

La bonne réponse est la plus courte aux items 7, 8 et 10. L'item 7 l'est depuis EMD-R1, par mon propre texte : accepté pour trois
items sur six, choisir la plus courte échoue une fois sur deux.

## Accepté

- Item 1, les scènes des items 5 à 10, les bonnes réponses des items 6 à 10 et les 10 indices.
- EC1 : 4 questions et 6 réactions. EC2 : des différences d'enfants nommés, sur la main, la voix, la taille, les lunettes
  et la façon de parler. EC4, EC5 et EC6 (21 mots au plus) sont tenus.
- Titre et consigne : acceptés.

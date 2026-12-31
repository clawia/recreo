# Texte : cm1-lire-texte-choix

- **Juge** : `nadia-prof`, 2026-12-31, sprint s04
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-lire-texte-choix.yaml`, `24127701`
- **Source** : contenu neuf (R9), relu item par item. Écran : `ecran-choix.md`
- **Critères** : `criteres-prealables.md` (section 3, LI1 à LI6, M8c, M8e)
- **Verdict** : **VALIDE**, après un premier refus sur `f688e7dc` (`P1048`)
- **Couverture** : `FRA-CM1-01`, avec la mention "restituer l'essentiel seul ; la longueur croissante n'est pas servie"

## Motifs du premier refus, levés

- **LIR-1** (C1), item 2 : les ouvrières changent de travail "en grandissant". Une abeille adulte ne grandit pas : la
  source écrit "en fonction de leur âge". "D'autres vont chercher le nectar" fait croire à d'autres abeilles, alors que ce
  sont les mêmes, à la fin de leur vie.
- **LIR-2** (C6), item 2 : "vivent à des milliers" n'est pas correct. On écrit "par milliers".
- **LIR-3** (LI3), items 2 et 7 : des réponses fausses disent ce que le texte ne dit pas. Item 2 : "chaque jour".
  Item 7 : "vite", et Nina hésite à mettre ses chaussures, pas à entrer sur le terrain.
- **LIR-4** (LI5, M8c), item 8 : "Ce qu'est un volcan" est le seul titre qui n'est pas un groupe nominal, et le texte
  commence par "Un volcan est".
- **LIR-5** (C1), item 8 : "Certains volcans prennent la forme d'un cône. D'autres restent endormis" oppose deux choses qui
  vont ensemble : un volcan en cône peut être endormi.
- **LIR-6** (C6), item 6 : "Le sommeil de l'hiver" se dit "Le sommeil d'hiver". Le texte parle du hérisson en général, pas
  d'un hérisson.

## Textes acceptés d'avance

Un champ absent du tableau ne change pas. Recopiés dans `24127701`, comparés au YAML par script : aucun écart, sauf
l'espace insécable devant ":", qui est correcte.

| Item | Champ | Texte |
|---|---|---|
| 2 | `texteSupport` | "Les abeilles à miel vivent par milliers dans une colonie. La reine pond les œufs. Les ouvrières, elles, changent de travail en vieillissant : elles nettoient, puis elles nourrissent les petites larves. Les plus âgées vont chercher le nectar des fleurs. Avec ce nectar, la colonie fabrique le miel qui la nourrit pendant l'hiver." |
| 2 | `distracteurs` | "La reine pond les œufs de la colonie.", "Le miel sert de réserve pour l'hiver." |
| 6 | `bonneReponse` | "La vie du hérisson" |
| 6 | `distracteurs` | "Les piquants du hérisson", "Le sommeil d'hiver" |
| 7 | `distracteurs` | "Le terrain devient très glissant.", "Nina hésite à mettre ses chaussures." |
| 8 | `texteSupport`, deux dernières phrases | "Certains volcans prennent la forme d'un cône. Un volcan peut aussi rester endormi pendant des milliers d'années." |
| 8 | `bonneReponse` | "Les volcans de la Terre" |
| 8 | `distracteurs` | "Les coulées de lave", "Le long sommeil des volcans" |

## Faits

Lus le 2026-12-31 sur Vikidia, aux quatre révisions citées dans le YAML.

| Item | Fait | Vérifié | Texte de la source |
|---|---|---|---|
| 2 | milliers d'abeilles, une colonie | oui | "plusieurs milliers d'individus : la colonie" |
| 2 | la reine pond | oui | "Sa seule activité est de pondre des œufs" |
| 2 | travaux des ouvrières | oui, depuis `24127701` (LIR-1) | "En fonction de leur âge" : nettoyage, larves, puis nectar "les trois dernières semaines" |
| 2 | miel et hiver | oui | "vit sur ses réserves de miel" |
| 4 | vapeur, nuages, pluie ou neige | oui | évaporation, condensation, précipitations |
| 4 | rivières et sol | oui | "elle ruisselle ou s'infiltre dans le sol" |
| 4 | retour à la mer | en partie | "s'écoule par les rivières et fleuves vers la mer", sauf depuis certains territoires arides |
| 6 | petit mammifère, piquants, chasse la nuit | oui | "chasse essentiellement la nuit" |
| 6 | insectes, limaces | oui | "des perce-oreilles, des limaces, des scarabées" |
| 6 | haies, champs, jardins | oui | "les champs, les haies, les parcs ou les jardins" |
| 6 | hiver, tas de feuilles ou de bois | oui | "sous un tas de bois, un tas de feuille" |
| 8 | roche fondue, lave | oui | "émerge du magma qui se transforme en lave" |
| 8 | éruption calme ou violente | oui | "de simples coulées de lave jusqu'à des explosions" |
| 8 | cône | oui | "Parfois, les volcans acquièrent une forme conique" |
| 8 | milliers d'années | oui | "des dizaines, voire des milliers d'années" |

Le retour à la mer est accepté : "tôt ou tard" couvre l'eau qui s'évapore avant d'y arriver.

## Doute F2 du relecteur, non retenu

Item 4 : "Le soleil chauffe l'eau des mers, qui monte dans l'air sous forme de vapeur." reste. "monte" est au singulier : "qui" ne peut
reprendre que "l'eau". La phrase proposée est juste aussi, mais ne corrige rien.

## Accepté

- Items 1, 3, 4, 5, 9 et 10, et les 10 indices.
- LI1 : 10 textes de 48 à 54 mots. LI2 : 6 titres et 4 résumés. LI4 est tenu. LI6 : les quatre sources sont en commentaire.
- Titre et consigne : acceptés.

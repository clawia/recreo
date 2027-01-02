# P1404 - L'item 10 de la chaîne alimentaire a les défauts F2 et F4 de l'item 9

- Statut : résolu
- Trouvé par `nadia-prof`, le 2027-01-01, sprint 7 (S7-2), en tranchant la relecture de S7-1 (`P1500`)
- Propriétaire : `camille-po`

## Symptôme

À l'item 10 (la chouette et les mulots), l'indice dit « ce qui les chasse la nuit » pour un animal, et un distracteur dit « aussi
peu nombreux qu'avant » sans que l'énoncé donne le nombre de mulots.

## Preuve

`cm1-sciences-chaine-alimentaire.yaml`, item 10, à `942fe4a6`.

## Cause

Les items 9 et 10 ont le même modèle. La relecture portait sur les items 1, 2, 3, 4, 5 et 9, ceux de S7-1.

## Correction

`camille-po` fait entrer l'item 10 dans S7-8 (`53443fc8`). Les textes acceptés, indice et distracteurs, sont dans « Textes acceptés
d'avance, S7-8 », section 15 de `conformite/criteres-prealables.md`. YAML et outil faits en S7-8 par `marc-dev`
(`c06df2dc`). Item 10 rejoué avec erreurs : verdict dans `conformite/cm1-sciences-chaine-alimentaire.md`.

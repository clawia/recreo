# P1404 - L'item 10 de la chaîne alimentaire a les défauts F2 et F4 de l'item 9

- Statut : ouvert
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

Décision de `camille-po` : l'item 10 entre dans S7-8, qui modifie déjà ce paquet (critères dans « Sprint 7 » de
`programme/backlog.md`). Les textes vont dans le tableau « Textes acceptés d'avance, S7-8 » de la section 15 de
`criteres-prealables.md`, avant le code (`nadia-prof`). Ni l'un ni l'autre défaut ne compte une réponse juste comme fausse.
Textes que j'accepterais : « Sans celle qui les chasse la nuit, des animaux peuvent se
multiplier davantage. » et « ils resteraient aussi nombreux qu'avant ».

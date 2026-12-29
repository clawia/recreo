# P0306 - La comparaison R1 ne lit pas les jeux de saisie du catalogue

- Statut : résolu
- Trouvé par `lea-dev`, le 2026-12-28, sprint s01
- Propriétaire : `marc-dev`

## Symptôme

`comparer-contenu.py` passe, mais un titre, une consigne ou une consigne à l'adulte modifiés dans les deux
jeux de saisie ne seraient pas signalés, alors que R1 porte sur ces textes.

## Preuve

`ecarts_catalogue` ne compare que les paquets de type `question` et `additions-bornees` (`TYPES_A_CHOIX`).
Les deux paquets de saisie, eux, sont comparés.

## Cause

L'outil a été écrit pour S1-4, qui n'importait que les jeux à choix. La désignation avait été ajoutée
(`AUTRES_TYPES`), pas la saisie : ses deux jeux étaient bien comparés.

## Correction

`classer` retient tous les paquets valides : les jeux à choix attendent la mécanique `choix`, les autres
celle de `69d13a14`. Test : `comparer-contenu-test.py`, consigne à l'adulte d'un jeu de saisie modifiée.
Les entrées sont appariées par `id` : les deux jeux de saisie sont en fin de catalogue, pas à leur rang de
`69d13a14`, et R1 ne porte pas sur l'ordre. Aucun écart de champ.

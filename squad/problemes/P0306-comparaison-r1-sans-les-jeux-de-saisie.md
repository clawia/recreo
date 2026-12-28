# P0306 - La comparaison R1 ne lit pas les jeux de saisie du catalogue

- Statut : ouvert
- Trouvé par `lea-dev`, le 2026-12-28, sprint s01
- Propriétaire : `marc-dev`

## Symptôme

`comparer-contenu.py` passe, mais un titre, une consigne ou une consigne à l'adulte modifiés dans les deux
jeux de saisie ne seraient pas signalés, alors que R1 porte sur ces textes.

## Preuve

`ecarts_catalogue` ne compare que les paquets de type `question` et `additions-bornees` (`TYPES_A_CHOIX`).
Les deux paquets de saisie, eux, sont comparés.

## Cause

L'outil a été écrit pour S1-4, qui n'importait que les jeux à choix.

## Correction

À faire par `marc-dev` : comparer au catalogue de `69d13a14` tous les jeux servis. Les deux entrées de saisie
en sont recopiées sans changement.

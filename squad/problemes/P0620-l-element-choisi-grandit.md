# P0620 - L'élément choisi grandit et décale le plateau

- Statut : résolu
- Trouvé par `marc-dev`, le 2026-12-30, sprint s02
- Propriétaire : `marc-dev`

## Symptôme

Choisir un élément déplace ce qui est autour, sur tous les plateaux à associer.

## Preuve

État `CHOISI` de `ControleDesItemsTest` sur `23397d62` : « le plateau bouge au choix d'un élément ».

## Cause

Le cadre passe de 3 à 5 px, et le texte avec sa marque ne tient plus dans les 58 px de l'élément.

## Correction

Bordure de 3 px et 2 px d'ombre autour : un cadre de 5 px à l'œil, la même boîte.

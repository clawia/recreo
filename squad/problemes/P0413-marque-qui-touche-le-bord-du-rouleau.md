# P0413 - Le "p" de "Réponse" et le "y" de "Essayé" touchent le bord du rouleau

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : `lea-dev`

## Symptôme

Dans les rouleaux côte à côte, le bas de ces lettres empiète sur la bordure. Le mot reste lisible.

## Preuve

Capture agrandie quatre fois, `cp-comparer-nombres` à la révélation, 360 px. Même effet à 744 px.

## Cause

Proposition, icône et mot remplissent les 84 px (A3, `P0304`).

## Correction

Rouleaux côte à côte : 92 px et 8 px de marge intérieure en bas (B3). `ChoixTest.lesMarquesNeTouchentPasLeBordDUnRouleau`
mesure 6 px au moins entre l'encre et la bordure, la même hauteur avant et après la réponse, et D6.

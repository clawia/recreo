# P0413 - Le "p" de "Réponse" et le "y" de "Essayé" touchent le bord du rouleau

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : `lea-dev`

## Symptôme

Dans les rouleaux côte à côte, le bas de ces lettres empiète sur la bordure. Le mot reste lisible.

## Preuve

Capture agrandie quatre fois, `cp-comparer-nombres` à la révélation, 360 px. Même effet à 744 px.

## Cause

Proposition, icône et mot remplissent les 84 px (A3, `P0304`).

## Correction

À faire : un écart visible entre les lettres et la bordure. A3 peut monter jusqu'à 92 px pour ces rouleaux si D6 reste
tenu. La hauteur reste la même avant et après la réponse.

Réserve non bloquante : pas de correction au sprint 1.

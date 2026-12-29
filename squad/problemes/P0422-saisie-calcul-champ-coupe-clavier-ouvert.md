# P0422 - Saisie d'un calcul, 360 x 360 : bas du champ coupé après deux réponses de 20 caractères

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : `lea-dev`

## Symptôme

Le champ actif dépasse la fenêtre de 9 px.

## Preuve

`saisie-complements-10-cp`, deux refus de 20 chiffres : énoncé de 0 à 135 px, champ de 310 à 369 px pour 360.
Avec un refus de 20 lettres, le champ finit à 285 px. En dictée, avec deux refus de 20 lettres, à 347 px.

## Cause

Le bloc de l'énoncé d'un calcul fait 135 px, contre 113 px en dictée. Les 332 px de A1 (`design-s01.md`) ne
comptaient pas ce cas.

## Correction

En saisie, la marge intérieure haute et basse du bloc de l'énoncé passe de 8 à 4 px, et l'écart vertical entre deux
réponses refusées de 8 à 0 px. Les tailles de texte ne changent pas. `SaisieTest` couvre le calcul avec deux refus
de 20 chiffres à 360 x 360.

# P0422 - Saisie d'un calcul, 360 x 360 : bas du champ coupé après deux réponses de 20 caractères

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : à désigner par `sofia-sm`

## Symptôme

Le champ actif dépasse la fenêtre de 9 px.

## Preuve

`saisie-complements-10-cp`, deux refus de 20 chiffres : énoncé de 0 à 135 px, champ de 310 à 369 px pour 360.
Avec un refus de 20 lettres, le champ finit à 285 px. En dictée, avec deux refus de 20 lettres, à 347 px.

## Cause

Le bloc de l'énoncé d'un calcul fait 135 px, contre 113 px en dictée. Les 332 px de A1 (`design-s01.md`) ne
comptaient pas ce cas.

## Correction

À décider. Pas bloquant : la réponse attendue a un ou deux chiffres et le texte tapé reste lisible.

# P0612 - Des textes du plateau à associer touchent une bordure

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s02
- Propriétaire : `lea-dev`

## Symptôme

- Le "p" de "À replacer" et de "Réponse" descend sur la bordure de l'élément, aux trois fenêtres.
- En paysage, dans `cp-qlm-modes-de-vie-associer`, le "g" de la consigne "Range" touche le bord du bloc « Adulte ».

Les mots restent lisibles.

## Preuve

Captures agrandies quatre fois, `d0840079` : `cp-qlm-vivant-associer` après une erreur à 640 px,
`cp-qlm-modes-de-vie-associer` à l'arrivée à 1024 px.

## Cause

- `recreo.css` : l'élément fait 58 px, avec des marques à interligne 1 et aucune marge intérieure en bas (`P0562`). C'est
  l'effet déjà corrigé sur les rouleaux (`P0413`).
- `.plateau-consigne` a un écart nul en paysage depuis `P0592`. Il convient entre la consigne et « Il restera une case
  vide », pas avant le bloc « Adulte ».

## Correction

- Élément : 5 px de marge intérieure en bas, interligne 1 sur un texte court, 0,95 sur la marque, image sans marge
  haute. La hauteur d'un élément vide ne change pas. Un élément « Réponse » grandit de quelques px à la révélation.
- Paysage : 8 px entre la consigne et le bloc « Adulte ».

Tests : `AssocierTest.lesMarquesNeTouchentPasLeBordDUnElement` (encre à 2 px au moins de la bordure, -2,4 px avant) et
`ControleDesItemsTest.laConsigneDUnPlateauNeTouchePasLeBlocAdulte`.

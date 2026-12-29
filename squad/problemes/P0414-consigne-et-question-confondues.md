# P0414 - La consigne et la question ont la même apparence

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : `ines-design`

## Symptôme

Avec un énoncé de plus de 12 caractères, la consigne du jeu et la question se suivent comme un seul paragraphe.
L'enfant relit la consigne à chaque question avant d'atteindre ce qui change.

## Preuve

Parties jouées à 360 et 744 px. `cm1-eps-roles` item-11, 360 x 640 : la consigne prend cinq lignes sur dix-sept, dans
la même taille, la même graisse et la même carte que la question.

## Cause

`recreo.css` : `.consigne, .enonce` à 24 px, sans autre différence. Seul `.enonce--court` se distingue.

## Correction

À proposer : distinguer la question de la consigne sans descendre sous 24 px (D3) ni sortir de D6.

Réserve non bloquante : pas de correction au sprint 1.

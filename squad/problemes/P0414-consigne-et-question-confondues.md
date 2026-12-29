# P0414 - La consigne et la question ont la même apparence

- Statut : résolu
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

Appliquée par `marc-dev` avec S2-0, selon B2 de `design-s02.md` : consigne hors de la carte avec une icône, question
seule dans la carte en 28 px gras, 24 px au-delà de 80 caractères. **Acceptée par `nadia-prof`** en jouant, le 2026-12-30 :
voir « Rejeu du sprint 2 » dans `ecran-choix.md`.

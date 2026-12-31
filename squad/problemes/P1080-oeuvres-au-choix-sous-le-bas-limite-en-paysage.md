# P1080 - Œuvres au choix : en paysage, des images passent sous le bas limite

- Statut : ouvert
- Trouvé par `marc-dev`, le 2026-12-31, au sprint s04, en traitant `P0502`
- Propriétaire : `lea-dev`, à l'étape 6 avec S4-3 (routage par `sofia-sm` au sprint s04)

## Symptôme

Dans `cp-rapprocher-deux-oeuvres`, à 1024 x 640, une image proposée finit sous 551 px sur une partie des items, dès
l'arrivée. L'enfant doit défiler pour la voir en entier.

## Preuve

`ControleDesItemsTest` avec une règle d'essai « bas d'une image au choix au plus à la limite », sur `recreo.css` de
`6381f5f3` : à 1024 x 640, à l'arrivée, items 2, 4 et 5 à 738, 620 et 625 px. La règle d'essai n'est pas gardée.

## Cause

À partir de 700 px de large, les propositions sont dans la colonne de droite, sur deux colonnes : la troisième image
passe sur une seconde ligne. La correction de `P0502` ne vise que les largeurs sous 700 px.

## Correction

Aucune. La réserve de `P0502` notait déjà que D6 ne vise pas les items avec image.

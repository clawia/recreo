# P0894 - En colonne, poser une tuile de 20 caractères agrandit sa place sur la CI

- Statut : résolu
- Trouvé par la CI, le 2026-12-30, sprint s03, run 52839908790 sur `9a60ee68`
- Propriétaire : `lea-dev`

## Symptôme

Un seul échec sur 1239 tests : `ControleDesItemsTest.aucunItemNEstCoupeNiSuperpose`, « cm1-colonne-fictive plateau-3 1024
CHOISI : le plateau bouge à la pose d'un élément ». Même défaut au run 52849437522 sur `2a2b4e10`. Le même contrôle passe
sur le poste Windows.

## Preuve

Mesuré sur le poste, Windows, 1024 x 640, place de 460 px, tuile « Maman amène un melon » :

| Largeur sur une ligne | Avant | Après |
|---|---|---|
| Tuile posée « À replacer » | 458,52 px | 450,52 px |
| Gabarit de la place | 462,52 px | 450,52 px |

Avec `letter-spacing: 0.1px` avant correction, la place passe de 48 à 62 px à la pose et les places suivantes descendent
de 14 px : même message que la CI.

## Cause

La tuile posée avait 1,5 px de marge. Le gabarit de la place, qui donne sa taille, ne passait pas à la ligne et ne
réservait donc pas la seconde ligne.

Hypothèse, non mesurée sous Linux : la police y est plus large d'au moins 1,5 px sur ce texte.

## Correction

`recreo.css` : en colonne, le gabarit passe à la ligne dans les places comme dans la réserve (`P0802`). En paysage, 8 px
au lieu de 12 entre le texte et la marque et plus de marge intérieure sur les côtés. La réserve de ce plateau passe de
rangées de 72 px à 48 px.

Contrôle : `ControleDesItemsTest.uneTuilePlusLargeNeFaitPasBougerUnPlateauEnColonne`, à 0,3 px et 1 px d'espacement par
lettre. Il échouait avant la correction.

# P0614 - À l'écran de fin, les collections de jetons sont trop petites pour être recomptées

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s02
- Propriétaire : `lea-dev`

## Symptôme

`cp-nombres-collections-associer`, plateaux révélés relus à la fin : l'enfant voit le nombre à côté du dessin, mais ne peut
pas recompter les grandes collections.

## Preuve

Joué à `d0840079`. Le dessin de 72 fait 294 px de large dans son fichier et 160 px au plus à la fin. Un jeton de 8 px de
diamètre y fait 4 px. Pendant le jeu, il en fait 8 à 9 dans la réserve, et les paquets de dix se comptent.

## Cause

`recreo.css` : `.vignette { max-width: 160px }`. La carte de l'écran de fin est pourtant large de 616 px au moins.

## Correction

La limite de 160 px de `.vignette` est retirée : le dessin a la même largeur à la fin que dans la réserve (165 px à la
hauteur de 96 px). Test : `ControleDesItemsTest.lesDessinsDeLaFinOntLaTailleDeLaReserve`.

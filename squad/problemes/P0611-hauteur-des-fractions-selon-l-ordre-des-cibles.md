# P0611 - Le troisième plateau des fractions dépasse 551 px selon l'ordre des cibles

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s02
- Propriétaire : `lea-dev`

## Symptôme

En paysage, `plateau-2` de `cm1-fractions-associer`, vide, finit à 561,2 px dans une partie sur deux. M2m demande 551.

## Preuve

`d0840079`, 1024 x 640, 53 tirages de ce plateau : 561,2 px dans 27, 541,6 px dans 26.

- 561,2 : "un demi", "six cinquièmes", "quatre dixièmes", "cinq sixièmes" / "quatre cinquièmes", "un huitième"
- 541,6 : "six cinquièmes", "quatre dixièmes", "un demi", "quatre cinquièmes" / "un huitième", "cinq sixièmes"

Les 15 autres plateaux à relier gardent une seule hauteur, au plus 536,6 px, sur 11 à 44 tirages chacun.

## Cause

"quatre cinquièmes" et "quatre dixièmes" passent sur deux lignes. Quand le tirage les met sur deux rangées différentes,
les deux rangées grandissent. `lesPlateauxVidesTiennentSansDefiler` ne mesure qu'un ordre par plateau : la mesure de 541,59
px de `P0592` est celle d'un ordre favorable.

## Correction

En paysage, à 6 ou 7 cibles à relier, chaque colonne a la largeur de son nom (`repeat(4, auto)`) : toujours 4 cibles
par ligne (B4), aucun texte réduit, aucun nom sur deux lignes. `Ordres.mesurer` remet la page dans tous les ordres des
cibles, pour M2m et pour l'état `CHOISI`. Cas fautif : `EcranTest.lOrdreLePlusHautDesCiblesEstMesure`. Le test a aussi
trouvé 555,6 px sur le plateau fictif à 7 cibles `cm1-relier-charge`, corrigé par la même règle.

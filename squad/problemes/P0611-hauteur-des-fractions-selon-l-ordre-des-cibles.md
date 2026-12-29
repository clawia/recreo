# P0611 - Le troisième plateau des fractions dépasse 551 px selon l'ordre des cibles

- Statut : ouvert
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

À obtenir :

1. Ce plateau finit à 551 px au plus dans tous les ordres, sans réduire un texte sous les tailles d'`ADR-0007`.
2. Le test mesure l'ordre le plus haut de chaque plateau à relier, pas un ordre quelconque.

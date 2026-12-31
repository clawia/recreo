# P1100 - couples-r11.py ne connaît pas les types droite et mot-image

- Statut : résolu
- Trouvé le 2026-12-31, au sprint s04, après la fusion de S4-0
- Propriétaire : `marc-dev`, en S4-3

## Symptôme

La liste des couples de R11, qui sert au rejeu de R14, ne sait pas décrire un paquet `droite` ni un paquet
`mot-image`. Aucun paquet de ces types n'est encore dans le contenu.

## Preuve

`couples-r11.py` : `items()` lit la clé `items` de tout paquet hors plateaux, collections et additions, alors que
`TypeDePaquet` donne la clé `droites` au type `droite`. `en_images()` ne reconnaît que les noms en `oeuvre-`, donc pas
les images d'un paquet `mot-image`.

## Cause

L'outil précède `ADR-0016`.

## Correction

`couples-r11.py` lit `droites` (une question par nombre, type « droite ») et `mot-image` (type « images au choix »,
carte-question). Tests dans `couples-r11-test.py`.

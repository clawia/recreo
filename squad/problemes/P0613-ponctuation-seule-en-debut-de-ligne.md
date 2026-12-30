# P0613 - Un "?" seul sur sa ligne et un guillemet séparé de son mot

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s02
- Propriétaire : `marc-dev`

## Symptôme

- `cm1-emc-fait-opinion-associer` : le "?" de la consigne est seul sur la deuxième ligne, à 640 et à 1024 px.
- `cm1-histoire-traces-associer` à 640 px : posé, "le mot « chêne »" se coupe après le guillemet ouvrant.

## Preuve

Joué à `d0840079`. Une espace ordinaire précède le signe dans le YAML. Même forme, par lecture, dans les consignes de
`catalogue.yaml` et dans les paquets à associer de l'EMC, de l'histoire, des états, des mélanges et de la nature des mots.
Les paquets repris de `round-two` ont surtout l'espace insécable.

## Cause

Les textes neufs sont écrits avec une espace ordinaire.

## Correction

Espace insécable dans les paquets à associer et les consignes des jeux à associer de `catalogue.yaml`. Aucun mot ne
change. Aucun test ne surveille la règle.

# P0820 - Le trou du texte à trou occupe toute la largeur

- Statut : résolu
- Trouvé par `lea-dev`, le 2026-12-30, au sprint 3 (S3-2)
- Propriétaire : `lea-dev`

## Symptôme

La phrase d'un texte à trou se lit sur trois lignes, et le trou va d'un bord à l'autre de la carte.

## Preuve

Sur `round-three` à `84be2008`, `/controle/trou-fictif/0/AVANT` en 1024 x 640 : `.enonce .trou` a `display: flex` et
912 px de large. Mesure et capture par un test Playwright jetable.

## Cause

La règle `.trou` des places d'une suite (S3-1) a le même sélecteur que celle du texte à trou (S3-3), et la suit dans
`recreo.css`. Les deux branches ont été fusionnées sans contrôle qui lise la mise en ligne du trou.

## Correction

Les règles d'une place sont limitées à `.casier > .trou`. `TexteATrouTest.leTrouALaMemeLargeurQuelQueSoitLeMotJuste` vérifie
que le trou est en `inline-grid`. Les fiches d'écran du texte à trou restent à juger par `nadia-prof`.

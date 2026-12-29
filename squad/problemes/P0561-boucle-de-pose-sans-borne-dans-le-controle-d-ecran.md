# P0561 - Un plateau qui ne se pose pas bloquait le contrôle d'écran sans fin

- Statut : résolu
- Trouvé par `lea-dev`, le 2026-12-29, sprint s02
- Propriétaire : `lea-dev`

## Symptôme

`mvn -B verify` arrêté après 30 minutes, sans résultat, dans `ControleDesItemsTest`.

## Preuve

Journal local arrêté à 21:51, processus surefire encore actif à 22:15.

## Cause

Deux fautes du code de S2-2, avant son commit. `recreo.js` lisait `data-refusees`, que Thymeleaf n'écrit pas
quand il est vide : aucun élément ne se posait. La boucle de pose du test attendait une réserve vide.

## Correction

La boucle pose au plus le nombre d'éléments présents au départ, puis vérifie ce nombre.

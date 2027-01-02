# P1700 - Une espace sécable n'est vue que par la CI
- Statut : résolu
- Trouvé par la CI, le 2027-01-02, au sprint 8
- Propriétaire : `sofia-sm`

## Symptôme

Le run [53287072276](https://github.com/clawia/recreo/actions/runs/53287072276) est rouge sur `b3dd5c38`.

## Preuve

`PonctuationTest` : `cp-dizaines-relier.plateaux.indice`.

## Cause

Les tests relancés en local après la réunion des 28 paquets ne comprenaient pas `PonctuationTest`.

## Correction

Espace insécable dans le YAML. Avant un push qui réunit des paquets, lancer tout le module `adapter-content`.

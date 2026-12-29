# P0541 - Le commit d8d2ecff ne compile pas les tests de bootstrap
- Statut : résolu
- Trouvé par `lea-dev`, le 2026-12-29, sprint s02
- Propriétaire : `lea-dev`

## Symptôme

Au commit `d8d2ecff`, `testCompile` de `recreo-bootstrap` échoue.

## Preuve

`JeuxJouablesTest` : "bad type in switch expression". `PartieParMecaniqueTest` : "the switch expression does not cover
all possible input values".

## Cause

Commit fait après les seuls tests de `domain` et `adapter-content`.

## Correction

Commit suivant, "S2-1, compilation des tests de bootstrap". `d8d2ecff` reste dans la branche.

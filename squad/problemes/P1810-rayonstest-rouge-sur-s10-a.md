# P1810 - RayonsTest rouge sur une branche créée avant P1701
- Statut : résolu
- Trouvé par `marc-dev`, le 2027-01-02, au sprint 10 (S10-1)
- Propriétaire : `marc-dev`

## Symptôme

`RayonsTest#lesTitresDUneClasseSontDistincts` échoue sur `s10-a` : « La bonne lettre » en double au CP.

## Preuve

Tests ciblés de S10-1 : 1359 exécutés, 1 échec. `git log s10-a..round-three` montre `65e3f372`.

## Cause

`s10-a` a été créée avant la correction de `P1701`.

## Correction

Intégration de `round-three` dans `s10-a`.

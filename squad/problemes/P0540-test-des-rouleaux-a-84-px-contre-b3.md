# P0540 - Le test des rouleaux cote à cote exige 84 px, B3 en accepte 92
- Statut : résolu
- Trouvé par `lea-dev`, le 2026-12-29, sprint s02
- Propriétaire : `lea-dev`

## Symptôme

La correction de `P0413` selon B3 (`design-s02.md`) fait échouer `mvn verify`.

## Preuve

Avec 92 px et 8 px de marge basse : `ControleDesItemsTest.lesPaquetsLusAPropositionsCourtesOntLeursRouleauxCoteACote`
rend 450 écarts, les affichés portent `hauteurs 92`. 824 tests de `bootstrap`, 1 échec.

## Cause

Le test attend `hauteurs 84` (A3), écrit avant B3. La consigne de la branche `s02-plateau` limite les modifications de
cette classe aux commentaires de `P0403`, à cause de `S2-0` menée en parallèle.

## Correction

Le test et son commentaire attendent 92 px (B3), dans le commit de `P0413`. La restriction venait de l'agent
principal, qui l'a levée.

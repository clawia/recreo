# P1433 - AcceptationTest attendait les seules droites du CP et du CM1
- Statut : résolu
- Trouvé par `sofia-sm` (CI de `round-three`), le 2027-01-02, au sprint 7
- Propriétaire : `lea-dev`

## Symptôme

CI rouge sur `round-three` à `b27cc5cc`, run 53219532238.

## Preuve

`AcceptationTest.lesJeuxDuSprintSontServis:131` : `expected: <{CP=2, CM1=2}> but was: <{CP=2, CM2=3, CM1=2}>`.

## Cause

Le test compte les droites servies par niveau, écrites en dur. S7-5 en ajoute trois au CM2. Les tests ciblés de S7-5
ne comprenaient pas `AcceptationTest`.

## Correction

La carte attendue porte CM2 = 3. `AcceptationTest` (69 tests), `AccueilTest` (26), `JeuxJouablesTest` (1 047) et
`PonctuationTest` (2) verts en local, pas de run CI.

# P1831 - RayonsTest rouge sur s10-c : la correction de P1701 n'est pas dans la branche
- Statut : résolu
- Trouvé par `marc-dev`, le 2027-01-02, sprint 10
- Propriétaire : `sofia-sm`
## Symptôme
`RayonsTest.lesTitresDUneClasseSontDistincts` échoue sur `s10-c`.
## Preuve
« titre en double : La bonne lettre (puzzle-valeur-lettres-cp) ». `git merge-base --is-ancestor 65e3f372 HEAD` rend 1.
Avec le titre de `65e3f372` posé le temps du test, `RayonsTest` passe (5 tests).
## Cause
`s10-c` part de `f6f4b26c`, antérieur à la correction de `P1701`.
## Correction
La fusion `dd9a1f3a` apporte `65e3f372`. `RayonsTest` relancé sur le résultat : 5 tests, aucun échec.

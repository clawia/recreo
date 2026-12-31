# P1120 - La matrice ne cite pas les paquets neufs du sprint 4

- Statut : résolu
- Trouvé par `sofia-sm`, le 2026-12-31, sprint s04
- Propriétaire : `camille-po`, à l'étape 11

## Symptôme

`totaux-couverture.py` sort en erreur, « paquets sources differents de paquets.md », sur 8 lignes : `MAT-CP-02`,
`FRA-CP-05`, `QLM-CP-10`, `EMC-CP-04`, `MAT-CM1-01`, `MAT-CM1-06`, `FRA-CM1-01`, `LVE-CM1-05`.

## Preuve

`python -X utf8 squad/outils/camille-po/totaux-couverture.py` après la fusion de `s04-contenus-droite` (`13136675`).

## Cause

La matrice est mise à jour à l'étape 11 du sprint, comme dans `P0900`.

## Correction

Sources et statuts des 8 lignes mis à jour à l'étape 11 : `totaux-couverture.py` sort sans erreur.

# P1690 - Des commits de contenu précèdent la fusion de S8-1

- Statut : ouvert
- Trouvé par `yanis-qa`, le 2027-01-02, sprint 8 (tests d'acceptation)
- Propriétaire : `sofia-sm`

## Symptôme

Le critère « S8-1 fusionné avant le premier commit de contenu » n'est pas tenu.

## Preuve

S8-1 est fusionnée par `4d58cd26` (10 h 25). `55a484a8` (S8-3, 10 h 23) la précède. `2b8a20ff` (S8-5, 10 h 27) part de
`a75c966d`, qui ne contient pas `af585296` : `git merge-base --is-ancestor af585296 2b8a20ff` sort en 1.

## Cause

Non recherchée.

## Correction

Aucune possible sur l'historique. Action A2 de `sprints/s08.md`.

# P1633 - Des paires de `cm1-fractions-sommes-relier` se trouvent par le seul dénominateur

- Statut : résolu
- Trouvé par `nadia-prof`, le 2027-01-02, sprint 8 (S8-4)
- Propriétaire : `marc-dev`

## Symptôme

Aux plateaux 1, 2 et 4, 9 éléments sur 12 se relient sans calculer.

## Preuve

Tableau de `squad/conformite/cm1-fractions-sommes-relier.md`.

## Cause

Chaque dénominateur ne sert qu'à un élément du plateau. La section 16 des critères ne rappelait pas le refus du sprint 7.

## Correction

Paires et cibles en trop des plateaux 1, 2 et 4 remplacées par les textes acceptés d'avance dans
`squad/conformite/cm1-fractions-sommes-relier.md`.

Rejoué par `nadia-prof` à `c1e3e4e6`, aux trois fenêtres, sans défaut.

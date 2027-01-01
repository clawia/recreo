# P1424 - Quatre paquets CM2 de nombres refusés

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2027-01-02, sprint 7 (S7-4)
- Propriétaire : `marc-dev`

## Symptôme

Sur les 16 paquets de S7-4, quatre sont refusés : `cm2-multiples-diviseurs-classer`, `cm2-fractions-entier-associer`,
`cm2-fractions-quantites-associer` et `cm2-decimaux-glisser`.

## Preuve

Motifs complets dans `squad/conformite/<paquet>.md`.

## Cause

Dans les trois paquets à associer, des plateaux se résolvent sans calcul, par la taille du nombre ou par le dénominateur. Dans
deux paquets, `cm2-multiples-diviseurs-classer` et `cm2-decimaux-glisser`, la part de CC1 n'est pas atteinte.

## Correction

Recopier les textes acceptés d'avance des quatre fiches. `nadia-prof` relit le diff.

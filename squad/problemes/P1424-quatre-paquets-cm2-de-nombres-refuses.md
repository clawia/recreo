# P1424 - Quatre paquets CM2 de nombres refusés

- Statut : résolu
- Trouvé par `nadia-prof`, le 2027-01-02, sprint 7 (S7-4)
- Propriétaire : `marc-dev`

## Symptôme

Sur les 16 paquets de S7-4, quatre ont été refusés : `cm2-multiples-diviseurs-classer`, `cm2-fractions-entier-associer`,
`cm2-fractions-quantites-associer` et `cm2-decimaux-glisser`.

## Preuve

Motifs complets dans `squad/conformite/<paquet>.md` à `7a6616ac`.

## Cause

Dans les trois paquets à associer, des plateaux se résolvent sans calcul, par la taille du nombre ou par le dénominateur. Dans
deux paquets, `cm2-multiples-diviseurs-classer` et `cm2-decimaux-glisser`, la part de CC1 n'est pas atteinte.

## Correction

Textes acceptés d'avance des quatre fiches recopiés par `marc-dev`, en-têtes des cibles en trop compris. Réserves
`MDI-R1` et `FRC-R1` appliquées dans le même commit. Diff relu et six paquets
rejoués par `nadia-prof` : VALIDE, réserves levées.

Vérification locale : `JeuxJouablesTest` (1 032 tests), `CatalogueYamlTest` (225) et `ControleDesItemsTest` sur les
6 paquets modifiés, verts. Pas encore de run CI.

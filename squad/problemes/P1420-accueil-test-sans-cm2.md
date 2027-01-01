# P1420 - AccueilTest attendait les seuls CP et CM1 en maths

- Statut : résolu
- Trouvé par `marc-dev`, le 2027-01-01, sprint 7 (S7-4)
- Propriétaire : `marc-dev`

## Symptôme

Au premier paquet CM2 de mathématiques servi, `AccueilTest.lesEcransDisentCeQuiEstChoisi` échoue.

## Preuve

`AccueilTest.java:227` : `expected: <[CP, CM1]> but was: <[CP, CM1, CM2]>`.

## Cause

La liste des niveaux de l'accordéon de mathématiques est écrite en dur dans le test.

## Correction

La liste attendue devient CP, CM1, CM2, dans le commit des paquets de S7-4.

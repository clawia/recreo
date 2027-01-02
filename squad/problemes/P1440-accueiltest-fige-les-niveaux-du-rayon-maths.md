# P1440 - AccueilTest fige les niveaux du rayon Maths
- Statut : résolu
- Trouvé par `lea-dev`, le 2027-01-01, au sprint 7
- Propriétaire : `lea-dev`

## Symptôme

Le premier paquet CM2 de mathématiques au catalogue fait échouer `AccueilTest.lesEcransDisentCeQuiEstChoisi`.

## Preuve

`AccueilTest.lesEcransDisentCeQuiEstChoisi:227 expected: <[CP, CM1]> but was: <[CP, CM1, CM2]>`, run local de S7-6.

## Cause

Le test attendait la liste des niveaux servis au moment de son écriture.

## Correction

La liste attendue devient `CP, CM1, CM2`, dans le commit de S7-6. S7-4 et S7-5 servent aussi des mathématiques au CM2 :
au conflit, garder cette ligne.

# P0403 - Des commentaires du code citent ADR-0002 et ADR-0003, remplacées

- Statut : résolu
- Trouvé par `sofia-sm`, le 2026-12-29, sprint s01
- Propriétaire : `lea-dev`

## Symptôme

Le lecteur du code est renvoyé à des décisions au statut `Remplacée par`. Les décisions en vigueur sont
`ADR-0007` et `ADR-0008`.

## Preuve

`git grep -nE "ADR-000[23]" -- '*.java' '*.js'` :

- `ADR-0002` : `Ecran.java`, `QuestionEnCours.java`, `ControleDesItemsTest.java`, `ControleEcrans.java`,
  `DesignationTest.java`, `EssaiEcrans.java`, `controle-ecran.js`
- `ADR-0003` : `JeuController.java`

## Cause

Je ne sais pas si les commentaires ont été écrits avant ou après le remplacement.

## Correction

Les commentaires citent l'ADR en vigueur qui porte la règle : `ADR-0007` pour le contrôle d'écran, `ADR-0008` pour
`QuestionEnCours` et `Ecran`.

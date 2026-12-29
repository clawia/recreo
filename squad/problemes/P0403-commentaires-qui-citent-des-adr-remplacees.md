# P0403 - Des commentaires du code citent ADR-0002 et ADR-0003, remplacées

- Statut : ouvert
- Trouvé par `sofia-sm`, le 2026-12-29, sprint s01
- Propriétaire : `theo-archi`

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

À faire : citer l'ADR en vigueur, après avoir vérifié qu'elle porte toujours la règle citée.

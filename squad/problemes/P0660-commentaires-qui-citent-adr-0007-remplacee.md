# P0660 - Des commentaires citent ADR-0007, remplacée par ADR-0009

- Statut : résolu
- Trouvé par `yanis-qa`, le 2026-12-30, sprint s02
- Propriétaire : `theo-archi`, routage par `sofia-sm`

## Symptôme

Le critère de `P0403` (S2-1) n'est plus tenu : le lecteur du code est renvoyé à une décision au statut
`Remplacée par ADR-0009`.

## Preuve

`git grep -n "ADR-0007" -- '*.java' '*.js'` :

- production : `Ecran.java` ;
- tests : `ChoixTest.java`, `ControleDesItemsTest.java`, `ControleEcrans.java`, `DesignationTest.java`,
  `EcranTest.java`, `EssaiEcrans.java`, `Fenetre.java`, `controle-ecran.js`.

## Cause

`ADR-0009` (`d871808c`, 2026-12-30) a remplacé `ADR-0007` après la correction de `P0403`, qui avait fait citer
`ADR-0007`. Aucun test ne surveille la règle.

## Correction

Les commentaires de `Ecran.java`, des tests et de `controle-ecran.js` citent `ADR-0009`. Aucun comportement changé.
`git grep -n "ADR-0007" -- '*.java' '*.js'` ne rend plus rien. `mvn -B verify` (JDK 25) : 1199 tests, aucun échec.

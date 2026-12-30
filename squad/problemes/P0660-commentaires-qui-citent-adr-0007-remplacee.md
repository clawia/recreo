# P0660 - Des commentaires citent ADR-0007, remplacée par ADR-0009

- Statut : ouvert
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

À faire : citer `ADR-0009`, ou `ADR-0006` pour les fenêtres et leurs sources.

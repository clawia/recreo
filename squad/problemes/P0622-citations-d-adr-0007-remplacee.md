# P0622 - Le code et des documents citent ADR-0007, remplacée

- Statut : ouvert
- Trouvé par `theo-archi`, le 2026-12-30, sprint s02
- Propriétaire : `sofia-sm`, pour le routage

## Symptôme

Le lecteur est renvoyé à une décision au statut `Remplacée par`.

## Preuve

`git grep -n "ADR-0007" -- '*.java' '*.js'` : `Ecran.java`, `ChoixTest.java`, `ControleDesItemsTest.java`,
`ControleEcrans.java`, `DesignationTest.java`, `EcranTest.java`, `EssaiEcrans.java`, `Fenetre.java`, `controle-ecran.js`.

Documents : `ADR-0008`, tableau des règles exécutables (ligne M2m).

## Cause

`ADR-0009` remplace `ADR-0007` (`P0621`).

## Correction

Citer `ADR-0009` dans le code : un développeur. `ADR-0008` ne s'amende pas : sa citation reste jusqu'à la décision qui
la remplacera.

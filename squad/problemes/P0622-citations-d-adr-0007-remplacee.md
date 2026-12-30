# P0622 - Le code et des documents citent ADR-0007, remplacée

- Statut : ouvert
- Trouvé par `theo-archi`, le 2026-12-30, sprint s02
- Propriétaire : `sofia-sm`, pour le routage

## Symptôme

Le lecteur est renvoyé à une décision au statut `Remplacée par`.

## Preuve

`git grep -n "ADR-0007" -- '*.java' '*.js'` : `Ecran.java`, `ChoixTest.java`, `ControleDesItemsTest.java`,
`ControleEcrans.java`, `DesignationTest.java`, `EcranTest.java`, `EssaiEcrans.java`, `Fenetre.java`, `controle-ecran.js`.

Documents : `criteres-prealables.md` ligne 12, `s02.md` (cadre et points de vigilance) et le texte proposé par `P0505`.
La liste des états de R13, dans `criteres-prealables.md`, n'a pas l'élément choisi après une erreur.

## Cause

`ADR-0009` remplace `ADR-0007` (`P0621`).

## Correction

Citer `ADR-0009` : un développeur dans le code, après la fusion de `P0640`, qui modifie `ControleDesItemsTest` et
`ControleEcrans` ; `nadia-prof` dans ses critères ; `sofia-sm` dans `s02.md` ; l'agent principal dans `P0505`.

# P0905 - Le test d'acceptation ne voit pas le retrait de la flèche droite de recreo.js

- Statut : résolu
- Trouvé par `yanis-qa`, le 2026-12-31, sprint 4
- Propriétaire : `yanis-qa`

## Symptôme

Retirer la flèche droite de `recreo.js` ne fait pas échouer le test d'acceptation de la droite graduée.

## Preuve

Rejoué au sprint 5, JDK 25, avec `ArrowRight: 1` retiré du gestionnaire `keydown` de `recreo.js` :

- `AcceptationTest#uneDroiteSeJoueAuClavier` : 4 tests, 0 échec ;
- `DroiteGradueeTest#laDroiteSeJoueAuClavier` : échec, `expected: <0> but was: <1>`.

## Cause

Le code est utile. Les graduations sont des boutons radio, que le navigateur déplace déjà avec les flèches : à la
première flèche droite il coche la graduation suivante, au lieu de celle qui a le focus (M7n). `AcceptationTest`
corrigeait ensuite le curseur avec les flèches jusqu'au rang voulu et ne voyait pas l'écart.

## Correction

`AcceptationTest.cocherAuClavier` vérifie que la première flèche droite coche la graduation qui a le focus.

`mvn -B test -pl bootstrap -am "-Dtest=AcceptationTest#uneDroiteSeJoueAuClavier"` :

- sans `ArrowRight: 1` : 4 tests, 4 échecs, `M7n ==> expected: <0> but was: <1>` ;
- avec : 4 tests, 0 échec.

# P0592 - Le premier plateau des synonymes dépasse 551 px de 0,8 px en paysage

- Statut : résolu
- Trouvé par `marc-dev`, le 2026-12-29, sprint s02
- Propriétaire : `lea-dev` (gabarit à associer), routage par `sofia-sm`

## Symptôme

M2m échoue sur `cm1-synonymes-associer`, plateau 1 (`plateau-0`), fenêtre 1024 x 640 : le plateau vide finit à
551,78 px pour 551.

## Preuve

`mvn -B verify` sur `s02-contenus` après la fusion de `round-three` (`3685d1a1`) :
`ControleDesItemsTest.lesPlateauxVidesTiennentSansDefiler` : `cm1-synonymes-associer plateau-0 1024 : 551.78125`.
941 tests dans `bootstrap`, 1 échec.

## Cause

La consigne du jeu tient sur deux lignes et fixe la hauteur de la première ligne de la grille du paysage. Avec
les interlignes et le bouton de `P0562`, le plateau n'avait plus de marge. `associer-fractions-cm1` plateau-2
finissait à 549,59 px.

## Correction

En paysage, sur le plateau : consigne à interligne 1,2 sans écart avec « Il restera une case vide », et « Valider »
à 48 px de haut. Mesuré : 536,59 px pour les synonymes, 541,59 px pour les fractions, les deux plateaux les plus
bas au-delà de 520 px. `mvn -B verify` : 1 114 tests, 0 échec. Textes et contrôle inchangés.

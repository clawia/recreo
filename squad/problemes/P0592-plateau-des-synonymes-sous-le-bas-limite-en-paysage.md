# P0592 - Le premier plateau des synonymes dépasse 551 px de 0,8 px en paysage

- Statut : ouvert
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

Inconnue. Plateau à relier de 5 paires et 6 cibles.

## Correction

Aucune. Ni le texte validé ni le contrôle n'ont été changés.

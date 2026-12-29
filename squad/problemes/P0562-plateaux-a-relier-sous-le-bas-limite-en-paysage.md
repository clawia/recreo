# P0562 - Des plateaux à relier dépassaient 551 px avec la disposition de B4

- Statut : résolu
- Trouvé par `lea-dev`, le 2026-12-29, sprint s02
- Propriétaire : `lea-dev`

## Symptôme

Au premier rendu, « M2m » échouait en paysage sur les plateaux à 7 cibles.

## Preuve

`lesPlateauxVidesTiennentSansDefiler` : 588 px pour 551 sur les fractions en lettres, contre 514 px mesurés par
`nadia-prof` en B4 sur une page jetable.

## Cause

La page jetable n'avait ni la place réservée aux marques « Choisi » et d'état, ni le gabarit réel.

## Correction

Éléments et cases de 58 px, interligne 1 sur les marques, marges des cartes réduites. Le test passe. « quatre
cinquièmes » passe sur deux lignes dans sa cible.

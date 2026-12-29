# P0431 - Plan de la classe à 360 x 640 : le bas du plan sort de la fenêtre après une erreur

- Statut : abandonné (`DEC-0005`)
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : `marc-dev`

## Symptôme

Après une erreur, le verdict et l'indice descendent le dessin. La porte et le coin lecture ne sont visibles qu'en partie
pour l'essai suivant.

## Preuve

Plan joué à 360 x 640, page en haut : le dessin finit à 680 px au plus. La frise finit à 604 px. À 744 x 551, le plan
finit à 420 px.

## Cause

En-tête, verdict, indice, consigne et énoncé occupent 344 px, et le dessin en fait 336.

## Correction

Proposition acceptée d'avance : ne plus afficher la consigne dès la première erreur, comme après la réponse (`P0421`).
L'énoncé reste. Le gain est à mesurer sur les 6 items.

Réserve non bloquante : M10f ne vise que l'arrivée de la question, E7 est tenu, et la page défile.

Pas de correction au sprint 1.

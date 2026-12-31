# P1063 - Le controle de P0881 passait sur des encres qui se touchent

- Statut : résolu
- Trouvé par `lea-dev`, le 2026-12-31, au sprint 4
- Propriétaire : `lea-dev`

## Symptôme

`controle-ecran.js` ne signalait rien sur des écrans où le mot et sa marque se touchent.

## Preuve

Avec la mesure aux pixels, sur `recreo.css` de `e85b82a6` : 81 affichages sans rangée vide entre les deux encres.

## Cause

Le calcul n'échouait que sur un recouvrement des métriques, pas sur des encres voisines sans rangée vide. Au puzzle, le
mot de la marque est dans un `span` que le calcul ne lisait pas.

## Correction

`Encre`. Deux photos d'un même écran différent sur les bords arrondis des tuiles : les fonds et les bordures sont effacés
avant la mesure.

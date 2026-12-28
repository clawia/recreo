# P0301 - Le contrôle d'écran voyait des superpositions entre deux lignes voisines

- Statut : résolu
- Trouvé par `marc-dev`, le 2026-12-28, sprint s01
- Propriétaire : `marc-dev`

## Symptôme

Avec Andika, le contrôle d'écran signalait des textes superposés sur des écrans sans recouvrement, par
exemple la consigne et l'énoncé, ou « Quitter » et le numéro de question.

## Preuve

Premier `mvn -B verify` de S1-2 : 20 écrans d'essai sur 24 refusés par `EcranTest`, dont « superposition :
p.consigne et p.enonce ».

## Cause

`Range.getClientRects()` rend la zone des glyphes de la police, qui avec Andika dépasse l'interligne de
1,35. Les rectangles de deux lignes voisines se croisent sans que leurs lettres se touchent.

## Correction

`bootstrap/src/test/resources/controle-ecran.js` ramène chaque rectangle de texte à la hauteur de ligne
avant de comparer. Les fautes provoquées par `EcranTest` restent détectées. S1-5 reprend ce contrôle.

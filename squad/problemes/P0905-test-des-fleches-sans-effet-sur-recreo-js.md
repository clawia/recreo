# P0905 - Le test d'acceptation ne voit pas le retrait de la flèche droite de recreo.js

- Statut : ouvert
- Trouvé par `yanis-qa`, le 2026-12-31, sprint 4
- Propriétaire : `yanis-qa`

## Symptôme

Retirer la flèche droite de `recreo.js` ne fait pas échouer le test d'acceptation de la droite graduée.

## Preuve

Signalement de `yanis-qa` à l'étape 9. Non rejoué par `sofia-sm`.

## Cause

Non établie. Hypothèse : les graduations sont des boutons radio, que le navigateur déplace déjà avec les flèches ; le
code de `recreo.js` n'en diffère qu'aux deux bouts de la droite (M7n).

## Correction

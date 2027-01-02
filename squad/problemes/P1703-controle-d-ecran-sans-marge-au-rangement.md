# P1703 - Le contrôle d'écran n'exige pas de marge autour d'un mot au rangement

- Statut : ouvert
- Trouvé par `nadia-prof` (`P1642`), routé par `sofia-sm`, le 2027-01-02, au sprint 8
- Propriétaire : `lea-dev`

## Symptôme

Un mot plus large que l'intérieur de sa tuile au rangement passe le contrôle d'écran.

## Preuve

`P1642` : « gomme », 92 px dans 90 px.

## Cause

`controle-ecran.js` exige 2 px d'écart au puzzle seulement (`.suite--mot`, `P0893`).

## Correction

À faire : étendre le contrôle au rangement. Story à placer au planning.

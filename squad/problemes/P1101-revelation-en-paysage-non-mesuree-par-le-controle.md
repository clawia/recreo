# P1101 - Le controle ne mesure pas la revelation des images au choix en 1024 x 640

- Statut : ouvert
- Trouvé par `lea-dev`, le 2026-12-31, au sprint 4, en corrigeant `P1080`
- Propriétaire : `lea-dev`

## Symptôme

À la révélation, en 1024 x 640, deux lignes marquées peuvent encore passer sous 551 px.

## Preuve

`P1080`, section Correction : « non mesuré par le contrôle ».

## Cause

`controle-ecran.js` mesure les images à l'arrivée et après une erreur, pas à la révélation.

## Correction

À faire.

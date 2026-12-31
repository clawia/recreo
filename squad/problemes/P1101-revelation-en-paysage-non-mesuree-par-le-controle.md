# P1101 - Le controle ne mesure pas la revelation des images au choix en 1024 x 640

- Statut : résolu
- Trouvé par `lea-dev`, le 2026-12-31, au sprint 4, en corrigeant `P1080`
- Propriétaire : `lea-dev`

## Symptôme

À la révélation, en 1024 x 640, deux lignes marquées peuvent encore passer sous 551 px.

## Preuve

`P1080`, section Correction : « non mesuré par le contrôle ».

## Cause

`controle-ecran.js` mesure les images à l'arrivée et après une erreur, pas à la révélation.

## Correction

`controle-ecran.js` mesure les images au choix à la révélation en paysage : 572 px pour 551 sur quatre jeux, dont deux
fictifs. `recreo.css` : après le verdict final, les images passent de 170 à 150 px de haut en paysage. Cas fautif dans
`EcranTest`. En portrait, la révélation n'est pas mesurée : aucun critère ne la vise.

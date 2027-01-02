# P1630 - Un deux-points d'une explication passe seul en début de ligne

- Statut : résolu
- Trouvé par `marc-dev`, le 2027-01-02, sprint 8 (S8-4)
- Propriétaire : `marc-dev`

## Symptôme

`ControleDesItemsTest` relève « signe seul en debut de ligne » sur `cm1-decimaux-fois-dix-relier`, plateau 0, à la largeur
1024, dans les états TROUVE et REVELATION (2 défauts).

## Preuve

Élément relevé : `p.explication`, « Dans 4,5 × 10, les 4 unités deviennent 4 dizaines : 45... ».
`controle-ecran.js` mesure les espaces suivies de `: ; ! ? »`.

## Cause

Une espace ordinaire précédait « : » dans les explications des paquets de S8-4. Les paquets de plateaux gardent le texte
du YAML tel quel.

## Correction

Espace insécable avant « : ; ! ? » dans les explications et indices des paquets de S8-4. Le code n'est pas changé.

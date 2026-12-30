# P0662 - Un appui au doigt juste à côté d'une zone compte comme un appui sur la zone

- Statut : résolu, accepté
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s02
- Propriétaire : `nadia-prof`

## Symptôme

M10a dit qu'un appui hors de toute zone ne fait rien. Au doigt simulé, un appui tombé à quelques pixels d'une zone y répond,
et peut donc coûter un essai.

## Preuve

Chromium 161, doigt simulé, 640 x 1024 et 1024 x 640, jar de `485498bc`, 61 à 65 appuis hors zone par jeu et par fenêtre :

| Jeu | Appuis rattachés à une zone | Distance à la zone | Sans effet à partir de |
|---|---|---|---|
| plan | 15 sur 61, aux deux fenêtres | 1,2 à 8,9 px | 10,1 px |
| frise | 35 sur 65 et 34 sur 61 | 1,0 à 9,7 px | 10,7 px |

La zone retenue est toujours la plus proche. À la souris, aucun appui hors zone n'est rattaché.

## Cause

L'application reçoit un appui sur la zone. À la souris, le même point ne la touche pas : c'est le navigateur qui rattache
l'appui au doigt. Je ne sais pas ce que fait Safari sur iPad.

## Correction

Aucune. Un enfant qui touche à moins de 10 px d'une zone la visait. M10a est tenu au-delà.

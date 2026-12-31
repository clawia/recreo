# P0502 - Œuvres au choix : la troisième image est coupée par le bas de la fenêtre en 640 x 1024

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s02
- Propriétaire : `marc-dev`, routage par `sofia-sm` au sprint s04

## Symptôme

Dans `bandit-manchot-rapprocher-deux-oeuvres-cp`, à 640 x 1024, l'enfant ne voit que le haut de la troisième œuvre à
l'arrivée. Il doit défiler pour la voir en entier.

## Preuve

Jar local, Chromium, première question d'une partie. Les images 1 et 2 vont de 464 à 796 px, l'image 3 de 856 à
1069 px, et le bloc des propositions finit à 1125 px. À 744 x 1133 et 1024 x 640, il finit à 487 et 490 px.

## Cause

`recreo.css` : `.oeuvres` a toujours deux colonnes et les images prennent toute la largeur, soit 290 px dans cette
fenêtre.

## Correction

Codée au sprint s04 (`marc-dev`) : sous 700 px, les trois images sont sur une ligne, et `controle-ecran.js` refuse deux
lignes. Au jar local, à 640 x 1024, à l'arrivée, sur les 6 items : images de 186 px de large, qui finissent entre 627 et
753 px. Un item, avec `oeuvre-10` (271 px de haut), dépasse les 713 px de S4-5 ; les cinq autres tiennent sous 696 px.

Rejoué par `nadia-prof` à `01bd2df1` : levé, 753 px acceptés, motif dans `ecran-choix.md`. `camille-po` aligne le critère de S4-5.
En paysage : `P1080`.

Réserve non bloquante : D6 ne vise pas les items avec image.

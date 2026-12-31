# P0502 - Œuvres au choix : la troisième image est coupée par le bas de la fenêtre en 640 x 1024

- Statut : ouvert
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

Acceptée par `nadia-prof` (`conformite/design-s03.md`, section 6). Pas encore codée.

Réserve non bloquante : D6 ne vise pas les items avec image.

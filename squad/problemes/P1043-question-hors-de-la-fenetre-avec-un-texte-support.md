# P1043 - Avec un long texte support, la question sort de la fenêtre et les réponses restent

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2026-12-31, au sprint 4
- Propriétaire : `lea-dev`, en S4-3, avant les contenus de S4-4

## Symptôme

En 1024 x 640, l'enfant voit le texte et les réponses, pas la question.

## Preuve

Page jetable sous Chromium, avec `recreo.css` et Andika. L'écran n'est pas codé. Texte de 68 mots à 24 px : la question finit à 626 px à l'arrivée et à 721 après une erreur, pour un bas limite de 551.

## Cause

La question est sous le texte, dans la colonne de gauche. Les réponses sont en haut de la colonne de droite.

## Correction

`conformite/design-s04.md`, U11. Pas encore codée.

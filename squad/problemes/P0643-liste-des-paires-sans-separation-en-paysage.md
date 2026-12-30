# P0643 - En paysage, les paires trouvées du memory se suivent sans séparation

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s02
- Propriétaire : `lea-dev`, routage par `sofia-sm`

## Symptôme

À 1024 x 640, une lecture longue passe sur deux lignes centrées, et rien ne la sépare de la suivante. L'enfant lit "triste
est le contraire de / joyeux / fermer est le contraire / d'ouvrir" sans voir où finit une paire.

## Preuve

Joué à `8bab0018`. `memory-antonymes-cm1` et `memory-pluriel-cp` : lignes de 54 px de haut, 0 px entre deux paires. À 640
et 744 px, chaque paire tient sur une ligne de 27 px.

## Cause

`recreo.css` : `.lectures` n'a que `text-align: center`, dans une colonne de 240 px en paysage (B9).

## Correction

En paysage, un trait et 8 px de chaque côté entre deux lectures (`.lectures li + li`).

Test : `MemoryTest.enPaysageDeuxPairesTrouveesSontSeparees`, rouge avant la correction.

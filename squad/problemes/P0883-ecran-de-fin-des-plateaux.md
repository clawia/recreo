# P0883 - Écran de fin des plateaux : phrase des bouts et œuvres collées

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s03
- Propriétaire : `lea-dev`, routage par `sofia-sm`

## Symptôme

1. `glisser-sciences-chaine-cm1` : l'écran de fin écrit "De « est mangé par le suivant » à « au bout de la chaîne » :".
   Ce n'est pas du français correct (C6).
2. `associer-hda-epoques-civilisations-cm1` : les œuvres d'un plateau révélé sont empilées sans espace entre elles.

## Preuve

Joué à `f50f3ff9`, écran de fin après une révélation. Captures relues à 640 x 1024.

## Cause

1. `glisser-deposer.html`, fragment `revision` : la tournure est la même pour tous les bouts.
2. Non cherchée.

## Correction

À faire. Pour le point 1, écrire les deux bouts sans les relier par "De" et "à". Réserve non bloquante.

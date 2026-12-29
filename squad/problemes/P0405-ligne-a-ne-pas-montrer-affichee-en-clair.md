# P0405 - Le bloc "Adulte" affiche en clair le texte que l'adulte ne doit pas montrer

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : `nadia-prof`

## Symptôme

La consigne à l'adulte dit "Ne montrez pas cette ligne à l'enfant.", et le mot et le son s'affichent juste
dessous, sur l'écran que l'enfant regarde.

## Preuve

`catalogue.yaml` : cette phrase est la consigne de cinq jeux à choix (position, son dans le mot, lettre du son,
digraphe, voyelle). `jeu/choix.html` appelle le bloc "Adulte" avec `replie=false`. Seul `jeu/saisie.html` le
replie derrière "Voir le mot".

## Cause

Le repli n'est exigé que pour la dictée (M9h).

## Correction

À décider par `nadia-prof` : ce que l'écran doit montrer dans les jeux à choix. La réalisation est routée après sa
décision.

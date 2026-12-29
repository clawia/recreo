# P0411 - Deux consignes demandent d'écrire dans un jeu à choix

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : `marc-dev`

## Symptôme

L'enfant lit "écris-le" ou "écris" et ne trouve aucun endroit où écrire.

## Preuve

Parties jouées à 360 et 744 px. `catalogue.yaml` :

- `cp-nombres-jusqu-a-100` : "Lis le nombre, écris-le, ou trouve ses dizaines et ses unités."
- `cm1-grands-nombres` : "Lis, écris, décompose ou compare !"

## Cause

Les consignes nomment les tâches du paquet, pas le geste demandé à l'écran.

## Correction

**Décidé par `nadia-prof`** : réserve, pas refus. C4 ne vise pas les consignes déjà validées, et les trois boutons
montrent quoi faire. Consigne acceptée d'avance pour les deux jeux, déjà employée par d'autres : "Lis bien, puis
choisis la bonne réponse."

Les énoncés ne changent pas : après cette consigne, "Écris en chiffres : quarante-sept." se comprend comme un choix.
L'écart est à admettre dans `comparer-contenu.py`, dans le même commit.

Fait par `marc-dev` : les deux jeux portent la consigne acceptée. `comparer-contenu.py` l'admet pour ces deux jeux
seulement (`CONSIGNES_ADMISES`, avec son test) : 0 écart.

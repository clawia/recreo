# P0412 - `couples-r11.py` ne montre pas les trois dispositions d'un même couple

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : `marc-dev`

## Symptôme

"choix, élément court" est une seule ligne, alors que l'enfant voit trois écrans différents : rouleaux côte à côte,
rouleaux en colonne ou carte-question. L'item le plus long, `cm1-eps-roles` item-11, n'en montre qu'un.

## Preuve

Le script classe chaque item selon ses propres propositions. `Disposition.de` décide sur tout le paquet. Paquets à
choix écrits en YAML : 14 côte à côte, 22 en colonne, 76 en carte. `cm1-grands-nombres` a 17 éléments courts, tous
affichés en carte.

## Cause

R11 ne parle pas de disposition, et le script suit R11.

## Correction

Le seuil de 12 caractères au plus est **accepté** : c'est celui de M1a. Il manque la disposition dans la clé du
couple, avec l'item le plus long de chacune. L'audit du 2026-12-29 a joué les trois.

Fait par `marc-dev` : la clé du couple porte la disposition au jeu à choix, et chaque disposition a son item le plus
long. La règle de `Disposition.java` est recopiée dans le script : un changement de seuil se fait aux deux endroits.
Sur les paquets à choix écrits en YAML, il compte 14 côte à côte, 22 en colonne et 76 en carte.

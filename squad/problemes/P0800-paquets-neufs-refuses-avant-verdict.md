# P0800 - La branche des paquets à ordonner est rouge tant que les verdicts manquent

- Statut : ouvert
- Trouvé par `marc-dev`, le 2026-12-30, sprint s03
- Propriétaire : `sofia-sm`

## Symptôme

`comparer-contenu.py`, lancé par la CI, échoue sur la branche `s03-rangements` : les 15 paquets de S3-4 et S3-7 sont
dans `contenu/`, sans verdict et hors catalogue.

## Preuve

`python squad/outils/marc-dev/comparer-contenu.py` sur `51967f95` : 15 lignes « paquet sans validation ».

## Cause

L'outil refuse tout paquet de `contenu/` que `paquets.md` ne dit pas valide. Les paquets sont écrits avant le verdict, et
n'entrent au catalogue qu'après la fusion de l'écran (S3-1).

## Correction

Avant la fusion dans `round-three` : verdict de `nadia-prof` par paquet, ligne dans `paquets.md`, puis entrée au
catalogue dans le même commit. L'outil refuse aussi un paquet valide sans jeu au catalogue : un verdict écrit avant S3-1
laisse la branche rouge.

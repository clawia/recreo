# P0580 - La CI est rouge tant que les paquets à associer attendent leur verdict

- Statut : résolu
- Trouvé par `marc-dev`, le 2026-12-29, sprint s02
- Propriétaire : `sofia-sm`

## Symptôme

Le job "Garde-fous du depot" échoue sur `s02-contenus` : `comparer-contenu.py` rend 29 écarts.

## Preuve

`python squad/outils/marc-dev/comparer-contenu.py` : 17 "paquet sans validation" et 12 "image neuve qu'aucun paquet neuf
valide ne nomme" (`jetons-a.svg` à `jetons-l.svg`).

## Cause

Les paquets de S2-4 sont écrits avant le jugement de `nadia-prof`, et l'outil refuse tout paquet de `contenu/` sans
verdict dans `paquets.md`. C'est le critère de S2-1.

## Correction

Aucune dans l'outil. Après le jugement : une ligne par paquet validé dans `paquets.md`, puis son entrée au catalogue,
proposée en tête de chaque YAML. Un paquet refusé est corrigé ou retiré avec ses images. Pas de fusion dans
`round-three` avant.

Fait : les 17 paquets ont un verdict dans `paquets.md` et sont au catalogue. `comparer-contenu.py` : 0 écart.

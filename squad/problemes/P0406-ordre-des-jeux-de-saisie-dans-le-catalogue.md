# P0406 - Les deux jeux de saisie ont changé de place dans le catalogue

- Statut : abandonné
- Trouvé par `marc-dev`, le 2026-12-29, sprint s01
- Propriétaire : `camille-po`

## Symptôme

Les deux jeux de saisie sont en fin de catalogue, et la comparaison R1 ne contrôle plus l'ordre des entrées.

## Preuve

Rang à partir de 1, à `69d13a14` (173 jeux) puis sur `round-three` (117 jeux) :

| Jeu | `69d13a14` | `round-three` |
|---|---|---|
| `saisie-complements-10-cp` | 31 | 116 |
| `saisie-mot-dicte-cp` | 40 | 117 |

`comparer-contenu.py` apparie les entrées par `id` (`P0306`) : R1 ne porte pas sur l'ordre.

## Cause

Les deux entrées ont été ajoutées en fin de fichier.

## Correction

Aucune. Aucun critère ne dépend de l'ordre du catalogue : aucun ordre n'est imposé et R1 ne le contrôle pas.

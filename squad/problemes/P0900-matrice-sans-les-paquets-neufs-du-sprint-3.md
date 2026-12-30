# P0900 - La matrice ne cite pas les paquets neufs du sprint 3

- Statut : ouvert
- Trouvé par `yanis-qa`, le 2026-12-31, sprint s03
- Propriétaire : `camille-po`, routage par `sofia-sm`

## Symptôme

`totaux-couverture.py` sort en erreur : « paquets sources differents de paquets.md », comme dans `P0591`.

## Preuve

`python squad/outils/camille-po/totaux-couverture.py` sur `5697304d` avec les commits de `s03-qa`, code de sortie 1. La CI
ne lance pas cet outil.

## Cause

Non vérifiée. Probable : la matrice est mise à jour à l'étape 11 du sprint.

## Correction

Aucune.

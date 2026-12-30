# P0591 - La matrice ne cite pas les paquets neufs de S2-4

- Statut : résolu
- Trouvé par `marc-dev`, le 2026-12-29, sprint s02
- Propriétaire : `camille-po`, routage par `sofia-sm`

## Symptôme

`totaux-couverture.py` sort en erreur sur 17 lignes : "paquets sources differents de paquets.md".

## Preuve

`python squad/outils/camille-po/totaux-couverture.py` sur `s02-contenus`. La CI ne lance pas cet outil.

## Cause

`paquets.md` porte les 17 paquets neufs, avec leur verdict, pour que `comparer-contenu.py` admette ceux qui sont
validés. La colonne des paquets sources de `matrice.md` ne les cite pas encore.

## Correction

La colonne des paquets sources de `matrice.md` cite les paquets neufs de S2-4 et de S2-5.
`totaux-couverture.py` passe.

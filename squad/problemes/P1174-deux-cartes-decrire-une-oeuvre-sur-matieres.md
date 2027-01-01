# P1174 - Deux cartes "Décrire une œuvre" sur l'écran des matières

- **Statut** : résolu
- **Trouvé par** : `nadia-prof`, le 2027-01-01, après le sprint 5, au rejeu de `07eedb9a`
- **Propriétaire** : `marc-dev`

## Symptôme

Sur `/matieres`, avec "Arts plastiques" et "Histoire des arts" ouverts, deux cartes portent le même texte, "Décrire une
œuvre". AC9 demande un mot de différence au moins entre deux cartes d'un même écran.

## Preuve

`catalogue.yaml` : `bandit-manchot-decrire-une-oeuvre-cp` et `associer-hda-decrire-cm1` ont ce titre. Les deux cartes sont
visibles ensemble aux trois fenêtres. C'est la seule paire parmi les 174 cartes.

## Cause

Les deux matières étaient sur deux écrans. Dans "Tous les jeux", la classe écrite sur la carte les distingue. Les cartes de
`/matieres` ne portent pas la classe, elle est dans le titre du groupe.

## Correction

Faite à la demande de l'utilisatrice : `associer-hda-decrire-cm1` a pour titre "Range les mots d'une œuvre" dans
`catalogue.yaml`. Le paquet est neuf, absent de round-two : `TITRES_ADMIS` ne change pas.

Vérifié : `RayonsTest` (5 tests), `comparer-contenu.py` (0 écart), son test (33 tests), aucun titre en double sur les 174.
La limite de deux lignes à l'écran n'est pas mesurée au navigateur.

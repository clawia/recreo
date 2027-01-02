# P1632 - La consigne « Lis la ligne du haut » est fausse en paysage

- Statut : résolu
- Trouvé par `nadia-prof`, le 2027-01-02, sprint 8 (S8-4)
- Propriétaire : `marc-dev`

## Symptôme

Dans `associer-fractions-sommes-cm1` et `associer-fractions-decimales-cm1`, la consigne envoie l'enfant au mauvais endroit en
paysage.

## Preuve

Jeux joués à 1024 x 640 sur le jar de `0dae7957` : le support est à gauche du plateau, sur deux lignes, à côté des premières
cibles.

## Cause

La consigne décrit la place du support, qui dépend de la fenêtre.

## Correction

Consigne des deux jeux dans `catalogue.yaml` : « Lis la phrase, puis relie. »

Rejoué par `nadia-prof` à `c1e3e4e6`, aux trois fenêtres, sans défaut.

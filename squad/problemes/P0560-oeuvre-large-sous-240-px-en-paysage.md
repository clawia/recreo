# P0560 - En paysage, une oeuvre large est dessinee a moins de 240 px de haut

- Statut : résolu
- Trouvé par `lea-dev`, le 2026-12-29, sprint s02
- Propriétaire : `nadia-prof`

## Symptôme

B5 (`design-s02.md`) demande le support à gauche sur 300 px et une œuvre de 240 px de haut au moins. Une œuvre
plus large que 1,25 fois sa hauteur ne peut pas tenir les deux.

## Preuve

Largeur sur hauteur des fichiers de `static/oeuvres` : `oeuvre-marche-aux-chevaux` 1,96, `oeuvre-grande-vague`
1,49, `oeuvre-moissonneurs` 1,36. Sur 300 px de large, elles sont dessinées sur 153, 201 et 221 px de haut.

## Cause

Les deux mesures de B5 sont incompatibles pour ces rapports.

## Correction

**Accepté par `nadia-prof`, le 2026-12-30, après avoir joué les deux plateaux concernés.** La colonne garde 300 px et l'œuvre y
tient entière, même sous 240 px de haut. Une œuvre plus haute demanderait une colonne plus large, donc des éléments sur deux
lignes. À 300 x 202 px (vague) et 300 x 221 px (moissonneurs), tout ce que le plateau demande se voit. B5 est corrigé.

`oeuvre-marche-aux-chevaux`, à 153 px, n'est sur aucun plateau. Un plateau qui l'emploierait serait jugé sur ses détails.

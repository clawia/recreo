# P0560 - En paysage, une oeuvre large est dessinee a moins de 240 px de haut

- Statut : ouvert
- Trouvé par `lea-dev`, le 2026-12-29, sprint s02
- Propriétaire : `sofia-sm`, arbitrage de `nadia-prof`

## Symptôme

B5 (`design-s02.md`) demande le support à gauche sur 300 px et une œuvre de 240 px de haut au moins. Une œuvre
plus large que 1,25 fois sa hauteur ne peut pas tenir les deux.

## Preuve

Largeur sur hauteur des fichiers de `static/oeuvres` : `oeuvre-marche-aux-chevaux` 1,96, `oeuvre-grande-vague`
1,49, `oeuvre-moissonneurs` 1,36. Sur 300 px de large, elles sont dessinées sur 153, 201 et 221 px de haut.

## Cause

Les deux mesures de B5 sont incompatibles pour ces rapports.

## Correction

Aucune. La colonne garde 300 px, la boîte de l'image 240 px, et l'œuvre y tient entière
(`object-fit: contain`). Le contrôle d'écran ne mesure pas la hauteur de l'œuvre du support.

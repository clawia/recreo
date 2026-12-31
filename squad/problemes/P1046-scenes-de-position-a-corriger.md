# P1046 - Trois scènes de QLM-CP-10 montrent une position discutable

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2026-12-31, au sprint 4
- Propriétaire : `marc-dev`

## Symptôme

`position-b` : l'arbre flotte à droite de la maison et la voiture est à côté autant que derrière. `position-c` : le sol
traverse les roues du vélo et le seau flotte. `position-d` : le cartable est devant un pied de la table.

## Preuve

`conformite/dessins-s04.md`, sur les SVG du commit `17a8892c`.

## Cause

Les objets sont placés sans ligne de sol commune, ou à quelques unités de la leur. Le cartable est trop à droite.

## Correction

Valeurs données dans `conformite/dessins-s04.md`, essayées par `nadia-prof`. À appliquer avant le YAML.

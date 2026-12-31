# P1045 - Cinq dessins de FRA-CP-05 illisibles, ambigus ou mal assemblés

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-31, au sprint 4
- Propriétaire : `marc-dev`

## Symptôme

La sandale et le bouchon ne se reconnaissent pas. Le pantalon et le radis peuvent recevoir deux noms. Le manche du râteau
est séparé de sa tête.

## Preuve

`conformite/dessins-s04.md`, sur les SVG du commit `17a8892c`.

## Cause

Pour le râteau, le bas du manche s'arrête environ 3 unités au-dessus de la tête. Pour les autres, le dessin ne montre pas
ce qui distingue l'objet d'un objet voisin.

## Correction

Commit `48e4401e` : savon à la place de la sandale, bouchon redessiné, râteau, pantalon et radis retouchés. Les cinq sont
validés par `nadia-prof` au second passage, dans `conformite/dessins-s04.md`.

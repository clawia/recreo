# P0891 - Au puzzle, les places bougent à la pose après une erreur

- Statut : résolu
- Trouvé par `lea-dev`, le 2026-12-30, sprint s03, par le contrôle ajouté pour `P0880`
- Propriétaire : `lea-dev`

## Symptôme

Après une erreur, poser une tuile élargit sa place et décale les autres. La case de réserve qu'elle quitte se rétrécit. G8
le refuse. Sur une rangée en colonne à texte long (fixture `longs-fictifs`), la place grandit de 54 à 72 px.

## Preuve

`ControleDesItemsTest` sur les fixtures de puzzle : place de 70 à 126 px, case de réserve de 102 à 87 px. Aucun puzzle
n'est au catalogue de cette branche : ceux de `s03-contenus-puzzle` passeront par ce gabarit.

## Cause

`recreo.css` : la marque « À replacer » d'une tuile posée, cachée, gardait sa largeur. En réserve, elle tenait sur une
ligne et le gabarit sur deux. En colonne, la marque du gabarit rétrécissait et pas celle de l'élément.

## Correction

Marque cachée retirée d'une tuile posée au puzzle, marque sur deux lignes en réserve, marque du gabarit non rétrécie en
colonne. Contrôle : celui de `P0880`.

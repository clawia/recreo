# P0102 - Cinq jeux de CP : la levée d'un refus n'est pas écrite dans leur fiche

- Statut : résolu
- Trouvé par `camille-po`, le 2026-12-27, sprint s00
- Propriétaire : `nadia-prof`

## Symptôme

Les fiches de `cp-comparer-nombres`, `cp-soustractions`, `cp-problemes-additifs`, `cp-complements-10` et
`cp-le-bon-son` portent un REFUSE du 2026-08-13 qu'aucune d'elles ne lève.

## Preuve

Section « Second verdict du 2026-08-13 sur le lot de cloture du sprint 10 » de chacune, sur `round-two`.
La levée d'un des motifs est dans `FICHE-bandit-manchot-additions-cp.md:1535` (réverification de
`DEC-0026`, VALIDE SOUS RESERVE), sur la mécanique commune. L'autre motif, M4, est levé par `DEC-0025`,
une décision produit.

## Cause

Le refus portait sur la mécanique commune, sa levée n'est écrite que dans une fiche.

## Correction

`nadia-prof` a tranché (section 6 de `squad/conformite/criteres-prealables.md`, R3 et R7) :
`cp-complements-10` est VALIDE, les quatre autres restent VALIDE SOUS RESERVE. `paquets.md` et
`matrice.md` suivent. Les réserves ouvertes sur le contenu sont listées dans la même section.

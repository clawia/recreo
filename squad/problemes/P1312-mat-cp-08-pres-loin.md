# P1312 - MAT-CP-08 est dite couverte sans item sur près et loin dans son paquet

- Statut : résolu
- Trouvé par `relecteur-pedagogique`, 2027-01-01, relecture du sprint 6
- Propriétaire : `nadia-prof`

## Symptôme

`MAT-CP-08` est « couverte » dans `matrice.md`, avec `cp-comparer` pour seul paquet source. La mention de
« Couvertures partielles » ne dit rien de près et loin.

## Preuve

- Intitulé : « Comparer des objets selon leur longueur et selon leur masse, avec les mots long, court, près, loin, lourd
  et léger. »
- `grep -niwE "près|loin" cp-comparer.yaml` : aucune ligne.
- `referentiels-s06-maths.md`, table 1 : près et loin sont exercés par `cp-qlm-position-associer`, qui cite `QLM-CP-10`
  et pas `MAT-CP-08` (rangée « à rattacher »).

## Cause

La couverture compte un paquet non rattaché, alors que G8 porte sur les paquets qui servent l'intitulé et que
`jeux-a-revoir.md` laisse la ligne à son statut tant que le YAML ne la cite pas.

## Correction

Jugé par `nadia-prof`, 2027-01-01 : `MAT-CP-08` passe « en cours ».

- G8 : près et loin sont une part que le produit peut servir. Une mention dans « Couvertures partielles » est réservée à
  la part qu'il ne peut pas servir.
- `cp-qlm-position-associer` ne cite pas la ligne : il reste « à rattacher » et ne compte pas.
- Corrigés : `matrice.md` (statut, mention retirée), `referentiels-s06-maths.md`, `jeux-a-revoir.md`, totaux de `s06.md`
  (CP : 12 couvertes, 33 en cours).
- Aucune autre ligne « couverte » des huit fiches ne s'appuie sur un paquet « à rattacher ».

Pour la couvrir : citer `MAT-CP-08` dans le YAML de `cp-qlm-position-associer`, hors du sprint 6 (G11).

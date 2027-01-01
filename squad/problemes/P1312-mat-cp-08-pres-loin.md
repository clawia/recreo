# P1312 - MAT-CP-08 est dite couverte sans item sur près et loin dans son paquet

- Statut : ouvert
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

À juger par `nadia-prof` : « en cours », ou « couverte » avec une mention pour près et loin.

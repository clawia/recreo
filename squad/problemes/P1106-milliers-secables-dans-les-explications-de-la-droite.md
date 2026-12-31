# P1106 - Les milliers des explications de cm1-droite-entiers peuvent être coupés en fin de ligne

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2026-12-31, au sprint 4
- Propriétaire : `marc-dev`

## Symptôme

M7p demande une espace insécable dans les milliers. 8 explications sur 10 ont une espace simple.

## Preuve

Lecture de `776e13d1` : aucun U+00A0 dans le paquet (script). `LectureDroites.milliers` s'applique aux repères et aux
nombres. L'explication passe par `TypeDePaquet.insecable`, qui ne traite que `: ; ! ? »` et `«`. Coupure non observée à l'écran.

## Cause

L'espace des milliers n'est rendue insécable à la lecture que pour les repères et les nombres.

## Correction

Aucune. Textes de remplacement dans `conformite/cm1-droite-entiers.md`, motif DRE-1.

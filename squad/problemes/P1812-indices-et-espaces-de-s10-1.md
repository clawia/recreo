# P1812 - Deux indices et des espaces sécables dans S10-1
- Statut : résolu
- Trouvé par `nadia-prof`, le 2027-01-02, au sprint 10 (S10-1)
- Propriétaire : `nadia-prof`, `marc-dev` ne repassant pas sur ces paquets

## Symptôme

- `cm1-mots-composer-puzzle` : l'indice de « décollage » cite « coller », de la même famille. M4i le refuse.
- `cm1-variables-invariables-classer`, plateau 6 : l'indice propose « le » ou « la », qui ne vont ni avec « des » ni avec « ses ».
- `cm1-ordre-grandeur-choix` et `cm1-longueurs-masses-relier` : une espace sécable dans 27 nombres de quatre chiffres ou plus. Dans le
  premier, « 52 × 19 » se coupe après « × » en paysage.

## Preuve

Lecture du YAML à `74861271` ; capture de « 52 × 19 » à 1024 x 640.

## Cause

Le chargement rend insécables les espaces de la ponctuation, pas celles des nombres ni des opérations. Aucun test ne les voit.

## Correction

Textes et espaces corrigés dans `897dd751`. Le code n'est pas changé.

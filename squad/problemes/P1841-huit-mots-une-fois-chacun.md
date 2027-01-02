# P1841 - « les huit mots : une fois chacun » est incompatible avec 4 plateaux de 4 à 6
- Statut : ouvert
- Trouvé par `lea-dev`, le 2027-01-02, au sprint 10
- Propriétaire : `nadia-prof`

## Symptôme

Ligne `MUS-CM1-12`, section 18 des critères : 4 plateaux de 4 à 6 paires, et les huit mots « une fois chacun ».

## Preuve

4 plateaux de 4 paires font 16 paires pour 8 mots.

## Cause

Le minimum par mot et le minimum de plateaux sont écrits sans dire si un mot peut revenir.

## Correction

`cm1-musique-vocabulaire-relier` lit « au moins une fois chacun ». À confirmer au verdict.

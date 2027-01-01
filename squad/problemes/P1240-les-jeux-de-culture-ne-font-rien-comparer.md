# P1240 - Les jeux de culture anglaise ne font comparer aucun usage

- Statut : ouvert
- Trouvé par `nadia-prof`, 2027-01-01, sprint 6 (S6-5)
- Propriétaire : `camille-po`

## Symptôme

Le programme en vigueur demande d'identifier une ressemblance ou une différence culturelle. Les deux jeux de culture font
reconnaître un pays, un lieu, une fête ou un usage. Aucun item ne fait comparer.

## Preuve

- Annexe 2 de l'arrêté du 26 février 2026, p. 18 (CM1) ; annexe 1, p. 29 (CP, simple sensibilisation).
- `contenu/cp-anglais-culture.yaml`, 12 items ; `contenu/cm1-anglais.yaml`, items 16 à 25.

## Cause

Les lignes `LVE-CP-06` et `LVE-CM1-07` demandaient de « découvrir quelques aspects culturels », sans texte cité
(`P1168`).

## Correction

`LVE-CP-06` et `LVE-CM1-07` sont « en cours » dans la matrice. Les items à reprendre sont dans `programme/jeux-a-revoir.md`. Story de contenu au sprint 7 ou suivant.

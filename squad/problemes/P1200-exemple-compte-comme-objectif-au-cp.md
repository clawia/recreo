# P1200 - L'écart de français compte un exemple de réussite comme objectif du CP

- Statut : ouvert
- Trouvé par `nadia-prof`, 2027-01-01, sprint 6 (S6-1)
- Propriétaire : `camille-po`

## Symptôme

`programme/ecarts/francais.md` et « Sprint 6 » de `programme/backlog.md` donnent 70 objectifs au CP. Le texte en a 69.

## Preuve

« En groupe restreint, l'élève est capable de prendre la parole [...] », n° 26 des objectifs nouveaux du CP dans l'écart,
est dans la colonne « Exemples de réussite » de la page 14 du programme du cycle 2, pas dans « Objectifs
d'apprentissage ».

## Cause

L'extraction du texte met les deux colonnes de la page l'une à la suite de l'autre, et le script de mesure de l'écart a
pris la ligne pour un objectif.

## Correction

Le rang reste dans la table 2 de `conformite/referentiels-s06-francais.md`, signalé, rattaché à `FRA-CP-26`, parce que R-3
demande 70 rangs. À faire : ramener à 69 le nombre du backlog et ceux de l'écart (70, 44 et le rang 26).

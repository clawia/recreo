# P1403 - Les bornes de droite du CM1 sont en deçà du programme

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2027-01-01, sprint 7 (S7-2)
- Propriétaire : `camille-po`

## Symptôme

Au CM1, `Paquet` refuse une droite en fractions qui dépasse 1 et un pas de 0,01. `MAT-CM1-06` et `MAT-CM1-20` les demandent.

## Preuve

M7b et M7q de `criteres-prealables.md`, `Paquet.verifierLeNiveau` et `verifierLesFractions` à `942fe4a6`. Programme de
mathématiques du cycle 3, CM1, p. 6 : fractions supérieures à 1 et décimaux jusqu'aux centièmes, à placer sur une demi-droite
graduée.

## Cause

M7b et M7q suivent le référentiel du CM1 d'avant le sprint 6.

## Correction

Hors du sprint 7 : S7-3 laisse les bornes du CM1 inchangées. À traiter avant la story qui place ces nombres au CM1.

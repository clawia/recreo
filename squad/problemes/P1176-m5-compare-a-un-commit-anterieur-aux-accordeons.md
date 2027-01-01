# P1176 - M-5 compare à un commit antérieur à la fusion des accordéons

- Statut : ouvert
- Trouvé par `sofia-sm`, 2027-01-01, planning du sprint 6
- Propriétaire : `camille-po`

## Symptôme

M-5 (S6-10) ne peut pas être tenu : `git diff --stat 70b5d6df -- adapters application domain bootstrap` n'est pas vide
avant le premier travail du sprint.

## Preuve

La commande, sur `0933860b` : 9 fichiers, 89 insertions, 41 suppressions.

## Cause

`0933860b`, fusion de `s06-accordeons`, suit `70b5d6df`.

## Correction

Proposée : M-5 compare à `0933860b`. À confirmer par `camille-po` avant la clôture.

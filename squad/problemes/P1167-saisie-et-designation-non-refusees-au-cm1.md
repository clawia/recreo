# P1167 - La saisie et la désignation ne sont pas refusées au CM1

- Statut : ouvert
- Trouvé par `marc-dev`, 2027-01-01, sprint 5
- Propriétaire : `nadia-prof` (avis)

## Symptôme

Un paquet de saisie ou de désignation au CM1 se charge.

## Preuve

- `squad/conformite/criteres-prealables.md`, section 5 : M9 et M10 ont le niveau « CP ».
- `Paquet.java` ne les refuse qu'au CM2.

## Cause

Aucune règle du code ne porte sur le niveau de ces deux mécaniques pour le CM1.

## Correction

Aucune : S5-5 ne change que le CM2. À trancher : refus au CM1 dans `Paquet`, ou mécaniques ouvertes au CM1.

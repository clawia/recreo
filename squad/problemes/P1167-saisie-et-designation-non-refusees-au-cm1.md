# P1167 - La saisie et la désignation ne sont pas refusées au CM1

- Statut : ouvert
- Trouvé par `marc-dev`, 2027-01-01, sprint 5
- Propriétaire : `marc-dev` (code), avis de `nadia-prof` rendu

## Symptôme

Un paquet de saisie ou de désignation au CM1 se charge.

## Preuve

- `squad/conformite/criteres-prealables.md`, section 5 : M9 et M10 ont le niveau « CP ».
- `Paquet.java` ne les refuse qu'au CM2.

## Cause

Aucune règle du code ne porte sur le niveau de ces deux mécaniques pour le CM1.

## Correction

Avis de `nadia-prof`, 2027-01-01 : **refus au CM1 dans `Paquet`**, comme au CM2.

- Les critères n'ouvrent M9 et M10 qu'au CP. M9a accepte "velo" pour "vélo" : c'est juste pour un mot dicté au CP, pas pour
  l'orthographe du CM1.
- Aucun jeu servi n'est touché : les deux jeux de saisie et les deux de désignation sont au CP.
- Les mécaniques s'ouvriront au CM1 si une ligne le demande, après mes critères et avant le code, comme au CM2.

À faire : `Paquet` refuse une saisie et une désignation au CM1, avec un test pour chacune et un message qui dit "CM1". Ce n'est
pas un motif de refus de l'accueil.

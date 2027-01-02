# P1704 - Sept paquets modifiés après leur premier verdict sans nouvelle relecture

- Statut : ouvert
- Trouvé par `yanis-qa`, fiche ouverte par `sofia-sm`, le 2027-01-02, au sprint 8
- Propriétaire : `relecteur-pedagogique`

## Symptôme

`cp-alphabet-ranger`, `cp-accents-classer`, `cp-types-phrases-classer`, `cp-genre-classer`,
`cm1-mots-disciplines-choix`, `cm1-formation-mots-associer` et `cm1-fractions-sommes-relier` ont un YAML changé après leur
premier verdict, jugé par `nadia-prof` seule.

## Preuve

`s08.md`, « Tests d'acceptation », ligne K-4.

## Cause

L'ordre de lancement ne prévoit pas de relecture après un refus ou une réserve.

## Correction

À faire : relecture des textes des sept paquets.

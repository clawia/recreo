# P1505 - Des tests figent un compte que chaque paquet neuf change
- Statut : ouvert
- Trouvé par `sofia-sm`, le 2027-01-02, à la clôture du sprint 7
- Propriétaire : `theo-archi`

## Symptôme

Un paquet neuf fait échouer un test absent des tests ciblés.

## Preuve

`P1420`, `P1433` (run 53219532238 rouge), `P1440`, `P1453`.

## Cause

Des comptes de niveaux et de jeux sont écrits en dur dans `AccueilTest`, `AcceptationTest` et `TexteATrouTest`.

## Correction

À faire : action A2 de `sprints/s07.md`.

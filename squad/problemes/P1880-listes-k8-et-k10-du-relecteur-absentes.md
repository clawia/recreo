# P1880 - Listes K-8 et K-10 du relecteur absentes au sprint 10
- Statut : ouvert
- Trouvé par `yanis-qa`, le 2027-01-02, au sprint 10 (tests d'acceptation)
- Propriétaire : `relecteur-pedagogique`

## Symptôme

K-8 et K-10 demandent une « liste des écarts, ou aucun ». Elle manque pour S10-1, S10-3 et S10-4 (K-10) et pour
ces mêmes lots (K-8). Même manque qu'en `P1780`.

## Preuve

`grep -rn "K-10\|K-8" squad/problemes/P18*` : seul `P1821` (S10-2) donne « K-10 : aucun écart ».

## Cause

Non établie.

## Correction

À faire : la liste pour les lots sans.

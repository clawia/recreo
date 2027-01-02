# P1880 - Listes K-8 et K-10 du relecteur absentes au sprint 10
- Statut : résolu
- Trouvé par `yanis-qa`, le 2027-01-02, au sprint 10 (tests d'acceptation)
- Propriétaire : `relecteur-pedagogique`

## Symptôme

K-8 et K-10 demandent une « liste des écarts, ou aucun ». K-8 manque pour les quatre lots, K-10 pour S10-1,
S10-3 et S10-4. Même manque qu'en `P1780`.

## Preuve

`grep -rn "K-10\|K-8" squad/problemes/P18*` : seul `P1821` (S10-2) donne « K-10 : aucun écart ».

## Cause

Non établie.

## Correction

`relecteur-pedagogique`, le 2027-01-02, sur les 28 YAML à `354f03c1` :

| Lot | K-8 | K-10 |
|---|---|---|
| S10-1 | aucun | aucun |
| S10-2 | aucun | aucun (`P1821`) |
| S10-3 | aucun | aucun |
| S10-4 | aucun | aucun |

K-8 porte sur les énoncés et les supports, pas sur les indices ni les explications. Les tableaux de
`cp-qlm-calendrier-choix` ne comptent pas comme des dessins (`criteres-prealables.md`).

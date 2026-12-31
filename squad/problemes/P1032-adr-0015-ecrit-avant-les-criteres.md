# P1032 - ADR-0015 s'écarte des critères écrits en même temps que lui

- Statut : résolu, le 2026-12-31
- Trouvé par l'agent principal et `theo-archi`, le 2026-12-31, au sprint 4
- Propriétaire : `theo-archi`

## Symptôme

| Critère | `ADR-0015` |
|---|---|
| M7l, indice calculé depuis la dernière réponse | texte fixe de l'item |
| M7i, trois nombres écrits au plus | aucun maximum |
| M7m, nombre écrit sous sa graduation à la fin | la graduation ne porte que son repère |
| M7n, une flèche déplace d'une graduation | boutons radio seuls : la première flèche va à la deuxième graduation, et la flèche droite au dernier bout revient au premier |
| M7q, droites de 0 à 1, 3 dénominateurs, un tiers de questions | aucun refus, et un exemple de 0 à 2 |
| A5, une image fausse à la même première lettre | aucun refus |
| A8, aucun nom écrit avant la fin | l'indice n'est pas contrôlé |
| A9, mot absent au pluriel et du catalogue | seuls les autres jeux sont cités, et l'exemple est « lapin », écarté |
| A6 et M7k, visibles sans défiler | aucune règle exécutable |
| M8f et AN2, `lang="en"` et traductions | rien |
| PO6, scène visible pendant la pose | « sans changement de code », alors que `ControleDesItemsTest.exempte` écarte tout plateau illustré |

## Preuve

`d40b06ba` (ADR) à 12:44 et `e62ba808` (critères) à 12:45. M7n : essai jetable dans Chromium, 11 boutons radio.

## Cause

L'ADR et les critères sont tous deux à l'étape 2 de `s04.md`, sans relecture de l'un par l'autre avant le commit.

## Correction

`ADR-0016` remplace `ADR-0015`. Son code reste à écrire (S4-0, S4-1, S4-3).

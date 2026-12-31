# P1042 - L'indice de la droite ne dit pas de quelle croix il part

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2026-12-31, au sprint 4
- Propriétaire : `lea-dev`, en S4-1

## Symptôme

À la deuxième erreur, deux croix identiques sont affichées. « Le nombre à placer est plus à droite. » part de la dernière, sans le dire.

## Preuve

Lecture d'`ADR-0016` (indice calculé depuis la dernière erreur) et de la proposition (croix toutes pareilles). Exemple : 5 à placer, 8 puis 3 essayés.

## Cause

La dernière réponse n'a pas de marque à elle.

## Correction

`conformite/design-s04.md`, U4 : dernière croix entourée et phrase « Pars de la croix entourée. » Le texte de l'indice ne change pas. Pas encore codée.

# P1410 - Un script en heredoc refusé, commande trop longue

- Statut : résolu
- Trouvé par `marc-dev`, le 2027-01-01, sprint 7
- Propriétaire : `marc-dev`

## Symptôme

Un script d'édition passé en heredoc n'a pas été exécuté.

## Preuve

Message de l'outil Bash : « it is too long to hand to the shell on Windows in one piece ».

## Cause

La règle de `CLAUDE.md`, « Shell sous Windows » (au-delà d'une cinquantaine de lignes, pas de heredoc), n'a pas été
suivie.

## Correction

Script écrit avec l'outil Write hors du dépôt, puis exécuté.

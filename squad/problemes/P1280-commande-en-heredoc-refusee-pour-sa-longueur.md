# P1280 - Commande en heredoc refusée pour sa longueur

- Statut : résolu
- Trouvé par `marc-dev`, 2027-01-01, sprint 6 (S6-9)
- Propriétaire : `marc-dev`

## Symptôme

Le shell refuse de lancer une commande qui écrit un script de modification par heredoc.

## Preuve

Message de l'outil : « it is too long to hand to the shell on Windows in one piece ». Rien n'a été exécuté.

## Cause

Règle de `CLAUDE.md`, « Shell sous Windows », non appliquée.

## Correction

Script écrit avec l'outil Write hors du dépôt, puis exécuté.

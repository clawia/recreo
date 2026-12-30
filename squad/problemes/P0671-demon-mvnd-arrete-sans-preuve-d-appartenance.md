# P0671 - Un démon mvnd a été arrêté sans preuve qu'il venait du build de l'agent

- Statut : résolu
- Trouvé par le fil principal, le 2026-12-29, sprint s02
- Propriétaire : `sofia-sm`

## Symptôme

À la reprise de S2-2, `lea-dev` a arrêté deux processus Java, 1992 et 31032. Le premier était son build de test bloqué.
Le second était un démon `mvnd` d'une installation hors du dépôt, qui pouvait servir à un autre travail du poste.

## Preuve

Journal de `lea-dev`, session `8752b195-9259-42ee-85d0-eb27f06884f7`, 2026-12-29 à 21:15 UTC :
`Stop-Process -Id 1992,31032 -Force`. Le fil principal l'a signalé à l'utilisatrice à 21:41 UTC.

## Cause

L'arrêt s'est fait par PID sans établir que le processus 31032 appartenait au worktree de l'agent.

## Correction

La règle « n'arrêter qu'un processus dont la ligne de commande contient son worktree » est dans les points de
vigilance de `s03.md`, et passe dans les consignes de lancement des agents qui exécutent des processus.

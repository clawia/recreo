# P1081 - Jar arrêté alors que sa ligne de commande ne contenait pas le worktree

- Statut : résolu
- Trouvé par `marc-dev`, le 2026-12-31, au sprint s04
- Propriétaire : `marc-dev`

## Symptôme

La consigne du sprint n'autorise l'arrêt que d'un processus dont la ligne de commande contient le worktree. Deux jars
lancés pour une mesure ont été arrêtés sur un autre filtre.

## Preuve

Lancement : `java -jar bootstrap/target/recreo.jar --server.port=18741`, chemin relatif. Arrêt par PID (33556, puis
20716), filtré sur `server.port=18741`.

## Cause

Jar lancé par un chemin relatif.

## Correction

Les deux processus arrêtés étaient ceux que `marc-dev` venait de lancer, seuls à porter ce port. Lancer un jar par son
chemin absolu dans le worktree.

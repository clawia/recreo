# P1800 - Un `cat` sans entrée a bloqué une commande du planning

- Statut : résolu
- Trouvé par `camille-po`, le 2027-01-02, sprint 10
- Propriétaire : `camille-po`

## Symptôme

Une commande de lecture a dépassé 120 s et est passée en tâche de fond.

## Preuve

La commande contenait `cat > /dev/null` sans entrée ; sa sortie porte « Terminated cat > /dev/null » après l'arrêt du
processus.

## Cause

`cat` attendait l'entrée standard.

## Correction

Processus arrêté par son PID. La ligne n'avait pas d'usage.

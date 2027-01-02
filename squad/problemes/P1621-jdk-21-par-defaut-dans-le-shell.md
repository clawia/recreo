# P1621 - Le shell d'un agent démarre sur un JDK 21

- Statut : résolu
- Trouvé par `marc-dev`, le 2027-01-02, sprint 8 (S8-3)
- Propriétaire : `sofia-sm`

## Symptôme

Un premier run de test ciblé part avec un autre JDK que le 25 du projet.

## Preuve

`java -version` répond `21.0.12.1`.

## Cause

`JAVA_HOME` et `PATH` du poste désignent un JDK 21.

## Correction

Définir `JAVA_HOME` et `PATH` sur le JDK 25 dans la commande qui lance Maven. La consigne de lancement de S8-3 le disait.

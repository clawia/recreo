# P1460 - Le jar ne démarre pas avec le `java` du poste

- Statut : résolu
- Trouvé par `nadia-prof`, le 2027-01-01, sprint 7 (S7-8), en lançant le jar pour jouer
- Propriétaire : `sofia-sm`

## Symptôme

`java -jar bootstrap/target/recreo.jar` s'arrête au démarrage, alors que `mvn package` a réussi.

## Preuve

`UnsupportedClassVersionError` : classes en version 69.0, `java` du poste limité à 65.0. `java -version` rend 21.0.12.1.

## Cause

Le projet est compilé pour Java 25. Le `java` par défaut du poste est un Java 21.

## Correction

Le jar est lancé avec le `java` d'un JDK 25, par son chemin complet. Aucun fichier du dépôt ne change.

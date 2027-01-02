# P1822 - Le jar ne démarre pas avec le `java` du poste

- Statut : résolu
- Trouvé par, le, dans quel sprint : `nadia-prof`, 2027-01-02, sprint 10
- Propriétaire : `nadia-prof`

## Symptôme

Une première série de parties est perdue : aucun serveur n'écoute.

## Preuve

`UnsupportedClassVersionError [...] class file version 69.0, this version of the Java Runtime only recognizes [...] up to 65.0`.

## Cause

Le `java` du PATH est un JDK 21. Maven compile en 25 par `toolchains.xml`, le lancement du jar ne le lit pas.

## Correction

Lancer le jar avec le `java` du JDK 25 déclaré dans `~/.m2/toolchains.xml`, et vérifier le port avant de jouer.

# DEC-0004 - Les dépendances locales passent par le miroir vérifié du poste

- **Type** : décision technique de l'utilisatrice
- **Date** : 2026-12-28
- **Auteur** : l'utilisatrice ; rédigé par l'agent principal
- **Statut** : Acceptée

## Décision

Sur le poste, Maven garde le miroir configuré dans `~/.m2/settings.xml`, parce que les paquets y sont
vérifiés. Le dépôt ne contient ni réglage de miroir, ni son adresse, et aucun agent ne le contourne.

## Conséquence

La CI GitHub n'a pas accès à ce miroir et télécharge depuis Maven Central. Une version absente du miroir
ne se compile pas sur le poste : c'est un problème à tracer, pas à contourner.

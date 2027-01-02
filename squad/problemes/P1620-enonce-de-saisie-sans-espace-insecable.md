# P1620 - Un énoncé de saisie peut laisser son « ? » seul en début de ligne

- Statut : résolu
- Trouvé par `marc-dev`, le 2027-01-02, sprint 8 (S8-3)
- Propriétaire : `marc-dev`

## Symptôme

`ControleDesItemsTest` relève « signe seul en début de ligne » sur `cp-suites-nombres-saisie` (27 défauts).

## Preuve

`TypeDePaquet.questions` applique `insecable` à l'énoncé d'un choix, `TypeDePaquet.saisies` ne l'applique pas.

## Cause

L'espace devant « ? » d'un énoncé de saisie s'écrit insécable dans le YAML, comme dans `cp-complements-10-saisie`. Les deux
paquets neufs avaient une espace ordinaire. Ils avaient aussi omis la clé `formesAcceptees`, exigée même vide.

## Correction

Espaces insécables et `formesAcceptees: []` dans `cp-suites-nombres-saisie` et `cp-sommes-saisie`. Le code n'est pas
changé.

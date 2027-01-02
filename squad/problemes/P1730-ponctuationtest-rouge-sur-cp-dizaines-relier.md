# P1730 - PonctuationTest rouge sur `cp-dizaines-relier`

- Statut : ouvert
- Trouvé par `lea-dev`, le 2027-01-02, sprint 9 (S9-3)
- Propriétaire : `marc-dev`

## Symptôme

`PonctuationTest.lesConsignesEtLesPlateauxNOntQueDesEspacesInsecables` échoue sur un paquet de S8-3, depuis la base
`bdb3edb0` de la branche.

## Preuve

Tests ciblés de S9-3 : `expected: <[]> but was: <[cp-dizaines-relier.plateaux.indice : Ajoute ou retire des dizaines
entières : les unités ne bougent pas.]>`. Le fichier n'est pas modifié par la branche `s09-cm1-francais`, et il est le
même sur `round-three` à `b3dd5c38`.

## Cause

L'indice a une espace sécable devant le deux-points.

## Correction

Aucune ici : le paquet n'est pas de S9-3. Rendre l'espace insécable dans
`adapters/adapter-content/src/main/resources/contenu/cp-dizaines-relier.yaml`.

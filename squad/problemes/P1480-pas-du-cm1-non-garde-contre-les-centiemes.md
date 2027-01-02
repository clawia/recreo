# P1480 - Aucun test ne refuse un pas de 0,01 au CM1

- Statut : résolu
- Trouvé par `yanis-qa`, le 2027-01-02, sprint 7, en cassant la borne du CM1 après S7-3
- Propriétaire : `yanis-qa`

## Symptôme

La condition du pas au CM1 (`Paquet`) élargie à 0,01 laisse `CatalogueYamlTest` vert.

## Preuve

Avant correction : 255 tests, 0 échec avec la condition élargie.

## Cause

Le seul pas à virgule refusé au CM1 par les tests était 0,2.

## Correction

Une ligne de plus dans `lesDroitesSontBornees` : un pas de 0,01 est refusé au CM1. Avec la condition élargie,
`CatalogueYamlTest` a 1 échec ; sans elle, 256 tests verts.

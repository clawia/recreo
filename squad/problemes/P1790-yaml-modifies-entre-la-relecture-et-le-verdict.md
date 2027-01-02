# P1790 - Deux paquets modifiés après la relecture de P1704 sans nouveau passage

- Statut : ouvert
- Trouvé par `sofia-sm`, le 2027-01-02, à la clôture du sprint 9
- Propriétaire : `relecteur-pedagogique`

## Symptôme

`cp-accents-classer` et `cp-genre-classer` ont des indices modifiés par `nadia-prof` et validés par elle, sans commit
`[REL]` entre la correction et le verdict (action A4 du sprint 8).

## Preuve

`a754e8f2` (`[NAD]`) suit `42941963` (`[REL]`) et change les deux YAML. Aucun commit `[REL]` après lui sur
`round-three` (`3430490e`).

## Cause

La correction et le verdict sont dans le même commit de `nadia-prof`.

## Correction

Relire les deux indices au sprint 10.

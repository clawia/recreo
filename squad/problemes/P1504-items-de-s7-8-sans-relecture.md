# P1504 - Les items remplacés par S7-8 ne sont pas relus
- Statut : résolu
- Trouvé par `sofia-sm`, le 2027-01-02, à la clôture du sprint 7
- Propriétaire : `sofia-sm`

## Symptôme

L'étape 4 du process manque pour S7-8.

## Preuve

`git log 942fe4a6..1c75a674` : les commits `[REL]` portent sur S7-1 (`d776e99e`) et S7-4 à S7-7 (`P1421`, `P1431`,
`P1441`, `P1451`), aucun sur S7-8.

## Cause

La ligne « Par story » de l'ordre de lancement n'a pas été appliquée à S7-8. Ses textes venaient des critères de
`nadia-prof`.

## Correction

Au sprint 8, relecture par `relecteur-pedagogique` des items changés par `c06df2dc`.

Relecture faite le 2027-01-02 sur les quatre YAML de `c06df2dc` (orthographe, accents, ponctuation, clarté, espaces
insécables dans les lignes ajoutées) : aucun écart.

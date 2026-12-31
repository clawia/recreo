# P0901 - La mise en veille du poste a figé les agents

- Statut : résolu
- Trouvé par l'agent principal, le 2026-12-30, sprint s03
- Propriétaire : l'utilisatrice, routage par `sofia-sm`

## Symptôme

Le 2026-12-30, de 14:05 à 17:38, aucun agent n'a avancé.

## Preuve

Journal de la session `8752b195-9259-42ee-85d0-eb27f06884f7` et de ses agents : aucune entrée entre
2026-12-30T13:05:50Z et 16:38:51Z.

## Cause

Mise en veille du poste.

## Correction

Le 2026-12-31, l'utilisatrice a répondu que la veille est réglée. `powercfg` relu : secteur jamais, batterie 4 h. Le
poste doit rester branché pendant un sprint.

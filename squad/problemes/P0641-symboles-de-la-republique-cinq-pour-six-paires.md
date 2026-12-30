# P0641 - Cinq symboles pour un memory de CM1 qui demande six paires

- Statut : résolu
- Trouvé par `marc-dev`, le 2026-12-30, sprint s02
- Propriétaire : `camille-po`, routage par `sofia-sm`

## Symptôme

`cm1-emc-symboles-memory` (`backlog.md`, S2-5) n'est pas écrit.

## Preuve

- M3a et `Paquet` : 6 à 8 paires au CM1.
- `EMC-CM1-05` et `cm1-emc-symboles` portent 5 symboles : drapeau, devise, Marianne, hymne, fête nationale.

## Cause

Une sixième paire sur un symbole déjà présent donne deux cartes liées par le sens sans être une paire ("la
Marseillaise" avec "un chant" puis avec "l'hymne national" : "un chant" et "l'hymne national" vont ensemble), faute de
contenu selon M3e et `ADR-0008`.

## Correction

Décision de `camille-po` le 2026-12-30 : `cm1-emc-symboles-memory` est abandonné et remplacé par
`cm1-antonymes-memory` (`FRA-CM1-11`, source `cm1-antonymes`, `backlog.md`, S2-5). Une paire tirée de `EMC-CM1-06`
mêlerait deux lignes sur un plateau et changerait l'énoncé du paquet.

Paquet écrit (`ee3db30e`), verdict VALIDE (`squad/conformite/cm1-antonymes-memory.md`) et entré au catalogue.
`EMC-CM1-05` reste couverte par `cm1-emc-symboles`.

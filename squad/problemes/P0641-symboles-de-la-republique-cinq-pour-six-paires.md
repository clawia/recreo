# P0641 - Cinq symboles pour un memory de CM1 qui demande six paires

- Statut : ouvert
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

À décider par `camille-po` :

1. Remplacer le paquet par un memory d'une autre source validée de CM1.
2. Ajouter une sixième paire hors des symboles, prise dans `cm1-emc-principes-republique` (`EMC-CM1-06`), et changer
   l'énoncé du paquet.

Sans l'un des deux, le CM1 a 2 memory sur les 3 demandés.

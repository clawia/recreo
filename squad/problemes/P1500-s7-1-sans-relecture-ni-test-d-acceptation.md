# P1500 - S7-1 livrée sans relecture ni test d'acceptation

- Statut : ouvert
- Trouvé par `sofia-sm`, le 2027-01-01, au planning du sprint 7
- Propriétaire : `sofia-sm`

## Symptôme

S7-1 est déclarée livrée sans l'étape 4 du process. Sa table de critères, dans `programme/backlog.md`, ne nomme ni
l'agent ni la sortie attendue de chaque vérification.

## Preuve

`git log 297d96c6..HEAD` : les commits de S7-1 sont `[NAD]`, `[MARC]` et `[CAM]`, aucun `[REL]` ni `[YAN]`.

## Cause

S7-1 a été lancée après la clôture du sprint 6, hors d'un ordre de lancement.

## Correction

Relecture des six items et tests d'acceptation en vague 5 de `sprints/s07.md`.

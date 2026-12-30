# P0644 - Espace ordinaire avant les deux points d'une consigne de memory

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s02
- Propriétaire : `marc-dev`, routage par `sofia-sm`

## Symptôme

Le ":" de "Retrouve le même mot : un seul et plusieurs." peut commencer une ligne. Cela n'arrive à aucune des trois
fenêtres.

## Preuve

`catalogue.yaml`, `memory-pluriel-cp`, à `8bab0018` : espace ordinaire avant ":". C'est le seul cas parmi les consignes et les
paquets à associer et de memory.

## Cause

Texte entré au catalogue après la correction de `P0613`, qui ne visait que les jeux à associer. Aucun test ne surveille la
règle.

## Correction

Une espace insécable avant ":". `PonctuationTest` (adapter-content) refuse une espace ordinaire avant ": ; ! ? »" et après
"«" dans les consignes et les paquets des jeux à associer et de memory.

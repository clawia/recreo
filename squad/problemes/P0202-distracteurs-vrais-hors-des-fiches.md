# P0202 - Deux distracteurs vrais que les fiches de round-two ne signalent pas

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-28, sprint s01
- Propriétaire : `marc-dev`, dans S1-4

## Symptôme

Un enfant qui choisit une proposition vraie s'entend répondre qu'il se trompe.

## Preuve

YAML de `round-two` à `69d13a14` :

1. `cp-qlm-objets-numeriques`, item 11, pourquoi ne pas mouiller un téléphone : « parce qu'il sonne moins fort
   après ». L'eau dans le haut-parleur peut étouffer le son. `NUQ-CP-R1` ne signale que l'autre distracteur.
2. `cp-eps-corps-effort`, item 18, pourquoi s'échauffer : « pour aller plus vite dès le départ ».
   L'échauffement prépare aussi à mieux partir. Aucune réserve ne le signale : c'est la réserve neuve `EFF-R8`.

## Cause

Mes audits de `round-two` ont manqué ces deux distracteurs. Je les ai vus en relisant les paquets à corriger
pour R6. Les autres paquets n'ont pas été relus pour ce défaut.

## Correction

Reprendre les textes du tableau « Textes corrigés avant de servir » de
`squad/conformite/criteres-prealables.md`, qui dit aussi quand les réserves sont levées.

Fait à l'import (commit `56367e68`) : les deux listes `distracteurs` sont celles du tableau, et
`comparer-contenu.py` compare 113 paquets avec 64 corrections admises et 0 écart.

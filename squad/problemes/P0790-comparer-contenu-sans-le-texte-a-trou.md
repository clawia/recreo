# P0790 - comparer-contenu.py n'admet pas le passage des 7 paquets au texte a trou

- Statut : résolu
- Trouvé par `marc-dev`, le 2026-12-30, sprint 3
- Propriétaire : `marc-dev`

## Symptôme

S3-0 est fusionnée, mais l'outil n'attend que `choix` pour les paquets à choix : S3-3 aurait été refusée par
la CI.

## Preuve

`squad/outils/marc-dev/comparer-contenu.py` au commit `541c7f19`, fonction `ecarts_catalogue` : `"mecanique": "choix"`
pour tout paquet à choix. `ADR-0011`, « Règles exécutables », attend `comparer-contenu-test.py` à S3-0.

## Cause

La tâche « S3-0, `comparer-contenu.py` et son test » de `s03.md` n'a pas été réalisée avant la fusion.

## Correction

S3-3 : `A_TROU` liste les 7 paquets, attendus en `texte-a-trou`. Un test refuse un huitième.

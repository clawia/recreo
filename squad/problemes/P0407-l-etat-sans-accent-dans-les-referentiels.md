# P0407 - Des référentiels écrivent "en l'etat" sans accent

- Statut : résolu
- Trouvé par `camille-po`, le 2026-12-29, sprint s01
- Propriétaire : `camille-po`

## Symptôme

La mention `non couvrable en l'etat` s'écrit sans accent dans plusieurs référentiels. `610ce06f` n'a corrigé que
celui de musique CP.

## Preuve

`git grep -c "en l'etat" -- squad/programme`, après fusion de `610ce06f` : 9 fichiers, 66 lignes, dont
`education-musicale/competences-cm1.md` (12).

## Cause

Je ne sais pas.

## Correction

Mention accentuée dans les référentiels de `squad/programme`. `git grep "en l'etat" -- "squad/programme/*/competences-*.md"`
ne rend plus rien. `totaux-couverture.py` ne lit pas cette mention dans les référentiels ; relancé, sans erreur.

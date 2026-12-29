# P0407 - Des référentiels écrivent "en l'etat" sans accent

- Statut : ouvert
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

À faire par `camille-po`, avec `totaux-couverture.py` relancé si la mention est lue par un outil.

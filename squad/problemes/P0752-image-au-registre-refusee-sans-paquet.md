# P0752 - `comparer-contenu.py` refusait une image au registre avant son paquet

- Statut : résolu
- Trouvé par `marc-dev`, le 2026-12-30, sprint s03
- Propriétaire : `marc-dev`

## Symptôme

S3-7 inscrit les images avant l'écriture des plateaux (H12). La comparaison R1, lancée par la CI, refusait toute image
neuve qu'aucun paquet neuf validé ne nomme.

## Preuve

`ecarts_images` avant correction : seule la liste des images nommées par un paquet neuf admettait un fichier absent de
`round-two`.

## Cause

L'outil ne lisait pas le registre des droits.

## Correction

Une image neuve de `static/oeuvres/` inscrite à `oeuvres-domaine-public.yaml` est admise. Test dans
`comparer-contenu-test.py`.

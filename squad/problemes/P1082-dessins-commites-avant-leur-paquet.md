# P1082 - Les dessins commités avant leur paquet font échouer comparer-contenu.py

- Statut : ouvert
- Trouvé le 2026-12-31, au sprint s04, en S4-3
- Propriétaire : `marc-dev`

## Symptôme

`comparer-contenu.py` échoue sur la branche `s04-contenus-images` : « image neuve qu'aucun paquet neuf valide ne nomme »,
pour les 26 images `lecture-*.svg` et les 4 scènes `position-*.svg`.

## Cause

A7 et PO6 : `nadia-prof` voit les dessins avant l'écriture du YAML. Les paquets qui les nomment n'existent pas encore.

## Correction

Aucune. Attendue avec les paquets validés. Ne pas fusionner la branche dans `round-three` avant.

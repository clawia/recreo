# P0840 - Puzzle des instruments : pas d'image, le mot vient de la voix de l'adulte

- Statut : résolu
- Trouvé par `marc-dev`, le 2026-12-30, sprint s03 (S3-5)
- Propriétaire : `nadia-prof`

## Symptôme

`cp-musique-instruments-puzzle` donne le mot par `texteAVoixHaute`. La source `cp-musique-instruments` écarte tout
`texteAVoixHaute`.

## Preuve

- En-tête de `contenu/cp-musique-instruments.yaml`, MUS-2 : « aucun texte ne contient "adulte" ni "fredonn", ni aucun
  texteAVoixHaute ».
- M4a : le mot est donné par une image ou par la voix de l'adulte. `static/illustrations/` n'a aucune image d'instrument.
- `squad/programme/education-musicale/competences-cp.md`, MUS-2 : la prémisse de l'adulte couvre la lecture d'un texte,
  pas la production d'une hauteur ni d'une pulsation.

## Cause

La clause de l'en-tête est plus stricte que MUS-2 du référentiel. Le puzzle demande un mot donné sans l'écrire.

## Correction

Tranché par `nadia-prof` le 2026-12-30 : l'adulte peut dire le nom de l'instrument, aucune image n'est nécessaire. Motif
dans `squad/conformite/cp-musique-instruments-puzzle.md`. Le paquet est refusé pour d'autres motifs, suivis dans `P0842`.

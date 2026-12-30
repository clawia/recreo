# P0842 - Huit des dix paquets de puzzle ont un texte à corriger

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s03 (S3-5)
- Propriétaire : `marc-dev`

## Symptôme

- Refusés : `cp-musique-instruments-puzzle`, `cp-qlm-corps-puzzle`, `cm1-geographie-puzzle`.
- Validés sous réserve : `cp-digraphes-puzzle`, `cp-figures-puzzle`, `cp-mot-dicte-puzzle`, `cm1-emc-principes-puzzle`,
  `cm1-sciences-phenomenes-puzzle`.

## Preuve

La fiche de chaque paquet dans `squad/conformite/`, sur le texte de `d3c8db7b`.

## Cause

Deux paquets de CP dictent un mot sans faire travailler leur ligne. Les autres défauts sont dans ce qui a été écrit pour
le puzzle : indices, découpage des tuiles, définitions réécrites, titres et consignes.

## Correction

Recopier les textes acceptés d'avance dans les fiches. `nadia-prof` relit ensuite les seuls plateaux changés (R2, R8).

Textes recopiés par `marc-dev` le 2026-12-30, avec des espaces insécables. Titres et consignes sont dans l'en-tête des
paquets jusqu'à leur entrée au catalogue.

Relus par `nadia-prof` le 2026-12-30 : sept paquets sur `1345b5e8`, puis le plateau « trompette » de
`cp-musique-instruments-puzzle` sur `a0befb1f` (`MUP-R1`). Les huit paquets sont VALIDE.

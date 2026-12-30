# P0801 - Sept des 15 paquets de S3-4 et S3-7 ont un texte à corriger

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s03
- Propriétaire : `marc-dev`

## Symptôme

- Refusés : `cp-qlm-cycle-de-vie-glisser`, `cm1-phrase-ponctuee-glisser`, `cm1-sciences-developpement-glisser`,
  `cm1-sciences-chaine-glisser`.
- Validés sous réserve, à corriger avant le catalogue : `cm1-periodes-glisser`, `cm1-faits-dates-glisser`,
  `cm1-hda-epoques-civilisations-associer`.

## Preuve

La fiche de chaque paquet dans `squad/conformite/`, sections « Motif », « Réserves » et « Faits ».

## Cause

Des faits ajoutés sans source, et des plateaux où un autre ordre est juste, ce qu'aucun test ne voit (`ADR-0013`).

## Correction

Recopier les textes acceptés d'avance dans les fiches. `nadia-prof` relit ensuite les seuls plateaux changés (R2, R8).

Textes recopiés par `marc-dev` le 2026-12-30 dans les sept paquets. Relecture à faire.

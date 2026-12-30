# P0801 - Sept des 15 paquets de S3-4 et S3-7 ont un texte à corriger

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s03
- Propriétaire : `marc-dev`

## Symptôme

- Refusés au premier verdict : `cp-qlm-cycle-de-vie-glisser`, `cm1-phrase-ponctuee-glisser`, `cm1-sciences-developpement-glisser`,
  `cm1-sciences-chaine-glisser`.
- Validés sous réserve au premier verdict : `cm1-periodes-glisser`, `cm1-faits-dates-glisser`,
  `cm1-hda-epoques-civilisations-associer`.

## Preuve

La fiche de chaque paquet dans `squad/conformite/`, à `2e516ffa` pour le premier verdict.

## Cause

Des faits ajoutés sans source, et des plateaux où un autre ordre est juste, ce qu'aucun test ne voit (`ADR-0013`).

## Correction

`marc-dev` a recopié les textes acceptés d'avance dans les sept paquets (`4b3ad2fd`). `nadia-prof` a relu les seuls
plateaux changés (R2, R8) le 2026-12-30 : textes identiques, les sept paquets sont VALIDE. Verdicts dans les fiches.

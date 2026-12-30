# P0841 - Un long mot déborde de l'énoncé du puzzle en paysage

- Statut : ouvert
- Trouvé par `marc-dev`, le 2026-12-30, sprint s03 (S3-5)
- Propriétaire : `lea-dev`

## Symptôme

En 1024 x 640, une définition qui contient « traditionnellement » sort de son bloc, dans la colonne de gauche du puzzle.

## Preuve

`ControleDesItemsTest.aucunItemNEstCoupeNiSuperpose`, packs de S3-5 ajoutés au catalogue le temps du run :
`cm1-geographie-puzzle plateau-1 1024 AVANT : texte sorti de son bloc : p.enonce enonce--longue`, et six autres états
du même plateau.

## Cause

Non vérifiée. Hypothèse : la colonne de l'énoncé est plus étroite que le mot à 24 px.

## Correction

La définition de `cm1-geographie-puzzle` ne contient plus ce mot : texte de la fiche de `nadia-prof`. La mise en page n'est pas
changée.

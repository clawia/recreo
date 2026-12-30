# P0841 - Un long mot déborde de l'énoncé du puzzle en paysage

- Statut : résolu
- Trouvé par `marc-dev`, le 2026-12-30, sprint s03 (S3-5)
- Propriétaire : `lea-dev`

## Symptôme

En 1024 x 640, une définition qui contient « traditionnellement » sort de son bloc, dans la colonne de gauche du puzzle.

## Preuve

`ControleDesItemsTest.aucunItemNEstCoupeNiSuperpose`, packs de S3-5 ajoutés au catalogue le temps du run :
`cm1-geographie-puzzle plateau-1 1024 AVANT : texte sorti de son bloc : p.enonce enonce--longue`, et six autres états
du même plateau.

## Cause

En 1024 x 640, la colonne de l'énoncé du puzzle faisait 240 px, soit 216 px de texte. « traditionnellement » mesure
256 px à 28 px en Andika gras.

## Correction

La colonne fait 300 px (`recreo.css`, `.suite--mot` en paysage), soit 276 px de texte. Cas fautif :
`ControleDesItemsTest.leControleVoitUneColonneDEnonceTropEtroite`, avec le mot dans `cm1-mot-long-fictif`. Un mot de plus de
276 px déborde encore (« anticonstitutionnellement » : 353 px) ; aucun paquet n'en a.

# P0773 - Une place refusée et occupée ne porte aucune marque

- Statut : résolu
- Trouvé par `lea-dev`, le 2026-12-30, au sprint 3 (S3-1)
- Propriétaire : `lea-dev`

## Symptôme

Une tuile est choisie, et une place qui lui est refusée porte une autre tuile : rien ne la marque (G6).

## Preuve

`recreo.css` : la croix est dans le bouton de la place, caché dès qu'une tuile l'occupe.

## Cause

La marque était portée par la place vide seule.

## Correction

Un cadre en pointillés autour de la place, vérifié par
`GlisserDeposerTest.apresUneErreurLesJustesRestentEtLaPlaceRefuseeEstInactive`.

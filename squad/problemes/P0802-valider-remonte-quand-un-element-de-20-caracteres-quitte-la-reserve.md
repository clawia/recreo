# P0802 - « Valider » remonte de 21 px quand un élément de 20 caractères quitte la réserve

- Statut : ouvert
- Trouvé par `marc-dev`, le 2026-12-30, sprint s03
- Propriétaire : `lea-dev`, l'écran du glisser-déposer étant à elle (S3-1)

## Symptôme

En 640 x 1024, « Valider » monte à la pose d'un élément (G8). Les places ne bougent pas.

## Preuve

`ControleDesItemsTest.lesPlacesDUneSuiteOntLaMemeTailleEtLePlateauVideTient` : « le plateau bouge a la pose ». Positions de
« Valider » mesurées avec Playwright :

| Paquet, plateau (rang dans le YAML) | Plateau vide | Après la pose de | « Valider » |
|---|---|---|---|
| `cm1-periodes-glisser`, 1 | y = 743 | « époque contemporaine » | y = 722 |
| `cm1-faits-dates-glisser`, 1 | y = 608 | « Charlemagne empereur » | y = 587 |
| `cm1-faits-dates-glisser`, 2 | y = 608 | « Charlemagne empereur » | y = 587 |

Les deux éléments font 20 caractères. Les fenêtres 744 x 1133 et 1024 x 640 passent.

## Cause

Pas établie. Les trois sauts suivent le départ d'un élément de 20 caractères de la réserve ; une hauteur de rangée qui
dépend de lui (texte ou marque sur une ligne de plus) l'expliquerait, sans que je l'aie mesurée.

## Correction

À faire dans l'écran. Les textes sont validés et le contrôle ne change pas.

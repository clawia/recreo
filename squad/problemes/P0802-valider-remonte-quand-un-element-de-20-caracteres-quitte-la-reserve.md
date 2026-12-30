# P0802 - « Valider » remonte de 21 px quand un élément de 20 caractères quitte la réserve

- Statut : résolu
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

Mesurée en 640 x 1024 sur les trois plateaux, en colonne. Dans la réserve (deux colonnes de 304 px), « époque
contemporaine » et « Charlemagne empereur » passent sur deux lignes : texte de 56 px, rangée de 88 px au lieu de
66,8 px. Le gabarit, qui donne la taille commune, restait sur une ligne (`white-space: nowrap`) : seule la rangée de
l'élément grandissait, et elle perdait 21 px quand il la quittait.

## Correction

Le 2026-12-30, dans `recreo.css` : le gabarit de la réserve en colonne passe à la ligne comme l'élément
(`.suite--colonne .reserve .gabarit`). Toutes les rangées prennent la hauteur de la plus grande tuile. Textes et contrôle
inchangés. Cas fautif : `ControleDesItemsTest.leControleVoitUnGabaritDeReserveQuiNePassePasALaLigne`, avec un plateau
de `colonne-fictive`.

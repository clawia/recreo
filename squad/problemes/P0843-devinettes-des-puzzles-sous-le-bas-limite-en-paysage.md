# P0843 - Cinq plateaux à devinette dépassent le bas limite en paysage

- Statut : résolu
- Trouvé par `marc-dev`, le 2026-12-30, sprint s03 (S3-5)
- Propriétaire : `sofia-sm` : texte (`nadia-prof`) ou mise en page (`lea-dev`, `marc-dev`)

## Symptôme

En 1024 x 640, le plateau vide dépasse 551 px (G8, F1) avec les devinettes recopiées des fiches.

## Preuve

`mvn -B verify`, dix jeux ajoutés au catalogue le temps du run : 1131 tests, 1 échec,
`ControleDesItemsTest.lesPlacesDUneSuiteOntLaMemeTailleEtLePlateauVideTient`.

| Plateau | Hauteur |
|---|---|
| `cp-qlm-corps-puzzle`, genou | 613 px |
| `cp-musique-instruments-puzzle`, guitare, violon, flûte, trompette | 575 px |

## Cause

La colonne de 240 px faisait passer la devinette sur plus de lignes, au-dessus du bloc « Adulte » de 186 px.

## Correction

Mise en page changée, textes inchangés : la colonne de l'énoncé passe à 300 px en paysage, les places gardent 620 px (8
places de 70 px en prennent 616, M4c). Mesure sur les 46 plateaux des dix paquets en 1024 x 640 : 5 au-dessus de 551 px
avant (613 et 575), 0 après, le plus haut à 537 px. Cas fautif :
`ControleDesItemsTest.leControleVoitUneColonneDEnonceTropEtroite`, avec `cp-devinette-fictif`.

Le couple puzzle est à jouer sur cette mise en page (R14).

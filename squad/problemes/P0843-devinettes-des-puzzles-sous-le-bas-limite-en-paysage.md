# P0843 - Cinq plateaux à devinette dépassent le bas limite en paysage

- Statut : ouvert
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

Non vérifiée. Hypothèse : en paysage, `.suite--mot` donne 240 px à la colonne qui empile la devinette et le bloc « Adulte ».

## Correction

Aucune. Les textes sont ceux des fiches, mot pour mot. Deux voies : raccourcir les devinettes (`nadia-prof`), ou
changer la mise en page du puzzle, ce qui fait rejouer le couple (R14).

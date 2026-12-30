# P0844 - PuzzleTest a échoué deux fois, puis passé

- Statut : résolu
- Trouvé par `marc-dev`, le 2026-12-30, sprint s03 (S3-5)
- Propriétaire : `lea-dev`

## Symptôme

`PuzzleTest.laTroisiemeErreurRangeLeMotEtLaFinLeRelit` a échoué deux fois après la fusion de `round-three` dans
`s03-puzzles`. Le test a son propre catalogue : les paquets servis n'y entrent pas.

## Preuve

| Run | Sans `clean` | Résultat |
|---|---|---|
| `mvn -B verify` | oui | « Valider » reste inactif pendant 30 s (ligne 176) |
| `PuzzleTest` seul | oui | liste de fin vide au lieu de « chat » trois fois (ligne 186) |
| `PuzzleTest` seul sur `b6f006c9`, `4e14be62`, `71ca1587` | non | 7 tests sur 7 |
| `mvn -B clean verify` sur `71ca1587` | non | 1233 tests, 0 échec |

## Cause

`attendre()` patientait 550 ms fixes après un envoi. Le nouvel écran n'accepte les appuis que 500 ms après son
arrivée : au-delà d'environ 30 ms d'aller-retour, le geste suivant partait sur l'ancien écran ou était ignoré.

Reproduit en allongeant de 150 ms la minuterie de `recreo.js` : 22 échecs sur 38 dans `PuzzleTest`,
`GlisserDeposerTest` et `AssocierTest`, dont les lignes 176 de `PuzzleTest`.

## Correction

`attendre()` attend aussi `#ecran[data-pret]`, dans `PuzzleTest`, `GlisserDeposerTest`, `AssocierTest` et
`DenombrerTest`. Avec la minuterie allongée, 50 tests sur 50.

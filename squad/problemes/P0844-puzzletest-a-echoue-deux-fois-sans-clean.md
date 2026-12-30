# P0844 - PuzzleTest a échoué deux fois, puis passé

- Statut : ouvert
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

Non vérifiée. Hypothèses : classes compilées avant la fusion restées dans `target/`, ou attentes fixes de 550 ms trop
courtes quand le poste est chargé.

## Correction

Aucune.

# P1060 - QuestionAChoix garde un constructeur a booleen le temps de P0502
- Statut : ouvert
- Trouvé par `lea-dev`, le 2026-12-31, sprint 4
- Propriétaire : `lea-dev`
## Symptôme
`ADR-0016` remplace le booléen `propositionsEnImages` par la liste `images`. `QuestionAChoix` garde en plus un
constructeur à booléen, qui ne vaut que `false`.
## Preuve
`ControleDesItemsTest` construit une `QuestionAChoix` avec `false`. Ce fichier ne se modifie pas avant la fusion de
`P0502` (`sprints/s04.md`, points de vigilance).
## Cause
S4-0 et `P0502` sont menées en parallèle.
## Correction
En S4-3, après la fusion de `P0502` : `false` devient `List.of()` dans les tests et le constructeur à booléen disparaît.

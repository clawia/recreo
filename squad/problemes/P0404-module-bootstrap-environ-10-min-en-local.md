# P0404 - Les tests du module bootstrap durent environ 10 minutes en local

- Statut : résolu
- Trouvé par `sofia-sm`, le 2026-12-29, sprint s01
- Propriétaire : `yanis-qa`

## Symptôme

Depuis les tests d'acceptation, un `mvn verify` local passe environ 10 minutes dans `bootstrap`.

## Preuve

Rapports surefire de la branche `s01-p0401`, 2026-12-29 : 617 s pour les classes de `bootstrap`, dont
`PartieParMecaniqueTest` 287 s, `ControleDesItemsTest` 172 s et `PartieTest` 68 s. CI de `round-three` : 6 min 13 s
avant la fusion des tests d'acceptation (run 52396668218), 10 min 4 s après (run 52407265955).

## Cause

- `PartieParMecaniqueTest` et `PartieTest` attendaient la minuterie d'A2 (500 ms) à chaque écran, sans la mesurer.
- `ControleDesItemsTest` visite chaque item de chaque jeu servi, dans chaque état, aux trois fenêtres (R13).

## Correction

Les deux premières classes ramènent la minuterie à 0 (`PartieTest.SANS_DELAI_A2`). A2 reste gardé par
`PartieTest.unAppuiTropTotEstIgnore` et `GestesTest.unAppuiPendantLes500PremieresMillisecondesEstIgnore`, qui échouent
tous deux avec `DELAI = 0` dans `recreo.js`.

Durée par classe de `bootstrap`, `mvn -B verify` local, JDK 25, 20 coeurs, 2026-12-30. « Avant » : `a1d4ea83`.
« Après » : avec les tests d'acceptation du sprint 2.

| Classe | Avant (s) | Après (s) |
|---|---:|---:|
| `ControleDesItemsTest` | 484,3 | 461,6 |
| `PartieParMecaniqueTest` | 406,6 | 60,1 |
| `PartieTest` | 67,4 | 11,3 |
| `AssocierTest` | 53,4 | 86,7 |
| `SaisieTest` | 32,7 | 32,8 |
| `ReponsePlaceeTest` | 19,1 | 18,9 |
| `DesignationTest` | 15,5 | 16,8 |
| `AccueilTest` | 13,0 | 12,3 |
| `EcranTest` | 11,0 | 11,7 |
| `ChoixTest` | 8,8 | 8,4 |
| `MemoryTest` | 8,3 | 10,5 |
| `GestesTest` | 4,3 | 4,7 |
| `ArchitectureTest` | 1,4 | 1,3 |
| `JeuxJouablesTest` | 0,9 | 1,3 |
| Les autres | moins de 0,1 | moins de 0,1 |
| Build entier | 19 min 07 | 12 min 32 |

La durée en CI n'est pas mesurée : la branche n'est pas poussée.

`ControleDesItemsTest` n'est pas réduit : R13 demande chaque item, chaque état et chaque fenêtre, et la classe joue déjà
sur 4 navigateurs. Une réduction sans perte reste possible et n'est pas faite : `lesQuestionsSansSupportTiennentSansDefiler`
(83 s avant) recharge des écrans que `aucunItemNEstCoupeNiSuperpose` visite, et la mesure de D6 pourrait s'y ajouter.

# P1102 - Delai de navigation depasse dans ControleDesItemsTest sur la CI

- Statut : ouvert
- Trouvé par `sofia-sm`, le 2026-12-31, au sprint 4, sur le run 52974653672 (commit `74e37563`)
- Propriétaire : `lea-dev`

## Symptôme

`ControleDesItemsTest.aucunItemNEstCoupeNiSuperpose` échoue sur la CI. 1 276 tests dans le module `bootstrap`,
1 erreur. Le job « Garde-fous du depot » est vert.

## Preuve

`com.microsoft.playwright.TimeoutError: Timeout 30000ms exceeded`, à la ligne 411 du test, en naviguant vers
`/controle/bandit-manchot-histoire-geographie-nommer-en-histoire-cm1/25/AVANT`, attente de `load`.
Le journal du run ne porte aucune ligne `WARN` ni `ERROR` du serveur.
Le run précédent, 52967133054, est vert. La vérification locale de `e19dacaf` est verte (1 634 tests, `s04.md`).

Le run 52984929030 (`e389a029`, même code que `74e37563`) est vert : le délai est intermittent.

Pas de nouveau dépassement sur les 8 runs suivants du sprint 4, jusqu'à 53055002216.

## Cause

Non établie.

## Correction

La cause n'est pas établie : le journal ne dit pas quelle requête est restée sans fin, et le délai n'a pas été
reproduit. Aucun réessai n'est ajouté. Au prochain dépassement, `ControleDesItemsTest.naviguer` nomme les requêtes sans
fin et les réponses reçues (cas fautif : une feuille de style qui ne répond jamais).

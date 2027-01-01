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

La cause n'est pas établie : le délai n'a pas été reproduit. Aucun réessai n'est ajouté. Depuis `9c097366` (sprint 4),
`ControleDesItemsTest.naviguer` nomme les requêtes sans fin et les réponses reçues, avec son cas fautif (une feuille de
style qui ne répond jamais). Au prochain dépassement, ce message est recopié ici.

Sprint 5 : pas de nouveau dépassement. Le seul run rouge, 53128730380, est `P1171`.

Sprint 6 : nouveau dépassement sur le run 53177500520 (`32c3470c`, qui ne diffère de `0933860b`, vert, que par des
fichiers de `squad/`). 28 tests dans `ControleDesItemsTest`, 1 erreur :

    navigation vers http://localhost:36171/controle/bandit-manchot-cycle-de-vie-cp/4/REVELATION ;
    requêtes sans fin : [http://localhost:36171/controle/bandit-manchot-cycle-de-vie-cp/4/REVELATION] ;
    réponses reçues : [200 http://localhost:36171/controle/bandit-manchot-cycle-de-vie-cp/4/REVELATION]

La requête sans fin est le document lui-même, dont la réponse 200 est reçue.

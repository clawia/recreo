# P1505 - Des tests figent un compte que chaque paquet neuf change
- Statut : résolu
- Trouvé par `sofia-sm`, le 2027-01-02, à la clôture du sprint 7
- Propriétaire : `theo-archi`

## Symptôme

Un paquet neuf fait échouer un test absent des tests ciblés.

## Preuve

`P1420`, `P1433` (run 53219532238 rouge), `P1440`, `P1453`.

## Cause

Des comptes de niveaux et de jeux sont écrits en dur dans `AccueilTest`, `AcceptationTest` et `TexteATrouTest`.

## Correction

Au sprint 8 (S8-1), les trois tests n'écrivent plus de compte. Ils demandent au moins un jeu de chaque sorte, ou comparent
l'écran au catalogue.

Essai avec des paquets fictifs en tête du catalogue servi, puis retirés : une droite au CP, un texte à trou au CM1, un
plateau à classer et un à relier au CM2 dans une matière sans CM2, un mot en images au CP.

| État | Résultat |
|---|---|
| Avant la correction | `AcceptationTest:131`, `AccueilTest:260` et `TexteATrouTest:211` rouges |
| Après, avec les paquets fictifs | `AcceptationTest` (77), `AccueilTest` (27), `AccueilFictifTest` (3), `TexteATrouTest` (5), `DesignationTest` (10), `PonctuationTest` (2), 8 cas fautifs de `ControleDesItemsTest` verts |
| Après leur retrait | `AcceptationTest#lesJeuxDuSprintSontServis`, `AccueilTest` et `TexteATrouTest` verts (33) |

`JeuxJouablesTest.aucunMotALireNEstEcritAilleursAuCp` est rouge avec le mot en images fictif, copie d'un paquet servi : il
porte sur le contenu de ce paquet. Sans lui, `JeuxJouablesTest` est vert (1 172).

Non lancés avec les paquets fictifs : les 20 autres tests de `ControleDesItemsTest`, et les classes qui n'ont que des jeux
fictifs. Une recherche des assertions à nombre n'y trouve aucun compte exact du catalogue servi.

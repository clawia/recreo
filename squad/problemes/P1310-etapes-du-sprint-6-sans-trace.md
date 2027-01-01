# P1310 - Des étapes et des vérifications du sprint 6 n'ont pas de trace

- Statut : résolu (F2 à F6 faits ; F1 reste non fait, non rattrapable)
- Trouvé par `sofia-sm`, 2027-01-01, clôture du sprint 6
- Propriétaire : `sofia-sm`

## Symptôme

À la première clôture, le sprint 6 ne pouvait pas être déclaré clos.

## Preuve

Aucun commit, aucune fiche de `squad/conformite/` et aucune section de `s06.md` ne porte F1 à F5 (`git log`,
`ls squad/conformite`).

| Code | Manque | Doit |
|---|---|---|
| F1 | Critères préalables de `nadia-prof` (process, étape 2) : non écrits avant les lots, non rattrapables. Constat et portée de R-1 à R-6 : `criteres-prealables.md`, section 13 | constat fait, `nadia-prof` |
| F2 | Fait : référentiels CP et CM1, huit fiches, `matrice.md` et `jeux-a-revoir.md` relus ; fautes corrigées, un doute de fond en `P1312` | `relecteur-pedagogique` |
| F3 | Fait : critères vérifiables en local rejoués, sans écart ; T5 et M-6 attendent le run de CI | `yanis-qa` |
| F4 | Fait le 2027-01-01 : les 18 exemplaires cités en tête des référentiels CP et CM1 ont été retéléchargés et redonnent l'empreinte écrite. Non ouvertes : 7 adresses de Légifrance et 2 du Bulletin officiel (HTTP 403, une requête chacune) | `camille-po` |
| F5 | Fait, avec les limites ci-dessous : 116 lignes sur 389 lues, intitulé comparé au texte des pages citées ; un écart (`P1317`) | `camille-po` |
| F6 | Fait : le tableau d'état d'`ADR-0017` dit T1 à T3 en place, et T5 présent dans `ci.yml` sans run de CI | `theo-archi` |

F3, rejeu du 2027-01-01 à `8cb5b220`, sans `mvn verify` :

| Critère | Résultat |
|---|---|
| R-2, compte | 18 fichiers : autant de lignes que de « Source : » et de rubriques d'atteinte ; pages non contrôlées (F5) |
| R-3 | aucun rang de table 2 sans code ni à code inconnu ; 70 rangs au français CP pour 69 (`P1200`) |
| R-4 | 209 codes à `70b5d6df`, tous actifs ou parmi les 38 retirés ; réutilisation de sens non contrôlée |
| R-5, R-6 | tenus ; aucune case vide en table 1 |
| T1 à T4 | 8 tests passés ; chacun des 20 contrôles de l'outil, neutralisé seul, fait échouer les tests |
| M-1, M-2 | `totaux-couverture.py` au code 0 ; totaux de la matrice et de `s06.md` égaux à sa sortie |
| M-4 | 38 codes retirés, 40 paquets les citant, aucun absent de `jeux-a-revoir.md` ; lignes réduites non rejouées |
| M-5 | `git diff --stat 0933860b -- adapters application domain bootstrap` vide |
| Outils de la CI | 8 fichiers de test, 78 tests passés ; `verifier-depot.py` et `comparer-contenu.py` au code 0 |

Des fautes injectées dans une copie de `squad/programme` (source, intitulé, trou, niveau, statut, table des lignes
restantes) font sortir l'outil au code 1. Playwright sans objet : aucun écran ni geste modifié (M-5). R-1 : F4.
T5 : l'étape est dans `ci.yml`, run non constaté. M-3 : non rejoué.

F5, ce qui a été lu (texte extrait par `pdftotext`) :

- les 31 lignes dont le script de recherche des titres ne retrouvait pas un titre cité à la page : le contenu est à la
  page citée ; le titre est sur une page précédente, ou la source n'en cite aucun ;
- un échantillon de 90 lignes, 5 par fichier, prises dans l'ordre du fichier (première, quart, moitié, trois quarts,
  dernière).

Non vérifié : le contenu de page des 273 autres lignes. Les PDF officiels de questionner le monde et de sciences
sont en images : la lecture a porté sur les copies de Vive les SVT, sans comparaison page à page avec l'officiel.

F6 : `totaux-couverture-test.py` a ses cas pour T1 à T4 et sort au code 0. T4 n'a pas de ligne dans l'ADR, aucune clause
ne le porte. T5 est dans `ci.yml`, run à constater au push (`P1190`).

## Cause

F1 à F3 : l'« Ordre de lancement » de `s06.md`, écrit par `sofia-sm`, ne les prévoit pas. F4 et F5 : prévus à
l'étape 4, non rendus. F6 : l'ADR précède la livraison.

## Correction

F2 à F6 faits par leurs propriétaires. F1 reste non fait. Prévention : les deux actions de la rétro S6 pour le sprint 7.

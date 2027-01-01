# P1310 - Des étapes et des vérifications du sprint 6 n'ont pas de trace

- Statut : ouvert
- Trouvé par `sofia-sm`, 2027-01-01, clôture du sprint 6
- Propriétaire : `sofia-sm`

## Symptôme

Le sprint 6 ne peut pas être déclaré clos.

## Preuve

Aucun commit, aucune fiche de `squad/conformite/` et aucune section de `s06.md` ne porte F1 à F5 (`git log`,
`ls squad/conformite`).

| Code | Manque | Doit |
|---|---|---|
| F1 | Critères préalables de `nadia-prof` (process, étape 2) : non écrits avant les lots, non rattrapables. Constat et portée de R-1 à R-6 : `criteres-prealables.md`, section 13 | constat fait, `nadia-prof` |
| F2 | Fait : référentiels CP et CM1, huit fiches, `matrice.md` et `jeux-a-revoir.md` relus ; fautes corrigées, un doute de fond en `P1312` | `relecteur-pedagogique` |
| F3 | Tests d'acceptation (process, étape 4) | `yanis-qa` |
| F4 | R-1 : adresses ouvertes et empreintes comparées | `camille-po` |
| F5 | R-2 : page de 5 lignes par fichier | `camille-po` |
| F6 | Fait : le tableau d'état d'`ADR-0017` dit T1 à T3 en place, et T5 présent dans `ci.yml` sans run de CI | `theo-archi` |

F6 : `totaux-couverture-test.py` a ses cas pour T1 à T4 et sort au code 0. T4 n'a pas de ligne dans l'ADR, aucune clause
ne le porte. T5 est dans `ci.yml`, run à constater au push (`P1190`).

## Cause

F1 à F3 : l'« Ordre de lancement » de `s06.md`, écrit par `sofia-sm`, ne les prévoit pas. F4 et F5 : prévus à
l'étape 4, non rendus. F6 : l'ADR précède la livraison.

## Correction

À faire par chaque propriétaire, ou dire pourquoi l'étape est sans objet pour un sprint de référentiels.

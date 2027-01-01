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
| F1 | Critères préalables de `nadia-prof` (process, étape 2). Les critères R-1 à R-6 sont ceux du planning | `nadia-prof` |
| F2 | Relecture (process, étape 4) | `relecteur-pedagogique` |
| F3 | Tests d'acceptation (process, étape 4) | `yanis-qa` |
| F4 | R-1 : adresses ouvertes et empreintes comparées | `camille-po` |
| F5 | R-2 : page de 5 lignes par fichier | `camille-po` |
| F6 | Tableau d'état d'`ADR-0017` : il ne dit pas T1 à T5 livrés | `theo-archi` |

F6 : `totaux-couverture-test.py` a ses cas pour T1 à T4 et sort au code 0 ; T5 est dans `ci.yml`, run à constater au
push.

## Cause

F1 à F3 : l'« Ordre de lancement » de `s06.md`, écrit par `sofia-sm`, ne les prévoit pas. F4 et F5 : prévus à
l'étape 4, non rendus. F6 : l'ADR précède la livraison.

## Correction

À faire par chaque propriétaire, ou dire pourquoi l'étape est sans objet pour un sprint de référentiels.

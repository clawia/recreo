# P0404 - Les tests du module bootstrap durent environ 10 minutes en local

- Statut : ouvert
- Trouvé par `sofia-sm`, le 2026-12-29, sprint s01
- Propriétaire : `yanis-qa`

## Symptôme

Depuis les tests d'acceptation, un `mvn verify` local passe environ 10 minutes dans `bootstrap`.

## Preuve

Rapports surefire de la branche `s01-p0401`, 2026-12-29 : 617 s pour les classes de `bootstrap`, dont
`PartieParMecaniqueTest` 287 s, `ControleDesItemsTest` 172 s et `PartieTest` 68 s. CI de `round-three` : 6 min 13 s
avant la fusion des tests d'acceptation (run 52396668218), 10 min 4 s après (run 52407265955).

## Cause

Les deux classes les plus longues pilotent un navigateur. Je ne sais pas quelle part de leur durée est évitable.

## Correction

À faire.

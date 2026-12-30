# P0670 - Des appels d'agents ont été coupés en cours de sprint

- Statut : résolu
- Trouvé par `sofia-sm`, le 2026-12-30, sprint s02
- Propriétaire : `sofia-sm`

## Symptôme

Des agents se sont arrêtés avant de rendre leur résultat.

## Preuve

Journal de la session `8752b195-9259-42ee-85d0-eb27f06884f7`, heures UTC, le 2026-12-29 :

| Heure | Agent | Message |
|---|---|---|
| 19:31 | `theo-archi` | appel interrompu, la session s'est terminée avant son résultat (redémarrage) |
| 21:03 | `marc-dev`, S2-4 | erreur d'API, pas de réponse après 3 min |
| 21:07 et 21:12 | fil principal | erreurs d'API, pas de réponse puis connexion refusée |
| 21:14 | `lea-dev`, S2-2 | arrêt après 600 s sans progrès |

## Cause

Redémarrage et erreurs d'API. L'origine des erreurs d'API est inconnue.

## Correction

Le fil principal a vérifié ce que les appels avaient laissé dans le dépôt, puis a repris les agents. S2-2 et S2-4 sont
fusionnées avec une CI verte.

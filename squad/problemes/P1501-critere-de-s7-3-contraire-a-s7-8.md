# P1501 - « Paquets de droite inchangés » en S7-3, alors que S7-8 en modifie un

- Statut : ouvert
- Trouvé par `sofia-sm`, le 2027-01-01, au planning du sprint 7
- Propriétaire : `camille-po`

## Symptôme

S7-3 demande des « paquets de droite servis inchangés ». S7-8, fusionnée avant elle, remplace la première droite de
`cm1-droite-entiers`.

## Preuve

« Sprint 7 » de `programme/backlog.md` : critères de S7-3 et de S7-8, ordre des fusions.

## Cause

Critère sans référence de comparaison.

## Correction

Préciser dans S7-3 que la comparaison porte sur le diff de sa branche. En attendant, consigne donnée à `yanis-qa` dans
`sprints/s07.md`.

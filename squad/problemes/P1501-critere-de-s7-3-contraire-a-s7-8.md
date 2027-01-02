# P1501 - « Paquets de droite inchangés » en S7-3, alors que S7-8 en modifie un

- Statut : résolu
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

Le critère de S7-3, dans `programme/backlog.md`, porte sur le diff de `s07-droite-regles`.

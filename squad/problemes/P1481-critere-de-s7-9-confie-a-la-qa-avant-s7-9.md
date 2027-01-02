# P1481 - Deux critères de S7-9 nomment `yanis-qa`, qui passe avant S7-9

- Statut : résolu
- Trouvé par `yanis-qa`, le 2027-01-02, sprint 7
- Propriétaire : `sofia-sm`

## Symptôme

Le critère « `jeux-a-revoir.md` ne liste plus les trois paquets du million ; `P1175` et `P1210` résolus » ne peut pas
passer en vague 5.

## Preuve

`programme/jeux-a-revoir.md` liste encore les trois paquets, `P1175` et `P1210` sont ouverts. « Ordre de lancement »
de `sprints/s07.md` : tests d'acceptation en vague 5, S7-9 en vague 6.

## Cause

L'ordre de lancement ne prévoit pas de retour à `yanis-qa` après S7-9.

## Correction

`yanis-qa`, relancé après la fusion de S7-9 (`3e1ac724`) : critère tenu. `programme/jeux-a-revoir.md` ne cite plus les trois
paquets, `P1175` et `P1210` sont résolus. Run [53231756129](https://github.com/clawia/recreo/actions/runs/53231756129) vert
sur `748afa4b`, qui contient les tests d'acceptation.

# P0904 - Les appels d'outil en erreur des sprints 0 à 3

- Statut : résolu
- Trouvé par l'agent principal, le 2026-12-31, avant le sprint s04
- Propriétaire : `sofia-sm`

## Symptôme

De s00 à s03, 200 appels d'outil sur 3 839 sont en erreur. C'est la base de comparaison à la clôture du sprint 4.

## Preuve

`python squad/outils/sofia-sm/analyser-sessions.py <dossier des sessions> 2026 2026-12-31T00:02:55`

| Outil | Appels | En erreur |
|---|---|---|
| Bash | 2875 | 197 |
| Read | 433 | 2 |
| Write | 363 | 0 |
| Agent | 111 | 1 |
| SendMessage | 27 | 0 |
| Edit | 21 | 0 |
| WebFetch | 3 | 0 |
| ToolSearch | 3 | 0 |
| AskUserQuestion | 1 | 0 |
| ListAgents | 1 | 0 |
| ScheduleWakeup | 1 | 0 |

| Agent | Appels | En erreur |
|---|---|---|
| nadia-prof | 1046 | 67 |
| lea-dev | 822 | 41 |
| marc-dev | 725 | 36 |
| fil principal | 353 | 5 |
| theo-archi | 241 | 22 |
| camille-po | 213 | 6 |
| yanis-qa | 169 | 10 |
| sofia-sm | 120 | 6 |
| relecteur-pedagogique | 81 | 4 |
| ines-design | 66 | 3 |
| claude-code-guide | 3 | 0 |

| Cause | Erreurs |
|---|---|
| commande trop longue | 66 |
| code retour sans message reconnu | 65 |
| chemin absent | 19 |
| autre exception Python | 15 |
| module Python introuvable | 8 |
| playwright.__version__ | 7 |
| navigateur Playwright absent | 7 |
| find a travers RTK | 5 |
| erreur d'un autre outil | 3 |
| encodage cp1252 | 3 |
| commande absente | 2 |

| Agent | Outil | Cause | Erreurs |
|---|---|---|---|
| camille-po | Bash | chemin absent | 1 |
| camille-po | Bash | code retour sans message reconnu | 1 |
| camille-po | Bash | commande trop longue | 3 |
| camille-po | Bash | find a travers RTK | 1 |
| fil principal | Agent | erreur d'un autre outil | 1 |
| fil principal | Bash | chemin absent | 1 |
| fil principal | Bash | code retour sans message reconnu | 2 |
| fil principal | Bash | find a travers RTK | 1 |
| ines-design | Bash | autre exception Python | 1 |
| ines-design | Bash | code retour sans message reconnu | 1 |
| ines-design | Bash | module Python introuvable | 1 |
| lea-dev | Bash | autre exception Python | 2 |
| lea-dev | Bash | chemin absent | 6 |
| lea-dev | Bash | code retour sans message reconnu | 14 |
| lea-dev | Bash | commande trop longue | 13 |
| lea-dev | Bash | encodage cp1252 | 2 |
| lea-dev | Bash | module Python introuvable | 1 |
| lea-dev | Bash | navigateur Playwright absent | 2 |
| lea-dev | Read | erreur d'un autre outil | 1 |
| marc-dev | Bash | autre exception Python | 3 |
| marc-dev | Bash | code retour sans message reconnu | 19 |
| marc-dev | Bash | commande trop longue | 11 |
| marc-dev | Bash | encodage cp1252 | 1 |
| marc-dev | Bash | module Python introuvable | 2 |
| nadia-prof | Bash | autre exception Python | 6 |
| nadia-prof | Bash | chemin absent | 6 |
| nadia-prof | Bash | code retour sans message reconnu | 15 |
| nadia-prof | Bash | commande absente | 1 |
| nadia-prof | Bash | commande trop longue | 22 |
| nadia-prof | Bash | find a travers RTK | 2 |
| nadia-prof | Bash | module Python introuvable | 2 |
| nadia-prof | Bash | navigateur Playwright absent | 5 |
| nadia-prof | Bash | playwright.__version__ | 7 |
| nadia-prof | Read | erreur d'un autre outil | 1 |
| relecteur-pedagogique | Bash | chemin absent | 1 |
| relecteur-pedagogique | Bash | code retour sans message reconnu | 3 |
| sofia-sm | Bash | chemin absent | 1 |
| sofia-sm | Bash | code retour sans message reconnu | 3 |
| sofia-sm | Bash | commande trop longue | 2 |
| theo-archi | Bash | autre exception Python | 3 |
| theo-archi | Bash | chemin absent | 1 |
| theo-archi | Bash | code retour sans message reconnu | 2 |
| theo-archi | Bash | commande absente | 1 |
| theo-archi | Bash | commande trop longue | 12 |
| theo-archi | Bash | find a travers RTK | 1 |
| theo-archi | Bash | module Python introuvable | 2 |
| yanis-qa | Bash | chemin absent | 2 |
| yanis-qa | Bash | code retour sans message reconnu | 5 |
| yanis-qa | Bash | commande trop longue | 3 |

| Cause connue | Sorties shell, en erreur ou non |
|---|---|
| commande trop longue | 66 |
| module Python introuvable | 19 |
| encodage cp1252 | 3 |
| find a travers RTK | 7 |
| commande absente | 14 |
| playwright.__version__ | 14 |
| navigateur Playwright absent | 15 |

Total : 200 erreurs sur 3839 appels

## Cause

Une cause par erreur shell, la première reconnue dans l'ordre de `analyser-sessions.py`. Le shell est détaillé dans
`P0903`.

## Correction

Causes retenues et non retenues, actions et preuves attendues : `squad/sprints/s04.md`. Résultats : même
fichier, « Effet des corrections ».

# P0903 - Les agents répètent les mêmes erreurs shell

- Statut : résolu
- Trouvé par l'agent principal, le 2026-12-31, après la clôture du sprint s03
- Propriétaire : `sofia-sm`

## Symptôme

De s00 à s03, 197 appels shell sur 2875 sont en erreur.

## Preuve

Journaux des sessions Claude Code du worktree et de leurs sous-agents.

- Commande trop longue, non exécutée : 66 erreurs, toutes avec un heredoc, de 5 772 à 44 617 caractères, dans
  57 journaux sur 115.
- `ModuleNotFoundError` sur `yaml` (8), `playwright` (4) et `PIL` (2) : tous ces appels utilisent `python -I`.
- `find: paths must precede expression` : 7 sorties.
- `unzip: command not found` : 12 sorties. `playwright.__version__` : 14 sorties.

## Cause

- Le shell sous Windows limite la longueur d'une commande.
- `-I` exclut les paquets Python installés au niveau utilisateur. Un `yaml.py` étranger au dépôt, dans
  `%LOCALAPPDATA%\Temp`, supprimé le 2026-12-30, masquait aussi PyYAML.
- `find` : reproduit à travers `rtk` 1.0.1, absent avec `command /usr/bin/find`. Le développement du motif par `rtk`
  est une hypothèse.
- Aucune consigne du dépôt ne couvrait ces cas.

## Correction

Section « Shell sous Windows » de `CLAUDE.md`. Effet mesuré au sprint 4 : `squad/sprints/s04.md`, « Effet des corrections ».

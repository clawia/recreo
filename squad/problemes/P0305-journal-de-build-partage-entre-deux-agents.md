# P0305 - Deux agents ont écrit le même journal de build

- Statut : résolu
- Trouvé par `marc-dev`, le 2026-12-28, sprint s01
- Propriétaire : `sofia-sm`

## Symptôme

Le journal d'un `mvn verify` de la désignation montrait deux échecs de la saisie, absente du worktree.

## Preuve

`verify.log` contenait à la fois `BUILD SUCCESS` avec 504 tests et un échec de `SaisieTest` sur 515 tests.

## Cause

`marc-dev` et `lea-dev` avaient le même dossier de brouillon et le même nom de fichier.

## Correction

Journal renommé avec le nom de l'agent, hors du dossier commun. Le journal de `lea-dev` de ce moment n'est
pas fiable : son build est à relire ou à relancer.

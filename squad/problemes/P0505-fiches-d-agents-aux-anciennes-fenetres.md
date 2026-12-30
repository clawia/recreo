# P0505 - Les fiches d'ines-design et de nadia-prof citent encore 360 et 744 px

- Statut : ouvert
- Trouvé par `sofia-sm`, le 2026-12-29, sprint s02
- Propriétaire : agent principal

## Symptôme

Deux fiches demandent de vérifier ou de jouer à 360 px, sorti du Done par `DEC-0005`.

## Preuve

`git grep -nE "360|744" -- .claude` : `.claude/agents/ines-design.md` ligne 12, `.claude/agents/nadia-prof.md`
ligne 11.

## Cause

Les fiches ont été écrites avant `DEC-0005`.

## Correction

Une fiche d'agent est de la configuration : `sofia-sm` ne la modifie pas sur la demande d'un autre agent. Avec
l'accord de l'utilisatrice, remplacer dans les deux lignes "360 et 744 px" par "aux tailles de contrôle
d'`ADR-0009`".

# P1049 - Vikidia refuse la lecture d'une révision par script

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-31, au sprint 4
- Propriétaire : `nadia-prof`

## Symptôme

`curl` sur `https://fr.vikidia.org/w/index.php?oldid=<révision>&action=raw` rend un code 403, pour les quatre révisions de
`cm1-lire-texte-choix`.

## Preuve

Quatre réponses 403 d'environ 5 Ko, qui contiennent une page d'attente « Just a moment... ».

## Cause

Le site place cette page devant `index.php`. L'API publique répond sans elle.

## Correction

Lire par l'API : `/w/api.php?action=query&prop=revisions&rvprop=content|ids&rvslots=main&revids=<révisions>&format=json`.
Code 200, les quatre révisions lues.

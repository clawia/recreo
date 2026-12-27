# P0103 - 19 paquets CP et CM1 de round-two sans validation

- Statut : ouvert
- Trouvé par `camille-po`, le 2026-12-27, sprint s00
- Propriétaire : `camille-po`

## Symptôme

19 des 136 paquets sont hors catalogue et « non validés ». La demande en annonçait au moins 18. Le
cadrage ne reprend que le contenu validé.

## Preuve

`python squad/outils/camille-po/totaux-couverture.py` et les lignes « non validé » de
`squad/programme/paquets.md`. 17 paquets n'ont aucune fiche. `cm1-sciences-activite-humaine` et
`cm1-sciences-terre` sont REFUSE, et d'autres paquets validés servent leurs lignes.

## Cause

Inconnue pour les 17 paquets sans fiche.

## Correction

Ils ne sont pas importés au sprint 1. Les 17 sans fiche sont à présenter à `nadia-prof` comme des
paquets neufs.

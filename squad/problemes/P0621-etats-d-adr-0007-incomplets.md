# P0621 - ADR-0007 ne liste ni l'élément choisi après une erreur ni les autres ordres

- Statut : résolu
- Trouvé par `marc-dev`, le 2026-12-30, sprint s02
- Propriétaire : `theo-archi`

## Symptôme

Le contrôle joue un état absent du tableau d'`ADR-0007` et mesure les plateaux à relier dans tous leurs ordres, ce que
« Ce que le contrôle ne voit pas » dit hors de sa portée.

## Preuve

`ControleEcrans.Etat.CHOISI`, `Ordres.mesurer` (`P0610`, `P0611`).

## Cause

L'ADR a été écrite avant l'audit d'écran de `nadia-prof`.

## Correction

`ADR-0009` remplace `ADR-0007` : elle ajoute l'élément choisi après une erreur et tous les ordres des cibles à relier. Les
tailles, les minimums de texte et les exceptions ne changent pas. Les citations d'`ADR-0007` restantes : `P0622`.

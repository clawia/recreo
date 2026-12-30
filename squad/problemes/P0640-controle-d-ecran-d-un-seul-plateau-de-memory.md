# P0640 - Le contrôle d'écran ne regarde que le premier plateau d'un memory

- Statut : résolu
- Trouvé par `marc-dev`, le 2026-12-30, sprint s02
- Propriétaire : `lea-dev`, auteur du contrôle ; routage par `sofia-sm`

## Symptôme

Un mot trop large ou une carte sur trois lignes dans le deuxième ou le troisième plateau d'un paquet memory ne fait pas
échouer `ControleDesItemsTest`.

## Preuve

`ControleEcrans.memory` joue `source().toutes(new Random(1)).getFirst()`, soit `plateau-0`.

## Cause

Les adresses `/controle/{jeu}/memory/{etat}` n'ont pas de rang de plateau. R13 demande tous les items.

## Correction

`f7fef54a` (`lea-dev`) : l'adresse du contrôle porte le rang du plateau et `ControleDesItemsTest` joue tous les plateaux, avec un cas
fautif sur le second. Fusionné dans `s02-paires` avec les 5 paquets de S2-5 au catalogue.

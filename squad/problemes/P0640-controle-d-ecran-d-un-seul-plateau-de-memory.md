# P0640 - Le contrôle d'écran ne regarde que le premier plateau d'un memory

- Statut : ouvert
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

Ajouter le rang du plateau à l'adresse et parcourir tous les plateaux. En attendant, les plateaux 2 et 3 des paquets de
S2-5 ont été contrôlés par un essai jetable : un paquet temporaire par plateau, retiré ensuite.

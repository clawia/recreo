# P1062 - Un repère de plus de 9 caractères ne tient pas sur une droite de 11 graduations

- Statut : résolu
- Trouvé par `lea-dev`, le 2026-12-31, au sprint 4
- Propriétaire : `marc-dev`, en S4-2

## Symptôme

Avec un repère comme « 10 000 000 » et 11 graduations, à 640 px de large les colonnes passeraient sous 48 px (M7j).

## Preuve

Calcul sur `recreo.css`, non mesuré : marge de 10 x 7,5 - 24 = 51 px, colonnes de (616 - 102) / 11 = 46,7 px. Avec
« 1 000 000 », 48,1 px, mesuré sans défaut par `ControleDesItemsTest`.

## Cause

Les nombres des bouts sont centrés sous leur graduation (U3), et la marge qu'ils demandent réduit les colonnes.

## Correction

S4-2 : les repères des paquets de droite ont 9 caractères au plus (`cm1-droite-entiers`, « 500 000 » et
« 1 000 000 »). La limite reste : le contrôle d'écran refuse la colonne trop étroite.

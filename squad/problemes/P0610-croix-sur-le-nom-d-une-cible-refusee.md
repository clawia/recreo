# P0610 - La croix d'une cible refusée couvre la fin de son nom

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s02
- Propriétaire : `lea-dev`

## Symptôme

Après une erreur, l'enfant choisit un élément. La croix posée sur une cible refusée (M2g) cache la dernière lettre des noms
longs : le "o" de "Seulement Haruto" n'est plus lisible. D5 n'est pas tenu.

## Preuve

`d0840079`, croix affichée sur toutes les cibles des 54 plateaux. Largeur du nom prise par la croix, en px :

| Jeu | Fenêtre | Noms touchés |
|---|---|---|
| `cp-qlm-modes-de-vie-associer` | 744 | "Seulement Haruto" 17, "Seulement Sanne" 11, "Seulement Dara" 5, "Seulement Sofia" 5 |
| | 640 | "Seulement Léa" 13 |
| `cm1-fractions-associer` | 1024 | "trois quarts" 20, "six cinquièmes" 14, "neuf demis" 12, "un sixième" 11, "deux tiers" 7, "cinq sixièmes" 5, "huit tiers" 2 |
| | 640 | "quatre cinquièmes" 2 |
| `cm1-synonymes-associer` | 1024 | "malheureux" 19, "compliqué" 7, "minuscule" 7 |
| `cm1-hda-decrire-associer` | 744 | "Ne va pas avec cette œuvre" 9 |
| `cm1-mesures-associer` | 1024 | "30 tonnes" 5 |
| `cm1-histoire-traces-associer` | 640 | "Les Romains" 1 |

En jouant, `controle-ecran.js` signale la superposition dès qu'un élément est choisi après une erreur.

## Cause

`recreo.css` : `.cible-titre > .icone` est en position absolue dans l'angle du titre, avec un fond opaque, et rien ne lui
réserve de place. La CI ne le voit pas : ni `ADR-0007` ni `ControleDesItemsTest` n'ont l'état « élément choisi après une
erreur ».

## Correction

La croix, de 20 px, est posée au-dessus du titre de la cible. La cible lui garde 7 px de plus en haut.
`ControleDesItemsTest` a l'état `CHOISI` : après une erreur, un élément choisi, la croix sur toutes les cibles, rien
ne bouge au choix (`P0620`), et dans tous les ordres pour un plateau à relier. Cas fautif :
`leControleVoitUneCroixSurUnNomEtUnPlateauQuiBougeAuChoix`. La liste des états d'`ADR-0007` : `P0621`.

# P0302 - Les marques "Essayé" et "Réponse" ne tenaient pas dans des rouleaux côte à côte

- Statut : résolu
- Trouvé par `lea-dev`, le 2026-12-28, sprint s01
- Propriétaire : `lea-dev`

## Symptôme

À 360 et 744 px, trois rouleaux côte à côte masquaient une partie de la proposition essayée ou révélée.

## Preuve

Premier passage de `ControleDesItemsTest` : 160 défauts, "contenu masque : button.proposition" sur le paquet
fictif d'additions. Les écrans d'essai d'`EcranTest` n'avaient pas de rouleau côte à côte marqué.

## Cause

La marque, icône et mot sur une ligne, est plus large qu'un rouleau d'environ 95 px. `overflow: hidden` sur le
rouleau coupait ce qui dépassait.

## Correction

Dans `recreo.css`, l'icône passe au-dessus du mot dans les rouleaux côte à côte, la hauteur reste de 84 px, et
le rouleau ne coupe plus son contenu : la bande de formes a son propre découpage.

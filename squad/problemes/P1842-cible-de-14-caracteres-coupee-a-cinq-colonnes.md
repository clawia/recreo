# P1842 - Une cible de 14 à 16 caractères déborde quand cinq cibles tiennent sur une ligne
- Statut : résolu
- Trouvé par `lea-dev`, le 2027-01-02, au sprint 10
- Propriétaire : `theo-archi`

## Symptôme

`cm1-musique-vocabulaire-relier`, fenêtre 1024 : « l'interprétation » puis « interprétation » sortent de leur bouton et
recouvrent la cible voisine.

## Preuve

`ControleDesItemsTest#aucunItemNEstCoupeNiSuperpose`, rouge avec les deux écritures. CU3 admet 17 caractères.

## Cause

`recreo.css` met cinq colonnes à un plateau à relier de cinq cibles sans support. La limite de CU3 n'a pas été mesurée
à cette largeur.

## Correction

Chaque plateau du paquet porte un `support`, qui met les cibles sur deux colonnes. Contrôle d'écran vert. La feuille de
style n'est pas modifiée.

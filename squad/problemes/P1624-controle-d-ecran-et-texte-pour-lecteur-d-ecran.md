# P1624 - Le contrôle d'écran prend « va avec » pour un défaut

- Statut : résolu
- Trouvé par `nadia-prof`, le 2027-01-02, sprint 8 (S8-3)
- Propriétaire : `theo-archi`

## Symptôme

À l'écran de fin d'un jeu à relier, `controle-ecran.js` signale « contenu masque » et « superposition » sur `span.vocal`, le texte réservé
au lecteur d'écran. L'enfant ne voit aucun défaut.

## Preuve

Script lancé à la fin de `cp-dizaines-relier`, `cp-doubles-moities-relier`, `cm2-double-moitie-associer` et `cm2-mots-sens-associer`, aux
trois fenêtres. Tous les défauts relevés portent sur `span.vocal`.

`ControleDesItemsTest#lEcranDeFinDesPlateauxNEstNiCoupeNiSuperpose`, lancé en local sur `bed6de2a`, échoue sur les mêmes défauts :
la CI serait rouge. Aucun run ne l'a montré : le dernier de `round-three`, 53237689974 sur `cdb94fa8`, précède `45dce05b`
(S8-2), qui a ajouté `span.vocal`.

## Cause

`.vocal` est réduit à 1 px et découpé par `clip-path`, que le script ne voit pas (`ADR-0009`). `ControleDesItemsTest` mesure
pourtant l'écran de fin des plateaux, ce que la liste d'`ADR-0009` ne dit pas.

## Correction

`controle-ecran.js` ignore un texte de classe `vocal` réellement réduit à 1 px et découpé (`ADR-0019`). `EcranTest` porte le cas
conforme et trois cas fautifs. `EcranTest` et les deux tests d'écran de fin de `ControleDesItemsTest` sont verts en local.

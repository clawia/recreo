# P1624 - Le contrôle d'écran prend « va avec » pour un défaut

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2027-01-02, sprint 8 (S8-3)
- Propriétaire : `theo-archi`

## Symptôme

À l'écran de fin d'un jeu à relier, `controle-ecran.js` signale « contenu masque » et « superposition » sur `span.vocal`, le texte réservé
au lecteur d'écran. L'enfant ne voit aucun défaut.

## Preuve

Script lancé à la fin de `cp-dizaines-relier`, `cp-doubles-moities-relier`, `cm2-double-moitie-associer` et `cm2-mots-sens-associer`, aux
trois fenêtres. Tous les défauts relevés portent sur `span.vocal`.

## Cause

`.vocal` est réduit à 1 px et découpé par `clip-path`, que le script ne voit pas (`ADR-0009`). D'après `ADR-0009`, le contrôle
automatique ne mesure pas la fin des jeux à relier. Aucun run de CI n'a été vérifié.

## Correction

À décider par `theo-archi`.

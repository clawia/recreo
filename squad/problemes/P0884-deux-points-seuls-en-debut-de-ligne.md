# P0884 - Un signe seul en début de ligne dans deux jeux repris de round-two

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s03
- Propriétaire : `marc-dev`, routage par `sofia-sm`

## Symptôme

À 640 x 1024, un signe précédé d'un espace ordinaire passe seul à la ligne, comme dans `P0613` :

- `cm1-conjugaison-present`, item 17 du YAML, indice : le ":" qui suit "'vous danserez'" ;
- `cm1-sciences-familles-materiaux`, item 10 du YAML, énoncé : le "?" de "Lequel choisir ?".

## Preuve

Joué à `f50f3ff9`. Aucun autre cas sur les 151 items du texte à trou, joués aux trois fenêtres. Les jeux à choix ne sont
rejoués qu'en partie.

## Cause

Les textes repris de `round-two` gardent l'espace ordinaire. `PonctuationTest` ne porte pas sur le choix et le texte à trou.

## Correction

Espace insécable à ces deux endroits. C'est un écart avec `round-two` (R1), à ajouter à la comparaison. Réserve non
bloquante.

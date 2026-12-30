# P0881 - « À replacer » touche une lettre du mot dans les jeux à ordonner

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s03
- Propriétaire : `lea-dev`, routage par `sofia-sm`

## Symptôme

Le défaut de `P0642` existe dans la réserve des jeux à ordonner : l'accent du "À" rejoint une lettre qui descend. Les mots
restent lisibles, aucune lettre n'est cachée.

## Preuve

Joué à `f50f3ff9`, encre du mot et encre de la marque comparées à l'échelle 4 :

- colonne, en portrait seulement : "jeudi", "le papillon", "Moyen Âge", "François Ier roi", "la tige grandit",
  "l'épervier" ;
- phrase, aux trois fenêtres : "joue", "julien".

Aucun cas en Rang, ni sous « Juste » dans une place.

## Cause

Par lecture de `recreo.css` : `.suite .element .element-texte + .marques` met 2 px entre le mot et sa marque, à la place des
5 px de la correction de `P0642`.

## Correction

À faire, sans déplacer d'élément (G8). Réserve non bloquante.

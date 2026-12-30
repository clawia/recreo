# P0881 - « À replacer » touche une lettre du mot dans les jeux à ordonner

- Statut : résolu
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

`recreo.css` : `.suite .element .element-texte + .marques` mettait 2 px entre le mot et sa marque, à la place des 5 px de la
correction de `P0642`. `controle-ecran.js` ne comparait pas l'encre.

## Correction

Dans la réserve, le mot monte de 2 px et sa marque descend de 2 px : 6 px les séparent comme pour `P0642`, et la mise en
page ne change pas. 2 px de plus par rangée faisaient finir le plateau vide à 562 px pour 551.

Contrôle : `controle-ecran.js` compare l'encre du mot et de sa marque par les métriques de police, pour les associer et les
suites. Cas fautif dans `EcranTest`. Le calcul ne voit pas les pixels : à rejouer par `nadia-prof`.

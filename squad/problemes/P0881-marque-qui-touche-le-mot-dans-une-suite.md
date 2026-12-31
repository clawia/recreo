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

**Rejoué à `9a60ee68`, après la correction : le contact reste.** Encre du mot et encre de la marque relevées sur l'image, à
l'échelle 4, dans la réserve après une erreur. Aucune rangée de pixels vide entre les deux :

- colonne, 640 et 744 px de large : "jeudi", "le papillon", "François Ier roi", "la tige grandit" ;
- phrase, 640 px : "julien" ;
- puzzle : "j", "g" et "dys" aux trois fenêtres, "p" à 640 et 1024 px. L'accent y prolonge une lettre seule.

`controle-ecran.js`, lancé sur ces mêmes écrans, ne signale rien. Liste non exhaustive : seuls les plus petits écarts sont
relevés.

## Cause

`recreo.css` : `.suite .element .element-texte + .marques` mettait 2 px entre le mot et sa marque, à la place des 5 px de la
correction de `P0642`. `controle-ecran.js` ne comparait pas l'encre.

## Correction

`recreo.css` : dans les jeux à ordonner, la marque descend de 1 px, sans rien déplacer.

Contrôle : `Encre` photographie l'écran avec et sans les mots, puis sans les marques, et exige une rangée de pixels vide
entre les deux encres. Il remplace le calcul par les métriques de police. Cas fautifs « jeudi » et « j » dans
`EcranTest`. Mesure à l'échelle 1. Rejoué par `nadia-prof` à `01bd2df1`, à l'échelle 4 : aucun contact, 0,5 px au moins
(`ecran-glisser-deposer.md`).

Mesure de `lea-dev` à l'échelle 1, sprint s04, `ControleDesItemsTest` avec `Encre` imprimant chaque écart : 1 rangée
vide au moins sur toutes les paires mot et marque, jeux à ordonner et puzzle compris. Le critère du backlog est tenu à
l'échelle 1. À l'échelle 4, le minimum relevé par `nadia-prof` reste 0,5 px.

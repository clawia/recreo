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

**Rejoué à `9a60ee68`, après la correction : le contact reste.** Encre du mot et encre de la marque relevées sur l'image, à
l'échelle 4, dans la réserve après une erreur. Aucune rangée de pixels vide entre les deux :

- colonne, 640 et 744 px de large : "jeudi", "le papillon", "François Ier roi", "la tige grandit" ;
- phrase, 640 px : "julien" ;
- puzzle : "j", "g" et "dys" aux trois fenêtres, "p" à 640 et 1024 px. L'accent y prolonge une lettre seule.

`controle-ecran.js`, lancé sur ces mêmes écrans, ne signale rien. Liste non exhaustive : seuls les plus petits écarts sont
relevés.

**Rejoué à `bd84c02c`, après la seconde correction : le contact a disparu, le critère n'est pas tenu.** Le backlog demande
"au moins 1 px vide entre l'encre du mot et celle de sa marque, puzzle compris", et le dépôt compte en pixels CSS (`ADR-0009`).
Les 14 jeux à ordonner et les 10 puzzles, réserve après une erreur, aux trois fenêtres :

| Échelle | Mesures | Écart minimal | Sous 1 px |
|---|---|---|---|
| 1 | 705 | 2 px | 0 |
| 2 | 680 | 0,5 px | 118 |
| 4 | 694 | 0,5 px | 108 |

- 11 jeux en colonne ou en phrase : "jeudi", "juin", "l'épervier", "Moyen Âge", "julien".
- Les 10 puzzles : "j", "g", "p", "dys", "gle".
- Aucun cas en Rang.

L'échelle 1 arrondit l'encre à la rangée entière et cache l'écart. À l'échelle 2, il reste une seule rangée de l'écran.

## Cause

`recreo.css` : `.suite .element .element-texte + .marques` mettait 2 px entre le mot et sa marque, à la place des 5 px de la
correction de `P0642`. `controle-ecran.js` ne comparait pas l'encre.

## Correction

`recreo.css` : dans les jeux à ordonner, la marque descend de 1 px, sans rien déplacer.

Contrôle : `Encre` photographie l'écran avec et sans les mots, puis sans les marques, et exige une rangée de pixels vide
entre les deux encres. Il remplace le calcul par les métriques de police. Cas fautifs « jeudi » et « j » dans
`EcranTest`. Mesure à l'échelle 1 : `lea-dev` y relève 1 rangée vide au moins sur toutes les paires.

**Reste à faire** : 0,5 px d'écart de plus, sans déplacer ni agrandir une tuile (G8), et `Encre` à l'échelle 2 ou plus, avec
2 rangées vides exigées à l'échelle 2. Si `camille-po` ramène le critère à "aucun contact", il est tenu : pour la lecture, je
ne vois pas de gêne à 0,5 px. La réserve reste jusque-là.

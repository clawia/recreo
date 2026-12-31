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

`recreo.css` : dans les jeux à ordonner et au puzzle, la marque descend de 1 px de plus (le texte se cale au pixel entier,
0,5 px reste sans effet), sans déplacer ni agrandir une tuile. Aux plateaux à associer, que la mesure à l'échelle 2 a aussi
signalés, la marque descend de 1,5 px et l'élément marqué prend 1 px de plus en bas, pour rester à 2 px de la bordure
(`P0612`).

Contrôle : `Encre` photographie l'écran avec et sans les mots, puis sans les marques, à l'échelle 2, et exige 1 px CSS vide,
soit 2 rangées, entre les deux encres. Une page à l'échelle 1 est refusée. Cas fautif à 0,5 px et cas admis à 1 px dans
`EcranTest`. `mvn -B clean verify`, JDK 25 : 1 768 tests, 0 échec.

Reste : rejeu par `nadia-prof`, qui lève la réserve. L'échelle 4 n'est pas mesurée par le contrôle.

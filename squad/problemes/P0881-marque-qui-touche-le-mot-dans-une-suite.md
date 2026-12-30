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

## Cause

`recreo.css` : `.suite .element .element-texte + .marques` mettait 2 px entre le mot et sa marque, à la place des 5 px de la
correction de `P0642`. `controle-ecran.js` ne comparait pas l'encre.

## Correction

Dans la réserve, le mot monte de 2 px et sa marque descend de 2 px : 6 px les séparent comme pour `P0642`, et la mise en
page ne change pas. 2 px de plus par rangée faisaient finir le plateau vide à 562 px pour 551.

Ces 6 px ne sont pas ceux de l'image : voir la preuve à `9a60ee68`.

Attendu : au moins 1 px vide entre l'encre du mot et celle de sa marque, puzzle compris, et un contrôle qui échoue sur
"jeudi" et sur "j".

Contrôle : `controle-ecran.js` compare l'encre du mot et de sa marque par les métriques de police, pour les associer et les
suites. Cas fautif dans `EcranTest`. Le calcul ne voit pas les pixels.

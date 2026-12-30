# P0880 - Après une erreur, poser une étiquette déplace toute la phrase

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s03
- Propriétaire : `lea-dev`, routage par `sofia-sm`

## Symptôme

Dans `glisser-phrase-ponctuee-cm1`, après une erreur, une pose peut élargir sa place. Les places, la réserve et, à
640 px, « Valider » se déplacent sous le doigt. G8 le refuse : « Choisir ou poser un élément ne déplace rien d'autre ».

## Preuve

Joué à `f50f3ff9`. Avant la première erreur, rien ne bouge. Après, aux trois fenêtres :

- la place passe de 114 à 134 px de large ;
- à 640 x 1024, une place passe à la ligne et le haut de « Valider » descend de 522 à 597 px ;
- à 744 x 1133 et 1024 x 640, places et étiquettes se décalent d'environ 10 px, « Valider » ne bouge pas.

Les formes en Rang et en colonne ne bougent pas.

## Cause

La marque « À replacer » a une icône de 20 px et 4 px d'écart, que `.gabarit::after` ne comptait pas. Le test d'écran ne
posait rien après une erreur : il ne regardait que le choix (`P0610`).

## Correction

`recreo.css` : en phrase et en colonne, la place compte l'icône dès l'arrivée. En phrase, le plateau vide prend donc la
disposition qu'il avait après l'erreur.

Contrôle : `ControleDesItemsTest`, état « élément choisi après une erreur », pose chaque élément et compare places, réserve
et « Valider ». Cas fautif : `leControleVoitUnePlaceQuiSElargitALaPose`.

Rejoué par `nadia-prof` à `9a60ee68` : 0 px d'écart à chaque choix et à chaque pose, aux trois fenêtres.

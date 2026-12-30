# P0880 - Après une erreur, poser une étiquette déplace toute la phrase

- Statut : ouvert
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

Par lecture de `recreo.css` et de `suite.html` : la marque « À replacer » a une icône de 20 px et 4 px d'écart, que
`.gabarit::after` ne compte pas. En Rang, l'icône est masquée. En colonne, la largeur est fixe.

## Correction

Attendu : après une erreur, choisir puis poser chaque étiquette ne déplace ni une place, ni une autre étiquette, ni
« Valider », aux trois fenêtres. Un test le vérifie dans cet état.

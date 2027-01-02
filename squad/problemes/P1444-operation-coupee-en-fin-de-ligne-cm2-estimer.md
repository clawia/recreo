# P1444 - Une opération de cm2-estimer-choix est coupée en fin de ligne
- Statut : résolu
- Trouvé par `nadia-prof`, le 2027-01-02, au sprint 7
- Propriétaire : `lea-dev`

## Symptôme

À 1024 x 640, les énoncés des items 1 à 4 vont à la ligne après le signe : « Environ combien font 198 + » puis « 403 ? ».

## Preuve

Captures à `07441886`. À 744 x 1133, l'item 1 va à la ligne avant 198 et se lit bien.

## Cause

Les espaces autour du signe peuvent se couper. Après le signe moins, écrit avec le trait d'union, la ligne se coupe aussi
entre le trait et une U+00A0 : constaté aux items 3 et 4 avec les seules U+00A0.

## Correction

`lea-dev`, le 2027-01-02 : U+00A0 autour du signe dans les 12 énoncés, et U+2060 après le trait d'union des items 3 et 4,
écrit `\u2060` dans le YAML. À 1024 x 640, dans Chromium, sur le jar de la branche, chacun des 12 énoncés posé dans la page
du jeu garde son opération sur une ligne. Contrôle d'écran du paquet vert.

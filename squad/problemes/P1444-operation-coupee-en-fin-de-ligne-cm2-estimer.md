# P1444 - Une opération de cm2-estimer-choix est coupée en fin de ligne
- Statut : ouvert
- Trouvé par `nadia-prof`, le 2027-01-02, au sprint 7
- Propriétaire : `lea-dev`

## Symptôme

À 1024 x 640, les énoncés des items 1 à 4 vont à la ligne après le signe : « Environ combien font 198 + » puis « 403 ? ».

## Preuve

Captures à `07441886`. À 744 x 1133, l'item 1 va à la ligne avant 198 et se lit bien.

## Cause

Les espaces autour du signe peuvent se couper.

## Correction

À faire : U+00A0 autour du signe dans les 12 énoncés, puis contrôle d'écran du paquet. Ne bloque pas S7-6 (EST-R2).

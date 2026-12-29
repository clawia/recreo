# P0424 - Plan de la classe : le texte alternatif place tous les éléments le long des murs

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : `marc-dev`

## Symptôme

"Plan de la classe vu de dessus, avec six éléments disposés le long des murs." Le bureau n'est contre aucun mur.

## Preuve

`plan-classe.svg` : murs à 3 et 97, bureau de x = 17 à 41 et de y = 28 à 40, face au tableau.

## Cause

Texte repris de `69d13a14`. Je ne l'avais pas relevé en écrivant les textes de `criteres-prealables.md`.

## Correction

Les 6 items portent le texte accepté : "Plan de la classe vu de dessus, avec six éléments."

La comparaison de R1 signalait les 6 écarts. Elle n'admet que le tableau "Textes de la désignation" de
`criteres-prealables.md` : la ligne "plan, texte alternatif du plan (6 items)" y est ajoutée par `marc-dev`, à
confirmer par `nadia-prof`. `comparer-contenu.py` lit cette ligne et ne trouve plus d'écart.

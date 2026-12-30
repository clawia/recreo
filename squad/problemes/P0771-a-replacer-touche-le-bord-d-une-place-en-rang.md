# P0771 - « À replacer » touche la bordure d'une tuile en forme Rang

- Statut : résolu
- Trouvé par `lea-dev`, le 2026-12-30, au sprint 3 (S3-1)
- Propriétaire : `lea-dev`

## Symptôme

À 640 px avec 6 éléments, une tuile mesure 96 px, autant que le mot « À replacer » à 20 px (T4 de
`design-s03.md`). Sur une ligne, le mot recouvre la bordure en pointillés.

## Preuve

Capture de `/controle/rang-fictif/0/INDICE` à 640 x 1024, fixture `fictif-ordre`. `controle-ecran.js` ne le voit
pas : le texte ne sort pas de la boîte du bouton.

## Cause

La largeur utile d'une tuile est de 90 px, bordure déduite.

## Correction

En forme Rang, la marque « À replacer » passe sur deux lignes. `nadia-prof` juge l'écran (R12).

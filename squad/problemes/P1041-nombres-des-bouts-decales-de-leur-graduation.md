# P1041 - Les nombres des bouts ne sont pas sous leur graduation

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-31, au sprint 4
- Propriétaire : `lea-dev`, en S4-1

## Symptôme

Alignés vers l'intérieur, « 0 » est à gauche de son trait et le milieu de « 1 000 000 » est plus près du trait de 900 000 (16 px) que du sien (38 px).

## Preuve

Page jetable sous Chromium, avec `recreo.css` et Andika. L'écran n'est pas codé. À 640 px de large, avec 11 graduations.

## Cause

L'alignement évite que « 1 000 000 » sorte de la carte.

## Correction

`conformite/design-s04.md`, U3, codée en S4-1. `controle-ecran.js` refuse un nombre décentré de plus de 1 px, cas fautif dans `EcranTest`.

# P1040 - « Valider » de la droite graduée passe sous le bas limite en paysage

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-31, au sprint 4
- Propriétaire : `lea-dev`, en S4-1

## Symptôme

Dans la proposition de design, après une erreur en 1024 x 640, « Valider » finit sous 551 px. M7k n'est pas tenu.

## Preuve

Page jetable sous Chromium, avec `recreo.css` et Andika. L'écran n'est pas codé. Bas de « Valider » : 560 px avec une consigne d'une ligne, 593 avec deux lignes, 644 avec un bloc « Adulte ».

## Cause

Verdict, consigne, nombre, droite et « Valider » sont empilés. Les hauteurs étaient calculées à la main.

## Correction

`conformite/design-s04.md`, U1, codée en S4-1. `controle-ecran.js` refuse une droite ou « Valider » sous le bas limite, cas fautif dans `EcranTest`.

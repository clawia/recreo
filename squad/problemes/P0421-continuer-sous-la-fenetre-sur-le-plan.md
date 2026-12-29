# P0421 - Plan de la classe à 360 x 640 : "Continuer" sort de la fenêtre après la réponse

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : `marc-dev` (disposition à confirmer par `ines-design`)

## Symptôme

Après une bonne réponse ou une révélation, le libellé de la bonne zone est coupé par le bas de la fenêtre. Pour
quatre objets sur six, "Continuer" est entièrement caché : l'enfant doit défiler sans que rien ne l'indique.

## Preuve

Partie jouée, Chromium, 360 x 640, page en haut. Le dessin finit à 604 px.

| Objets | "Continuer", de haut en bas |
|---|---|
| tableau, bureau, fenêtre, armoire | 653 à 709 px |
| porte, coin lecture | 612 à 668 px |

Sur la frise et à 744 x 551, "Continuer" est visible en entier.

## Cause

En-tête, verdict, consigne, énoncé et dessin occupent 604 px. Un libellé long fait passer "Continuer" dessous
(P5 de `design-s01.md`).

## Correction

En désignation, après la réponse, la consigne n'est plus affichée (l'énoncé reste) et "Continuer" reste à droite du
libellé, qui passe sur deux lignes au besoin. P5 de `design-s01.md` le faisait passer dessous. Le dessin, les zones
et les tailles de texte ne changent pas.

Mesuré sous Chromium sur les 6 items du plan et les 11 de la frise, à la révélation, page en haut : le bas du libellé
et de "Continuer" est au plus à 605 px sur 640 (avant : 709) et à 486 px sur 551.
Test : `DesignationTest.apresLaReponseLeLibelleEtContinuerTiennentDansLaFenetre`.

Le couple désignation, image est à rejouer (R14).

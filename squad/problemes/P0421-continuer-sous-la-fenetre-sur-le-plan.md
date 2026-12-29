# P0421 - Plan de la classe à 360 x 640 : "Continuer" sort de la fenêtre après la réponse

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : `ines-design` pour la disposition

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

À faire : à 360 x 640, page en haut, le libellé et "Continuer" visibles en entier après la réponse, sur les six
objets. Les zones gardent 48 px et 8 px d'écart (M10c), les textes leurs tailles (D3).

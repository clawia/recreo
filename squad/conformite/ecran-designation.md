# Audit d'écran : désignation

- **Juge** : `nadia-prof`, 2026-12-29, sprint s01
- **Objet** : `bootstrap/target/recreo.jar`, construit le 2026-12-29 à 16 h 08, `round-three` à `c36673c9`
- **Critères** : `criteres-prealables.md` (R11, R12, M10), `design-s01.md` (A5, P3 à P5)

| Couple | Jeux | Verdict |
|---|---|---|
| désignation, image | `designation-plan-de-la-classe`, `designation-frise-de-la-journee` | **VALIDE SOUS RESERVE** |

## Réserves

- `P0421` : sur le plan à 360 x 640, "Continuer" et le libellé sortent de la fenêtre après la réponse. Aucun
  critère ne fixait la place de "Continuer" ; le verdict reste visible (E7) et la page défile.
- `P0424` : texte alternatif du plan inexact.
- Réserves de contenu déjà ouvertes : `PCL-R1`, `FRI-R3`.

## P0201 et M10b

**Dépassement de la chaise accepté** : mesure et motif dans `P0201`. Les autres éléments dessinés, trait compris,
dépassent leur zone de 1,7 px au plus à 360 px. Les murs et l'axe des frises sont des décors communs, hors de
M10b. Aucune zone ne contient une partie d'un autre élément.

## Joué

Chromium sans fenêtre, piloté par script, une partie des captures relue. 360 x 640 au doigt simulé, 744 x 551 à
la souris.

- Les 6 items du plan et les 11 de la frise, chacun trouvé et chacun révélé, aux deux fenêtres. L'item le plus
  long de R12 en fait partie.
- Pour chaque jeu et chaque fenêtre : une partie où tout est révélé, avec indices et fin, et une sans faute, puis
  "Rejouer".
- Vies au CP : un cœur perdu par révélation, un rendu par une réponse du premier coup, partie menée au bout à 0.
- M10a : appuis hors zone et défilement commencé sur une zone, sans effet. Le défilement est joué au doigt simulé
  dans des fenêtres de 360 x 400 (plan) et 360 x 300 (frise).
- M10c, à 360 px : plus petite zone de 48,0 px, plus petit écart de 8,06 px.
- M10d à M10i : tenus. M10j : Tab suit l'ordre du YAML, Espace et Entrée valident. M10l : dessin et bonne zone
  présents pour chaque question révélée.
- Double clic sur une zone : une seule erreur. Zone déjà essayée : sans effet.

## Non joué

- Règle des vies du CM1 : aucun jeu de désignation de CM1 n'est servi.
- Vrai téléphone ou tablette, autre navigateur que Chromium, lecteur d'écran, réglage "moins d'animations",
  enfant de CP.

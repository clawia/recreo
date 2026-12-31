# Audit d'écran : désignation

- **Juge** : `nadia-prof`, 2026-12-29, sprint s01
- **Objet** : `bootstrap/target/recreo.jar`, construit le 2026-12-29 à 17 h 46, `round-three` à `9b73c921`. Ce qui
  n'est pas rejoué l'a été sur le jar du même jour à 16 h 08 (`c36673c9`)
- **Critères** : `criteres-prealables.md` (R11, R12, M10), `design-s01.md` (A5, P3 à P5)

| Couple | Jeux | Verdict |
|---|---|---|
| désignation, image | `designation-plan-de-la-classe`, `designation-frise-de-la-journee` | **VALIDE** |

## Sprint 4 à `01bd2df1`

2026-12-31, jar construit depuis `01bd2df1`, aux trois fenêtres d'`ADR-0009`. Les 6 items du plan et les 11 de la frise, quatre parties par jeu et par
fenêtre, jusqu'à la fin. `controle-ecran.js` sans défaut. Le verdict passe à **VALIDE**, les deux réserves de contenu sont levées (R8) :

- **`PCL-R1`, levée** (`6381f5f3`) : les six indices disent où chercher, contre quel mur ou en face de quoi, et le plan le confirme. Aucun
  n'emploie le libellé de la zone (M10k), et l'enfant doit encore regarder le dessin.
- **`FRI-R3`, levée** (`6381f5f3`) : un bol fumant et sa cuillère sous une lampe allumée, au début de la frise du soir. Le dessin dit
  un repas du soir et se distingue du petit-déjeuner.
- M10f : le plan finit à 533 px sur 1024 et 420 sur 551, la frise à 395 et 244. Verdict à 231 px au plus.

## Rejeu du sprint 3

2026-12-30, jar construit depuis `9a60ee68`, aux trois fenêtres d'`ADR-0009` : `fin.html` a changé (R14). **Verdict maintenu.** Les
6 items du plan et les 11 de la frise, quatre parties au moins par jeu, jusqu'à l'écran de fin. Il compte juste et montre chaque
question révélée avec le dessin, la bonne zone marquée et son libellé (M10l). `controle-ecran.js` sans défaut.

## Rejeu du sprint 2 (`P0661`)

2026-12-30, jar construit le même jour depuis `485498bc`, aux trois fenêtres d'`ADR-0009`. Chromium 161 sans
fenêtre, piloté par script, une partie des captures relue. Doigt simulé à 640 x 1024 et 1024 x 640, souris à 744 x 1133.

**Verdict maintenu**, pour les deux réserves de contenu `PCL-R1` et `FRI-R3`. La réserve `P0431` est éteinte : 360 px n'est
plus une cible (`DEC-0005`), et après une erreur le plan finit à 628 px pour 1024 et à 420 px pour 551.

29 parties : les 6 items du plan et les 11 de la frise, chacun trouvé du premier coup, corrigé après une ou deux erreurs et
révélé, à chaque fenêtre, jusqu'à l'écran de fin.

- `controle-ecran.js` : aucun défaut sur 617 écrans, fin comprise.
- M10f, bas du dessin à l'arrivée, et bas de "Continuer" et du libellé après la réponse, en px :

  | Bas limite | Plan, arrivée | Plan, après la réponse | Frise, arrivée | Frise, après la réponse |
  |---|---|---|---|---|
  | 1024 | 533 | 626 | 395 | 488 |
  | 1133 | 420 | 486 | 244 | 310 |
  | 551 | 420 | 486 | 244 | 310 |

- Dès 700 px de large, le dessin est à droite de l'énoncé : accepté. Consigne hors de la carte, avec son icône : acceptée.
- M10c : plus petite zone de 50,3 px, plus petit écart de 8,44 px. M10d, M10g à M10j et M10l : tenus. Double appui : une
  seule erreur.
- **M10a** : à la souris, aucun appui hors zone ne compte. Au doigt simulé, le navigateur rattache à la zone la plus proche un
  appui tombé à moins de 10 px d'elle (`P0662`) : accepté. Un défilement commencé sur une zone est sans effet, joué à
  320 px de haut pour le plan et 220 px pour la frise.

Les sections suivantes sont celles du sprint 1, aux anciennes fenêtres.

## Disposition après la réponse (`P0421`)

**Acceptée.** Après la réponse, la consigne disparaît, l'énoncé reste, et "Continuer" est à droite du libellé, qui passe
sur deux lignes au besoin. Sur les 17 items, libellé et "Continuer" finissent à 605 px au plus sur 640 et à 486 px sur
551. La consigne ne sert plus quand il n'y a rien à toucher, et elle revient à la question suivante. Règle écrite en P5
de `design-s01.md`.

## Réserves

- Réserves de contenu `PCL-R1` et `FRI-R3` : levées au sprint 4.

`P0424` : texte alternatif corrigé et servi sur les 6 items. La ligne ajoutée au tableau de la section 5 de
`criteres-prealables.md` est confirmée.

## P0201 et M10b

**Dépassement de la chaise accepté** : mesure et motif dans `P0201`. Les autres éléments dessinés, trait compris,
dépassent leur zone de 1,7 px au plus à 360 px. Les murs et l'axe des frises sont des décors communs, hors de
M10b. Aucune zone ne contient une partie d'un autre élément.

## Joué

Chromium sans fenêtre, piloté par script, une partie des captures relue. 360 x 640 au doigt simulé, 744 x 551 à
la souris.

- Rejeu : 21 parties. Les 6 items du plan et les 11 de la frise, chacun trouvé, corrigé après une erreur et révélé,
  aux deux fenêtres. L'item le plus long de R12 en fait partie.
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

- Au rejeu : M10a, et Tab sur toutes les zones. Leur code n'a pas changé.
- Règle des vies du CM1 : aucun jeu de désignation de CM1 n'est servi.
- Vrai téléphone ou tablette, autre navigateur que Chromium, lecteur d'écran, réglage "moins d'animations",
  enfant de CP.

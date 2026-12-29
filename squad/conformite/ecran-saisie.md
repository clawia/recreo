# Audit d'écran : saisie

- **Juge** : `nadia-prof`, 2026-12-29, sprint s01
- **Objet** : `bootstrap/target/recreo.jar`, construit le 2026-12-29 à 16 h 08, `round-three` à `c36673c9`
- **Critères** : `criteres-prealables.md` (R11, R12, M9), `design-s01.md` (A1, A2, A7, A8)

| Couple | Jeu | Verdict |
|---|---|---|
| saisie, élément court | `saisie-complements-10-cp` | **REFUSE** |
| saisie, lecture par l'adulte | `saisie-mot-dicte-cp` | **VALIDE SOUS RESERVE** |

## Motif du refus : élément court

Un seul motif, `P0420` : l'égalité n'est jamais complétée. L'enfant qui s'est trompé trois fois relit
"9 + ? = 10", et l'écran de fin le répète. M9f, M9n et E4 demandent "9 + 1 = 10".

À corriger : les trois points de la section Correction de `P0420`. Je rejouerai ensuite la confirmation, la
révélation et la fin de ce couple aux deux fenêtres.

## Réserves

| Couple | Réserve |
|---|---|
| les deux | `P0423` : réponses refusées barrées |
| élément court | `P0422` : champ coupé de 9 px, clavier ouvert, après deux réponses de 20 caractères |
| lecture par l'adulte | Mots proposés par le clavier d'une tablette (réserve du 2026-10-21) : non vérifiable ici |

## Joué

Chromium sans fenêtre, piloté par script, une partie des captures relue. 360 x 640 au doigt simulé, 744 x 551 à
la souris.

- Les 11 calculs et les 12 mots, chacun trouvé et chacun révélé, aux deux fenêtres. Les items les plus longs de
  R12 en font partie.
- Pour chaque jeu et chaque fenêtre : une partie avec erreurs, indice, révélations et fin, et une sans faute, puis
  "Rejouer".
- Vies au CP : un cœur perdu par révélation, un rendu par une réponse du premier coup, partie menée au bout à 0.
- M9a, M9c à M9e, M9g, M9h, M9k et M9m : tenus sur les cas joués. Attributs de M9i et M9j lus dans la page servie.
- M9b : les 11 nombres écrits en lettres sont acceptés, sept opérations comme "10-2" sont refusées. La forme à
  zéro initial n'est jouée que pour 7 et 10.
- M9l à 360 x 360 : tenu en dictée avec deux refus de 20 lettres, et en calcul avec un seul (`P0422` pour deux).
- Double clic sur "Valider", touche Entrée maintenue, "Continuer" au clavier, quitter puis reprendre, session
  perdue : aucun essai compté en trop, aucun écran sauté.

## Non joué

- Règle des vies du CM1 : aucun jeu de saisie de CM1 n'est servi.
- Vrai téléphone ou tablette, clavier de l'appareil, autre navigateur que Chromium, lecteur d'écran, réglage
  "moins d'animations", enfant de CP.

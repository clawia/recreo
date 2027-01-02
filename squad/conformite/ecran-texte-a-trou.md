# Audit d'écran : texte à trou

- **Juge** : `nadia-prof`, 2026-12-30, sprint s03
- **Objet** : jar construit depuis `round-three` à `f50f3ff9`, puis rejeu à `9a60ee68`
- **Critères** : `criteres-prealables.md` (R11 à R14, M6, sections 1, 2 et 4), `design-s03.md` (T10), fenêtres d'`ADR-0009`
- **Couples** : `python squad/outils/marc-dev/couples-r11.py`

| Couple | Jeux joués (paquet) | Verdict | Réserve |
|---|---|---|---|
| élément court | `cp-mot-manquant`, `cp-pluriel`, `cm1-accord-sujet-verbe`, `cm1-accords-groupe-nominal`, `cm1-conjugaison-present`, `cm1-homophones`, `cm1-mots-de-liaison` | **VALIDE** | |
| phrase | `cp-pluriel`, premier item, le seul du couple | **VALIDE** | |

## Sprint 7 à `73b17394` : premier passage au CM2 (C-7)

2027-01-02, jar construit depuis `73b17394`, aux trois fenêtres d'`ADR-0009`. `controle-ecran.js` à chaque état joué et à la fin,
sans défaut.

| Couple au CM2 | Jeux joués (paquet) | Verdict |
|---|---|---|
| élément court, et phrase | `cm2-passe-simple`, `cm2-accord-sujet-attribut` | **VALIDE** |

- Les 28 questions à chaque fenêtre : du premier coup, après chacune des deux erreurs, et révélées.
- À l'arrivée : 331 px sur 1024, 286 sur 1133 et 248 sur 551. Après une erreur : 477, 412 et 347. Verdict : 273, 246 et 246.
- Un cœur perdu par révélation, aucun rendu, fin après la troisième révélation.
- Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant, glissement, clavier.

## Sprint 4 à `01bd2df1`

Verdicts maintenus. Les 7 jeux aux trois fenêtres, une partie mêlée chacun, sauf `cm1-mots-de-liaison`, fini à 1024 x 640
seulement. La page mesurée avec l'ancien et le nouveau style : 0 écart. `controle-ecran.js` sans défaut.

## Rejeu à `9a60ee68`

Les 7 jeux aux trois fenêtres. Les 151 items sont vus à 640 px, 149 à 1024 px et 148 à 744 px de large : manquent des items de
`cm1-homophones`, vus à une autre fenêtre. `controle-ecran.js` sur 2 879 écrans, fin comprise, sans défaut.

- **`P0884`, levé** : dans l'indice de `cm1-conjugaison-present`, le ":" reste avec "danserez'".
- M6h : mêmes hauteurs qu'au tableau ci-dessous. E7 : 300, 273 et 273 px au plus bas.

Les sections suivantes sont celles du passage à `f50f3ff9`.

## Tenu

- **`P0820`** : le trou reste dans sa phrase.
- M6a, M6b : la phrase reste entière. À la confirmation et à la révélation, le mot juste y est, souligné.
- M6d : après une erreur, le trou est vide, le mot essayé porte une croix et "Essayé", et ne répond plus.
- M6e : révélation à la première erreur avec 2 propositions, à la deuxième avec 3, à la troisième avec 4.
- M6f : "Donc, il ne peut pas entrer dans la salle.", "Où vas-tu ?". La liste garde "donc" et "où".
- M6g : le trou garde sa largeur après une erreur. Son nom accessible est "mot à trouver".
- M6h : bas des propositions, en px :

  | Bas limite | À l'arrivée | Après une erreur |
  |---|---|---|
  | 1024 | 393 | 523 |
  | 1133 | 286 | 412 |
  | 551 | 286 | 412 |

- E7 : le verdict finit au plus bas à 300, 273 et 246 px.
- T10 : à 640 px, quatre propositions sont sur deux lignes de deux.
- E10 : l'écran de fin montre la phrase avec "___" et la réponse dessous. Accepté.
- Vies : au CP, partie menée au bout. Au CM1, fin après la troisième révélation.

## Joué

Chromium sans fenêtre, piloté par script, contre l'application lancée. 640 x 1024, 744 x 1133, 1024 x 640.

- Les 151 items des 7 jeux, chacun à chacune des trois fenêtres, dont le plus long (`cm1-accord-sujet-verbe`). Parties
  toujours fausses, mêlées, une erreur par question, sans faute.
- `controle-ecran.js` à chaque état, sans défaut.
- Une partie au clavier seul par fenêtre, sur `cm1-conjugaison-present`.
- Une partie des captures relue.

## Non joué

- Chaque item dans chacun de ses états. Vraie tablette, autre navigateur, lecteur d'écran, enfant. La réserve F1 des
  critères reste ouverte.

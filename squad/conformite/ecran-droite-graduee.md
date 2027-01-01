# Audit d'écran : droite graduée

- **Juge** : `nadia-prof`, 2026-12-31, sprint s04
- **Objet** : jar construit depuis `01bd2df1`
- **Critères** : `criteres-prealables.md` (R11, R12, M7, sections 1, 2 et 4), `design-s04.md` (U1 à U6), fenêtres d'`ADR-0009`
- **Couples** : `python squad/outils/marc-dev/couples-r11.py`

| Couple | Jeux joués (paquet) | Verdict | Réserve |
|---|---|---|---|
| droite | `cp-droite-jusqu-a-20`, `cp-droite-dizaines`, `cm1-droite-entiers`, `cm1-droite-fractions` | **VALIDE** | |

Les textes ont leur fiche. `MAT-CM1-06` : la moitié « droite numérique » a son verdict de texte et d'écran.

## S7-8 à `c06df2dc`

2027-01-02, jar construit depuis `c06df2dc`, aux trois fenêtres d'`ADR-0009` : `cm1-droite-entiers`, dont la première droite a 10
graduations de 0 à 900 000. Arrivée, chaque mauvaise graduation de ses trois nombres, révélation et fin. `controle-ecran.js` sans
défaut. « 800 000 » placé ne touche pas « 900 000 » (M7m), et « 900 000 » tient dans la carte à 640 px. 7 captures relues. Bas de la
droite et de « Valider » au plus, arrivée puis erreur : 499 et 621 px sur 1024, 472 et 567 sur 1133, 422 et 517 sur 551.
Verdict maintenu.

## S7-5 à `55a93e5e` : premiers jeux de droite du CM2

2027-01-02, jar construit depuis `55a93e5e`, aux trois fenêtres d'`ADR-0009`. Verdict d'écran : **VALIDE** pour le couple droite au
CM2, avec `cm2-droite-grands-nombres`, `cm2-droite-fractions` et `cm2-droite-decimaux`. Le refus de `cm2-droite-fractions`, levé
depuis, portait sur son texte seul. « 2/3 » a autant de caractères que « 1/3 » : la correction DRF2-1 ne demande pas de rejouer l'écran.

- **Joué** : 86 parties, 2 880 écrans passés à `controle-ecran.js`, aucun défaut. À chaque fenêtre, chacune des 35 questions est
  trouvée du premier coup, essayée sur chacune de ses mauvaises graduations et révélée à la troisième erreur. Un texte élargi
  exprès est bien signalé. 16 captures relues.
- **Indice** : il donne le bon côté après chaque première et deuxième erreur.
- **Vies** (C-7, R12) : 3 cœurs au départ. Une erreur n'en coûte pas, une révélation en coûte un, une réponse du premier coup n'en
  rend pas. La partie finit après la troisième révélation et « Continuer », sinon à la dixième question.
- **Fin** : chaque question révélée est relue avec sa droite, le nombre placé et l'explication.
- **M7j** : colonne la plus étroite, 48,1 px pour 48 exigés (grands nombres à 640 px). « 900 000 000 » tient dans la carte.
- **M7k**, au plus, en px :

  | Bas limite | Droite, arrivée | « Valider », arrivée | Droite, après une erreur | « Valider », après une erreur | Verdict |
  |---|---|---|---|---|---|
  | 1024 | 435 | 499 | 557 | 621 | 269 |
  | 1133 | 408 | 472 | 503 | 567 | 215 |
  | 551 | 422 | 164 | 517 | 259 | 215 |

- En paysage, une fois la question finie, le mot « Réponse » descend jusqu'à 553 px pour 551. Le nombre placé, le verdict et
  « Continuer » sont au-dessus : E4 et E7 sont tenus.
- **Non rejoué au CM2** : clavier, double appui, rechargement, « Quitter ». Joués à l'audit du sprint 4, au CM1 pour le clavier.

## Tenu

- M7c, M7g : aucun curseur à l'arrivée ni après une erreur, « Valider » inactif. Un appui à 20 px du centre d'une colonne choisit
  sa graduation, un second appui la corrige. Colonnes de 53,8, 57,5 et 82,6 px.
- M7d, M7l : l'indice suit la dernière réponse, y compris quand l'enfant passe de l'autre côté du nombre. Il part de la croix
  entourée, sans valeur ni nombre de graduations.
- M7h : la graduation refusée porte une croix, et un appui dessus ne déplace pas le curseur. Révélation à la troisième erreur.
- M7e, M7i : avant la réponse, seuls les repères sont écrits dans la page.
- M7j, M7k, bas de la droite et de « Valider », en px :

  | Bas limite | Droite, arrivée | « Valider », arrivée | Droite, après une erreur | « Valider », après une erreur | Verdict |
  |---|---|---|---|---|---|
  | 1024 | 435 | 499 | 557 | 621 | 269 |
  | 1133 | 408 | 472 | 503 | 567 | 215 |
  | 551 | 422 | 164 | 517 | 259 | 215 |

- M7m : le nombre s'écrit sous sa graduation, dans un cadre plein ou double, avec "Juste" ou "Réponse". Les croix restent. Aucun
  nombre n'en touche un autre, "900 000" à côté de "1 000 000" compris.
- M7n : au clavier seul, la première flèche coche la première graduation, les suivantes avancent d'une, rien ne se passe au bout,
  Entrée valide. Le nom dit "Graduation 11 sur 11, déjà essayée".
- M7o : l'écran de fin montre chaque question révélée avec sa droite, le nombre placé et l'explication.
- Vies : au CP, partie menée au bout à 0 cœur, un cœur rendu par une réponse du premier coup. Au CM1, fin après la troisième
  révélation.
- V7 : un double appui sur « Valider » compte une erreur. Recharger garde l'erreur. Quitter demande une confirmation.

## Joué

Chromium sans fenêtre, piloté par script : chaque réponse est un appui sur l'écran servi. Les 40 questions des quatre jeux, quatre
parties par jeu et par fenêtre : que des réponses fausses, une erreur par question, sans faute, mêlées.
`controle-ecran.js` à chaque état et à la fin, sans défaut. Clavier et doigt simulé : `cm1-droite-entiers`. Une partie des captures
relue.

## Non joué

Vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant. La réserve F1 des critères reste ouverte.

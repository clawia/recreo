# Audit d'écran : choix

- **Juge** : `nadia-prof`, 2026-12-29, sprint s01
- **Objet** : `bootstrap/target/recreo.jar`, construit le 2026-12-29 à 17 h 46, `round-three` à `9b73c921`. Ce qui
  n'est pas rejoué l'a été sur le jar du même jour à 16 h 08 (`c36673c9`)
- **Critères** : `criteres-prealables.md` (R11, R12, sections 1 à 5), `design-s01.md`
- **Couples** : `python squad/outils/marc-dev/couples-r11.py`

| Couple | Jeux joués (paquet) | Verdict | Réserves |
|---|---|---|---|
| élément court | `cp-comparer-nombres`, `cp-additions-jusqu-a-10`, `cp-le-bon-son`, `cm1-problemes-etapes`, `cp-nature-mot`, `cm1-conjugaison-present`, `cm1-mots-de-liaison`, `cm1-eps-roles`, `cm1-fractions`, `cp-nombres-jusqu-a-100`, `cm1-grands-nombres`, `cm1-division-posee`, `cm1-multiplication-posee`, `cm1-multiplications-divisions-10-100` | **VALIDE** | aucune |
| phrase | `cm1-sciences-mouvement`, `cp-eps-corps-effort`, `cm1-sciences-nutrition` | **VALIDE** | aucune |
| élément court + image | `cp-decrire-une-oeuvre`, `cp-figures-planes`, `cp-monnaie` | **VALIDE** | aucune |
| phrase + image | `cp-monnaie`, `cp-decrire-une-oeuvre` | **VALIDE** | aucune |
| élément court + tableau | `cm1-sciences-extraire-information` | **VALIDE** | aucune |
| élément court + texte support | `cm1-sciences-extraire-information`, `cp-texte-narratif`, `cp-emc-differences-choix`, `cm1-lire-texte-choix` | **VALIDE** | aucune |
| élément court + support en anglais | `cm1-anglais-message-choix` | **VALIDE** | aucune |
| phrase + texte support | `cm1-histoire-geographie-lire-un-document`, `cp-texte-narratif` | **VALIDE** | aucune |
| œuvres au choix + image | `cp-rapprocher-deux-oeuvres` | **VALIDE** | aucune |
| images au choix | `cp-mot-image-choix` | **VALIDE** | aucune |
| élément court + lecture par l'adulte | `cp-position-syllabe`, `cp-son-dans-mot`, `cp-lettre-du-son`, `cp-digraphe-du-son`, `cp-voyelle-du-son` | **VALIDE** | aucune |

## Sprint 10 à `61a69759` : calendrier du CP (S10-2)

2027-01-02, jar construit depuis `61a69759`, aux trois fenêtres d'`ADR-0009`. `controle-ecran.js` à chaque état joué et à la fin, sans
défaut.

| Couple au CP | Jeu joué (paquet) | Verdict |
|---|---|---|
| élément court, avec et sans tableau | `cp-qlm-calendrier-choix` | **VALIDE** |

- 22 parties. Les 13 items à chaque fenêtre : du premier coup, après une erreur et révélés, jusqu'à la fin.
- Le tableau de 5 lignes tient avec la question et les trois propositions. Propositions à l'arrivée : 613 px sur 1024, 252 sur 1133 et
  252 sur 551. Après une erreur : 863, 315 et 315. Verdict : 273 px au plus.
- À 0 cœur, la partie continue jusqu'à la dixième question (V4). À la fin, « Revoir le tableau » accompagne les items à tableau.
- Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant.

## Sprint 9 à `51029d79` : français du CP (S9-1)

2027-01-02, jar construit depuis `51029d79`, aux trois fenêtres d'`ADR-0009`. **VALIDE** pour `cp-lettre-muette`, `cp-niveaux-de-langue`,
`cp-sens-des-mots`, `cp-phrase-bien-ecrite` et `cp-accords` (`-choix`). Les textes sont jugés dans les fiches.

- Les 60 items à chaque fenêtre : du premier coup, après une erreur sur chaque distracteur, et révélés. À deux propositions, une erreur
  révèle (E3).
- `controle-ecran.js` à chaque état et à la fin : aucun défaut.
- Bas le plus bas :

  | Bas limite | À l'arrivée | Après une erreur | Verdict |
  |---|---|---|---|
  | 1024 | 515 | 610 | 304 |
  | 1133 | 348 | 414 | 358 |
  | 551 | 348 | 348 | 304 |

- Vies : un cœur perdu par révélation, rendu par une réponse du premier coup, partie menée au bout à 0 cœur.
- Fin : comptes exacts, chaque réponse révélée est relue.
- Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant, clavier.

## Sprint 9 : problèmes et mesures

2027-01-02, jar construit depuis le contenu de `6fda0ade`, aux trois fenêtres d'`ADR-0009`. Chromium sans fenêtre, piloté par
script, une partie des captures relue. `controle-ecran.js` à chaque état joué et à la fin : aucun défaut.

| Jeu (paquet) | Verdict |
|---|---|
| `cp-suites-rang-choix` | **VALIDE** |
| `cp-metre-centimetre-choix` | **VALIDE** |
| `cm1-problemes-multiplicatifs-choix` | **VALIDE** |
| `cm1-proportionnalite-choix` | **VALIDE** |

- 83 parties, 2 062 écrans. Les 48 items sont trouvés du premier coup, corrigés après chaque distracteur et révélés, aux trois fenêtres. Avec deux
  propositions, la première erreur révèle la réponse, avec l'indice.
- Propositions, bas le plus bas à l'arrivée : 537 px sur 1024, 348 sur 1133 et sur 551. Verdict : 358, 358 et 331 px.
- Cœurs et comptes de l'écran de fin : justes. Double appui, rechargement, clavier et abandon, joués sur `cp-suites-rang-choix` : tenus.

Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant.

## Sprint 10 : S10-1 au CM1

2027-01-02, jar construit depuis le contenu de `897dd751`, aux trois fenêtres d'`ADR-0009`. **Élément court et phrase, au CM1 : VALIDE, maintenu.** Joué sur
`cm1-ordre-grandeur-choix` et `cm1-mot-inconnu-choix`.

- Les 25 questions à chaque fenêtre : du premier coup, après une erreur, et révélées. De 13 à 24 parties par jeu et par fenêtre.
- `controle-ecran.js` à chaque état joué et à la fin, sans défaut. Propositions à l'arrivée : 527 px sur 1024, 360 sur 1133 et 360 sur 551.
- Une page de Chromium s'est arrêtée une fois pendant le script (`P1813`) ; la fenêtre a été rejouée en entier.
- Une partie des captures relue. Non joué : clavier, vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant.

## Sprint 8 : nombres et calcul du CP

2027-01-02, jar construit depuis `c946c146` (`s08-cp-nombres` et `round-three` à `b4379f88`), aux trois fenêtres d'`ADR-0009`, doigt
simulé sauf à 744 x 1133. `controle-ecran.js` à chaque état joué et à la fin. Une partie des captures relue.

| Couple au CP | Jeux joués (paquet) | Verdict |
|---|---|---|
| élément court | `cp-rangs-choix`, `cp-problemes-deux-etapes-choix` | **VALIDE** |
| élément court, signe à placer | `cp-signes-calcul-choix` | **VALIDE** à `df7f067d` |

- 51 parties, aucun défaut. Les 36 items trouvés du premier coup, corrigés après une erreur et révélés, à chaque fenêtre, jusqu'à la fin.
- Verdict, bas le plus bas : 300 px sur 1024, 300 sur 1133 et 273 sur 551.
- Les listes de `cp-rangs-choix` passent sur deux lignes, trois en paysage. L'ordre de lecture reste clair : accepté.

**`P1625`, levé.** Refusé à `bec79413` : le « - » placé était souligné et se lisait « = ». Rejoué à `df7f067d`, 16 parties aux trois
fenêtres : les 9 items à signe montrent « + », « - » ou « = » en gras sur fond jaune, sans trait, à la confirmation et à la révélation.
Aucun défaut.

À l'écran de fin, « 50 ? 20 = 30 » garde son « ? » avec « La réponse : - » dessous, comme tous les jeux à choix (`P0420`) : accepté.

Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant.

## Sprint 8 à `7cca7597` : français du CM1

2027-01-02, jar construit depuis `7cca7597`, aux trois fenêtres d'`ADR-0009`. `controle-ecran.js` à chaque état joué et à la fin,
sans défaut.

**Élément court et phrase, au CM1 : VALIDE, maintenu.** Joué sur `cm1-mots-disciplines`, `cm1-types-phrases`, `cm1-verbe-sujet` et
`cm1-passe-compose`. `cm1-mots-disciplines`, corrigé (`P1652`),
rejoué en entier à `d5a7f527` : sans défaut.

- Les 48 questions à chaque fenêtre : du premier coup, après l'une puis l'autre erreur, et révélées. Trois questions de
  `cm1-types-phrases` n'ont que deux propositions : révélées dès la première erreur, avec l'indice.
- Propositions à l'arrivée : 419 px sur 1024, 308 sur 1133 et 270 sur 551. Après une erreur : 561, 479 et 392. Verdict : 331, 358 et 331.
- Un cœur perdu par révélation, fin après la troisième. Double appui, rechargement, « Entrée » et abandon joués sur
  `cm1-verbe-sujet` : tenus.
- Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant.

## Sprint 8 à `0dae7957` : calcul et suites au CM1

2027-01-02, jar construit depuis `0dae7957`, aux trois fenêtres d'`ADR-0009`. **Élément court au CM1 : VALIDE**, avec
`cm1-calculs-parentheses-choix` et `cm1-suites-regles-choix`.

- De 10 à 20 parties par jeu et par fenêtre. Les 24 questions sont trouvées du premier coup, corrigées après une erreur et révélées à
  chaque fenêtre.
- `controle-ecran.js` à chaque état joué et à la fin, sans défaut. Propositions à l'arrivée : 419 px sur 1024, 252 sur 1133 et 252 sur
  551. Après une réponse : 695, 315 et 315. Verdict : 300, 300 et 273 px.
- Un cœur perdu par révélation, fin après la troisième. L'écran de fin compte juste.
- Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant.

## Sprint 9 à `d229a4fc` : nombres et calcul au CM1 (S9-2)

2027-01-02, jar construit depuis `d229a4fc`, aux trois fenêtres d'`ADR-0009`. **Élément court au CM1 : VALIDE**, avec
`cm1-unites-numeration-choix`, `cm1-fractions-calculs-choix`, `cm1-partie-entiere-arrondi-choix` et `cm1-calcul-mental-decimaux-choix`.

- De 14 à 35 parties par jeu et par fenêtre. Les 53 questions sont trouvées du premier coup, corrigées après une erreur et révélées à
  chaque fenêtre.
- `controle-ecran.js` à chaque état joué et à la fin, sans défaut. Propositions à l'arrivée : 505 px au plus sur 1024, 360 sur 1133 et
  360 sur 551. Après une réponse : 718, 360 et 360. Verdict : 300, 300 et 273 px.
- L'égalité est complétée par la réponse. Un cœur perdu par révélation, fin après la troisième. L'écran de fin compte juste.
- En paysage, « Combien y a-t-il » peut passer à la ligne après « a- » : accepté, le mot se lit.
- Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant.

## Sprint 10 à `965c3e1e` : sciences et grammaire du CM1

2027-01-02, jar construit sur les textes de `965c3e1e`, aux trois fenêtres d'`ADR-0009`. `ControleDesItemsTest` ciblé sur les
sept paquets : vert, chaque item et chaque plateau dans chaque état.
**Élément court et phrase, au CM1 : VALIDE, maintenu.** Joué sur `cm1-sciences-espece-choix` et `cm1-nature-fonction-choix`.

- Une partie de 10 questions par jeu et par fenêtre : du premier coup, corrigées après une erreur, et deux révélées. Bas le plus
  bas des propositions à l'arrivée : 441 sur 1024, 288 sur 1133, 252 sur 551.
- Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant, clavier.

## Sprint 9 à `11e3c664` : grammaire du CM1

2027-01-02, jar construit sur les textes de `11e3c664`, aux trois fenêtres d'`ADR-0009`. **Élément court et phrase, au CM1 : VALIDE,
maintenu.** Joué sur `cm1-interrogation`, `cm1-complements`, `cm1-pronoms` et `cm1-accords-transformer`.

- Les 48 questions à chaque fenêtre : du premier coup, corrigées après une erreur, et révélées. Les 12 questions à deux propositions
  sont révélées dès la première erreur, avec l'indice.
- `controle-ecran.js` à chaque état joué et à la fin : aucun défaut. Bas le plus bas :

  | Bas limite | À l'arrivée | Après une réponse | Verdict |
  |---|---|---|---|
  | 1024 | 419 | 695 | 331 |
  | 1133 | 252 | 315 | 385 |
  | 551 | 252 | 315 | 331 |

- Un cœur perdu par révélation, fin après la troisième. Comptes de fin exacts, réponses révélées relues.
- Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant, clavier.

## Sprint 7 à `07441886` : élément court au CM2

2027-01-02, jar construit depuis `07441886`, aux trois fenêtres d'`ADR-0009`. **Élément court au CM2 : VALIDE.** Joué côte à côte (`cm2-parentheses`) et en colonne (`cm2-estimer`, `cm2-multiplication-decimale`,
`cm2-division-decimale`).

- De 21 à 27 parties par jeu et par fenêtre : une erreur par question, que des réponses fausses, sans faute. Les 51 questions sont
  jouées après une erreur à chaque fenêtre, et révélées à une fenêtre au moins.
- `controle-ecran.js` à chaque état joué et à la fin, sans défaut. Propositions à l'arrivée : 510 px sur 1024, 348 sur 1133 et 348 sur
  551. Après une réponse : 706, 348 et 348. Verdict : 300, 300 et 273 px.
- **Vies au CM2 (R12)**, `cm2-parentheses`, partie mêlée à 1024 x 640 : un cœur perdu par révélation, aucun pour une erreur
  corrigée, aucun rendu par une réponse du premier coup, fin après la troisième révélation et « Continuer ». V1 à V4 sont tenus.
- Rejoués à `6f1ee87e` : `cm2-estimer`, `cm2-multiplication-decimale` et `cm2-division-decimale`, 19 à 27 parties par fenêtre. Les
  37 questions sont jouées après une erreur à chaque fenêtre et révélées à une au moins. Mêmes hauteurs, aucun défaut.
- **`P1444`, levé** : les 12 opérations de `cm2-estimer` tiennent sur une ligne aux trois fenêtres.
- Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant.

## Sprint 7 à `73b17394` : français du CM2

2027-01-02, jar construit depuis `73b17394`, aux trois fenêtres d'`ADR-0009`. `controle-ecran.js` à chaque état joué et à la fin,
sans défaut.

**Élément court et phrase, au CM2 : VALIDE.** Joué sur `cm2-relations-mots`, `cm2-groupes-phrase` et `cm2-accords-nom`.

- Les 37 questions à chaque fenêtre : du premier coup, après chacune des deux erreurs, et révélées.
- Propositions à l'arrivée : 515 px sur 1024, 348 sur 1133 et 348 sur 551. Après une erreur : 637, 479 et 392. Verdict : 300, 300 et 273.
- Une proposition de plus de 20 caractères est écrite plus petit que les autres. Dans ces trois paquets, ce n'est jamais la bonne réponse.
- Les trois paquets, corrigés, rejoués en entier à `63dc62a9` : sans défaut, aucune hauteur au-dessus de celles-ci.
- Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant, glissement, clavier.

## Sprint 7 : premier passage au CM2 (C-7)

2027-01-02, jar construit depuis `0e1fed06`, aux trois fenêtres d'`ADR-0009`. `controle-ecran.js` à chaque état joué et à la fin,
sans défaut.

| Couple au CM2 | Jeux joués (paquet) | Verdict |
|---|---|---|
| élément court, trois dispositions | `cm2-grands-nombres`, `cm2-comparer-entiers`, `cm2-multiples-diviseurs`, `cm2-fractions-ecrire`, `cm2-fractions-comparer`, `cm2-fractions-calculer`, `cm2-decimaux-unites`, `cm2-decimaux-comparer` | **VALIDE** |
| phrase | les mêmes, sauf `cm2-fractions-calculer` | **VALIDE** |

Ces verdicts portent sur l'écran. Les textes sont jugés dans les fiches des paquets.

- Les 99 items des 8 jeux, chacun trouvé du premier coup, trouvé après chacune des deux erreurs, et révélé, à chaque
  fenêtre : 187 parties, 4 592 écrans.
- **Vies, sur `cm2-grands-nombres`, premier jeu du CM2, et sur les sept autres : tenu.** 3 cœurs au départ, un cœur perdu à la révélation et
  non à l'erreur, aucun cœur rendu, fin après la troisième révélation et « Continuer » (57 parties).
- `cm2-grands-nombres` : un double appui compte une erreur, recharger la garde, « Entrée » répond et le focus va au verdict.
  Quitter demande une confirmation, une partie arrêtée mène aux jeux.
- Bas le plus bas, en px :

  | Bas limite | Propositions et énoncé, arrivée | Après une erreur | Verdict |
  |---|---|---|---|
  | 1024 | 477 | 588 | 300 |
  | 1133 | 351 | 495 | 354 |
  | 551 | 348 | 408 | 327 |

- L'écran de fin montre chaque réponse révélée, et compte les questions jouées et trouvées.
- `cm2-multiples-diviseurs` et `cm2-fractions-comparer`, rejoués en entier à `d1c64cd3` : 43 parties, sans défaut.

Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant.

## S7-8 à `c06df2dc`

2027-01-02, jar construit depuis `c06df2dc`, aux trois fenêtres d'`ADR-0009` : items 7, 14 et 23 de `cm1-grands-nombres`, 2, 4, 9 et 10
de `cm1-sciences-chaine-alimentaire`, avec bonne réponse, chaque erreur, révélation et fin. `controle-ecran.js` à chaque état de
ces items et à la fin, sans défaut, et il signale un texte élargi exprès. 17 captures relues. Bas des propositions et du verdict au plus, à
l'arrivée : 451 px sur 1024, 276 sur 1133, 252 sur 551. Après une erreur : 582, 300 et 272. Verdicts du tableau maintenus.

## Sprint 4 à `01bd2df1`

2026-12-31, jar construit depuis `01bd2df1`, aux trois fenêtres d'`ADR-0009`. `controle-ecran.js` à chaque état joué et à la fin, sans défaut.

**Images au choix, validé.** Les 10 mots, quatre parties par fenêtre.

- A6 : le mot et les trois images se voient ensemble. Bas des propositions à l'arrivée : 451 px sur 1024, 500 sur 1133, 520 sur
  551. Dessins de 186, 160 et 170 px de large. Une fois la réponse donnée, 150 px en paysage : accepté, il n'y a plus à choisir.
- A8, A3 : aucun nom d'image dans les noms accessibles ni dans le texte visible des 6 questions relues, une description à la place.
- A4 : l'indice découpe le mot, la révélation le relit. L'écran de fin montre le mot et son dessin, calé à gauche sous un mot
  centré : accepté.

**Œuvres au choix + image, validé.** Les 6 items.

- **`P0502`, levé, 753 px acceptés.** À 640 x 1024, les images finissent à 753 px et leurs cadres à 798 px pour un bas limite de
  1024 : les trois œuvres se voient sans défiler, ce que demandait la réserve. 713 px n'est pas nécessaire. Après une erreur, 852 px.
- **`P1080`, levé, 117 px acceptés.** En 1024 x 640, `oeuvre-10` mesure 117 x 170 px, et `oeuvre-quatre-saisons` 125 x 170. La
  question demande comment l'eau est dessinée : les traits de pluie et le pont se voient, relus à la densité 2 d'une tablette.
  Aucun critère ne fixe 148 px pour une œuvre au choix.

**Texte support.** Dès 700 px, le texte est à gauche, la question et les réponses à droite. Accepté : l'enfant relit sans perdre la
question. Rien n'est caché ni replié, le texte reste à la révélation (M8b), et l'écran de fin le rend par « Revoir le texte ».

- `cm1-lire-texte-choix`, 48 à 54 mots (M8d) : texte à 386 px au plus à l'arrivée en 1024 x 640, 481 après une erreur, réponses à
  503. Tout se voit sans défiler.
- `cp-emc-differences-choix` : réponses à 387 px à l'arrivée, 501 après une erreur, en 1024 x 640.
- Cinq jeux déjà servis, quatre parties chacun : `cp-texte-narratif`, `cm1-comprehension`, `cm1-substituts`,
  `cm1-histoire-geographie-lire-un-document`, `cm1-sciences-extraire-information`. Réponses à 470 px au plus à l'arrivée en
  1024 x 640, 577 après une erreur : seul le bas de la dernière réponse demande de défiler.
- **Support en anglais, `P1160` levé à `bd84c02c`** : les 10 textes, quatre parties par fenêtre, `controle-ecran.js` sans défaut. Plus
  de ligne vide. Le support finit au plus bas à 299 px à l'arrivée et 394 après une erreur en 1024 x 640, les réponses à 424 et
  539 pour un bas limite de 551. À 640 x 1024, les réponses finissent à 707 px après une erreur. À la révélation en 1024 x 640,
  elles finissent à 643 px : le verdict et le texte se voient sans défiler. M8f est tenu sur la page servie.

**Les six autres couples, maintenus.** Les autres jeux à choix et à trou, 112 en tout, sont joués aux trois fenêtres, une partie mêlée
chacun. À chacun des 7 947 états, la page est mesurée avec le style de `4d4cc7e5` puis avec le nouveau : 0 écart sans texte
support. Le script ne sait pas répondre à `cp-additions-jusqu-a-10`, et n'a pas fini `cp-position-syllabe`,
`cp-digraphe-du-son` ni `cm1-mots-de-liaison` à toutes les fenêtres.

## Rejeu du sprint 3 à `9a60ee68`

2026-12-30, aux trois fenêtres d'`ADR-0009`, après la correction de `P0884` : 18 jeux, au moins un par couple et par disposition, et les
6 jeux à choix où un signe passait seul à la ligne. Quatre parties chacun : que des réponses fausses, une erreur par question, sans
faute, mêlées. `controle-ecran.js` sur 4 866 écrans, fin comprise, sans défaut.

- **`P0884`, levé** : plus aucun signe seul en début de ligne, ni espace ordinaire devant un signe double.
- Verdicts du tableau maintenus. Le verdict finit au plus bas à 300, 273 et 273 px.
- `P0502` reste ouvert : le code n'est pas livré.

## Rejeu du sprint 3 à `f50f3ff9`

2026-12-30, jar construit depuis `f50f3ff9`, aux trois fenêtres d'`ADR-0009` : 12 jeux, au moins un par couple et par
disposition, deux parties chacun, avec bonne réponse, erreur, révélation et fin. `controle-ecran.js` sans défaut.

- **`P0415`, levé** : l'item 8 de `cp-decrire-une-oeuvre` demande "Que fait cette personne ?". L'instrument tenu à deux mains
  se reconnaît à 174 x 200 px.
- `P0502` reste ouvert : à 640 x 1024, la troisième œuvre est coupée par le bas de la fenêtre.

## Rejeu du sprint 2

2026-12-30, jar construit depuis `d0840079`, aux trois fenêtres d'`ADR-0007` : 14 jeux, au moins un par couple et par disposition,
deux parties par jeu et par fenêtre. Chaque couple est joué avec bonne réponse, erreur, révélation et fin.
`controle-ecran.js` ne trouve aucun défaut.

- **Rouleaux à 92 px (`P0413`) : acceptés.** Tous les rouleaux côte à côte font 92 px, avant et après la réponse. "Essayé" et
  "Réponse" ne touchent plus la bordure.
- **Consigne et question (`P0414`) : accepté.** La consigne est hors de la carte, avec son icône, en 24 px maigre. La question
  est seule dans la carte, en gras. Sur l'énoncé de 283 caractères de `cm1-eps-roles`, l'œil va à la question.
- **D6** : tenu. Remesuré le 2026-12-30 sur `bootstrap/target/recreo.jar` du 2026-12-29 à 23 h 52, à l'arrivée de 343 items
  visés par D6, tirés dans 57 jeux, une partie par jeu. Bas le plus bas, en px :

  | Bas limite | Propositions | Consigne et question |
  |---|---|---|
  | 1024 | 547 | 389 |
  | 1133 | 348 | 459 |
  | 551 | 348 | 399 |

  172 px est le bas des rouleaux côte à côte, pas le maximum : dès 700 px de large, les propositions sont à droite de la
  question et commencent à 80 px. Les items visés et non tirés ne sont pas mesurés ici.
- Non rejoués : les 11 énoncés corrigés de `cm1-division-posee` (`P0430`). La saisie et la désignation sont rejouées
  dans leurs fiches (`P0661`).

Les sections suivantes sont celles du sprint 1, aux anciennes fenêtres.

## Lecture par l'adulte

C2 est tenu (`P0405`) : à l'arrivée, après une erreur, à la confirmation et à la révélation, le texte à voix haute est
replié et absent de ce que l'enfant voit, sur les 79 items aux deux fenêtres. L'adulte l'ouvre et le referme au doigt, à
la souris et au clavier. Laissé ouvert, il se replie à l'écran suivant. La consigne à l'adulte reste visible.

À 360 x 640, les propositions finissent à 571 px au plus, bloc replié (D6). Bloc ouvert, à 647 px au plus : accepté.

## Égalités complétées (`P0420`)

Les 50 énoncés sont joués, chacun trouvé, corrigé après une erreur et révélé, aux deux fenêtres. Les 50 calculs sont
justes. Le remplacement est accepté pour 39 : "24 = 20 + 4", "213 × 18 = 3 834", "8 100 × 100 = 810 000".

Pour les 11 de `cm1-division-posee`, "224 ÷ 6 = 37 reste 2" est une réserve (`P0430`) : le quotient et le reste sont
justes, le signe "=" ne l'est pas. Ce n'est pas un refus, car l'énoncé "224 ÷ 6 = ?" et sa réponse sont un texte déjà
validé (R1) que l'écran ne fait que réunir.

## Paquets jugés à part

| Paquet | Verdict | Motif |
|---|---|---|
| `cm1-sciences-nutrition` | **VALIDE** | "le cœur" aux six places, relu (`P0410`). Les 11 items sont joués aux deux fenêtres |
| `cp-nombres-jusqu-a-100` | **VALIDE** | Consigne corrigée (`P0411`) |
| `cm1-grands-nombres` | **VALIDE SOUS RESERVE** | Consigne corrigée (`P0411`), lue et non rejouée. Restent ses réserves de `reserves.md` |
| `cm1-division-posee` | **VALIDE SOUS RESERVE** | `P0430`, et `POS-R3` déjà ouverte |

## Lecture de "élément court" par le script

Le seuil de 12 caractères est accepté, c'est celui de M1a. Un même couple a trois dispositions, que le script montre
depuis `P0412`. J'ai joué les trois : côte à côte (les quatre premiers paquets de la ligne "élément court"), en colonne
(les trois suivants et les trois derniers), en carte (les quatre autres). Pour les images, `cp-figures-planes` est en
colonne et les deux autres en carte.

## Joué

Chromium sans fenêtre, piloté par script : chaque réponse est un clic sur l'écran servi. 360 x 640 et 744 x 551.

- **Rejeu** : les cinq jeux lus par l'adulte (84 parties), `cm1-sciences-nutrition` (12) et les quatre paquets aux
  égalités complétées (79). Chaque item visé est trouvé, corrigé après une erreur et révélé, aux deux fenêtres. Avec
  deux propositions, `cp-son-dans-mot` n'a pas de second essai (E3).
- **Premier passage : 26 paquets, 52 parties complètes**, 1 172 écrans capturés. J'en ai relu une partie, au moins
  un paquet par couple. Le contrôle d'écran de R13, lancé sur tous, ne trouve aucun défaut.
- Dans chaque couple, au moins une partie avec bonne réponse, erreur puis bonne réponse, indice, révélations et fin.
  Pour `cp-lettre-du-son`, `cp-digraphe-du-son` et `cp-voyelle-du-son` : une erreur et une révélation.
- L'item le plus long de chacun des neuf couples, jusqu'à la révélation et la fin, aux deux fenêtres.
- **Vies au CP** : un cœur perdu par révélation, un rendu par une réponse du premier coup, partie menée au bout après
  0 cœur. **Au CM1** : aucun cœur rendu, fin après la troisième révélation et "Continuer".
- E7 : le verdict et "Continuer" finissent au plus bas à 354 px sur 640 et à 300 px sur 551.
- M1b : les rouleaux tournent à l'arrivée, jamais après une réponse. Aucune animation si l'appareil demande moins de
  mouvement.
- V7 : double appui et appui pendant la rotation, aucune erreur en trop.
- Clavier : une question avec erreur, bonne réponse et suite. Le focus va au verdict puis à l'énoncé.
- Quitter puis reprendre, recharger, arrêter, session perdue.
- `P0303` : résolu, les trois signes sans trait dessous aux deux fenêtres.
- P2 du design : à 360 px, les images proposées font 148 px au moins et les traits de pinceau se voient.

## Non joué

- Les 84 autres paquets à choix. Leur écran est couvert par leur couple (R14, R15), leur texte par R1.
- Au premier passage, les items non tirés. Au rejeu, 18 items de `cp-nombres-jusqu-a-100` sans égalité ne sont pas
  suivis un par un.
- Vrai téléphone ou tablette, autre navigateur que Chromium, lecteur d'écran, enfant.
- Au rejeu : `cm1-grands-nombres`, et les couples que les corrections ne touchent pas.

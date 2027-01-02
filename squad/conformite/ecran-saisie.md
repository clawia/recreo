# Audit d'écran : saisie

- **Juge** : `nadia-prof`, 2026-12-29, sprint s01
- **Objet** : `bootstrap/target/recreo.jar`, construit le 2026-12-29 à 17 h 46, `round-three` à `9b73c921`. Ce qui
  n'est pas rejoué l'a été sur le jar du même jour à 16 h 08 (`c36673c9`)
- **Critères** : `criteres-prealables.md` (R11, R12, M9), `design-s01.md` (A1, A2, A7, A8)

| Couple | Jeu | Verdict |
|---|---|---|
| saisie, élément court | `saisie-complements-10-cp` | **VALIDE** |
| saisie, lecture par l'adulte | `saisie-mot-dicte-cp` | **VALIDE SOUS RESERVE** |

## Sprint 9 : problèmes et mesures

2027-01-02, jar construit depuis le contenu de `6fda0ade`, aux trois fenêtres d'`ADR-0009` et à 1024 x 360. Chromium sans fenêtre, piloté par
script, une partie des captures relue. `controle-ecran.js` à chaque état joué et à la fin : aucun défaut.

| Jeu (paquet) | Verdict |
|---|---|
| `cp-problemes-multiplicatifs-saisie` | **VALIDE** |
| `cm1-problemes-additifs-saisie` | **VALIDE** |
| `cm1-egalites-inconnues-saisie` | **VALIDE** |

- 78 parties, 1 982 écrans. Les 36 items sont trouvés du premier coup, corrigés après une erreur et révélés, à chacune des quatre fenêtres.
- Verdict, bas le plus bas : 331 px sur 1024, 304 sur 1133 et sur 551.
- M9l à 1024 x 360, deux refus de 20 chiffres : 268 px au plus du haut de l'énoncé au bas du champ. La réserve F2 reste ouverte.
- Après une erreur en paysage, « Valider » finit à 561 px pour 551. Accepté : E7 vise le verdict et l'indice.
- Les 5 égalités à trou sont complétées, à l'écran de fin aussi. Le « ? » d'une question reste en place (CT4).
- Champ vide et réponse répétée ne comptent pas. Espaces et point final acceptés. Clavier numérique demandé.
- Cœurs : rendus au CP, fin après la troisième révélation au CM1.

Non joué : vraie tablette et son clavier, autre navigateur que Chromium, lecteur d'écran, enfant.

## Sprint 8 : nombres et calcul du CP

2027-01-02, jar construit depuis `c946c146` (`s08-cp-nombres` et `round-three` à `b4379f88`), aux trois fenêtres d'`ADR-0009`, doigt
simulé sauf à 744 x 1133. `controle-ecran.js` à chaque état joué et à la fin. Une partie des captures relue. Aussi à 1024 x 360.

| Couple au CP | Jeu (paquet) | Verdict |
|---|---|---|
| saisie d'un calcul | `cp-sommes-saisie` | **VALIDE** |
| saisie d'une suite | `cp-suites-nombres-saisie` | **VALIDE** à `bec79413` |

**`P1623`, levé.** Refusée à `c946c146` : la suite gardait son « ? » après la réponse. Rejouée à `bec79413`, 21 parties aux quatre
fenêtres : les 12 suites se lisent « 14, 16, 18, 20 », 20 souligné, à la confirmation, à la révélation et à l'écran de fin. Aucun défaut.

Tenu dans les deux jeux, à `c946c146` :

- 44 parties, aucun défaut. Les 24 items trouvés du premier coup, corrigés après une erreur et révélés, à chacune des quatre fenêtres.
- Verdict, bas le plus bas : 304 px sur 1024, 277 sur 1133 et sur 551.
- M9l à 1024 x 360, deux refus de 20 chiffres, champ actif : l'énoncé reste visible, le champ finit à 285 px au plus.
- Clavier numérique demandé (M9j). Champ vide et réponse déjà refusée : une phrase, pas d'erreur comptée (M9d). « 20+3 » est refusé, une
  réponse avec des espaces est acceptée.
- Consigne sur deux lignes dans `cp-sommes-saisie` : acceptée.

Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant.

## Sprint 8 à `0dae7957` : un nombre au CM1

2027-01-02, jar construit depuis `0dae7957`, aux trois fenêtres d'`ADR-0009` et à 1024 x 360. **Saisie d'un nombre au CM1 : VALIDE**, avec
`cm1-programmes-calcul-saisie`.

- 54 parties. Les 12 programmes sont trouvés du premier coup, corrigés après une erreur et révélés à la troisième, à chaque fenêtre.
  `controle-ecran.js` à chaque état joué et à la fin, sans défaut.
- À l'arrivée, « Valider » finit à 436 px sur 1024, 409 sur 1133 et 409 sur 551. Après une erreur : 577, 550 et 550. Verdict : 331, 304 et
  304 px. L'énoncé le plus long tient sur quatre lignes.
- M9l à 1024 x 360, deux refus affichés : l'énoncé entier reste visible, le champ finit à 323 px au plus. La réserve F2 reste ouverte.
- Vies au CM1, jamais jouées en saisie : un cœur perdu par révélation, fin après la troisième.
- M9a, M9d, M9g, M9i et M9j : tenus sur les cas joués. « 52. » et « 5 0 » sont acceptés, « 9+1 » et « 81,0 » refusés. Un champ vide ou une
  réponse répétée ne compte pas. « 0700 » est refusé : CS6 l'admet.
- M9f : l'énoncé est une phrase, le « ? » n'y est pas remplacé. La bonne réponse et les étapes s'écrivent dans le verdict. Accepté.
- Non joué : vraie tablette et son clavier, autre navigateur que Chromium, lecteur d'écran, enfant.

## Sprint 9 à `d229a4fc` : un nombre au CM1 (S9-2)

2027-01-02, jar construit depuis `d229a4fc`, aux trois fenêtres d'`ADR-0009` et à 1024 x 360. **Saisie d'un nombre au CM1 : VALIDE**, avec
`cm1-fraction-quantite-saisie` et `cm1-multiplier-4-5-8-saisie`.

- De 15 à 27 parties par jeu et par fenêtre. Les 27 questions sont trouvées du premier coup, corrigées après une erreur et révélées à la
  troisième, à chaque fenêtre. `controle-ecran.js` à chaque état joué et à la fin, sans défaut.
- À l'arrivée, « Valider » finit à 361 px au plus sur 1024, 334 sur 1133 et 334 sur 551. Après une erreur : 518, 491 et 491. Verdict :
  304, 277 et 277 px.
- M9l à 1024 x 360, deux refus affichés : l'énoncé reste visible, le champ finit à 248 px au plus. La réserve F2 reste ouverte.
- M9f : « 7 × 12 = (7 × 10) + 14 » et les autres égalités sont complétées à la confirmation et à la révélation.
- Dans `cm1-multiplier-4-5-8-saisie` : un champ vide ou une réponse répétée ne compte pas. « 92. » et « 2 40 » sont acceptés, « 17+1 »,
  « 96,0 » et « 0612 » refusés, comme au sprint 8.
- Un cœur perdu par révélation, fin après la troisième. L'écran de fin compte juste.
- Une partie des captures relue. Non joué : vraie tablette et son clavier, autre navigateur que Chromium, lecteur d'écran, enfant.

## Sprint 4 à `01bd2df1`

Verdicts maintenus : `fin.html` a changé (R14). Les 2 jeux aux trois fenêtres, une partie de réponses fausses chacun, 7 révélations, toutes
relues à la fin. `controle-ecran.js` sans défaut.

## Rejeu du sprint 3

2026-12-30, jar construit depuis `9a60ee68`, aux trois fenêtres d'`ADR-0009` : `fin.html` a changé (R14). **Verdicts maintenus.** Les
11 calculs et les 12 mots, quatre parties au moins par jeu, jusqu'à l'écran de fin. Il compte juste, montre l'égalité complétée ou le mot
à écrire (M9n), et « Rejouer » et « Les jeux ». `controle-ecran.js` sans défaut.

## Rejeu du sprint 2 (`P0661`)

2026-12-30, jar construit le même jour depuis `485498bc`, aux trois fenêtres d'`ADR-0009` et à 1024 x 360. Chromium 161 sans
fenêtre, piloté par script, une partie des captures relue. Doigt simulé à 640 x 1024 et 1024 x 640, souris à 744 x 1133.

**Verdicts du tableau maintenus.** 51 parties : les 11 calculs et les 12 mots, chacun trouvé du premier coup, corrigé après une
ou deux erreurs et révélé, à chaque fenêtre, jusqu'à l'écran de fin. 9 parties de plus à 1024 x 360, chaque item révélé.

- `controle-ecran.js` : aucun défaut sur les 1 001 écrans des trois fenêtres, fin comprise.
- Consigne hors de la carte, avec son icône (`P0414`) : acceptée. Dans la colonne de 480 px, elle passe sur deux lignes dans
  les deux jeux.
- Verdict, indice et "Continuer" finissent à 273 px au plus.
- En paysage, l'énoncé, le champ et "Valider" finissent à l'arrivée à 334 px en calcul et 512 px en dictée, pour 551. En
  dictée après une erreur, le champ finit à 615 px et "Valider" à 679 px : il faut défiler. Accepté : E7 vise le verdict
  et l'indice, et toucher le champ remonte l'énoncé en haut de la fenêtre.
- M9l à 1024 x 360, deux refus de 20 caractères : le champ finit à 285 px en calcul et 307 px en dictée, l'énoncé reste
  visible. La réserve F2 reste ouverte : si le clavier et les barres laissent moins de 307 px, M9l n'est plus tenu.
- Égalité complétée, refus dans l'ordre, dernière réponse gardée dans le champ, cœurs et comptes de l'écran de fin : justes
  sur toutes les parties. Mot dicté invisible à l'arrivée et après une erreur.
- M9a à M9d, M9g, double clic, Entrée maintenue, "Continuer" au clavier, quitter puis reprendre, session perdue : tenus.
  M9b : les 11 nombres en lettres et les 11 à zéro initial sont acceptés, sept opérations sont refusées.

Les sections suivantes sont celles du sprint 1, aux anciennes fenêtres.

## Points rejugés

- `P0420` : l'égalité est complétée à la confirmation, à la révélation et sur l'écran de fin, sur les 11 calculs aux deux
  fenêtres. M9f, M9n et E4 sont tenus.
- `P0422` : **les deux écarts réduits sont acceptés.** À 360 x 360, avec deux refus de 20 caractères, le champ finit à
  353 px en calcul et à 331 px en dictée. L'énoncé garde ses tailles et ne touche pas le bord de sa carte. Entre deux
  refus l'un sous l'autre, la croix et le retrait montrent où commence chacun. Les refus courts restent côte à côte.
- `P0423` : aucun trait sur les réponses refusées. La croix suffit à les marquer (E2, D7).

## Réserve

Lecture par l'adulte : mots proposés par le clavier d'une tablette (réserve du 2026-10-21), non vérifiable ici.

## Joué

Chromium sans fenêtre, piloté par script, une partie des captures relue. 360 x 640 au doigt simulé, 744 x 551 à
la souris.

- Rejeu : 35 parties. Les 11 calculs et les 12 mots, chacun trouvé, corrigé après une erreur et révélé, aux deux
  fenêtres. Les items les plus longs de R12 en font partie.
- Pour chaque jeu et chaque fenêtre : une partie avec erreurs, indice, révélations et fin, et une sans faute, puis
  "Rejouer".
- Vies au CP : un cœur perdu par révélation, un rendu par une réponse du premier coup, partie menée au bout à 0.
- M9a, M9c à M9e, M9g, M9h, M9k et M9m : tenus sur les cas joués. Attributs de M9i et M9j lus dans la page servie.
- M9b : les 11 nombres écrits en lettres sont acceptés, sept opérations comme "10-2" sont refusées. La forme à
  zéro initial n'est jouée que pour 7 et 10.
- M9l à 360 x 360 : tenu dans les deux jeux avec deux refus de 20 caractères, au rejeu.
- M9g au rejeu : `<b>u</b>` s'affiche tel quel dans la liste des refus.
- Double clic sur "Valider", touche Entrée maintenue, "Continuer" au clavier, quitter puis reprendre, session
  perdue : aucun essai compté en trop, aucun écran sauté.

## Non joué

- Au rejeu : M9a à M9d, le double clic, Entrée maintenue, quitter et la session perdue. Leur code n'a pas changé.
- Règle des vies du CM1 : aucun jeu de saisie de CM1 n'est servi.
- Vrai téléphone ou tablette, clavier de l'appareil, autre navigateur que Chromium, lecteur d'écran, réglage
  "moins d'animations", enfant de CP.

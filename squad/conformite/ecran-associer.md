# Audit d'écran : associer

- **Juge** : `nadia-prof`, 2026-12-30. Sprint s02 à `8bab0018`, rejoué au sprint s03 à `f50f3ff9`, puis, pour
  les trois couples à images, à `9a60ee68`. Sprint s04 à `01bd2df1` et `545edc3d`
- **Objet** : jars construits depuis `round-three` à `f50f3ff9` et `9a60ee68`
- **Critères** : `criteres-prealables.md` (R11 à R14, M2, sections 1, 2 et 4), `design-s02.md` (B4 à B8), fenêtres
  d'`ADR-0009`
- **Couples** : `python squad/outils/marc-dev/couples-r11.py`

| Couple | Jeux joués (paquet) | Verdict | Réserves |
|---|---|---|---|
| paires | `cm1-fractions`, `cm1-mesures`, `cm1-synonymes`, `cp-complements-10` | **VALIDE** | |
| catégories + image + texte support | `cm1-hda-decrire` | **VALIDE** | |
| catégories + texte support + lecture par l'adulte | `cp-qlm-modes-de-vie` | **VALIDE** | |
| catégories | `cm1-emc-fait-opinion`, `cm1-histoire-traces`, `cm1-sciences-etats`, `cm1-sciences-melanges`, `cm1-sciences-regimes`, `cp-nature-mot`, `cp-pluriel`, `cp-qlm-matiere`, `cp-qlm-vivant`, `cp-syllabes` | **VALIDE** | |
| paires + image | `cp-nombres-collections` | **VALIDE** | |
| catégories + image | `cm1-hda-epoques-civilisations` | **VALIDE** | |
| catégories + image, scène dessinée | `cp-qlm-position` | **VALIDE** | |

Les noms de paquets sont écrits sans leur fin `-associer`.

## Sprint 10 à `0637d66e` : questionner le monde et EMC du CP (S10-2)

2027-01-02, jars construits depuis `0637d66e` et `305c7584`, puis depuis `61a69759` pour `cp-qlm-aliments` et `cp-emc-droits-devoirs`,
corrigés et rejoués en entier. Les quatre autres paquets n'ont pas changé depuis. Trois fenêtres d'`ADR-0009`. `controle-ecran.js` à chaque état joué et à la fin, sans défaut.

| Couple au CP | Jeux joués (paquet) | Verdict |
|---|---|---|
| catégories, avec et sans texte support | `cp-qlm-milieux`, `cp-qlm-aliments` (`-classer`) | **VALIDE** |
| catégories, en phrases, avec et sans texte support | `cp-qlm-proteger-nature`, `cp-qlm-rythme-journee`, `cp-emc-droits-devoirs` (`-classer`) | **VALIDE** |
| paires, en phrases | `cp-qlm-lieux-relier` | **VALIDE** |

- 118 parties, puis 46 au rejeu. Les 26 plateaux à chaque fenêtre : du premier coup et après une ou plusieurs erreurs. Les 4 plateaux à relier : aussi
  révélés. À trois catégories au plus, pas de révélation (`P0503`).
- Bas le plus bas, « Valider » compris :

  | Bas limite | Catégories, à l'arrivée | Catégories, après une erreur | Paires, à l'arrivée | Paires, après une erreur |
  |---|---|---|---|---|
  | 1024 | 793 | 937 | 911 | 1055 |
  | 1133 | 766 | 910 | 884 | 1028 |
  | 551 | 650 | 780 | 423 | 539 |

- **Défilement : accepté.** En paysage, les plateaux à support dépassent dès l'arrivée, M2m l'admet. Sans support, tout tient à
  l'arrivée. Après une erreur : 41 px à classer en paysage, 31 px à relier en portrait étroit. Le verdict et l'indice restent en
  haut, à 269 px au plus (E7).
- Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant.

## Sprint 9 à `51029d79` : français du CP (S9-1)

2027-01-02, jar construit depuis `51029d79`, aux trois fenêtres d'`ADR-0009`. **VALIDE** pour `cp-regrouper-classer` (catégories + texte support)
et `cp-sujet-verbe-associer` (paires). Les textes sont jugés dans les fiches.

- Les 8 plateaux à chaque fenêtre : du premier coup, après une erreur, après deux erreurs dès 3 cibles, et révélés dès 4 cibles (`P0503`).
- `controle-ecran.js` à chaque état et à la fin : aucun défaut.
- Bas le plus bas, « Valider » compris :

  | Bas limite | À l'arrivée | Après une erreur | Verdict |
  |---|---|---|---|
  | 1024 | 779 | 909 | 269 |
  | 1133 | 752 | 882 | 215 |
  | 551 | 602 | 732 | 215 |

- En paysage, le plateau 2 de `cp-regrouper-classer` dépasse de 51 px à l'arrivée : admis, il a un support (M2m). « Valider » reste en haut.
  `cp-sujet-verbe-associer` finit à 403 px.
- Vies et fin de partie : tenues. Les 13 paires révélées s'écrivent avec une flèche.
- Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant, clavier, glissement.

## Sprint 10 à `965c3e1e` : sciences et musique du CM1

2027-01-02, jar construit sur les textes de `965c3e1e`, aux trois fenêtres d'`ADR-0009`. `ControleDesItemsTest` ciblé sur les
sept paquets : vert, chaque item et chaque plateau dans chaque état.

| Couple au CM1 | Jeux joués (paquet) | Verdict |
|---|---|---|
| catégories | `cm1-sciences-dissolution-classer`, `cm1-sciences-lumiere-classer` | **VALIDE** |
| catégories, en phrases | `cm1-sciences-reproduction-classer` | **VALIDE** |
| paires + texte support | `cm1-sciences-besoins-relier`, `cm1-musique-vocabulaire-relier` | **VALIDE** |

- Une partie par jeu et par fenêtre, avec erreurs corrigées, jusqu'à la fin. Une révélation par partie à relier ; pas de
  révélation avec 2 ou 3 catégories (`P0503`).
- En paysage, les plateaux à relier demandent de défiler dès l'arrivée, page de 713 px, 843 après une erreur : M2m l'admet avec
  un support, « Valider » reste en haut.
- À 640 de large, le « p » d'« ovipare » touche le bord de son titre : lisible, `P1844`.
- Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant, clavier.

## Sprint 9 à `11e3c664` : grammaire du CM1

2027-01-02, jar construit sur les textes de `11e3c664`, aux trois fenêtres d'`ADR-0009`. `controle-ecran.js` à chaque état joué et à la
fin, sans défaut.

| Couple au CM1 | Jeux joués (paquet) | Verdict |
|---|---|---|
| catégories + texte support | `cm1-groupe-nominal-classer`, `cm1-marques-verbe-classer` | **VALIDE** |
| catégories, en phrases | `cm1-nom-ou-verbe-classer` | **VALIDE** |

- Les 14 plateaux à chaque fenêtre : du premier coup, après une erreur, et avec des erreurs répétées. Avec 2 ou 3 catégories, pas de
  révélation (`P0503`) : la partie va au bout.
- Bas le plus bas des éléments, des cibles et de « Valider » :

  | Bas limite | Avec support, à l'arrivée | Après une erreur | En phrases, à l'arrivée | Après une erreur | Verdict |
  |---|---|---|---|---|---|
  | 1024 | 742 | 913 | 742 | 913 | 269 |
  | 1133 | 715 | 859 | 715 | 886 | 242 |
  | 551 | 602 | 732 | 469 | 619 | 242 |

- En paysage, les plateaux à support dépassent dès l'arrivée : accepté, M2m l'admet, « Valider » et le verdict restent en haut.
- Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant, clavier.

## Sprint 8 à `7cca7597` : français du CM1

2027-01-02, jar construit depuis `7cca7597`, aux trois fenêtres d'`ADR-0009`. `controle-ecran.js` à chaque état joué et à la fin,
sans défaut. À la fin, le script signale le texte réservé au lecteur d'écran (« va avec ») : il est invisible, je ne le compte pas.

| Couple au CM1 | Jeu joué (paquet) | Verdict |
|---|---|---|
| paires + texte support | `cm1-formation-mots-associer` | **VALIDE** |
| catégories, en phrases | `cm1-classes-mots-classer` | **VALIDE** |

Ces verdicts portent sur l'écran. `cm1-formation-mots-associer`, corrigé (`P1652`), rejoué en entier à
`d5a7f527` : sans défaut, mêmes hauteurs.

- Les 9 plateaux à chaque fenêtre : du premier coup, après une erreur, après deux erreurs, et révélés pour les paires. Avec trois
  catégories, pas de révélation (`P0503`).
- **Défilement : accepté.** M2m l'admet avec un support et pour les phrases. Bas le plus bas, « Valider » compris :

  | Bas limite | Paires, à l'arrivée | Paires, après une erreur | Catégories, à l'arrivée | Catégories, après une erreur |
  |---|---|---|---|---|
  | 1024 | 874 | 1038 | 731 | 902 |
  | 1133 | 847 | 1011 | 704 | 875 |
  | 551 | 735 | 872 | 480 | 603 |

- En paysage, « Valider » reste en haut, à 211 px au plus. Verdict : 269, 242 et 242 px.
- Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant.

## Sprint 9 à `d229a4fc` : écritures décimales au CM1 (S9-2)

2027-01-02, jar construit depuis `d229a4fc`, aux trois fenêtres d'`ADR-0009`. **Paires au CM1 : VALIDE**, avec
`cm1-ecritures-decimales-relier`.

- Les 4 plateaux à chaque fenêtre : du premier coup, après une erreur, après deux erreurs, et révélés. 13 parties.
- `controle-ecran.js` à chaque état joué et à la fin, sans défaut.
- Bas le plus bas, « Valider » compris :

  | Bas limite | À l'arrivée | Après une erreur | Verdict |
  |---|---|---|---|
  | 1024 | 845 | 1009 | 269 |
  | 1133 | 818 | 982 | 242 |
  | 551 | 536 | 659 | 215 |

- Les plateaux vides tiennent sans défiler. Après une erreur, il faut défiler en paysage : accepté, le verdict et « Valider » restent en
  haut.
- Un cœur perdu par révélation, fin après la troisième. L'écran de fin relit les paires avec une flèche.
- Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant, glissement, clavier.

## Sprint 8 à `6a96fb05` : français du CP (S8-5)

2027-01-02, jar construit depuis `6a96fb05`, aux trois fenêtres d'`ADR-0009`. `controle-ecran.js` à chaque état joué et à la fin,
sans défaut.

| Couple au CP | Jeux joués (paquet) | Verdict |
|---|---|---|
| paires + texte support | `cp-synonymes-contraires`, `cp-etre-avoir` (`-associer`) | **VALIDE** |
| catégories | `cp-accents`, `cp-genre` (`-classer`) | **VALIDE** |
| catégories, en phrases, avec et sans texte support | `cp-types-phrases-classer` | **VALIDE** |

Ces verdicts portent sur l'écran. Les textes sont jugés dans les fiches des paquets.

- Les 21 plateaux à chaque fenêtre : du premier coup, après une erreur, après deux erreurs dès 3 cibles, et révélés dès 4 cibles (`P0503`).
- Bas le plus bas, « Valider » compris :

  | Bas limite | À l'arrivée | Après une erreur | Verdict |
  |---|---|---|---|
  | 1024 | 793 | 937 | 269 |
  | 1133 | 766 | 910 | 242 |
  | 551 | 536 | 659 | 215 |

  Tous les plateaux vides tiennent sans défiler, ceux de phrases compris. Après une erreur, il faut défiler en paysage : accepté, le verdict et
  « Valider » restent en haut.
- Vies : au CP, un cœur rendu à chaque plateau trouvé du premier coup, partie menée au bout à 0 cœur.
- Rejoués en entier à `ee1589cc`, les cinq jeux : mêmes hauteurs, aucun défaut en cours de partie.
- Fin de partie à `ee1589cc` (`P1443`) : pour les deux jeux à relier, les 24 paires révélées s'écrivent « je », une flèche, « suis », aux trois
  fenêtres. Aucun deux-points, la flèche reste sur la ligne de sa cible.
- `controle-ecran.js`, lancé sur cet écran de fin, signale « va avec » comme masqué et superposé. C'est le texte de 1 px réservé au lecteur
  d'écran (ES2), invisible sur les captures : fausse alerte (`P1624`), pas un défaut.
- Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant, glissement, clavier.

## Sprint 8 : flèche à l'écran de fin (ES4)

2027-01-02, jar construit depuis `c946c146`. **Séparateur : VALIDE. `P1443` et `P1450` sont levés.**

- `cm2-double-moitie-associer` et `cm2-mots-sens-associer`, toutes réponses fausses jusqu'à la fin, aux trois fenêtres d'`ADR-0009`, plus
  les six captures de `lea-dev` : 15 et 18 paires relues par partie, « 8,2 × 5 → 41 », « Lina « dévore » ce roman. → lire avec passion ».
- ES1 : aucun deux-points ajouté, le point final des phrases reste. ES2 : le lecteur d'écran reçoit « va avec », séparé par des espaces ;
  lu dans la page, pas écouté. ES3 : la flèche n'est jamais seule en fin de ligne, encre foncée sur blanc.
- Une cible longue passe à la ligne après la flèche : accepté.
- D5 : aucun défaut visible. `controle-ecran.js` signale le texte masqué « va avec », que l'enfant ne voit pas (`P1624`).
- `cm2-nature-mots-classer`, cité par `P1450`, n'est pas rejoué : même fragment.

## Sprint 8 : nombres et calcul du CP

2027-01-02, jar construit depuis `c946c146` (`s08-cp-nombres` et `round-three` à `b4379f88`), aux trois fenêtres d'`ADR-0009`, doigt
simulé sauf à 744 x 1133. `controle-ecran.js` à chaque état joué et à la fin. Une partie des captures relue.

**Paires au CP, `cp-dizaines-relier` et `cp-doubles-moities-relier` : VALIDE.**

- 18 parties. Les 6 plateaux trouvés du premier coup, après une erreur et révélés, à chaque fenêtre. Aucun défaut, sauf `P1624`.
- Plateau vide, tout compris : 779 px sur 1024, 752 sur 1133 et 403 sur 551. Verdict : 269, 215 et 215 px.
- En paysage, « moitié de 14 » passe sur deux lignes une fois posé : accepté, aucun mot coupé.

Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant.

## Sprint 10 : S10-1 au CM1

2027-01-02, jar construit depuis le contenu de `897dd751`, aux trois fenêtres d'`ADR-0009`. `controle-ecran.js` à chaque état joué et à la fin, sans défaut.

| Couple au CM1 | Jeux joués (paquet) | Verdict |
|---|---|---|
| paires | `cm1-longueurs-masses-relier` | **VALIDE** |
| catégories | `cm1-variables-invariables-classer` | **VALIDE** |
| catégories + texte support | `cm1-hasard-classer`, `cm1-probabilites-comparer-classer` | **VALIDE** |

- Les 22 plateaux à chaque fenêtre : du premier coup et après une erreur. Ceux à relier sont aussi révélés. Ceux à classer ont 2 ou 3
  catégories : jamais de révélation, l'enfant finit toujours son plateau.
- Bas le plus bas, à l'arrivée, pour 1024, 1133 et 551 :

  | Jeu | 640 x 1024 | 744 x 1133 | 1024 x 640 |
  |---|---|---|---|
  | `cm1-longueurs-masses-relier` | 977 | 950 | 602 |
  | `cm1-variables-invariables-classer` | 753 | 715 | 469 |
  | `cm1-hasard-classer` | 831 | 804 | 602 |
  | `cm1-probabilites-comparer-classer` | 831 | 777 | 624 |

- Défilement en paysage : accepté (M2m), pour un support ou des éléments longs.
- Une partie des captures relue. Non joué : clavier, vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant.

## Sprint 8 à `0dae7957` : calcul au CM1

2027-01-02, jar construit depuis `0dae7957`, aux trois fenêtres d'`ADR-0009`. `controle-ecran.js` à l'arrivée, après chaque réponse et à
la fin, sans défaut.

| Couple au CM1 | Jeux joués (paquet) | Verdict |
|---|---|---|
| catégories | `cm1-multiples-diviseurs-classer` | **VALIDE** |
| paires | `cm1-decimaux-fois-dix-relier` | **VALIDE** |
| paires + texte support | `cm1-fractions-sommes-relier`, `cm1-fractions-decimales-relier` | **VALIDE** à `c1e3e4e6` |

- Les 15 plateaux à chaque fenêtre : du premier coup, après une erreur, et révélés dès 4 cibles (`P0503`).
- Bas le plus bas, à l'arrivée puis après une réponse, pour 1024, 1133 et 551 :

  | Jeu | 640 x 1024 | 744 x 1133 | 1024 x 640 |
  |---|---|---|---|
  | `cm1-multiples-diviseurs-classer` | 743, 907 | 716, 880 | 414, 588 |
  | `cm1-decimaux-fois-dix-relier` | 779, 936 | 752, 882 | 403, 519 |
  | `cm1-fractions-sommes-relier` | 830, 987 | 803, 933 | 669, 799 |
  | `cm1-fractions-decimales-relier` | 896, 1060 | 869, 1033 | 735, 872 |

- Défilement en paysage avec un support : accepté (M2m). La phrase, les premières cibles et « Valider » sont visibles à l'arrivée.
- Verdict : 269 px au plus en portrait, 242 en paysage. Trois révélations arrêtent la partie. L'écran de fin compte juste.
- Rejoués à `c1e3e4e6` : `cm1-fractions-sommes-relier` et `cm1-fractions-decimales-relier`, 3 ou 4 parties par fenêtre, les 7 plateaux
  après une erreur et révélés. Mêmes hauteurs, aucun défaut. `P1632` est levé. L'écran de fin montre la flèche de S8-2.
- Non joué : le clavier, une vraie tablette, un enfant.

## Sprint 7 à `07441886` : paires au CM2

2027-01-02, jar construit depuis `07441886`, aux trois fenêtres d'`ADR-0009`. **Paires au CM2 : VALIDE**, réserve `P1443` levée
au sprint 8.

- Les cinq jeux `cm2-*-associer`, trois parties au moins par fenêtre : une erreur par plateau, que des réponses fausses, sans faute.
  Les 17 plateaux sont corrigés après une erreur et révélés à chaque fenêtre.
- `controle-ecran.js` à chaque état joué, sans défaut. Plateau vide : 956 px sur 1024, 929 sur 1133 et 536 sur 551. Verdict : 300,
  300 et 273 px.
- Révélation à la troisième erreur, avec l'explication. Un cœur perdu par plateau révélé, fin de partie après le troisième.
- Rejoués à `6f1ee87e` : `cm2-faits-numeriques` et `cm2-double-moitie`, cinq parties au moins par fenêtre, les 8 plateaux après une
  erreur et révélés. Mêmes hauteurs, aucun défaut.

## Sprint 7 à `73b17394` : plateaux de phrases au CM2

2027-01-02, jar construit depuis `73b17394`, aux trois fenêtres d'`ADR-0009`. `controle-ecran.js` à chaque état joué et à la fin,
sans défaut.

| Couple au CM2 | Jeux joués (paquet) | Verdict |
|---|---|---|
| catégories, en phrases | `cm2-attribut-objet`, `cm2-circonstanciels`, `cm2-nature-mots`, `cm2-phrase-simple-complexe`, `cm2-pronoms` (`-classer`) | **VALIDE**, réserve `P1450` levée au sprint 8 |
| paires, en phrases | `cm2-mots-sens` | **VALIDE**, réserve `P1450` levée au sprint 8 |

- Les 18 plateaux à chaque fenêtre : du premier coup, après une erreur, après deux erreurs dès 3 cibles, et révélés dès 4 cibles
  (`P0503`).
- **Défilement (T-6) : accepté.** M2m l'admet pour les plateaux de phrases. Bas le plus bas, « Valider » compris :

  | Bas limite | Catégories, à l'arrivée | Catégories, après une erreur | Paires, à l'arrivée | Paires, après une erreur |
  |---|---|---|---|---|
  | 1024 | 897 | 1075 | 1191 | 1383 |
  | 1133 | 837 | 1015 | 1129 | 1321 |
  | 551 | 485 | 635 | 660 | 790 |

  Les cinq jeux à catégories tiennent sans défiler à l'arrivée. Après une erreur, il faut défiler en paysage, et à 640 px pour le
  plateau à 4 catégories. `cm2-mots-sens` est le plus long, avec 7 cibles au-dessus de 6 phrases.
- `cm2-mots-sens` et `cm2-pronoms`, corrigés, rejoués en entier à `63dc62a9` : sans défaut. La consigne de `cm2-mots-sens` passe à deux
  lignes à 640 et à 1024 px de large : le tableau donne le plus bas des deux passages, le défilement reste accepté.
- En paysage, « Valider » reste en haut : 238 px au plus.
- Verdict : 296 px sur 1024, 269 sur 1133 et 242 sur 551.
- Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant, glissement, clavier.

## Sprint 7 : premier passage au CM2 (C-7)

2027-01-02, jar construit depuis `0e1fed06`, aux trois fenêtres d'`ADR-0009`. `controle-ecran.js` à chaque état joué et à la fin,
sans défaut.

| Couple au CM2 | Jeux joués (paquet) | Verdict |
|---|---|---|
| paires | `cm2-grands-nombres`, `cm2-fractions-entier`, `cm2-fractions-quantites`, `cm2-fractions-decimales` | **VALIDE** |
| catégories | `cm2-multiples-diviseurs-classer` | **VALIDE** |

Ces verdicts portent sur l'écran. Les textes sont jugés dans les fiches des paquets.

- Chaque plateau trouvé du premier coup, après une erreur, après deux erreurs, et révélé. Avec deux ou trois catégories, pas de
  révélation, et avec deux, pas de seconde erreur (`P0503`).
- M2d à M2g, M2m, E8 : tenus. Le nombre à replacer est exact, rien ne bouge au choix, un appui sur une cible refusée est sans
  effet.
- Plateau vide, bas le plus bas : 911 px sur 1024, 884 sur 1133, 427 sur 551. Verdict : 269, 242 et 215 px.
- Vies : un cœur perdu à la révélation, aucun rendu.
- Les noms en lettres (T-4) tiennent sur trois lignes en paysage, sans mot coupé.
- Les trois paquets corrigés, rejoués en entier à `d1c64cd3` : sans défaut. Trois catégories et 8 éléments finissent à 403 px sur 551,
  plateau vide.

Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant.

## Sprint 4 à `545edc3d` : marque rabaissée (`P0881`)

Les 61 plateaux des 19 jeux aux trois fenêtres, aux échelles 2 et 4. Les sept verdicts sont maintenus.

- 1,5 px vide au moins entre le mot et sa marque. Avec le style d'avant, l'encre de "courageux" recouvrait celle de la marque de
  0,5 px : `P0642` est tenu sans l'exception acceptée au sprint 3.
- "À replacer" et "Réponse" restent à 1,8 px au moins de la bordure (`P0612`).
- Aux paires de mots, rien ne bouge au choix ni à la pose. Aux catégories et aux paires à images, rien ne bouge au choix, et la case
  s'agrandit à la pose.
- `controle-ecran.js` après chaque réponse, sans défaut.

## Sprint 4 à `01bd2df1`

2026-12-31, jar construit depuis `01bd2df1`, aux trois fenêtres d'`ADR-0009`. `controle-ecran.js` sans défaut.

**Scène dessinée de `QLM-CP-10`, validé.** Les 4 plateaux, quatre parties par fenêtre.

- PO6 : la scène de 300 x 240 px, les cases et la réserve se voient ensemble à l'arrivée : bas à 838 px sur 1024, 811 sur 1133 et
  469 sur 551. En paysage, la réserve descend quand les cases se remplissent, jusqu'à 667 px. L'enfant défile de 128 px au
  plus et la scène reste entière en haut, joué dans une fenêtre de 551 px.
- Chaque objet se reconnaît à cette taille. PO1 : les quatre paires de contraires sortent dans chaque partie. PO5 : les mots de position ne
  sont que sur les cases.
- Deux cases par plateau, donc ni révélation ni cœur perdu (`P0503`) : après une erreur, l'enfant replace et trouve. L'explication
  s'affiche alors.
- En 1024 x 640, "au-dessous" passe à la ligne après son trait d'union dans l'explication du plateau 4 : accepté, la case porte le
  mot entier.

`cm1-hda-decrire`, rejoué quatre parties par fenêtre : maintenu.

## Sprint 3

**Catégories + image, refusé à `f50f3ff9`, validé à `9a60ee68`** :

- **`P0882`, levé** : les douze œuvres sont dessinées sur 148 à 222 px de large, dans la réserve comme dans une catégorie, avant
  et après une erreur, aux trois fenêtres ;
- **`P0883` point 2, levé** : 8 px au moins entre deux images à l'écran de fin, aussi pour les collections de jetons ;
- six images par plateau, triées en 3 ou 4 catégories, avec erreur, indice, révélation et fin. Le verdict finit au plus bas à
  323 px sur 1024, 269 sur 1133 et 269 sur 551 ;
- les images plus grandes allongent le plateau vide : il finit à 1241 px sur 1024, 1214 sur 1133 et 790 sur 551. Il faut
  défiler : admis (M2m) ;
- ni titre, ni auteur, ni date, ni pays avant la révélation (H5) ;
- les 3 plateaux se jouent dans chaque partie.

Le couple est validé : `HDA-CM1-04` peut passer à couverte (R15), son texte étant validé.

**Catégories + image + texte support, et paires + image, rejoués à `9a60ee68`** : tenus. Les trois couples à images ont été joués
aux trois fenêtres, trois parties au moins par jeu : que des réponses fausses, une erreur par plateau, sans faute.

**Rejeu des autres couples (R14) à `f50f3ff9`**, les 17 jeux aux trois fenêtres, trois parties chacun :

- **`P0642`, levé** : 2 cas d'encre commune sur 494 au lieu de 32, "grand" et "gentil", à 640 et 1024 px de large. L'accent
  effleure la jambe du "g", le mot se lit : accepté.
- **`P0770`, levé** : en paysage, les cibles ne remontent plus à la dernière pose.

## Corrections rejouées au sprint 2

- **`P0610`, levé** : la croix est au-dessus du titre. Croix posée sur toutes les cibles et dans tous leurs ordres, elle ne
  couvre aucun nom, dans aucun des 17 jeux ni aucune fenêtre.
- **`P0611`, levé** : le troisième plateau des fractions finit à 536 px dans ses 720 ordres. Le plateau le plus haut sans
  exception, celui des synonymes, finit à 550,6 px pour 551.
- **`P0612`, levé** : "À replacer" et "Réponse" ne touchent plus la bordure, ni "Range" le bloc « Adulte ». La correction
  rapprochait la marque du mot : `P0642`.
- **`P0613`, levé** : plus d'espace ordinaire avant ":", "?" ou "»" dans les paquets et les consignes à associer.
- **`P0614`, levé** : à la fin, 72 est dessiné sur 392 px de large au lieu de 160. Ses jetons se comptent.
- **`P0620`** : choisir un élément ne déplace rien.

## Arbitrages gardés du premier passage

- `P0592`, ligne du haut en paysage : **acceptée**, consigne à interligne 1,2 et « Valider » à 48 px de haut.
- `P0560`, œuvres larges en paysage : **accepté**, tout ce que les plateaux demandent se voit à 300 px de large.

## Tenu au sprint 2

- M2d à M2g : les justes restent, le nombre à replacer est exact, un appui sur une cible refusée est sans effet.
  Révélation à la troisième erreur, jamais avec 2 ou 3 cibles.
- M2m : les plateaux sans exception finissent au plus bas à 878 px sur 1024, 818 sur 1133 et 551 sur 551, dans tous les
  ordres des cibles.
- E7 : le verdict finit au plus bas à 269, 242 et 215 px.
- E10, M2n : l'écran de fin compte des plateaux et relit ceux qui sont révélés, rangés.
- Vies : au CP, partie menée au bout à 0 cœur. Au CM1, fin après la troisième révélation.

## Joué au sprint 2

Chromium sans fenêtre, piloté par script : chaque pose est un clic sur l'écran servi. 640 x 1024, 744 x 1133, 1024 x 640.

- Les 17 jeux aux trois fenêtres, trois parties chacun : que des réponses fausses, une erreur corrigée par plateau, sans
  faute. 153 combinaisons, toutes menées à la fin.
- `controle-ecran.js` à chaque état d'`ADR-0009`, sans défaut.
- Encre du mot et de la marque comparées dans les 16 jeux en mots, à 1024 x 640 seulement.
- Une partie des captures relue, dont celles des trois couples refusés.

## Non rejoué

- Le clavier, le glissement, l'annulation d'un choix, le rechargement et la session perdue : tenus à `d0840079`. Le script des
  plateaux n'a pas changé depuis ; la reprise du focus et l'envoi, communs, ont changé pour le memory.
- Vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant. La réserve F1 des critères reste ouverte.

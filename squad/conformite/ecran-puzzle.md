# Audit d'écran : puzzle

- **Juge** : `nadia-prof`, 2026-12-30, sprint s03, rejoué le 2026-12-31 au sprint s04
- **Objet** : jar construit depuis `round-three` à `9a60ee68`, à `18c52de4` pour `cp-figures` seul, puis à `01bd2df1`,
  `bd84c02c` et `545edc3d`
- **Critères** : `criteres-prealables.md` (R11 à R14, G1 à G9, M4, M9h, sections 1, 2 et 4), `design-s03.md` (T1 à T4, T8,
  T9), fenêtres d'`ADR-0009`
- **Couples** : `python squad/outils/marc-dev/couples-r11.py`

| Couple | Jeux joués (paquet) | Verdict | Problèmes |
|---|---|---|---|
| tuiles | `cm1-anglais`, `cm1-emc-principes`, `cm1-geographie`, `cm1-sciences-nutrition`, `cm1-sciences-phenomenes` | **VALIDE** | |
| tuiles + lecture par l'adulte | `cp-mot-dicte`, `cp-digraphes`, `cp-qlm-corps`, `cp-musique-instruments` | **VALIDE** | |
| tuiles + image + lecture par l'adulte | `cp-figures` | **VALIDE** | |

Les noms de paquets sont écrits sans leur fin `-puzzle`.

## Sprint 10 : tuiles, `cm1-mots-composer-puzzle`

2027-01-02, jar construit depuis le contenu de `897dd751`, aux trois fenêtres d'`ADR-0009`. **Tuiles : VALIDE, maintenu.**

- Les 8 plateaux à chaque fenêtre : du premier coup, après une erreur, et révélés. `controle-ecran.js` à chaque état joué et à la fin,
  sans défaut.
- Plateau vide : 534 px sur 1024, 507 sur 1133 et 324 sur 551.
- Une partie des captures relue. Non joué : clavier, vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant.

## Sprint 8 à `7cca7597` : tuiles, `cm1-participe-etre-puzzle`

2027-01-02, jar construit depuis `7cca7597`, aux trois fenêtres d'`ADR-0009`. `controle-ecran.js` à chaque état joué et à la fin,
sans défaut. **Tuiles : VALIDE, maintenu.**

- Les 5 plateaux à chaque fenêtre : du premier coup, après une erreur, après deux erreurs, et révélés.
- M4i : à l'arrivée, le participe ne se lit pas dans le texte de la page. « parti » n'y est que dans l'infinitif « partir » (section 16).
- Plateau vide : 496 px sur 1024, 469 sur 1133 et 324 sur 551. Après une erreur : 622, 595 et 423. Verdict : 335, 281 et 281.
- Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant.

## Sprint 8 à `6a96fb05` : valeur des lettres au CP (S8-5)

2027-01-02, jar construit depuis `6a96fb05`, aux trois fenêtres d'`ADR-0009`. `controle-ecran.js` à chaque état joué et à la fin,
sans défaut.

**Tuiles + lecture par l'adulte : VALIDE.** Joué sur `cp-valeur-lettres-puzzle`.

- Les 11 plateaux à chaque fenêtre : du premier coup, après une erreur, après deux erreurs, et révélés.
- M4i : le mot dicté n'est pas dans le texte visible, à l'arrivée et après chaque erreur.
- 8 px au moins entre le texte et la bordure, « sse » et « gne » compris.
- Plateau vide : 574 px sur 1024, 547 sur 1133 et 332 sur 551. Après une erreur : 673, 646 et 431. Verdict : 308, 281 et 281.
- Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant, glissement, clavier.

## Sprint 4 à `545edc3d` : réserve levée

Les 46 plateaux des 10 jeux aux trois fenêtres, aux échelles 2 et 4.

- **`P0881`, levé** : 1,5 px vide au moins entre la tuile et sa marque, "j", "g", "p", "dys" et "gle" compris.
- "À replacer" finit à 1,25 px du bas de la tuile, 2,25 avant : accepté, rien ne se touche.
- G8 : 0 px de mouvement au choix et à la pose. `controle-ecran.js` après chaque réponse, sans défaut.

## Sprint 4 à `bd84c02c` : refus levé

Les 10 jeux aux trois fenêtres, jusqu'à la fin de partie. Quatre parties par jeu et par fenêtre : que des réponses fausses, une
erreur par plateau, sans faute, mêlées. `controle-ecran.js` à chaque état, sans défaut.

- **`P1161`, levé** : contour relevé sur 539 tuiles révélées et 461 tuiles justes, chaque jeu à chaque fenêtre. Révélée : double,
  bleu, comme la légende. Juste : plein, vert. Aucune exception.
- `P0893` reste tenu : 2 px au moins entre le texte et le contour, et la tuile garde sa taille à la révélation.
- **`P0881`, réserve, levée depuis** : 0,5 px entre le mot et « À replacer » dans les trois couples, par exemple "j", "dys" et "gle". Voir
  `ecran-glisser-deposer.md`.

## Sprint 4 à `01bd2df1` : refusé

Les 10 jeux aux trois fenêtres, quatre parties chacun. `controle-ecran.js` sans défaut : il ne voit pas ce qui suit.

- **Motif unique, `P1161` (T4 de `design-s03.md`, G7)** : à la révélation, une tuile donnée par le jeu porte le contour vert plein des
  tuiles que l'enfant a trouvées. La légende montre encore un cadre double bleu pour "Réponse", et aucune tuile ne l'a. L'enfant
  lit que le jeu lui compte juste ce qu'il n'avait pas trouvé. Seule l'ampoule les distingue, et la légende ne la montre pas.
  Avant ce sprint, le cadre était double et bleu. La cause est la correction de `P0893`.
- **À corriger** : le contour d'une tuile révélée redevient double et bleu, comme la légende, avec les 2 px de `P0893` et sans changer
  la taille de la tuile. Un cas fautif échoue quand une tuile révélée a le contour d'une tuile juste. Le CSS de la fiche `P1161`, essayé
  dans le navigateur, suffit.
- Au rejeu, je ne regarde que cela : le reste est tenu.

Tenu :

- **`P0893`, levé** : 2 px au moins entre le texte et la bordure, tuile posée, juste ou révélée, sur "trom", "enne" et "bour" aux trois
  fenêtres.
- Plateau vide à 774 px sur 1024, 747 sur 1133 et 418 sur 551. Verdict à 308, 281 et 281 px.

## Tuiles + image + lecture par l'adulte, rejoué à `18c52de4`

Refusé à `9a60ee68` pour `P0892` (M4i), levé.

- "cercle" n'est ni dans le texte visible ni dans un nom accessible, à l'arrivée et après chaque erreur.
- « Voir le mot » n'existe qu'au plateau du cercle. Il est replié à l'arrivée et se replie après une erreur. La consigne pour
  l'adulte reste vraie aux trois autres plateaux.
- La consigne prend trois lignes en paysage : le plateau vide finit à 532 px sur 551.
- `P0881` ne se voit sur aucune tuile de ce jeu : 6 px au moins entre le mot et « À replacer ». La réserve reste, car un paquet
  ajouté à ce couple n'est pas rejoué (R14).

## Tenu

- **`P0891`, levé** : 0 px d'écart à chaque choix et à chaque pose, avant et après une erreur.
- **`P0841`, `P0843`, levés à l'écran** : aucun mot ne sort de l'énoncé en paysage.
- G3 à G5 : places vides au départ, révélation à la troisième erreur, nombre de places à remplir exact.
- G6 : la croix est sur les places refusées et sur elles seules.
- G7, M4j : à la fin du plateau, le mot se lit d'un seul tenant, avec l'explication. L'écran de fin relit chaque mot révélé avec
  sa définition ou son image.
- G8 : le plateau vide finit au plus bas à 774 px sur 1024, 747 sur 1133 et 537 sur 551.
- E7 : le verdict finit au plus bas à 308, 281 et 281 px.
- M4c : les places sont sur une ligne. M4e : "Il restera 1 tuile.", "Il restera 2 tuiles."
- M4i : aucun mot n'est écrit dans la page ni dans un nom accessible avant la fin de son plateau.
- M9h : « Voir le mot » est replié à l'arrivée et se replie après une réponse.
- G1, G2, T1, T2 : glisser à la souris et au doigt simulé, geste manqué sans erreur, reprise, échange de deux tuiles posées. Une
  tuile glissée sur une place refusée revient, sans cœur perdu.
- G9, D8 : une partie entière au clavier seul, avec une erreur. Le focus reste sur le plateau.
- Vies : au CP, partie menée au bout. Au CM1, fin après la troisième révélation.
- E11 : recharger garde le verdict, quitter demande une confirmation, une session perdue mène aux jeux.

## Joué

Chromium sans fenêtre, piloté par script, contre l'application lancée. 640 x 1024, 744 x 1133, 1024 x 640.

- Les 46 plateaux des 10 jeux à chacune des trois fenêtres. Quatre parties au moins par jeu : que des réponses fausses, une
  erreur par plateau, deux erreurs, sans faute. Chaque plateau est révélé, sauf « main » et « roi », qui ont trois tuiles
  (`P0503`).
- `controle-ecran.js` sur 3 191 écrans, sans défaut.
- À `18c52de4`, `cp-figures` : quatre parties par fenêtre, les 4 plateaux révélés et trouvés, 264 écrans sans défaut.
- Encre des mots et des marques mesurée à l'échelle 4.
- Une partie des captures relue.

## Non joué

- Le glisser et le clavier dans chaque jeu : joués sur `cp-mot-dicte` et `cm1-anglais`.
- Vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant. La réserve F1 des critères reste ouverte.

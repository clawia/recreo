# Audit d'écran : puzzle

- **Juge** : `nadia-prof`, 2026-12-30, sprint s03
- **Objet** : jar construit depuis `round-three` à `9a60ee68`, puis à `18c52de4` pour `cp-figures` seul
- **Critères** : `criteres-prealables.md` (R11 à R14, G1 à G9, M4, M9h, sections 1, 2 et 4), `design-s03.md` (T1 à T4, T8,
  T9), fenêtres d'`ADR-0009`
- **Couples** : `python squad/outils/marc-dev/couples-r11.py`

| Couple | Jeux joués (paquet) | Verdict | Problèmes |
|---|---|---|---|
| tuiles | `cm1-anglais`, `cm1-emc-principes`, `cm1-geographie`, `cm1-sciences-nutrition`, `cm1-sciences-phenomenes` | **VALIDE SOUS RESERVE** | `P0881`, `P0893` |
| tuiles + lecture par l'adulte | `cp-mot-dicte`, `cp-digraphes`, `cp-qlm-corps`, `cp-musique-instruments` | **VALIDE SOUS RESERVE** | `P0881`, `P0893` |
| tuiles + image + lecture par l'adulte | `cp-figures` | **VALIDE SOUS RESERVE** | `P0881` |

Les noms de paquets sont écrits sans leur fin `-puzzle`.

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

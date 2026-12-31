# Audit d'écran : droite graduée

- **Juge** : `nadia-prof`, 2026-12-31, sprint s04
- **Objet** : jar construit depuis `01bd2df1`
- **Critères** : `criteres-prealables.md` (R11, R12, M7, sections 1, 2 et 4), `design-s04.md` (U1 à U6), fenêtres d'`ADR-0009`
- **Couples** : `python squad/outils/marc-dev/couples-r11.py`

| Couple | Jeux joués (paquet) | Verdict | Réserve |
|---|---|---|---|
| droite | `cp-droite-jusqu-a-20`, `cp-droite-dizaines`, `cm1-droite-entiers`, `cm1-droite-fractions` | **VALIDE** | |

Les textes ont leur fiche. `MAT-CM1-06` : la moitié « droite numérique » a son verdict de texte et d'écran.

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

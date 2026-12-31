# Audit d'écran : dénombrer

- **Juge** : `nadia-prof`, 2026-12-30, sprint s03
- **Objet** : jar construit depuis `round-three` à `9a60ee68`
- **Critères** : `criteres-prealables.md` (R11 à R14, N1 à N3, M11, sections 1, 2 et 4), `design-s03.md` (T11 à T14),
  `ADR-0014`, fenêtres d'`ADR-0009`
- **Couples** : `python squad/outils/marc-dev/couples-r11.py`

| Couple | Jeu joué (paquet) | Verdict | Réserve |
|---|---|---|---|
| collections + lecture par l'adulte | `cp-nombres-collections-denombrer` | **VALIDE** | la durée, déjà ouverte (M11) |

Le texte est validé dans `cp-nombres-collections-denombrer.md`. Texte et écran étant validés, `MAT-CP-01` peut passer à
couverte (R15).

## Sprint 4 à `01bd2df1`

Verdict maintenu : `fin.html` a changé (R14). Une partie par fenêtre, 4 collections chacune, avec réponses justes, révélation et fin.
`controle-ecran.js` sans défaut.

## N1

**Tenu.** L'enfant marque les objets un par un et décide quand son paquet est prêt. Avec 0, 9 ou 11 marques, aucun paquet ne
se forme : l'écran dit de recompter, sans dire combien il y en a, les marques restent et aucun cœur n'est perdu. Avant la réponse,
aucun chiffre n'est écrit hors des trois nombres, de l'avancement et du nom d'un objet, "Ligne 2, place 5".

## Tenu

- M11a : les 4 collections, 26, 40, 63 et 68 objets, dans chaque partie. L'avancement et la fin comptent des collections.
- M11b, T12 : un second appui démarque. Un appui sur un paquet le défait, et ses dix objets reviennent marqués.
- M11e : lignes de 11 objets à 640 px de large, de 12 aux deux autres fenêtres. La dernière en a 2, 3, 4, 7 ou 8.
- M11f : aucun geste ne déplace un objet restant, un bouton ou un nombre.
- M11g : les nombres s'activent à moins de dix objets seuls. Avant, "Finis tes paquets de dix avant de répondre."
- M11h, M11i : une erreur garde les paquets aux mêmes emplacements et montre l'indice. La deuxième révèle.
- M11j : "6 paquets de dix et 8 : 68", "4 paquets de dix : 40". L'écran de fin relit chaque collection révélée en paquets.
- M11k, bas le plus bas, en px :

  | Bas limite | Arrivée : consigne, collection, bouton | Paquets finis, avec les nombres |
  |---|---|---|
  | 1024 | 694 | 910 |
  | 1133 | 584 | 800 |
  | 551 | 396 | 477 |

- M11l : 8 px entre deux objets. Deux appuis rapides sur deux objets voisins comptent tous les deux.
- M11m : « Quitter », puis « Continuer à jouer » ou Échap, rend les paquets.
- D8 : une collection entière au clavier. Le focus reste sur l'objet, son contour fait 4 px.
- E7 : le verdict finit au plus bas à 242, 215 et 215 px.
- Vies : un cœur perdu par révélation, un rendu par une réponse du premier coup, partie menée au bout à 0.
- E11 : recharger garde la collection en cours. Une session perdue mène aux jeux.

## Remarques, sans demande

En 1024 x 640, avec 68 objets :

- après une erreur, les nombres finissent à 575 px pour 551. Les chiffres se voient, "Essayé" est en partie sous le bas
  limite. M11k ne vise pas cet état ;
- à l'arrivée, le bloc « Adulte » finit à 561 px : sa phrase se voit, sa bordure du bas non.

## Joué

Chromium sans fenêtre, piloté par script, contre l'application lancée. Doigt simulé à 640 x 1024 et 1024 x 640, souris à
744 x 1133.

- Quatre parties par fenêtre : que des réponses fausses, une erreur par collection, sans faute, paquets pris au hasard dans la
  collection. Chaque collection est trouvée et révélée à chaque fenêtre.
- `controle-ecran.js` sur 264 écrans, sans défaut.
- Une partie des captures relue.

## Non joué

- La durée réelle : environ 200 appuis par partie. Aucun enfant n'a essayé.
- Vraie tablette, autre navigateur que Chromium, lecteur d'écran. La réserve F1 des critères reste ouverte.

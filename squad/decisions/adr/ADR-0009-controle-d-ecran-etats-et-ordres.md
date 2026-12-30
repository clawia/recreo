# ADR-0009 - Contrôle d'écran sur tablette, élément choisi après une erreur et ordres des cibles

- **Date** : 2026-12-30
- **Auteur** : `theo-archi`
- **Statut** : Acceptée
- **Remplace** : `ADR-0007`. `ADR-0006` garde les sources des fenêtres, les appareils écartés et ses mesures

## Contexte

L'audit de `nadia-prof` (`ecran-associer.md`) a trouvé deux défauts que les états et l'ordre unique d'`ADR-0007` ne
montraient pas : une croix sur le nom d'une cible quand un élément est choisi après une erreur (`P0610`), et un plateau
trop haut dans certains ordres de ses cibles (`P0611`). Le contrôle les voit depuis `e8632c5c` (`P0621`). Les tailles, les
minimums de texte et les exceptions sont repris d'`ADR-0007` sans changement.

## Décision

**Quatre tailles de contrôle**, en pixels CSS :

| Usage | Fenêtre ouverte par le test | Bas limite |
|---|---|---|
| Portrait étroit | 640 x 1024 | 1024 |
| Portrait | 744 x 1133 | 1133 |
| Paysage | 1024 x 640 | **551** (F1, B1) |
| Clavier ouvert, saisie seulement | 1024 x 360 (F2) | 360 |

**« Visible sans défiler » veut dire : le bas de l'élément, mesuré depuis le haut de la page, ne dépasse pas le bas
limite.** Cela vaut pour D6, E7, M2m et M3a. Pour M9l, l'énoncé et le champ se mesurent dans la fenêtre, une fois le champ
actif. Le bas limite est écrit une fois, avec la fenêtre, et `controle-ecran.js` le reçoit en argument au lieu de lire
`window.innerHeight`.

`recreo.css` ne place aucun contenu selon la hauteur de la fenêtre (`vh`, ou hauteur dans un `@media`) : une page mesurée
à 640 px de haut serait disposée autrement sur un appareil qui en laisse 551. Seule exception : la marge sous la saisie
(`50vh`). `orientation` reste permis.

**Tailles minimales du texte dans un jeu**, refusées par `controle-ecran.js` en dessous :

| Texte | Minimum |
|---|---|
| Question | 28 px, ou 24 px avec la classe `enonce--longue` (B2) |
| Consigne, titre d'une catégorie | 24 px |
| Proposition, élément, cible à relier | 28 px jusqu'à 20 caractères, 20 px au-delà (M2l) |
| Carte de memory | 28 px (M3m) |
| Tout autre texte | 20 px (D3) |

Le gabarit pose `enonce--longue` quand `enonce()` dépasse 80 caractères, comme il pose `enonce--court` jusqu'à 12. Le
script ne compte pas les caractères affichés : une réponse placée dans l'énoncé change leur nombre.

**Aucun test n'ouvre une largeur de 360 px.**

**Le contrôle tourne dans `mvn verify`** : chaque item de chaque jeu du catalogue, dans chaque état et aux trois
fenêtres, sur Chromium, avec 4 navigateurs en parallèle. L'écran est celui du jeu et l'état s'obtient en jouant. Le
contrôleur du test est absent du fat jar. `controle-ecran.js` refuse ce qui ne tient pas D3, D4, D5 ou E7, et une image
absente.

**Les états viennent de la mécanique** :

| Mécanique | États |
|---|---|
| Choix, désignation, saisie | avant réponse, avec l'indice, à la révélation ; pas d'indice seul quand une erreur révèle la réponse |
| Associer | vide, en partie rempli, complet, après une erreur, élément choisi après une erreur, trouvé, révélé ; pas de révélé sous 4 cibles (`ADR-0008`) |
| Memory | caché, une carte retournée, deux cartes différentes, paire trouvée, aide proposée, fin |

« En partie rempli », « complet » et « élément choisi après une erreur » n'existent que dans le navigateur : le contrôle
ouvre le plateau vide, ou après une erreur pour le troisième, et appuie. Le nombre d'affichages attendu se calcule depuis
ces états.

**Élément choisi après une erreur** : la croix est posée sur toutes les cibles, pour voir chaque nom avec elle. Choisir un
élément ne déplace ni élément, ni titre de cible, ni « Valider » (`P0620`).

**Un plateau à relier est mesuré dans tous les ordres de ses cibles** dans deux états : vide, contre le bas limite (M2m),
et avec un élément choisi après une erreur.

**La liste des exceptions est fermée.** En ajouter une demande une nouvelle décision.

| Exception | Raison | Ce qui reste refusé |
|---|---|---|
| Un bouton de zone, et ce qu'il porte, recouvre un dessin | l'enfant touche le dessin (P3 de `design-s01.md`) | deux zones superposées, petites ou proches |
| `input[data-saisie]` défile horizontalement (`P0305`) | la réponse refusée se lit en entier dans la liste des refus (M9k) | un autre champ trop étroit |
| Un mot se coupe dans `data-coupure-permise` | M9k permet deux lignes à la réponse tapée | un mot coupé autour |
| La bande des rouleaux (`.bande`) est masquée ou recouverte | décor sans texte | un défaut sur le texte de la proposition |

## Ce que le contrôle ne voit pas

- La hauteur réelle laissée par les barres et par le clavier : 551 et 360 px ne sont mesurés sur aucun appareil. Les
  barres ne sont pas retirées en portrait. Réserve ouverte de `nadia-prof`.
- Un texte masqué par un pseudo-élément CSS ou un `clip-path`, un dessin coupé dans une image.
- L'écran pendant une animation ou un geste, et le défilement après une réponse.
- Pour tous les items, la confirmation d'une bonne réponse et l'écran de fin des jeux à choix, de désignation et de saisie.
- Un autre ordre de tirage, sauf celui des cibles à relier dans les deux états ci-dessus.
- Les plateaux d'un memory après le premier, tant que `P0640` est ouvert.
- Une zone qui ne couvre pas l'élément dessiné qu'elle désigne (M10b).
- Le rendu de Safari sur iPad, la lisibilité, les contrastes et le sens.

`nadia-prof` regarde ces points en jouant (R12).

## Règles exécutables

| Règle | Où |
|---|---|
| Tous les items sont affichés et sans défaut dans chaque état, un jeu fautif est nommé | `ControleDesItemsTest` |
| Une faute provoquée est détectée, dont un verdict qui finit entre 551 et 640 px en paysage | `EcranTest` |
| D6 et M2m aux trois fenêtres, contre le bas limite | `ControleDesItemsTest` |
| Une croix sur un nom et un plateau qui bouge au choix sont détectés | `ControleDesItemsTest` |
| Un plateau qui ne dépasse que dans un autre ordre est détecté | `EcranTest` |
| `enonce--longue` est absente à 80 caractères et présente à 81 | `ChoixTest` |
| Des zones petites, proches ou superposées sont refusées | `DesignationTest` |
| Deux refus de 20 lettres larges ne créent aucun défaut, énoncé et champ tiennent à 1024 x 360 | `SaisieTest` |

L'interdiction de placer un contenu selon la hauteur de la fenêtre n'a pas de test.

## Conséquences

- Un plateau à relier de 7 cibles se mesure dans 5 040 ordres par fenêtre et par état.
- Le bloc fautif d'`EcranTest` dépasse 1024 px, sinon la règle du défilement n'a plus de preuve.
- Une nouvelle mécanique apporte ses cas fautifs dans son commit.
- Un élément caché l'est par `visibility` ou `display`, sinon il compte comme superposé.
- Une mesure sur une vraie tablette qui donne moins de 551 ou de 360 px demande une nouvelle décision.
- Le code et des documents citent encore `ADR-0007` (`P0622`).

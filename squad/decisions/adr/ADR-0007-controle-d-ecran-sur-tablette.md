# ADR-0007 - Contrôle d'écran sur tablette, barres, clavier et états des plateaux

- **Date** : 2026-12-29
- **Auteur** : `theo-archi`
- **Statut** : Remplacée par `ADR-0009`
- **Remplace** : `ADR-0006`, qui garde les sources des fenêtres, les appareils écartés et ses mesures

## Contexte

`nadia-prof` accepte les trois fenêtres d'`ADR-0006` avec deux conditions, F1 (barres du navigateur) et F2 (clavier
ouvert), et R13 liste les états des plateaux (`criteres-prealables.md`). `P0501` porte les objections d'`ines-design`,
`design-s02.md` le verdict sur le design (B1 à B10).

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

**Plus aucun test n'ouvre une largeur de 360 px.** S2-0 change les neuf classes : `AccueilTest`, `ChoixTest`,
`ControleDesItemsTest`, `DesignationTest`, `EcranTest`, `GestesTest`, `PartieParMecaniqueTest`, `PartieTest`,
`SaisieTest`. Un test qui réduit la hauteur pour faire défiler passe à 640 px de large et garde un écran qui défile.

**Le contrôle tourne dans `mvn verify`** : chaque item de chaque jeu du catalogue, dans chaque état et aux trois
fenêtres, sur Chromium, avec 4 navigateurs en parallèle. L'écran est celui du jeu et l'état s'obtient en jouant. Le
contrôleur du test est absent du fat jar. `controle-ecran.js` refuse ce qui ne tient pas D3, D4, D5 ou E7, et une image
absente.

**Les états viennent de la mécanique** :

| Mécanique | États |
|---|---|
| Choix, désignation, saisie | avant réponse, avec l'indice, à la révélation ; pas d'indice seul quand une erreur révèle la réponse |
| Associer | vide, en partie rempli, complet, après une erreur, trouvé, révélé ; pas de révélé sous 4 cibles (`ADR-0008`) |
| Memory | caché, une carte retournée, deux cartes différentes, paire trouvée, aide proposée, fin |

« En partie rempli » et « complet » n'existent que dans le navigateur : le contrôle ouvre le plateau vide et appuie sur
les éléments et les cibles. Le nombre d'affichages attendu se calcule depuis ces états.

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
- La confirmation d'une bonne réponse hors des plateaux, l'écran de fin et un autre ordre de tirage, pour tous les items.
- Une zone qui ne couvre pas l'élément dessiné qu'elle désigne (M10b).
- Le rendu de Safari sur iPad, la lisibilité, les contrastes et le sens.

`nadia-prof` regarde ces points en jouant (R12).

## Règles exécutables

Aucune n'est encore en place à ces tailles.

| Règle | Où | Story |
|---|---|---|
| Tous les items sont affichés et sans défaut, un jeu fautif est nommé | `ControleDesItemsTest` | S2-0 |
| Une faute provoquée est détectée, dont un défilement horizontal à 1024 px, un verdict qui finit entre 551 et 640 px en paysage et une question à 24 px sans `enonce--longue` | `EcranTest` | S2-0 |
| D6 aux trois fenêtres, contre le bas limite | `ControleDesItemsTest` | S2-0 |
| `enonce--longue` est absente à 80 caractères et présente à 81 | `ChoixTest` | S2-0 |
| Des zones petites, proches ou superposées sont refusées | `DesignationTest` | S2-0 |
| Deux refus de 20 lettres larges ne créent aucun défaut, énoncé et champ tiennent à 1024 x 360 | `SaisieTest` | S2-0 |
| Les états d'associer et du memory, chacun avec ses cas fautifs | `ControleDesItemsTest`, `EcranTest` | S2-2, S2-3 |

## Conséquences

- Tant que S2-0 n'est pas livrée, la CI verte ne prouve rien pour ces tailles.
- Le bloc fautif d'`EcranTest` dépasse 1024 px, sinon la règle du défilement n'a plus de preuve.
- Une nouvelle mécanique apporte ses cas fautifs dans son commit.
- Un élément caché l'est par `visibility` ou `display`, sinon il compte comme superposé.
- Une mesure sur une vraie tablette qui donne moins de 551 ou de 360 px demande une nouvelle décision.

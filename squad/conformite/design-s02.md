# Verdict sur la proposition de design du sprint 2

- **Juge** : `nadia-prof`, 2026-12-29, avant le code
- **Objet** : `squad/programme/design-s02-proposition.md` au commit `73daf77b`
- **Critères** : `criteres-prealables.md` au commit `601d4872`
- **Verdict** : **VALIDE SOUS RESERVE** des dix points B1 à B10. Un refus : la disposition en paysage du plateau
  à associer (B4). Chaque arbitrage remplace le texte de la proposition. Il n'y a pas de second passage : le code
  suit la proposition corrigée par ce fichier, et je juge ensuite l'écran en jouant (R12).

**Base** : lecture, puis des pages jetables rendues sous Chromium avec `recreo.css`, Andika et les tailles de la
proposition. Pour la consigne et la question : 1 664 items à choix sans texte support, image ni tableau, hors
additions générées, aux trois fenêtres. Pour les plateaux et le memory : des textes d'essai, à 640 x 1024 et
1024 x 640. Les pages ne sont pas dans le dépôt et ne sont pas l'écran livré.

## 1. Tablette

### B1 - Marge du paysage : 551 px

F1 s'applique : ce qui doit être visible sans défiler finit à **551 px au plus**, pas 552. Les deux nombres sont des
choix sans mesure sur un appareil. La réserve F1 reste ouverte. La fenêtre du test reste 1024 x 640, et le test
compare le bas des éléments à 551.

### B2 - Consigne et question (`P0414`)

Acceptés : la consigne hors de la carte avec son icône, la question seule dans la carte jaune, 28 px gras, 40 px
jusqu'à 12 caractères. D6 est tenu : les 748 items concernés finissent au plus bas à 583 px sur 1024, 459 sur 1133
et 399 sur 551.

À changer : **au-delà de 80 caractères, la question est à 24 px gras**. 444 items sont dans ce cas, jusqu'à 283
caractères. À 28 px, `cm1-eps-roles` item 12 finit à 567 px en paysage ; avec 24 px, aucun des 1 664 items ne dépasse
551. Le minimum de 28 px de `controle-ecran.js` ne vaut donc que jusqu'à 80 caractères. L'icône est décorative
(`aria-hidden`).

### B3 - Rouleaux (`P0413`)

92 px acceptés. Mais côte à côte, le contenu centré laisse 2,6 px sous le "p" de "Réponse" et 4,6 px sous le "y" de
"Essayé", pas 6. À appliquer aussi : **8 px de marge intérieure en bas** des rouleaux côte à côte. Mesuré avec elle :
6,6 et 8,6 px en bas, 8,6 px au moins en haut.

## 2. Plateau associer

### B4 - Paysage : colonne de 300 px refusée (M2m, D5)

Mesuré, plateau vide, bas de "Valider" pour 551 px :

| Plateau | Proposition | Arbitrage ci-dessous, bas du dernier bloc |
|---|---|---|
| Relier, 6 fractions en lettres, 7 cibles | 581 px, "cinquièmes" sort de son bouton | 514 px |
| Classer, 8 animaux, 4 catégories | 581 px | 432 px |
| Classer, 8 corps, 3 catégories | 652 px | 467 px |
| Relier, 6 éléments de 20 caractères | 695 px, texte sorti du bouton | 581 px |

À appliquer en paysage :

- Tout est empilé sur 936 px : ligne de la consigne avec "Valider" et son message à droite (300 px), puis le plateau,
  puis la réserve. "Valider" ne bouge donc pas quand le plateau grandit. Au clavier, il vient après la réserve.
- Relier : 4 cibles par ligne, ou 5 quand il y en a 5, libellé au-dessus de la case. Classer : toutes les catégories
  sur une ligne.
- Réserve : 3 colonnes jusqu'à 6 éléments, 4 au-delà, 2 pour des phrases.
- Pour relier avec 5 ou 6 éléments, chaque élément tient **sur une ligne** dans la réserve en paysage. 20 caractères
  larges n'y tiennent pas (298 px pour 284) ; "quatre cinquièmes" y tient (237 px).
- Dès qu'un élément est posé, ou après une erreur, défiler est admis.

Le portrait est accepté : le cas le plus chargé finit à 864 px sur 1024.

### B5 - Support sur le plateau (Q1, H1, M8b)

La proposition n'en prévoit aucun, alors que `QLM-CP-16` et `HDA-CM1-01` en ont besoin.

- Portrait : support entre la consigne et le plateau.
- Paysage : support à gauche sur 300 px, plateau et réserve à droite sur 620 px, catégories et réserve sur 2 colonnes.
- L'œuvre fait 240 px de haut au moins, ou 300 px de large en paysage si elle est plus large (`P0560`). Les textes sont à
  20 px au moins. Le support reste entier à tous les essais, jamais replié. Défiler est admis (M2m) : 616 px mesurés avec une œuvre.

### B6 - Verdict (E7, E8)

Refusé : en paysage, le verdict "remplace la réserve". Après une erreur, les éléments à replacer y sont.

À appliquer, dans les deux sens : le verdict est sous l'en-tête, sur toute la largeur, et ne remplace rien. La
réserve reste affichée tant qu'elle contient un élément.

### B7 - États manquants dans le tableau 2.3

- **M2g** : quand un élément est choisi, les cibles déjà refusées pour lui portent une croix et sont inactives.
- **M2e** : le verdict d'une erreur dit combien d'éléments restent à replacer.
- **M2j** : pour relier, l'écran dit dès l'arrivée qu'une case restera vide, sans dire laquelle.

### B8 - Appuis (G1, G2, V7)

Les deux appuis sans glisser sont acceptés. À préciser :

- Un élément est choisi : un appui n'importe où dans une cible, même sur un élément déjà posé, y place l'élément
  choisi. Aucun élément n'est choisi : un appui sur un élément posé le reprend. Un élément verrouillé ne réagit pas.
- Un second appui au même endroit dans les 500 ms est ignoré. Sinon, un double appui pose l'élément puis le renvoie.
- L'appui sur l'élément déjà choisi annule le choix.
- La réserve garde la place d'un élément parti : les autres ne bougent pas pendant le placement.
- A2 s'applique à "Valider", à "Continuer" et au premier appui après un verdict.

### Accepté sans changement

Réponse juste et révélation, y compris "Réponse" et "En trop" (M2i), titres de catégorie à 24 px, pas de trait entre
les paires, fin en liste "élément : cible" (M2n, E10), phrases à 20 px, 60 caractères et 6 éléments au plus. Des
œuvres décrites par des mots restent refusées (H5).

## 3. Memory

### B9 - Cartes, bandeau et liste (M3a, M3m)

- **Bandeau** : sa place en paysage n'est pas dite. Au-dessus de la grille, 16 cartes finissent à 556 px. Il va **à
  gauche**, avec la consigne et la liste, sur 240 px. Il a une hauteur fixe qui contient la paire la plus longue du
  paquet, à 24 px au moins : 56 px n'y suffisent pas.
- **Grille en paysage** : 680 px de large, rangées de **112 px**, interligne 1,1 sur les cartes. 16 cartes finissent
  à 540 px.
- **Paire trouvée** : fond vert, coche, bordure double, **sans numéro**. Un "3" à côté d'un "7" se lit comme une partie
  du nombre dans les compléments et les tables. La liste réunit les paires. Avec deux lignes de texte et le numéro,
  la carte demandait 118 px pour 100. La place de la coche est réservée dès l'arrivée.
- **Colonnes et mots longs** : **3 colonnes jusqu'à 6 paires**, même avec des mots courts, et 4 au-delà (`P0504`).
  12 cartes sur 3 colonnes finissent à 540 px en paysage. Sur 4 colonnes en portrait, un mot fait 130 px au plus à
  28 px : "chocolate" tient (125), "République" (143), "Marseillaise" (155) et "multiplication" (178) non. Un paquet
  qui contient un mot plus large a donc **6 paires au plus**, et ces mots tiennent sur 3 colonnes.

### B10 - Appuis et textes (M3b, M3d, M3l)

- **Demande sur A2 acceptée** : pas de délai de 500 ms sur les cartes. Conditions : un second appui sur la même carte
  est sans effet, et un appui rapide sur une autre carte n'est ni perdu ni compté deux fois. Le délai reste sur
  "Continuer" et "Montrer une paire".
- Avec deux cartes différentes, le bandeau dit "Appuie sur une carte pour continuer." Sans lui, l'enfant attend
  qu'elles se cachent.
- Après la dernière paire, la grille et la liste restent affichées jusqu'à "Continuer".

Accepté sans changement : étoile dessinée, ni cœurs, ni compteur d'essais, ni animation de retournement.

## 4. Ce que ce verdict ne couvre pas

Ni les textes des nouveaux paquets, ni le HTML d'un plateau, ni le clavier, ni l'écran de fin, ni un appareil réel.
Le plateau avec deux portraits et les plateaux d'images ne sont pas mesurés. Je les juge à l'audit (R12). `P0502` n'a
pas de réponse dans la proposition : elle reste ouverte et ne bloque pas S2-0.

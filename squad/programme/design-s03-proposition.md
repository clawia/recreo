# Proposition de design du sprint 3 (S3-1, S3-2, S3-3, S3-6, P0502)

- **Auteur** : `ines-design`, 2026-12-30
- **Statut** : à juger par `nadia-prof`, avant tout code
- **Départ** : `recreo.css`, `recreo.js` et les gabarits `associer` et `choix` à `573a7fa3` ; `main`
  (`static/css/app.css`, `fragments/glisserdeposer.html`, `puzzle.html`, `texteatrou.html`)
- **Cadre** : `ADR-0009`, `ADR-0008`, `criteres-prealables.md` (D, E, G, M4, M5, M6, N). Les compléments de
  `nadia-prof` et l'ADR de S3-0 ne sont pas écrits : ils priment.
- **Non vérifié** : aucune maquette rendue. Toutes les hauteurs sont calculées à la main.

## 1. Commun aux plateaux (ordre, puzzle, dénombrement)

- Fond crème, cartes blanches, en-tête, cœurs, verdict en haut : inchangés. Aucune couleur neuve.
- De `main` : de grosses tuiles et des emplacements en pointillés. Pas repris : le `draggable` natif, l'emoji de
  "Valider", le message sous le bouton.
- **Gestes.** Deux appuis comme à associer (choisir "Choisi", puis la place), et le glisser au doigt en plus, par
  événements de pointeur. Sous 8 px de mouvement, c'est un appui. Lâché hors d'une place, l'élément revient, sans
  erreur (G2). Au clavier, tuiles et places sont des boutons.
- Une place occupée qui reçoit un élément de la réserve rend l'ancien à la réserve. Entre deux places, les deux
  éléments s'échangent. La réserve garde la place d'un élément parti (B8).
- "Valider" est inactif (pointillés et "Il reste 2 places à remplir.") tant qu'une place est vide (E8).
- États : ceux d'associer. "Juste" (coche, bordure pleine, verrouillé), "À replacer" (croix, pointillés, retour en
  réserve), "Réponse" à la révélation (bordure double). Chaque état a son mot et sa forme.

| Fenêtre | Disposition |
|---|---|
| 640 x 1024, 744 x 1133 | consigne, places, réserve, "Valider", empilés |
| 1024 x 640 (bas limite 551) | consigne à gauche et "Valider" à droite (B4), puis réserve et places |

## 2. Glisser-déposer (S3-1)

Trois formes, selon le plateau.

| Forme | Quand | Places |
|---|---|---|
| Rang | 6 éléments au plus, de 5 caractères au plus (nombres, fractions) | une ligne, de gauche à droite, 96 px chacune à 640 |
| Colonne | les autres (jours, faits, étapes, grands nombres) | de haut en bas |
| Phrase | mots et ponctuation d'une phrase, 7 tuiles au plus | à la suite, avec retour à la ligne, toutes de la largeur de la plus longue tuile |

- **M5b** : les deux bouts sont écrits, avec une flèche SVG, par exemple "le plus petit" à gauche (ou en haut) et
  "le plus grand" à droite (ou en bas). La forme Phrase n'en a pas.
- Les places ne portent pas de numéro, qui se confondrait avec les nombres à ranger. Nom accessible :
  "Place 2 sur 5".
- Colonne : rangées de 52 px, marque à côté du texte. Paysage : réserve à gauche, places à droite, 460 px chacune.
  Avec 6 éléments de 20 caractères au plus, le bas calculé est 538 px.
- Au-delà de 20 caractères : texte à 20 px sur deux lignes, 60 caractères au plus, et défiler est admis en paysage,
  comme en M2m.
- Aucun élément ne porte sa date quand on range des faits : elle donnerait l'ordre.

## 3. Puzzle (S3-2)

- **Énoncé** (M4d) : dans la carte jaune, l'image (200 px de haut au plus) ou la définition. Pour un mot dicté, le
  bloc "Adulte" replié de la saisie.
- **Places** : une ligne de cases égales, de 54 à 96 px de large, 84 px de haut, lettres à 28 px. **10 tuiles
  justes au plus** par mot au CM1 (612 px à 640), 5 au CP (M4a). Un mot plus long sort du paquet (M4c).
- **Réserve** : sous les places, sur une ou deux lignes. Avec des tuiles en trop (M4b), l'écran dit dès
  l'arrivée "Des tuiles resteront.", comme M2j.
- Deux tuiles de même texte sont interchangeables : le serveur juge le mot, pas le rang de la tuile.
- **Paysage** : énoncé à gauche sur 240 px, places, réserve et "Valider" à droite sur 680 px. Bas calculé vers
  400 px.
- **Révélation** : le mot rangé, les cases non trouvées marquées "Réponse", et le mot entier écrit d'un seul
  tenant dans le verdict.

## 4. Texte à trou (S3-3)

- **Phrase** : seule dans la carte jaune, 28 px gras (24 au-delà de 80 caractères). Le trou est une case en
  pointillés, de la largeur de la proposition la plus longue : rien ne bouge et la longueur ne désigne pas la
  réponse. Il s'annonce "mot à trouver".
- **Propositions** : des boutons sous la phrase, côte à côte, sur une ligne. Ni rouleaux ni "Valider" : un appui
  répond, comme au jeu à choix.
- **Après une erreur** : le trou reste vide, la proposition porte "Essayé" et s'éteint (E2). M6b est tenu.
- **Trouvé ou révélé** : le mot prend la place de la case, gras et souligné, avec la majuscule d'A7. Le verdict
  dit "C'est juste !" ou "Voici la réponse."
- **Une seule colonne aux trois fenêtres**, à la différence du jeu à choix : la phrase garde toute la largeur.
  Avant réponse, tout finit au-dessus de 400 px environ, sans bloc "Adulte".

## 5. Dénombrer (S3-6)

- **Écran** : la collection (objets SVG identiques), la **boîte de dix** (2 lignes de 5 cases), les paquets
  faits, puis les nombres proposés.
- **Marquer** (N1) : un appui sur un objet le met dans la boîte. Sa place reste, en contour pointillé : rien ne
  bouge. Un appui sur la boîte en ressort le dernier. Le glisser vers la boîte marche aussi.
- **Faire le paquet** : boîte pleine, "Faire un paquet" devient actif. L'enfant appuie lui-même. Le paquet se
  range en bloc 2 x 5 de 72 x 48 px, jamais coupé, et un appui le rouvre.
- Aucun compteur n'est écrit : la case vide de la boîte montre ce qu'il manque.
- **Répondre** : "J'ai fini de compter" est actif quand il reste moins de 10 objets hors des paquets. Les
  propositions apparaissent alors, comme au jeu à choix. Les paquets et les objets restants restent à l'écran.
- **Tailles** : cibles de 48 px, 8 px d'écart. Portrait : collection sur 11 colonnes, boîte et paquets dessous.
  Paysage : collection sur 12 colonnes (672 px), boîte, bouton et paquets à droite. **84 objets au plus** (7
  rangées) pour finir vers 500 px. N2 reste possible : une partie peut dépasser 60.

## 6. P0502 : œuvres en portrait étroit

Sous 700 px, quand il y a **exactement trois** œuvres, elles sont sur une ligne, en trois colonnes. Chaque image
fait environ 186 px de large, contre 290 aujourd'hui, au-dessus des 148 px de P2.

Les douze images vont de 95 à 254 px de haut à cette largeur (calculé depuis les fichiers). Avec des
propositions qui commencent vers 464 px, les trois finissent au-dessus de 800 px sur 1024. Les autres fenêtres et
les paquets à deux ou quatre images ne changent pas.

La question porte sur la façon de peindre : je ne sais pas si les traits se voient encore à 186 px. À juger en
jouant.

## 7. Demandes d'arbitrage à `nadia-prof`

| N° | Question | Ma proposition |
|---|---|---|
| Q1 | Glisser en plus des deux appuis (associer n'a que les appuis) | oui, la mécanique s'appelle glisser-déposer |
| Q2 | Dénombrer : un seul appui par objet, la boîte étant la seule destination, alors que G1 en demande deux | oui : 84 objets demanderaient 168 appuis |
| Q3 | Boîte de dix à cases visibles : aide ou fait-elle le travail à la place de l'enfant (N1) | aide, le paquet reste fermé par l'enfant |
| Q4 | "J'ai fini de compter" seulement sous 10 objets hors paquets | oui, sinon on répond sans grouper |
| Q5 | P0502 : des images plus petites mais les trois visibles | oui |

## 8. Pour le code

- `theo-archi` (S3-0) : le glisser, l'échange entre places, le jugement du puzzle sur le texte, la forme Rang,
  Colonne ou Phrase (déduite ou écrite au paquet), et le groupement du dénombrement, gardé dans la page jusqu'à
  la réponse.
- Contrôle d'écran : nouveaux états des plateaux, boîte partielle et pleine, propositions affichées.
- Couples à rejouer (R14) : les œuvres au choix (P0502). Les autres écrans existants ne changent pas.

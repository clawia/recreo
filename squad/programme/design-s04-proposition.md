# Proposition de design du sprint 4 (S4-1, S4-3, S4-4, P0502)

- **Auteur** : `ines-design`, 2026-12-31
- **Statut** : à juger par `nadia-prof`, avant tout code
- **Départ** : `recreo.css`, gabarits `choix`, `associer`, `supports` à `500792f7` ; `main`
  (`fragments/droitegraduee.html`, `static/css/app.css`)
- **Cadre** : `ADR-0009`, `criteres-prealables.md` (D, E, G, M2, M7, M8). Les compléments de `nadia-prof` et l'ADR de
  S4-0 sont écrits en même temps : ils priment.
- **Non vérifié** : aucune maquette rendue. Les hauteurs sont calculées à la main.

Fond, cartes, cœurs, verdict en haut et "Valider" vert : inchangés. Aucune couleur neuve.

## 1. Droite graduée

**Disposition** : une seule colonne aux trois fenêtres (verdict, consigne, question, carte blanche avec la droite,
"Valider"). La grille à deux colonnes à partir de 700 px ne s'applique pas : en paysage, elle ramènerait le pas vers
43 px. Largeur de la droite : toute la carte. À 640 px et 11 graduations, le pas est d'environ 56 px.

**La droite** : un trait à l'encre de 6 px, des graduations verticales de 24 px et 4 px, toutes identiques. De haut en
bas : le curseur, le trait, une rangée pour les croix, la rangée des nombres (28 px).

**Repères écrits** :

| Niveau | Nombres écrits |
|---|---|
| CP, 0 à 10, 10 à 20, dizaines de 0 à 100 | les deux bouts |
| CM1 | les deux bouts ; le milieu si le paquet le déclare |

Les nombres des bouts sont alignés vers l'intérieur, pour que "1 000 000" tienne sans coupure.

**Geste** (M7c) :

1. À l'arrivée, aucun curseur. "Valider" est inactif (pointillés) avec "Touche la droite."
2. Un appui ou un glissement dans la bande (toute la largeur, 96 px de haut) pose le curseur sur la graduation la plus
   proche : une goutte de 48 x 48 px, pointe vers le bas, bordure à l'encre.
3. Sous la droite, deux boutons de 96 x 56 px, flèches gauche et droite (nom accessible "Une graduation à gauche",
   "à droite"), déplacent le curseur d'un pas. Au clavier, les flèches du clavier font de même.
4. "Valider" envoie.

Technique proposée à `lea-dev` : un `input type="range"` habillé, qui donne l'appui, le glissement et le clavier. Sa
valeur est le rang de la graduation ; `aria-valuetext` dit "graduation 3 sur 11", jamais la valeur (M7e).

**États** :

| État | Forme et mot |
|---|---|
| Graduation refusée | croix sous le trait ; curseur posé dessus : "Valider" inactif, "Déjà essayée." (V7) |
| Indice | dans le verdict (E7), sans rien ajouter sur la droite |
| Juste | curseur à bordure pleine avec une coche, "Juste" dessous, nombre écrit sous la graduation |
| Révélé | curseur à bordure double sur la bonne graduation, "Réponse" dessous, nombre écrit ; les croix restent |

La place du mot "Juste" ou "Réponse" est réservée dès l'arrivée. Aux bouts, le mot s'aligne vers l'intérieur. À la
question suivante, seuls les repères restent (M7e). Aucune animation.

Repris de `main` : la ligne unique avec ses graduations. Pas repris : le formulaire par graduation (cible trop étroite,
réponse au premier appui), la graduation essayée seulement grisée.

## 2. Choix d'images (FRA-CP-05)

Le mot à lire est dans la carte jaune à 40 px (`enonce--court`). Les images sont des boutons blancs, comme les œuvres :
numéro, puis "Essayé" avec croix et pointillés, ou "Réponse" avec coche et bordure pleine épaisse.

**Dessins** : `viewBox` carré, un seul objet centré, contour à l'encre d'épaisseur égale, fond blanc, aucun texte. Deux
images d'un item se distinguent par la forme, jamais par la seule couleur.

| Images | 640 x 1024 et 744 x 1133 | 1024 x 640 (bas limite 551) |
|---|---|---|
| 3 | une ligne de 3 sous 700 px ; 2 colonnes à 744 | mot à gauche, images à droite sur 2 colonnes, boîte de 180 px de haut |
| 4 | 2 x 2, boîte de 224 px de haut | mot au-dessus, une ligne de 4 |

Bas calculé à l'arrivée : 480 px pour 3 images et 780 px pour 4 à 640 x 1024 ; 520 px au plus en paysage.

**Nom accessible** (A3) : "Image 2 : " suivi du texte alternatif du dessin. Le gabarit actuel pose `aria-label="Image 2"`,
qui remplacerait la description. Les œuvres gardent leur nom actuel.

## 3. Disposition à 4 images et `P0502`

- **3 images, sous 700 px** : une ligne de 3, comme accepté (`design-s03.md`, section 6). 700 px et plus : inchangé.
- **4 images, portrait** : 2 x 2 à toutes les largeurs. Une ligne de 4 à 640 px laisserait 134 px par image, sous les
  148 px de `P0882`. Chaque image est dans une boîte de 224 px de haut (`object-fit: contain`) : une œuvre en hauteur de
  rapport 0,66 garde 148 px de large.
- **4 images, paysage** (orientation paysage et 700 px au moins) : question au-dessus, une ligne de 4, environ 244 px par
  image, même boîte de 224 px.
- Calcul pour 4 œuvres à 640 x 1024, propositions à partir de 464 px (mesure de `P0502`) : bas à 994 px à l'arrivée.
  Aucun jeu servi n'a aujourd'hui 4 œuvres (`P0502` ne mesure que 3).

## 4. Scène de `QLM-CP-10` sur le plateau à associer

Plateau "classer" existant avec `illustration` : la scène est le support, les éléments sont des mots ("le chat",
"le ballon"), les catégories sont des positions.

**Plateau** : 4 éléments, 2 catégories de préférence, 3 au plus. Une seule paire de positions par plateau (gauche et
droite, sur et sous, devant et derrière, près et loin) : les catégories se lisent d'un coup d'œil.

**Scène** : `viewBox` 300 x 240, un repère central unique (une table, une maison), les 4 objets autour, chacun dessiné
une seule fois et reconnaissable, 48 px au moins de côté. Vue de face, gauche et droite sont celles de l'enfant qui
regarde ; aucun personnage de face, dont la gauche serait l'inverse. "Derrière" : l'objet est en partie caché par le
repère ; "devant" : il le cache en partie. "Près" et "loin" : l'écart va au moins du simple au triple. Aucun texte dans
le dessin.

**Texte alternatif** : il liste le repère et les objets, sans leur position (M2, S4-4 : aucun énoncé ne la décrit). Un
enfant qui ne voit pas l'image ne peut pas jouer ce paquet. `nadia-prof` dit si elle l'accepte.

**Disposition** :

- Portrait : consigne, scène (240 px de haut), catégories, réserve, "Valider". La classe `oeuvre-du-plateau` convient.
- Paysage : scène dans la colonne gauche de 300 px, catégories et réserve à droite, comme tout plateau avec support.
  Avec 3 catégories, une ligne de 3 (la règle actuelle en met 2 par ligne avec un support).
- Défiler est admis (support, M2m). La scène, les catégories et la réserve tiennent ensemble sous 551 px en paysage
  avec 4 éléments (calcul : 535 px environ) ; "Valider" est en haut à droite.

États et gestes : ceux d'associer, inchangés.

## 5. Support texte ou image sur la carte-question

Le gabarit `choix` rend déjà le support et l'image au-dessus de la question. Proposé :

| | Texte | Image |
|---|---|---|
| Carte | blanche, aligné à gauche, sans justification | sans cadre ajouté, centrée |
| Taille | 24 px, interligne 1,4, retours à la ligne du paquet conservés | 200 px de haut en portrait étroit, 240 px à partir de 700 px (existant) |
| Portrait | support, consigne, question, propositions | idem |
| Paysage | support et question à gauche, propositions à droite | idem |

- Le support reste entier et affiché à tous les essais et à la révélation (M8b). Ni repli, ni zone qui défile dans la
  page : la page entière défile.
- Longueur conseillée : 300 caractères au plus, pour que la question reste sous 551 px en paysage. Au-delà, défiler.
- Aucun mot du support n'est surligné pour désigner la réponse.
- Pour `theo-archi` : le message en anglais de `LVE-CM1-05` demande `lang="en"` sur le support, pour la lecture vocale
  de l'appareil et les coupures. Le paquet doit pouvoir le déclarer.

## 6. Contrôle d'écran attendu

Cas fautifs à livrer avec le code : droite à deux colonnes en paysage (pas sous 48 px), 3 œuvres sur deux colonnes à
640 x 1024 (`P0502`), 4 images sur une ligne à 640 px (image sous 148 px).

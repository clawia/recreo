# Proposition de design du sprint 4 (S4-1, S4-3, S4-4, P0502)

- **Auteur** : `ines-design`, 2026-12-31
- **Statut** : à juger par `nadia-prof`, avant tout code
- **Départ** : `recreo.css`, gabarits `choix`, `associer`, `supports` à `500792f7` ; `main`
  (`fragments/droitegraduee.html`, `static/css/app.css`)
- **Cadre** : `ADR-0009`, `ADR-0016`, `criteres-prealables.md` (D, E, G, M2, M7, M8, A1 à A9, section 10)
- **Non vérifié** : aucune maquette rendue. Les hauteurs sont calculées à la main.

Fond, cartes, cœurs, verdict en haut et "Valider" vert : inchangés. Aucune couleur neuve.

## 1. Droite graduée

**Disposition** : une seule colonne d'écran aux trois fenêtres (verdict, consigne, question, carte blanche avec la
droite, rangée de "Valider"). La grille à deux colonnes à partir de 700 px ne s'applique pas. Largeur de la droite :
toute la carte, sans défilement horizontal. À 640 px et 11 graduations, une colonne fait environ 56 px, 48 px au moins
partout (M7j). Énoncé, droite et "Valider" tiennent ensemble sans défiler, à l'arrivée et après une erreur (M7k).

**La droite** : un trait à l'encre de 6 px, des graduations verticales de 24 px et 4 px, toutes identiques, à égale
distance, chacune au centre de sa colonne. De haut en bas : le curseur, le trait, une rangée pour les croix, la rangée
des repères, la rangée du nombre placé, la rangée du mot "Juste" ou "Réponse" (nombres à 28 px). La bande d'appui fait
96 px de haut.

**Repères écrits** : ceux du paquet (`reperes`), les deux bouts toujours, trois nombres au plus (M7i).

| Niveau | Nombres écrits |
|---|---|
| CP, 0 à 10, 10 à 20, dizaines de 0 à 100 | les deux bouts |
| CM1 | les deux bouts ; un troisième si le paquet le déclare |

Les nombres des bouts sont alignés vers l'intérieur, pour que "1 000 000", avec espaces insécables (M7p), tienne sans
coupure.

**Nombre placé** (`P1033`) : il a sa rangée, sous celle des repères, à 4 px au moins. Il y est seul, centré sous sa
graduation et sans sortir de la carte. Il ne peut donc pas recouvrir un repère, même à côté d'un bout.

**Geste** (M7c, M7g, M7n) :

1. À l'arrivée et après une erreur, aucun curseur. "Valider" est inactif (pointillés) avec "Touche la droite."
2. Chaque colonne est le `label` d'un bouton radio. Un appui choisit la graduation de la colonne et y affiche le
   curseur : une goutte de 48 x 48 px, pointe vers le bas, bordure à l'encre. Un appui ailleurs le corrige. Pas de
   glissement.
3. Une graduation essayée ou une question finie : bouton `disabled`, le curseur ne s'y pose pas.
4. De part et d'autre de "Valider", sur la même rangée, deux boutons de 96 x 56 px, flèches gauche et droite (nom
   accessible "Une graduation à gauche", "à droite"), cochent la graduation active voisine. Ils sont à 8 px au moins de
   la bande. Au clavier, les flèches sautent les essayées et Entrée valide.
5. "Valider" envoie.

Le curseur s'annonce "Graduation 4 sur 11", jamais par sa valeur (M7e, M7n).

**États** :

| État | Forme et mot |
|---|---|
| Graduation refusée | croix sous le trait ; colonne inactive (M7h) |
| Indice | dans le verdict (E7), sans rien ajouter sur la droite |
| Juste | curseur à bordure pleine avec une coche, nombre dans la rangée du nombre placé, "Juste" dessous |
| Révélé | curseur à bordure double sur la bonne graduation, nombre dans la rangée du nombre placé, "Réponse" dessous ; les croix restent, dont celle de la dernière réponse (M7m) |

Les rangées du nombre placé et du mot sont réservées dès l'arrivée. Aux bouts, le mot s'aligne vers l'intérieur. À la
question suivante, seuls les repères restent (M7e). Aucune animation.

**Écran de fin** (M7o) : chaque question révélée montre sa droite et le nombre placé sous sa graduation, dans la même
rangée à part.

Repris de `main` : la ligne unique avec ses graduations. Pas repris : le formulaire par graduation (réponse au premier
appui), la graduation essayée seulement grisée.

## 2. Images au choix (FRA-CP-05) et `P0502`

Trois images par question (A6). Le mot à lire est dans la carte jaune à 40 px (`enonce--court`). Les images sont des
boutons blancs, comme les œuvres : numéro, puis "Essayé" avec croix et pointillés, ou "Réponse" avec coche et bordure
pleine épaisse.

**Dessins** : `viewBox` carré, un seul objet centré, contour à l'encre d'épaisseur égale, fond blanc, aucun texte ni
lettre. Deux images d'un item se distinguent par la forme, jamais par la seule couleur. `nadia-prof` les voit avant le
YAML (A7).

**Disposition** :

| 640 x 1024 | 744 x 1133 | 1024 x 640 (bas limite 551) |
|---|---|---|
| une ligne de 3 | 2 colonnes | mot à gauche, images à droite sur 2 colonnes, boîte de 180 px de haut |

Chaque image fait 148 px de large au moins. Le mot et les trois images sont visibles ensemble sans défiler (A6). Bas
calculé à l'arrivée : 480 px à 640 x 1024, 520 px au plus en paysage.

**Texte alternatif et nom accessible** (A3, A8) : "Image 2 : " suivi du texte alternatif du dessin, qui décrit sans
contenir aucun nom de l'item. Le nom (`nom`) n'arrive pas au HTML. Le gabarit actuel pose `aria-label="Image 2"`, qui
remplacerait la description. Les œuvres gardent ce nom.

**`P0502`** (œuvres) : la correction acceptée (`design-s03.md`, section 6) est inchangée, une ligne de 3 sous 700 px.

## 3. Scène de `QLM-CP-10` sur le plateau à associer

Plateau "classer" existant avec `illustration` (`ADR-0016`, sans changement de schéma ni de code) : la scène est le support, les
éléments sont des mots, les deux catégories sont des positions.

**Plateaux** : 4 au moins, tous joués dans une partie. Une paire de contraires par plateau, 4 à 6 objets (PO1). La
catégorie nomme son repère : "à gauche de l'arbre" (PO2).

**Scène** : `viewBox` 300 x 240, un repère unique, au même endroit pendant tout le plateau, les objets autour, chacun
dessiné une seule fois, reconnaissable, 48 px au moins à la taille affichée. Gauche et droite : un repère sans face ni
dos, un arbre. Devant et derrière : la face du repère est tournée vers l'enfant ; l'objet "derrière" est caché en
partie. "loin" est au moins trois fois plus éloigné que "près". "au-dessus" n'est ni à côté ni de travers (PO3, PO4).
Aucun texte dans le dessin. `nadia-prof` voit les scènes avant le YAML (PO6).

**Texte alternatif** : il nomme le repère et les objets, sans leur position (PO5).

**Disposition** :

- Portrait : consigne, scène (240 px de haut), catégories, réserve, "Valider". La classe `oeuvre-du-plateau` convient.
- Paysage : scène dans la colonne gauche de 300 px, catégories et réserve à droite, "Valider" en haut à droite.
- La scène entière reste visible pendant qu'on pose un objet (PO6) : scène, catégories et réserve tiennent ensemble
  sous 551 px en paysage (calcul pour 4 objets : 535 px environ ; 5 et 6 objets non calculés).

États et gestes : ceux d'associer, inchangés.

## 4. Support texte ou image sur la carte-question

Le gabarit `choix` rend déjà le support et l'image au-dessus de la question. Proposé :

| | Texte | Image |
|---|---|---|
| Carte | blanche, aligné à gauche, sans justification | sans cadre ajouté, centrée |
| Taille | 24 px, interligne 1,4, retours à la ligne du paquet conservés | 200 px de haut en portrait étroit, 240 px à partir de 700 px (existant) |
| Portrait | support, consigne, question, propositions | idem |
| Paysage | support et question à gauche, propositions à droite | idem |

- Le support reste entier et affiché à tous les essais et à la révélation (M8b). Ni repli, ni zone qui défile dans la
  page : la page entière défile, sans perdre ce qui est choisi ou refusé (M8d).
- Les textes de `FRA-CM1-01` font 45 à 70 mots (LI1) : la question peut passer sous 551 px en paysage.
- Message en anglais : `lang="en"` sur le support (M8f). Les traductions d'AN2 sont sous le texte, dans la même carte,
  hors de la zone `lang="en"`, à 20 px. Le paquet les déclare par `supportAnglais` (`ADR-0016`).
- Aucun mot du support n'est surligné pour désigner la réponse.

## 5. Contrôle d'écran attendu

États de la droite et des images : ceux d'`ADR-0016`. Cas fautifs à livrer avec le code : colonne de moins de 48 px,
repères superposés, bouton à moins de 8 px de la bande, 3 œuvres sur deux colonnes à 640 x 1024 (`P0502`).

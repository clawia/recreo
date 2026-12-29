# Proposition de design du sprint 2 (S2-0 avec P0414 et P0413, S2-2, S2-3)

- **Auteur** : `ines-design`, 2026-12-29
- **Statut** : à juger par `nadia-prof`, avant tout code
- **Départ** : `recreo.css` à `3facd388` et `main` (`static/css/app.css`, `fragments/associer.html`,
  `fragments/memory.html`)
- **Cadre** : `DEC-0005`, `ADR-0006`, `criteres-prealables.md` (D, E, G, M2, M3)
- **Non vérifié** : aucune maquette rendue. Les hauteurs sont calculées à la main. Les textes et images des
  nouveaux paquets ne sont pas écrits (leur liste est dans `backlog.md`, sprint 2).

## 1. Tablette (S2-0)

Couleurs, Andika, cartes, coeurs et en-tête ne changent pas.

| Fenêtre | Jeu à choix, désignation | Saisie | Plateaux |
|---|---|---|---|
| 640 x 1024 | une colonne | une colonne de 480 px | zones empilées |
| 744 x 1133 | deux colonnes | une colonne de 480 px | zones empilées |
| 1024 x 640 | deux colonnes, largeur utile 936 px | une colonne de 480 px | actions à gauche, plateau à droite |

- Les écrans existants gardent leur disposition (bascule à 700 px).
- Les plateaux basculent sur l'orientation (`orientation: landscape`), pas sur la largeur.
- Je dimensionne le paysage pour 552 px de haut et non 640, à cause des barres du navigateur. La marge de 88 px
  est mon choix, sans source.
- En portrait, la place restante reste en bas. Les éléments ne sont pas étirés.

### 1.1 P0414 : consigne et question

| | Aujourd'hui | Proposé |
|---|---|---|
| Consigne | 24 px normal, dans la carte jaune | 24 px normal, **hors de toute carte**, sur le fond crème, précédée d'une icône flèche en SVG |
| Question | 24 px normal, même carte | **28 px gras**, seule dans la carte jaune |
| Question de 12 caractères au plus | 40 px gras | inchangée |

La différence tient à la taille, à la graisse, à la carte et à l'icône, pas à la couleur. En désignation, la
question passe aussi à 28 px gras, sans carte, pour ne pas descendre le dessin. L'ordre reste consigne puis
question.

### 1.2 P0413 : rouleaux

Hauteur de **92 px** au lieu de 84 (A3), identique avant et après la réponse, avec au moins 6 px entre les
lettres et la bordure. `lesPaquetsLusAPropositionsCourtesOntLeursRouleauxCoteACote` attend 84 et change avec.

## 2. Plateau associer (S2-2)

### 2.1 Gestes

**Deux appuis seulement, sans glisser.** G1 est tenu, et un geste manqué ne déplace rien (G2). `main` utilise le
glisser natif : il n'est pas repris.

1. Un appui sur un élément le choisit : bordure encre de 5 px, élément soulevé, mot "Choisi".
2. Un appui sur une case ou une catégorie l'y place.
3. Un appui sur un élément posé le renvoie dans la réserve.

Au clavier, chaque élément et chaque destination est un bouton (Entrée ou Espace). Après une pose, le focus va
à l'élément suivant de la réserve, puis à "Valider". Un appui sur une case occupée renvoie l'ancien élément dans
la réserve.

### 2.2 Disposition

- **Classer** : une carte blanche par catégorie, titre à 24 px gras, éléments posés en étiquettes de 56 px. Deux
  catégories côte à côte, trois en colonnes, quatre en 2 x 2.
- **Relier** : une carte par cible (dessin, nombre ou mot) avec une case en pointillés. Il y a au moins une cible
  de plus que d'éléments (M2b). Pas de trait tracé entre les paires.
- **Portrait** : consigne, plateau, réserve, "Valider".
- **Paysage** : colonne de gauche de 300 px avec consigne, réserve sur deux colonnes et "Valider". Plateau à
  droite, sur 620 px. En relier, les cibles sont sur deux colonnes, libellé à côté de la case.

| Cas le plus chargé | 640 x 1024 | 1024 x 552 |
|---|---|---|
| Relier : 6 éléments, 7 cibles | environ 860 px | environ 400 px |
| Classer : 8 éléments, 4 catégories, réponse juste | tient | tient |
| Classer : les 8 éléments dans une seule catégorie | tient | la page défile, "Valider" reste dans la colonne de gauche |

Limites demandées aux contenus : 20 caractères au plus par élément (28 px sur une ligne), deux lignes au plus par
titre de catégorie, images de 96 px au moins. Pour des images d'oeuvres, **6 éléments au plus** par plateau et
148 px de large : à 8 éléments, je ne les fais pas tenir en paysage.

**Éléments qui sont des phrases** (`cm1-emc-fait-opinion-associer`, `cp-nature-mot-associer`, et
`cm1-hda-epoque-associer` si les oeuvres sont décrites par des mots). La limite de 20 caractères ne tient pas.
Je propose : 6 éléments au plus, 60 caractères au plus, texte à 20 px sur deux lignes, réserve sur une colonne,
deux colonnes égales de 460 px en paysage. La page y défile d'environ 30 px. En portrait, tout tient.

### 2.3 États

| État | Affichage |
|---|---|
| Incomplet | "Valider" inactif, grisé, bordure en pointillés, et "Il reste 2 éléments à placer." |
| Complet | "Valider" vert |
| Après erreur (E8) | les éléments justes restent, verrouillés, icône et "Juste" ; les autres reviennent dans la réserve avec croix et "À replacer" ; indice dans le verdict |
| Trouvé | tous "Juste", verdict, "Continuer" |
| Révélation | chaque élément à sa place ; ceux que l'enfant n'avait pas trouvés portent "Réponse" ; la cible en trop porte "En trop" |

Le verdict est en haut en portrait et en tête de la colonne de gauche en paysage, où il remplace la réserve.
L'écran de fin montre chaque plateau révélé, rangé, sous forme de liste "élément : cible".

## 3. Memory (S2-3)

- Carte cachée : bleu, bordure foncée de 3 px, grande étoile dessinée. Ni texte ni valeur dans le HTML.
- Carte retournée : fond vitre, bordure jaune de 5 px, contenu à 28 px au moins.
- Paire trouvée (M3c) : les deux cartes passent sur fond vert clair, coche et **même numéro de paire**. La
  formule réunie ("6 x 7 = 42") s'écrit dans le bandeau et dans une liste sous la grille en portrait, à gauche en
  paysage.
- Les cartes ne changent jamais de place ni de taille. Le bandeau a une hauteur fixe de 56 px.
- Deux cartes différentes restent visibles jusqu'à l'appui suivant (M3b). Cet appui les cache et retourne la
  carte touchée.
- Après 6 essais sans paire, "Montrer une paire" apparaît dans le bandeau (M3d).
- Pas de coeurs (V8), pas de compteur d'essais, pas d'animation de retournement.

| Cartes | Portrait 640 | Paysage 1024 x 552, liste à gauche (300 px) |
|---|---|---|
| 8, 10, 12 | 3 colonnes, 4 au-delà de 9 | 4 colonnes |
| 14, 16 | 4 colonnes, 148 px | 4 colonnes, 4 rangées de 100 px |

Les 16 cartes prennent 616 px de haut en 640 de large. En paysage, elles font 148 x 100 px et la grille 424 px.

**Demande sur A2** : ne pas appliquer les 500 ms aux cartes du memory. La grille ne bouge pas et un second appui
sur la même carte est sans effet côté serveur. Le délai reste sur "Continuer" et "Montrer une paire".

## 4. Ce que ça demande au code

- Placement avant "Valider" : JavaScript de geste, envoi des couples au serveur, qui juge.
- Memory : chaque retournement passe par le serveur.
- `controle-ecran.js` : minimum de 28 px pour la question, et pour les éléments, cibles et cartes courts.
- Couples à rejouer (R14) : tous, à cause de la consigne.

## 5. Relecture d'ADR-0006

Les trois largeurs me conviennent. Les désaccords sont dans `P0501`.

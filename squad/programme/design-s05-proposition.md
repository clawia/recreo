# Proposition de design du sprint 5 : page d'accueil (S5-1)

- **Auteur** : `ines-design`, 2027-01-01
- **Statut** : à juger par `nadia-prof`, avant tout code
- **Départ** : `recreo.css`, `accueil.html` et `jeu/page.html` à `945a15cc` ; `round-two` (`accueil.html`, `recreo.css`,
  `matieres.yaml`, `static/images/matieres/`)
- **Cadre** : story S5-1, `DEC-0005` (tablette seule), `ADR-0009`
- **Non vérifié** : aucune maquette rendue, les dispositions sont calculées à la main. Les critères de `nadia-prof` pour
  l'accueil ne sont pas encore dans `squad/conformite/criteres-prealables.md`.

Fond crème, Andika, cartes blanches à ombre portée : inchangés. Les jeux ne changent pas.

## 1. Écrans

| Écran | Adresse | Titre | Contenu |
|---|---|---|---|
| Accueil | `/` | recreo | trois boutons |
| Classes | `/classes` | Choisis ta classe | une tuile par classe |
| Matières d'une classe | `/classes/CP` | CP : choisis une matière | tuiles de matière |
| Jeux d'une classe et d'une matière | `/classes/CP/maths` | CP | bandeau, cartes |
| Matières | `/matieres` | Choisis une matière | tuiles de matière |
| Jeux d'une matière | `/matieres/maths` | aucun autre que le bandeau | bandeau, puis "CP", cartes, "CM1", cartes |
| Tous les jeux | `/jeux` | Tous les jeux | un bandeau par matière, cartes avec la classe |

Le bandeau porte le titre de l'écran (`h1`) quand il n'y a pas d'autre titre. Une classe ou une matière sans jeu n'a ni
tuile, ni bandeau, ni intertitre.

## 2. Barre du haut

```
[<- Retour]                              [Tous les jeux]
```

- Sur tous les écrans sauf l'accueil. "Retour" reprend la flèche de "Quitter" (`icones :: retour`), à gauche. "Tous les
  jeux" est à droite. Les deux sont des boutons blancs à bordure grise, 56 px de haut.
- "Retour" mène à l'écran précédent. Il a une adresse fixe par écran (jeux d'une matière d'une classe vers les matières
  de la classe, etc.).
- `/jeux` n'a pas le bouton "Tous les jeux" : c'est son titre. Son "Retour" revient à l'écran d'où l'enfant vient
  (paramètre d'adresse limité aux écrans de choix), et à l'accueil sinon, par exemple après une partie.
- La barre défile avec la page. Aucun élément collé en haut : le bandeau `sticky` de `round-two` n'est pas repris.

## 3. Accueil

```
                 recreo
      [        Par classe        ]
      [        Par matière       ]
      [       Tous les jeux      ]
```

Trois boutons pleine largeur, 480 px au plus, centrés, 96 px de haut, texte 28 px, écart 16 px. Les deux premiers sont
blancs, "Tous les jeux" aussi : les trois entrées ont le même rang. Pas de pictogramme.

## 4. Tuiles

- **Classe** : tuile blanche, "CP" ou "CM1" à 40 px, 120 px de haut au moins.
- **Matière** : reprise de `round-two`. Pictogramme de 56 px au-dessus du mot (24 px, gras), fond et bordure de 3 px à la
  teinte de la matière, coins de 18 px, ombre, 120 px de haut au moins.
- Grille : 2 colonnes sous 700 px, 4 à partir de 700 px. Toute la tuile est le lien.
- Aucun mot n'est coupé. "Histoire-géographie" ne se coupe pas à son trait d'union (`white-space: nowrap` sur ce libellé).

## 5. Bandeau et cartes de jeu

**Bandeau** : pictogramme de 36 px et nom de la matière (24 px, gras) sur sa teinte, liseret de 8 px à gauche. Sans
ombre ni coins arrondis : il ne se touche pas.

**Carte** : un bouton blanc, ombre portée, bordure de 3 px à la teinte de contour de la matière, titre à 24 px, 80 px de
haut au moins, toute la carte touchable. Grille de 1 colonne sous 700 px, 3 à partir de 700 px ; les cartes d'une rangée
ont la même hauteur.

**Classe sur "Tous les jeux"** : une pastille écrite "CP" ou "CM1" (20 px, gras, bordure grise, fond blanc) sous le
titre. La classe est dite par le mot, jamais par la couleur. Sous un bandeau, les cartes vont de CP à CM1, puis dans
l'ordre du catalogue. Les autres écrans n'ont pas la pastille : la classe y est déjà écrite en titre ou en intertitre.

```
[livre] Français
+----------------+  +----------------+  +----------------+
| Le bon son     |  | Les syllabes   |  | Le bon verbe   |
|     [CP]       |  |     [CP]       |  |     [CM1]      |
+----------------+  +----------------+  +----------------+
```

## 6. Teintes et données

Les libellés, leur ordre et les pictogrammes sont ceux de `matieres.yaml` de `round-two`. Les 11 pictogrammes sont
repris tels quels. Les teintes ne restent pas dans les données : elles vont dans `:root` de `recreo.css`, et une classe
par matière (`matiere--maths`) les pose sur la tuile, le bandeau et les cartes.

| Matière | Clé | `--fond-<clé>` | `--contour-<clé>` | encre / fond | contour / blanc | contour / crème |
|---|---|---|---|---|---|---|
| Français | `francais` | `#cfe3f6` | `#2f6c9f` | 10,26 | 5,58 | 5,23 |
| Maths | `maths` | `#f4e3a1` | `#7d6208` | 10,50 | 5,80 | 5,44 |
| Questionner le monde | `questionner-le-monde` | `#d4ecc0` | `#4a7a1c` | 10,64 | 5,13 | 4,81 |
| Sciences | `sciences` | `#bfe8e4` | `#1f7770` | 10,20 | 5,34 | 5,01 |
| Histoire-géographie | `histoire-geographie` | `#e8d6bf` | `#7a5230` | 9,51 | 6,82 | 6,40 |
| Vivre ensemble | `vivre-ensemble` | `#f6cde0` | `#a03a6b` | 9,46 | 6,34 | 5,95 |
| Anglais | `anglais` | `#f8d3c2` | `#a5472a` | 9,69 | 5,94 | 5,57 |
| Arts plastiques | `arts-plastiques` | `#e2d4f3` | `#6e4ba3` | 9,60 | 6,57 | 6,16 |
| Musique | `musique` | `#d2d6f6` | `#4a50a8` | 9,44 | 6,99 | 6,56 |
| Histoire des arts | `histoire-des-arts` | `#f0baf3` | `#85188b` | 8,37 | 8,40 | 7,88 |
| Sport | `sport` | `#fbdcb4` | `#a35a0b` | 10,28 | 5,22 | 4,89 |

Seuils de `ContrasteTest` : 4,5 pour le texte, 3 pour un repère. Les 11 fonds entrent dans `FONDS`, les 11 contours dans
`REPERES`. Un test échoue aussi si une matière déclarée n'a pas sa classe dans `recreo.css`.

## 7. Questions pour `nadia-prof`

- **Q1 Titres en double** (`P1163`) : six paires de jeux ont le même titre dans la même classe et la même matière, par
  exemple "Les syllabes" au CP (choix et associer). Leurs cartes sont identiques. Je propose une seconde ligne de 20 px
  sur ces seules cartes : "Choisir", "Relier" ou "Ranger". L'autre voie est de changer un des deux titres.
- **Q2 Accueil** : trois boutons sans pictogramme suffisent-ils, l'adulte étant là au CP ?

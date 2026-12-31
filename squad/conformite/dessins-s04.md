# Dessins du sprint 4 : FRA-CP-05 et QLM-CP-10

- **Juge** : `nadia-prof`, 2026-12-31, avant l'écriture du YAML (A7, PO6)
- **Objet** : 26 images `lecture-*.svg` et 4 scènes `position-*.svg`, commit `17a8892c`
- **Critères** : `criteres-prealables.md`, section 10 (A3, A5 à A9, PO1 à PO7)
- **Verdict** : 3 dessins **REFUSES**, 5 **VALIDES SOUS RESERVE**, 22 **VALIDES**
- **Base** : planche de `marc-dev` à 170 px, puis rendu des SVG sous Chromium, dont 8 à 148 px, et lecture du code.
  Aucun enfant n'a nommé ces images : les noms possibles sont mon jugement.

## Refusés

| Dessin | Motif | À faire |
|---|---|---|
| `lecture-z` sandale | A3 : les brides ne se rattachent ni à un pied ni à la semelle. Rien ne dit "chaussure" | Prendre l'image de rechange, **savon** : un pain de savon rose aux coins arrondis, vu de trois quarts, avec de la mousse dessus et trois bulles. Aucun mot gravé (A7). A2 et A5 restent tenus : "savon" et "sapin" commencent par "sa", comme "salade" |
| `lecture-y` bouchon | A3 : se dit aussi "boîte", "pot" ou "rouleau" | Un bouchon de liège brun clair, avec quelques points, à moitié enfoncé dans un goulot. Le goulot est coupé par le bas du cadre et reste sans couleur : on ne voit pas de bouteille entière |
| `position-b` devant, derrière | PO4 : le tronc de l'arbre dépasse à droite du mur, coupé net au-dessus du sol. La voiture a ses roues au niveau du bas du mur : elle est à côté autant que derrière | Arbre : `translate(150 0) scale(1.14)`. Voiture : `translate(8 75)`. Avant l'arbre, une ligne de sol `M2 160 H298`. Le reste ne change pas |

`position-b` : j'ai rendu la scène avec ces valeurs, elle est acceptée d'avance. Je dois revoir savon et bouchon avant le
YAML.

## Sous réserve

Chaque correction se fait avant le YAML. Avec les valeurs données, il n'y a pas de nouveau passage.

| Dessin | Réserve | Correction |
|---|---|---|
| `lecture-s` râteau | Le manche ne touche pas la tête : l'outil paraît cassé | Bas du manche : `L45.5 72 L36.5 68` à la place de `L48 66 L39 62` |
| `lecture-k` pantalon | A3 : bleu, avec un bouton et des poches, il se dit aussi "jean" | Remplissage `#8cc63f` à la place de `#6bb3e0` |
| `lecture-f` radis | A3 : tout rouge, il se dit aussi "betterave" | Le bas de la racine, sur un quart de sa hauteur environ, et sa pointe en blanc |
| `position-c` près, loin | La ligne de sol traverse les roues du vélo, et le seau flotte au-dessus de la sienne. Les deux perches croisées font un tipi | Lignes de sol : `M224 105 H298 M224 205 H298`. Retirer le tracé `M100 92 L92 80 M100 92 L108 80` |
| `position-d` au-dessus, au-dessous | PO4 : le cartable couvre un pied de la table, il est donc devant | Chat : `translate(66 157)`. Ballon : `translate(129 171)`. Cartable : `translate(168 158)` |

J'ai rendu ces corrections, sauf celle du radis. Elles conviennent.

## Validés

| Dessin | Constat |
|---|---|
| `lecture-e` cabane | En planches, dans un arbre, avec une échelle : pas "maison" |
| `lecture-b` salade | Acceptée. Feuilles ouvertes, bord frisé, cœur clair : un chou est une boule fermée. Aucune des deux autres images de la question n'est un légume |
| `lecture-r` poule | Avec son œuf : pas "coq" |
| `lecture-u` mouche | Grise, gros yeux, sans rayures, six pattes, deux ailes : pas "abeille" |
| `lecture-n` château | Avec des tours |
| `lecture-o` poupée | Bras et jambes sans mains ni pieds, yeux en boutons : une poupée, pas une fille |
| `lecture-q` coquillage | Coquille en éventail, reconnue |
| `lecture-p` carotte, `lecture-x` loupe, `lecture-i` cochon | Un seul nom |
| `lecture-l` banane, `lecture-v` canard, `lecture-j` sapin, `lecture-a` botte | Un seul nom |
| `lecture-g` panda, `lecture-t` ballon, `lecture-h` louche, `lecture-d` mouton | Un seul nom |
| `lecture-m` bouche, `lecture-w` gâteau, `lecture-c` chapeau | Un seul nom |
| `position-a` gauche, droite | Arbre sans face ni dos (PO3), 2 objets à gauche et 3 à droite, aucun ne touche l'arbre |

Aucun des 30 fichiers ne contient de texte (`<text>`), et je ne vois aucune lettre dessinée (A7). Dans `position-c`, les
objets "loin" sont à 95 unités au moins du bord de la tente, les objets "près" à 13 au plus : PO4 demande trois fois.

## Pas encore jugé

- A6, A8, A9, PO2, PO5, PO7, U9, U10 et les textes alternatifs : ils se jugent sur le YAML et l'écran.
- LI1 à LI6 portent sur les textes de `FRA-CM1-01`. Aucun dessin de ce lot ne les concerne.

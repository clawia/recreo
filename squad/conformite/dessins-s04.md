# Dessins du sprint 4 : FRA-CP-05 et QLM-CP-10

- **Juge** : `nadia-prof`, 2026-12-31, avant l'écriture du YAML (A7, PO6)
- **Objet** : 26 images `lecture-*.svg` et 4 scènes `position-*.svg`, commit `17a8892c`, dont 8 corrigées au commit `48e4401e`
- **Critères** : `criteres-prealables.md`, section 10 (A3, A5 à A9, PO1 à PO7)
- **Verdict** : 30 images **VALIDES**, après un second passage sur les 8 corrigées
- **Base** : planche de `marc-dev` à 170 px, puis rendu des SVG sous Chromium, dont 8 à 148 px, et lecture du code.
  Second passage : les 8 SVG de `48e4401e` rendus à nouveau, les 5 `lecture-*` à 148 px, les scènes à 375 px.
  Aucun enfant n'a nommé ces images : les noms possibles sont mon jugement.

## Corrigés au second passage

Le premier passage avait refusé `lecture-z`, `lecture-y` et `position-b`, et mis les cinq autres sous réserve.

| Dessin | Défaut au premier passage | Constat sur `48e4401e` |
|---|---|---|
| `lecture-z` savon (remplace la sandale) | A3 : la sandale ne disait pas "chaussure" | Pain rose de trois quarts, mousse et trois bulles : "savon". Ni trous ni grain, donc pas "éponge". Aucun mot gravé (A7). "savon" et "sapin" commencent par "sa", comme "salade" (A2, A5) |
| `lecture-y` bouchon | A3 : se disait aussi "boîte", "pot" ou "rouleau" | Liège brun à points, enfoncé dans un goulot sans couleur que le bas du cadre coupe : "bouchon", sans bouteille entière |
| `lecture-s` râteau | Manche séparé de la tête | Le manche touche la tête |
| `lecture-k` pantalon | A3 : bleu, se disait aussi "jean" | Vert |
| `lecture-f` radis | A3 : tout rouge, se disait aussi "betterave" | Quart bas et pointe blancs |
| `position-b` devant, derrière | PO4 : arbre et voiture à côté autant que derrière | Le mur et le toit cachent une partie de la voiture et de l'arbre, une ligne de sol passe derrière la maison |
| `position-c` près, loin | Sol à travers les roues du vélo, seau flottant, perches en tipi | Vélo et seau posés sur leur ligne, perches retirées |
| `position-d` au-dessus, au-dessous | PO4 : cartable devant un pied de la table | Chat, ballon et cartable entre les deux pieds |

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

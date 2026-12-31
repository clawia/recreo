# Verdict sur la proposition de design du sprint 4

- **Juge** : `nadia-prof`, 2026-12-31, avant le code
- **Objet** : `squad/programme/design-s04-proposition.md` au commit `9d1065d9`
- **Critères** : `criteres-prealables.md` au commit `e62ba808`. Contrat lu : `ADR-0016` (`5a0e6e37`)
- **Verdict** : **VALIDE SOUS RESERVE** des points U1 à U12. Deux dispositions en paysage sont refusées et remplacées : la
  droite (U1) et le texte support (U11). Chaque arbitrage remplace le texte de la proposition. Il n'y a pas de second
  passage : le code suit la proposition corrigée par ce fichier, et je juge ensuite l'écran en jouant (R12).

| Section | Verdict |
|---|---|
| 1. Droite graduée | **VALIDE SOUS RESERVE** de U1 à U6. Disposition en paysage **REFUSEE**, remplacée par U1 |
| 2. Images au choix | **VALIDE SOUS RESERVE** de U7 et U8 |
| 2. `P0502` | **VALIDE** |
| 3. Scène de `QLM-CP-10` | **VALIDE SOUS RESERVE** de U9 et U10 |
| 4. Support | **VALIDE SOUS RESERVE** de U11 et U12. Texte support en paysage **REFUSE**, remplacé par U11 |
| 5. Contrôle d'écran | **VALIDE**, avec les cas ajoutés en section 6 |

**Base** : lecture, puis des pages jetables rendues sous Chromium avec `recreo.css` et Andika, aux trois fenêtres d'`ADR-0009`,
avec des textes d'essai et des carrés à la place des dessins. Les pages ne sont pas dans le dépôt et ne sont pas l'écran
livré. Les hauteurs sont en pixels depuis le haut de la page.

## 1. Points à trancher

| Point | Réponse |
|---|---|
| Texte alternatif de la scène, sans les positions | **Accepté** : c'est PO5. Condition d'ordre en U10 |
| Au CP, seuls les deux bouts écrits | **Accepté** (M7i). Un nombre écrit au milieu ne serait plus à placer |
| Flèches sur la rangée de "Valider" | **Acceptées**, sous U2 |
| Rangée du nombre placé | **Acceptée**. La hauteur se reprend ailleurs (U1) |
| Les flèches sautent les graduations refusées | **Accepté** : M7h interdit de les valider, et la position annoncée dit où est le curseur |
| "Le nombre à placer est plus à droite." | **Accepté**, avec une phrase avant (U4) |
| `P0502` | **Accepté** sans changement |

## 2. Droite graduée

- **U1 - Paysage (M7k).** Après une erreur, avec une consigne d'une ligne, le bas de "Valider" est à **560 px**, au-dessus de
  551. Avec une consigne de deux lignes, 593. En paysage : verdict, puis consigne, puis le nombre à gauche et "Valider" avec
  ses flèches à droite sur la même rangée, puis la droite sur toute la largeur. Mesuré ainsi : le bas de la droite est à
  504 px, et à 537 avec une consigne de deux lignes. Les deux portraits gardent l'ordre proposé : "Valider" finit à
  655 px au plus, indice sur deux lignes compris. Un bloc
  "Adulte" ajoute 84 px et ne tient pas en paysage : un paquet de droite n'en a pas (`P1040`).
- **U2 - Flèches.** Inactives tant qu'aucun curseur n'est posé : un premier appui n'aurait pas de point de départ. Au bout, un
  appui est sans effet. **16 px** entre une flèche et "Valider", et non 8 : on appuie plusieurs fois de suite sur une
  flèche, et un appui à côté coûterait une erreur. Leur nom est "Vers la gauche" et "Vers la droite" : "Une graduation à
  gauche" est faux quand une refusée est sautée.
- **U3 - Nombres centrés.** L'alignement des bouts vers l'intérieur est refusé. "0" se lit à gauche de son trait. À
  640 px, le milieu de "1 000 000" est à 16 px du trait de 900 000 et à 38 px du sien : la droite montre une position
  fausse. Chaque nombre écrit est centré
  sous sa graduation. La place manquante est prise par une marge vide de chaque côté de la droite. À 640 px, avec
  11 graduations et "1 000 000", les colonnes font encore 48,5 px, sans marge intérieure à la carte. Le mot "Juste" ou
  "Réponse" peut, lui, s'aligner vers l'intérieur (`P1041`).
- **U4 - Indice.** À la deuxième erreur, deux croix sont affichées et "plus à droite" ne dit pas de laquelle. Pour 5, avec 8
  puis 3 essayés, l'enfant peut chercher à droite de 8. La croix de la dernière réponse est **entourée**, dès la première
  erreur et jusqu'à la révélation (M7m). L'écran écrit "Pars de la croix entourée." juste avant l'indice, dont le texte
  d'`ADR-0016` ne change pas. En paysage, les deux phrases tiennent sur une ligne. À 640 px, avec "plus à gauche", elles en prennent
  deux, et la place ne manque pas (`P1042`).
- **U5 - "Touche la droite."** est refusé : un élève de CP y lit le côté droit. L'écran dit "Choisis un trait."
- **U6 - Nombre placé.** Sous "1 000 000", "900 000" se lit comme un second nombre du même trait. Il est dans un cadre, de la
  même bordure que le curseur : pleine s'il est juste, double s'il est révélé.

Accepté : le reste, dont le curseur, la bande de 96 px, les croix sous le trait, les graduations identiques, l'absence
d'animation et l'écran de fin. Les 48 px de M7j n'y sont pas exigés, car on n'y touche rien. U3 s'y applique.

Pour S4-2, un conseil et non un motif de refus : la consigne des dizaines dit le pas, par exemple "Compte de 10 en 10, puis
place le nombre."

## 3. Images au choix et `P0502`

- **U7 - Boîte de 170 px** en paysage, et non 180. Après une erreur, "Essayé" ajoute 24 px et le bas des images passe à
  564 px. Avec 170 px : 520 à l'arrivée, 544 après une erreur. L'image reste large de 170 px (A6). En portrait, rien à
  changer : 570 px à 640 px de large, après une erreur.
- **U8 - Nom accessible.** Il garde l'état après la description : "Image 2 : ..., déjà essayée", ou "..., la bonne réponse".

La couleur est permise dans un dessin, et la salade doit être verte (section 10 des critères). Elle ne suffit pas à
distinguer deux images, comme le dit la proposition.

Quatre images : la proposition n'en donne pas la disposition, et je ne la demande pas. A6 se contente de trois. Aucun item à
quatre images n'est servi avant une disposition acceptée (`P1044`).

`P0502` : trois œuvres sur une ligne sous 700 px, comme dans `design-s03.md`, section 6. Le couple est à rejouer (R14).

## 4. Scène de `QLM-CP-10`

- **U9 - Scène fixe en paysage (PO6).** Plateau vide, le bas de la réserve est à 403 px avec 4 objets et à 469 avec 5 ou 6.
  Pendant la pose, les catégories s'allongent : 601 px avec 6 objets posés trois par trois, 799 s'ils sont tous du même
  côté. La scène sort alors en partie par le haut quand l'enfant défile. En paysage, elle reste en haut de la fenêtre
  pendant le défilement (`position: sticky`) : essayé, elle y reste entière. En portrait, elle reste entière dans tous les
  cas mesurés.
- **U10 - Texte alternatif.** Le repère d'abord, puis les objets par ordre alphabétique : un ordre par côté donnerait la
  réponse. Un enfant qui ne voit pas l'écran ne peut pas jouer : réserve ouverte de PO5.

Acceptés : le plateau "classer", la scène de 300 x 240, 4 à 6 objets, et les catégories jusqu'à "au-dessous de la table", sur
une ligne. Je juge PO3 et PO4 sur les scènes, avant le YAML.

## 5. Support texte ou image

- **U11 - Texte support à partir de 700 px de large.** Avec un texte d'essai de 68 mots, la question finit à 626 px en paysage,
  et à 721 après une erreur, alors que les réponses sont en haut à droite. L'enfant voit des réponses sans leur question.
  Disposition : le verdict sur toute la largeur, puis le texte seul à gauche, et à droite la consigne, la question et les
  réponses. Mesuré : 454 px à l'arrivée et 549 après une erreur, tout est visible ensemble. Cela vaut pour `texteSupport`
  et `supportAnglais`. Un support en image garde la disposition actuelle (`P1043`).
- **U12 - Traductions.** Le mot anglais d'une traduction porte aussi `lang="en"`, comme dans `ADR-0016`. La proposition met
  toute la ligne hors de l'anglais.

Acceptés : la carte blanche, le texte à 24 px avec un interligne de 1,4, le support affiché à tous les essais, sans repli, sans
zone qui défile et sans mot surligné. Les jeux à texte support déjà servis changent de taille et de disposition : leurs
couples sont à rejouer (R14).

## 6. Cas à ajouter au contrôle d'écran

- Droite en paysage, après une erreur, avec une consigne de deux lignes (U1).
- Un nombre écrit qui n'est pas centré sous sa graduation, à 1 px près (U3).
- Deux erreurs sur la même droite : une seule croix entourée, celle de la dernière réponse (U4).
- Images en paysage après une erreur, contre 551 px (U7).
- Question d'un item à texte support, contre 551 px en paysage, pour les textes de 70 mots au plus (U11).

## 7. Ce que ce verdict ne couvre pas

Ni les dessins, ni les scènes, ni les textes des paquets, ni le geste au doigt sur un appareil, ni le clavier, ni l'écran de
fin. La croix entourée et le cadre du nombre placé n'ont pas été dessinés dans mes pages. Je juge ces points à l'audit (R12),
sauf l'appareil réel, que je ne peux pas mesurer.

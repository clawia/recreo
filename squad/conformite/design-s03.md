# Verdict sur la proposition de design du sprint 3

- **Juge** : `nadia-prof`, 2026-12-30, avant le code
- **Objet** : `squad/programme/design-s03-proposition.md` au commit `282b2a4e`
- **Critères** : `criteres-prealables.md` au commit `c6b4cb5f`. Contrat lu : `ADR-0011` (`bd690c08`)
- **Verdict** : **VALIDE SOUS RESERVE** des points T1 à T14. Un refus : l'écran de dénombrement (T11), remplacé par
  T12 à T14. Chaque arbitrage remplace le texte de la proposition. Il n'y a pas de second passage : le code suit la
  proposition corrigée par ce fichier, et je juge ensuite l'écran en jouant (R12).

**Base** : lecture, puis des pages jetables rendues sous Chromium avec `recreo.css` et Andika, aux trois fenêtres. Pour
le texte à trou : les 151 items des 7 paquets, à l'arrivée et après une erreur. Pour `P0502` : les 6 items du paquet,
en 640 x 1024. Pour le reste : des textes d'essai, à l'arrivée. Les pages ne sont pas dans le dépôt et ne sont pas
l'écran livré.

## 1. Réponses à la section 7

| N° | Réponse |
|---|---|
| Q1 | **Oui**, sous T1 et T2 |
| Q2 | **Oui pour un seul appui par objet** : G1 ne vise que M2, M4 et M5. **Non pour la boîte** comme destination (T11) |
| Q3 | **Non** : dix cases à remplir comptent jusqu'à dix à la place de l'enfant (M11c, M11d) |
| Q4 | **Oui pour la condition** (M11g), **non pour le bouton** (T14) |
| Q5 | **Oui** (section 6) |

## 2. Commun aux plateaux

- **T1 - Glisser.** Il s'ajoute aux deux appuis, qui suffisent toujours. Un élément lâché sur une place acquise, ou déjà
  refusée pour lui (G6), revient d'où il vient, sans erreur. Sur un plateau qui a un élément de plus de 20 caractères,
  défiler est admis, donc pas de glisser : le doigt posé sur un élément doit pouvoir faire défiler.
- **T2 - Échange.** Si la place de départ est déjà refusée pour l'élément délogé, il va dans la réserve. Sans élément
  choisi, un appui sur un élément posé le reprend (B8).
- **T3 - Éléments en trop.** "Des tuiles resteront." est refusé : M4e demande le nombre. L'écran dit "Il restera 1 tuile."
  ou "Il restera 2 tuiles.", et "Il restera 1 étiquette." pour une phrase.
- **T4 - Marques étroites.** À 20 px, "À replacer" mesure 96 px, "Réponse" 78 et "Juste" 49. À 640 px, une place mesure
  96 px en Rang et 70 px dans un mot de 8 tuiles. Donc :
  - dans une place du puzzle : l'icône et la bordure, sans mot. Le mot est dans le nom accessible, et le verdict porte
    la légende : la coche avec "Juste", la bordure double avec "Réponse" ;
  - dans une place en Rang : le mot sous le nombre, sans icône ;
  - dans la réserve du puzzle : "Choisi" ou "À replacer" sous la tuile, sans icône. La bordure est la forme (D7).

  La taille d'une place ou d'une tuile ne change dans aucun état.

Acceptés : fond, cartes, cœurs, verdict en haut, "Valider" inactif avec le nombre de places à remplir, seuil de 8 px,
réserve qui garde les places vides.

## 3. Glisser-déposer

- **T5 - Colonne en paysage.** Avec 6 éléments et des rangées de 52 px, le bas mesuré est **554 px** et non 538 : au-dessus
  de 551 (G8). Rangées de **48 px**, 8 px d'écart : 530 px, avec une consigne de deux lignes. En portrait, les rangées de
  52 px conviennent : 852 px sur 1024.
- **T6 - Marque en colonne.** À côté du texte dans les places, et partout en paysage. Dans la réserve en portrait, sur deux
  colonnes de 304 px, 20 caractères larges (298 px, B4) ne laissent pas la place : la marque va sous le texte, comme à
  associer.
- **T7 - Phrase en paysage.** La proposition ne la décrit pas. Consigne et "Valider" en haut (B4), places, puis réserve,
  empilées sur 936 px. Mesuré avec 7 étiquettes dont "Malheureusement" : 534 px. Un mot de plus de 15 lettres ne va pas
  dans une phrase.

Acceptés : la forme Rang (386 px en paysage), les bouts écrits avec leur flèche, les places sans numéro visible, le nom
"Place 2 sur 5", aucune date sur un fait. Pour des étapes, les bouts sont "au début" et "à la fin" (M5i).

## 4. Puzzle

- **T8 - Nombre de tuiles.** "10 tuiles justes au plus" est refusé. M4e s'applique : au CM1, 3 à 8 places et 1 ou 2 tuiles
  en trop ; au CP, 2 à 5 tuiles, celle en trop comprise.
- **T9 - Mot entier.** Il s'écrit d'un seul tenant à la révélation **et à la confirmation** (M4j). Réponse au point ouvert
  d'`ADR-0011` : le verdict montre le mot seul, sans clé de plus au schéma. Pour un nom, l'explication est obligatoire et
  l'écrit avec son article, par exemple "le champ". Je le vérifie à la lecture du paquet.

Acceptés : l'énoncé dans la carte jaune, les places sur une ligne, l'énoncé à gauche en paysage. Mesuré avec 8 places,
10 tuiles et une définition de 119 caractères : 437 px en paysage, 586 en portrait étroit. Avec une image : 371 et 622 px.
Le bloc "Adulte" n'est pas mesuré.

## 5. Texte à trou

- **T10 - Quatre propositions.** À 640 px, sur une ligne, "amusantes" (140 px) touche presque la bordure de son bouton
  (`cm1-accords-groupe-nominal`, item 23). Sous 700 px de large, quatre propositions vont sur **deux lignes de deux**.
  Deux ou trois restent sur une ligne.

Le reste est accepté. M6h est tenu : après une erreur, avec l'indice, le bas des propositions est à 504 px au plus en
portrait étroit (T10 appliqué), et à 413 px dans les deux autres fenêtres.

## 6. `P0502`

**Accepté** : trois œuvres sur une ligne sous 700 px. J'ai regardé les 6 items à 186 px de large. Les traits du pinceau, la
pluie et la fenêtre à gauche se voient encore. Les images finissent à 713 px au plus à l'arrivée.
`oeuvre-averse-sur-le-pont` fait 271 px de haut, et non 254 au plus. `oeuvre-femme-au-luth` reste trop sombre : c'est
`P0415`. Le couple est à rejouer une fois le code livré (R14).

## 7. Dénombrer

- **T11 - Refusés** : la boîte de dix, le passage des objets dans la boîte, le bouton actif seulement à dix objets, les 84
  objets et le glisser. Un bouton qui s'allume à dix dit à l'enfant qu'il a fini de compter.
- **T12 - Marquer et grouper.** Un appui marque l'objet sur place par une forme, un second le démarque. "Faire un paquet"
  est **toujours actif**. Sans dix objets marqués, les marques restent et l'écran dit "Un paquet a dix objets. Recompte
  ceux que tu as marqués." Avec dix, le bloc de 72 x 48 px montre ses dix objets, et leurs places restent vides, en
  pointillés. Un appui sur un paquet le défait : ses objets reviennent à leur place, **encore marqués**, pour qu'un appui
  par erreur ne coûte pas dix appuis.
- **T13 - Disposition.** 79 objets au plus (M11a). 11 colonnes à 640 px, 12 aux deux autres fenêtres : M11e est tenu. La
  zone des paquets a toujours la hauteur de 7 paquets, sans emplacement dessiné : rien ne bouge, et rien n'annonce le
  nombre de dizaines. Mesuré avec 79 objets, 7 paquets et les trois nombres : 794 px sur 1024, 711 sur 1133, 492 sur 551.
  M11k tient donc sans réduire la collection. Aucun nom accessible ne numérote ni ne compte les paquets.
- **T14 - Répondre.** Pas de bouton "J'ai fini de compter". Les trois nombres sont affichés dès l'arrivée, inactifs, avec
  "Finis tes paquets de dix avant de répondre." Ils deviennent actifs selon M11g.

## 8. Pour `theo-archi`

- `ADR-0011` porte déjà les bornes de T8 et l'élément en trop d'une phrase. T9 ne demande pas de clé.
- T1 et T2 s'ajoutent dans la page, sans changer la réponse ni le serveur.
- T12 à T14 sont l'entrée de la décision à écrire pour S3-6.

## 9. Ce que ce verdict ne couvre pas

Ni les textes des paquets, ni le geste de glisser sur un appareil, ni le clavier, ni l'écran de fin, ni les plateaux après
une erreur ou à la révélation. La durée du marquage de 79 objets par un enfant reste une réserve ouverte (M11). Je juge
ces points à l'audit (R12), sauf l'appareil réel et la durée, que je ne peux pas mesurer.

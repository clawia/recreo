# Proposition de design du sprint 1 (S1-1 à S1-3, S1-6, S1-7)

- **Auteur** : `ines-design`, 2026-12-28
- **Statut** : acceptée avec huit arbitrages, qui remplacent le texte ci-dessous :
  [`design-s01.md`](../conformite/design-s01.md)
- **Départ** : `main:adapters/adapter-web/src/main/resources/static/css/app.css` et ses gabarits
- **Critères** : `squad/conformite/criteres-prealables.md` (V, E, D, M1, M8, M9, M10) et `ADR-0002`
- **Non vérifié** : aucune maquette n'est rendue. Les hauteurs sont calculées à la main. Seules les largeurs
  de texte et la police ont été mesurées (section 2).

## 1. Ce qui vient de `main` et ce qui change

| Gardé | Changé | Motif |
|---|---|---|
| Fond crème, cartes blanches arrondies, ombre `0 6px 0`, gros boutons | Texte encre sur les couleurs, bordure foncée de 3 px | D1 |
| Carte-question jaune, carter jaune-orange des rouleaux, rouleaux à vitre crème | Rouleaux = les propositions elles-mêmes ; ni titre, ni levier, ni "jackpot" | M1a à M1d, D11 |
| Cœurs, étoile à la fin, apparition brève des boutons | Cœurs et icônes en SVG, plus d'emoji ; ni score ni "Manche" | D2, D10, E9, E10 |
| Flèche de retour en haut à gauche | Dans l'en-tête, plus en position fixe | D5 |
| Comic Sans | Andika, servie par l'application | D2 |

Dans `main`, les rouleaux montrent des morceaux de la question et les réponses sont des boutons en dessous.
Le schéma de `round-two` donne un énoncé en une chaîne : il n'y a pas de morceaux à mettre sur les
rouleaux. Chaque rouleau porte donc une proposition et se touche. La hauteur gagnée sert D6.

## 2. Police

**Andika 7.000** (SIL Global), graisses 400 et 700.

- **Licence, lue dans `OFL.txt` de l'archive de la version** : SIL Open Font License 1.1, "Copyright (c)
  2004-2025 SIL Global", noms réservés "Andika" et "SIL". La redistribution avec un logiciel est permise si
  la notice et la licence accompagnent la police.
- **Source** : `https://github.com/silnrsi/font-andika/releases/download/v7.000/Andika-7.000.zip`
- **Fichiers servis**, sans modification ni sous-ensemble (un fichier modifié ne peut pas garder le nom),
  dans `adapters/adapter-web/src/main/resources/static/fonts/andika/` avec `OFL.txt` :

| Fichier (`web/` dans l'archive) | Octets | SHA-256 |
|---|---:|---|
| `Andika-Regular.woff2` | 295 740 | `bd46cba17fb1ee30023f88376810cee1787c918d34933e0d761485375e2c1bcb` |
| `Andika-Bold.woff2` | 299 540 | `d42a45070e8e85ed4122a56c826fd3e894ba5ea205fcda6c6bcd000efabff208` |

- **Glyphes** : la table `cmap` du Regular contient tous les caractères des 136 paquets CP et CM1 à
  `69d13a14`, plus "Œ".
- **D2** : rendu sous Chromium, "I" a des empattements, "l" une queue, "1" un drapeau et un pied. "O" est plus
  large que "0" (713 contre 586 pour 1 000). O et 0 ne diffèrent que par la forme et la largeur.
- `font-display: block`, préchargement des deux fichiers. Repli `system-ui, sans-serif`. Aucun appel à un
  serveur tiers.

## 3. Couleurs

Variables CSS de `recreo.css`, seules couleurs autorisées. L'encre `#2b2d42` porte tout le texte.

| Fond | Valeur | Emploi | Contraste de l'encre |
|---|---|---|---:|
| `--creme` | `#fff7e6` | page | 12,65 |
| `--carte` | `#ffffff` | cartes, champ, zones | 13,49 |
| `--corail` | `#ff6b6b` | propositions de la carte-question | 4,86 |
| `--vitre` | `#fffdf5` | rouleaux | 13,25 |
| `--designe` | `#ffe066` | mot désigné | 10,35 |
| `--bleu` | `#4dabf7` | boutons secondaires (Rejouer, Les jeux, Voir le mot) | 5,45 |
| `--vert` | `#51cf66` | Continuer, Valider | 6,72 |
| `--orange` | `#ff922b` | bas du carter | 6,04 |
| `--jaune` | `#ffd43b` | haut du carter | 9,46 |
| `--paille` | `#fff3bf` | carte-question | 12,09 |
| `--juste-fond` | `#ebfbee` | verdict juste | 12,57 |
| `--faux-fond` | `#fff0db` | verdict faux | 12,04 |
| `--revele-fond` | `#e7f5ff` | révélation | 12,14 |
| `--essaye-fond` | `#eceef4` | proposition essayée | 11,63 |

| Bordure ou icône | Valeur | Emploi | Sur blanc | Sur crème |
|---|---|---|---:|---:|
| `--rouge-fonce` | `#c92a4b` | bord corail, cœurs | 5,36 | 5,03 |
| `--bleu-fonce` | `#1c6fb8` | bord bleu, bord de révélation | 5,23 | 4,91 |
| `--vert-fonce` | `#1b7a32` | bord vert, bord et coche "juste" | 5,42 | 5,08 |
| `--orange-fonce` | `#a85400` | bord et croix "faux" | 5,34 | 5,01 |
| `--gris` | `#6b6f85` | tirets d'une proposition essayée | 4,96 | 4,65 |

Le blanc n'est jamais une couleur de texte. Focus : contour encre de 4 px, décalé de 3 px (D8). Aucune
opacité ne sert à désactiver un élément. Le test de D1 calcule chaque couple de ces tableaux.

Les dessins repris (figures, horloges, monnaie, plan, frise, œuvres) gardent leurs fichiers et s'affichent
sur `--carte`.

## 4. Gabarit commun

Un gabarit `jeu.html`, un fragment par mécanique, une feuille `recreo.css`. Marge de page 12 px, largeur
utile 336 px à 360 px. Écart de 8 px entre blocs et entre cibles.

**Tailles** : texte lu 20 px ; consigne et question 24 px ; énoncé de 12 caractères au plus 40 px ;
proposition de 12 caractères au plus et saisie 28 px ; plus longue 20 px. Interligne 1,35. Texte aligné à
gauche dans les phrases, centré pour les éléments isolés. `hyphens: manual`, aucun mot coupé ; le mot le plus
large des énoncés et propositions mesure 268 px à 24 px gras, sous les 312 px d'une carte.

### 4.1 En-tête

```
360 px                               744 px
[<- Quitter]          [♥][♥][♡]      [<- Quitter]   Question 3 sur 10   [♥][♥][♡]
          Question 3 sur 10
```

- "Quitter" : flèche SVG et mot, 48 px de haut.
- **Cœurs** : trois SVG de 28 px. Restant = plein `--rouge-fonce`. Perdu = même contour, vide. La forme
  pleine ou vide se lit sans la couleur. Le groupe a le nom accessible "2 cœurs sur 3" (V5).
- V3 : au CP, le cœur rendu se remplit sur l'écran de confirmation. Aucun texte ne commente un cœur (V6).
- Avancement : "Question 3 sur 10", ou "sur N" quand le paquet en a moins (E9).

### 4.2 Ordre des blocs

À 360 px, une colonne : en-tête, **verdict** (après une réponse), bloc "Adulte", support (texte, tableau,
image), énoncé, propositions. À partir de 700 px, deux colonnes égales : à gauche verdict, adulte, support et
énoncé, à droite les propositions ou le dessin.

Le verdict est le premier bloc sous l'en-tête et chaque échange htmx remet la page en haut : il est visible
sans défiler (E7), et la question reste dessous. La saisie et la désignation ont leur ordre (sections 7 et 8).

- **Bloc "Adulte"** : bordure pointillée, mention "Adulte" en gras, puis le texte à voix haute (E12). Ouvert
  dans les jeux à choix. Replié en saisie (M9h).
- **Texte support** : carte blanche, 20 px, en entier, sans zone à défilement propre.
- **Tableau** : toute la largeur, cellules 20 px bordées, retour à la ligne entre les mots.
- **Mot désigné** : gras, souligné de 3 px, fond `--designe`.
- **Image** : au plus 200 px de haut à 360, 240 px à 744, jamais rognée.

### 4.3 Verdicts

Bloc `role="status"`, bord de 4 px, icône SVG de 32 px, phrase en gras, puis les détails.

| Cas | Fond et forme | Textes exacts, dans l'ordre |
|---|---|---|
| Juste (E5) | `--juste-fond`, coche | "C'est juste !" ; explication ; bouton "Continuer" |
| Erreur (E1) | `--faux-fond`, croix | "Ce n'est pas ça. Essaie encore." ; indice |
| Révélation (E3, E4) | `--revele-fond`, ampoule | "Voici la réponse." ; "La réponse : {réponse}" ; indice si deux propositions ; explication ; "Continuer" |
| Réponse déjà essayée ou vide (V7) | `--carte`, "i" | phrases de la section 7 ; aucun cœur, aucun essai compté |

Aucun autre message de jeu. Pas de minuterie. "Continuer" est un bouton vert pleine largeur, 56 px. Les
boutons sont inactifs pendant l'envoi (`hx-disabled-elt`), donc un double appui ne coûte rien (V7).

À la confirmation et à la révélation, la réponse remplace "___", ou le "?" d'une opération, dans l'énoncé,
en gras souligné.

## 5. Jeu à choix (S1-3)

La présentation vient du paquet : rouleaux si toutes ses propositions font 12 caractères au plus, sinon
carte-question. L'énoncé est dans la carte `--paille` dans les deux cas. Le mot "aventure" n'apparaît nulle
part (M8a), ni aucun nom de mécanique (M1d).

### 5.1 Rouleaux

```
+--------- énoncé (paille) ---------+
|            3 + 4 = ?              |
+-----------------------------------+
+= carter jaune-orange =============+
|  [   6   ]  [   7   ]  [   8   ]  |   4 caractères au plus : côte à côte
+===================================+
+===================================+
| [        une montagne          ]  |   sinon : un par ligne
| [        la Normandie          ]  |
+===================================+
```

- Un rouleau : bouton blanc crème `#fffdf5` (`--vitre`), bord `--rouge-fonce` de 4 px, 72 px de haut, texte
  28 px sur une ligne. Le corail reste sur le bord : le texte en mouvement se lit sur fond clair.
- **Rotation** : à l'arrivée d'une question seulement (M1b). Des formes (rond, triangle, carré, croissant)
  défilent puis laissent la proposition ; les rouleaux s'arrêtent l'un après l'autre, le dernier à 0,8 s. Le
  bouton est actif dès le début et vaut sa proposition. Sans animation si l'appareil demande moins de
  mouvement (D9). Au repos, la bande de formes est en `visibility: hidden`.

### 5.2 Carte-question

Un bouton corail par ligne, pleine largeur, 56 px au moins, texte 28 ou 20 px selon sa longueur. Une phrase
de 101 caractères, la plus longue, tient en 4 lignes.

**Propositions en images** (`cp-rapprocher-deux-oeuvres`) : l'œuvre modèle en haut, les propositions sur
deux colonnes, chacune numérotée "1", "2", "3" sous l'image. La révélation écrit "La réponse : l'image 2".

### 5.3 Proposition essayée et bonne réponse (E2, E4, D7)

| État | Aspect | Nom accessible |
|---|---|---|
| Essayée | fond `--essaye-fond`, tirets `--gris` 3 px, croix SVG, mot "Essayé" en 20 px sous la réponse, inactive | "{réponse}, déjà essayée" |
| Juste ou révélée | fond `--juste-fond`, bord `--vert-fonce` 5 px, coche SVG, mot "Réponse", inactive | "{réponse}, la bonne réponse" |
| Les autres après la fin de la question | blanc, bord `--gris`, inactives | inchangé |

Les positions ne changent pas entre les essais.

## 6. Hauteurs aux deux fenêtres

Calcul pour D6 (énoncé de 80 caractères, trois propositions courtes) à 360 x 640 :

| Bloc | Carte-question | Rouleaux en colonne |
|---|---:|---:|
| En-tête et marges | 104 | 104 |
| Énoncé et écart | 154 | 154 |
| Propositions | 184 | 256 |
| **Total sur 640** | **442** | **514** |

À 744 x 551, l'en-tête fait 68 px et les deux colonnes tiennent. Un texte support de 300 caractères fait
défiler la page ; le verdict et l'indice restent en haut (E7).

## 7. Saisie (S1-6, M9)

Une colonne aux deux largeurs, 480 px au plus, pour garder l'énoncé près du champ :

```
en-tête
Adulte, lisez le mot sans le montrer.
[ Voir le mot ]                 <details> fermé à chaque affichage
Écris le mot que tu entends.
  X vello                       réponses refusées, barrées
[ vello______________ ]         champ 56 px, texte 28 px, pleine largeur
[        Valider       ]        56 px
[ verdict et indice    ]
```

- Le verdict est **sous** le bouton, pour que l'énoncé et le champ restent ensemble dans 360 x 360 (M9l).
  À 360 x 640, champ, bouton et indice tiennent sans défiler (E7).
- Bloc adulte : la consigne reste visible, le mot est dans le `<details>` (M9h). Absent pour un calcul.
- Champ `type="text"`, sans texte fantôme, avec les attributs de M9i et `inputmode` selon M9j. Non activé à
  l'arrivée (M9m), activé après une erreur, la réponse refusée dedans (M9e).
- Liste des refus : au-dessus du champ, croix SVG et texte barré, tel que tapé (M9g), retour à la ligne
  permis dans ce seul élément (M9k).
- Vide : "Écris ta réponse, puis appuie sur Valider." Déjà essayée : "Tu as déjà essayé cette réponse.
  Change-la."
- Juste : la forme de référence (M9c). Révélation (M9f) : champ et bouton disparaissent, "Ta réponse : {x}"
  au-dessus de "La bonne réponse : {y}", et {y} remplace le "?".

## 8. Désignation (S1-7, M10)

```
360 px                                  744 px
en-tête                                 en-tête
[ verdict ]                             [ verdict ]        +----------+
Montre le tableau.                      Montre le tableau. |  dessin  |
+---------- dessin 336 px ----------+                      |  352 px  |
|   zones cadrées                   |                      +----------+
+-----------------------------------+                      libellé [Continuer]
libellé            [Continuer]
```

- Énoncé sans carte, pour que le dessin entier soit visible avec lui (M10f). Dessin : 336 x 336 (plan) ou
  336 x 168 (frise) à 360 px ; 352 px de large au plus à 744.
- **Zone** : un bouton transparent placé exactement sur le cadre du YAML. Les cadres sont corrigés selon
  `P0201`, le CSS ne les agrandit pas. Ni libellé, ni numéro, ni légende avant la réponse (M10e) ; le libellé
  est le nom accessible. La liste numérotée de `round-two` disparaît.

| État | Forme |
|---|---|
| Avant réponse | trait plein encre 2 px, coins arrondis, identique partout ; au focus, contour commun (M10d) |
| Essayée | tirets `--gris` 3 px et grande croix en diagonale, inactive, "{libellé}, déjà essayée" (M10g) |
| Juste ou révélée | double trait `--vert-fonce` 6 px et pastille à coche dans le coin (M10h) |

- Sous le dessin, à la confirmation et à la révélation : le libellé de la bonne zone (M10i), sur la ligne de
  "Continuer". Le verdict est au-dessus, sans la ligne "La réponse" : ce libellé la remplace. À 360 x 640, verdict, énoncé, dessin et "Continuer" font 636 px.
- Zones dans l'ordre du YAML au clavier (M10j). Textes alternatifs et indices : `nadia-prof`, M10k.

## 9. Fin de partie, quitter, session perdue

```
          [étoile]  La partie est finie
  Tu as trouvé 7 questions du premier coup.
  Tu as joué 10 questions.
  Les réponses à revoir
  +--------------------------------------+
  | 6 + 7 = ?        La réponse : 13     |
  +--------------------------------------+
  [ Rejouer ]                [ Les jeux ]
```

- Accords : "Tu n'as trouvé aucune question du premier coup.", "1 question". Le titre "Les réponses à
  revoir" disparaît sans révélation. Ni points, ni note, ni fraction (E10).
- Saisie : mot à écrire ou égalité complète (M9n). Désignation : dessin et bonne zone marquée (M10l).
- **CM1 à 0 cœur** (V4) : révélation, "Continuer", puis ce même écran, sans texte ajouté.
- **Quitter** (E11) : écran à part, "Tu veux arrêter la partie ?", bouton vert "Continuer à jouer" en premier,
  bouton bleu "Arrêter la partie". La partie reste intacte tant que le second n'est pas activé. Aucune
  touche ne quitte à elle seule.
- **Session perdue** : "La partie s'est arrêtée." et "Les jeux".
- "Les jeux" mène à des cartes blanches arrondies comme dans `main`, titre 24 px, une colonne à 360 et deux à
  744. L'arborescence de navigation n'est pas dans cette proposition.
- Étoile et boutons apparaissent en 0,3 s ; aucune animation ne clignote.

## 10. Critères et `ADR-0002`

| Critère | Section | Critère | Section |
|---|---|---|---|
| D1 | 3 | E1 à E5 | 4.3, 5.3 |
| D2 | 2 | E6 | 4.3 : ni "Presque", ni jugement |
| D3 | 4 | E7 | 4.2, 7, 8 |
| D4 | 4, 5, 8 (`P0201`) | E8 | sans objet |
| D5 | 4 | E9, E10, E11 | 4.1, 9 |
| D6 | 6 | E12 | 4.2 |
| D7 | 4.3, 5.3, 8 | V1 à V6 | 4.1, 9 |
| D8 | 3, boutons et champs natifs | V7 | 4.3, 7 |
| D9 | 5.1, 9 | V8 | sans objet |
| D10, D11 | 1 | V9 | côté serveur, `lea-dev` |

**`ADR-0002`** :

- L'écran se calcule depuis l'état seul, qui porte l'ordre des propositions, les essais, les cœurs et le
  numéro de question. Aucun tirage à l'affichage, y compris pour les formes des rouleaux.
- Police chargée et animations arrêtées avant la mesure. Un élément caché l'est par `visibility` ou
  `display`. Le `<details>` fermé de la saisie se mesure fermé puis ouvert.
- **Exception à écrire par `theo-archi`** : les boutons de zone recouvrent le dessin, et la pastille de
  révélation aussi. Le contrôle doit l'admettre pour ces seuls éléments, et continuer à refuser deux zones
  qui se recouvrent.
- **Seconde exception** : en saisie, la chaîne tapée peut passer à la ligne (M9k).

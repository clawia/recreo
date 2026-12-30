# ADR-0010 - Contrat de l'ordre, des tuiles et du trou

- **Date** : 2026-12-30
- **Auteur** : `theo-archi`
- **Statut** : Remplacée par `ADR-0011`
- **Complète** : `ADR-0008` (contrat) et `ADR-0009` (états du contrôle d'écran), qui restent en vigueur sans changement

## Contexte

Le sprint 3 ajoute glisser-déposer (M5), puzzle (M4) et texte à trou (M6). Ordonner et composer posent la même question au
serveur : quelle tuile va à quelle place. Le texte à trou pose une question à choix sur un paquet déjà validé (R4).

Les critères lus sont ceux de `7c5ef3e2`. `nadia-prof` les complète : les points marqués **(O1)** à **(O7)** sont pris par
défaut et listés à la fin. La disposition est celle de `design-s03-proposition.md` (`282b2a4e`), qu'elle n'a pas encore jugée.

## Décision

### Mécaniques et types

| `mecanique` | Famille | Type joué | Types de paquet |
|---|---|---|---|
| `glisser-deposer` | ordonner | `QuestionAOrdonner` | `rangement`, `phrase` |
| `puzzle` | composer | `QuestionAComposer` | `tuiles` |
| `texte-a-trou` | choisir | `QuestionAChoix` | `question`, sans changement |

`Mecanique.enPlateaux()` est vrai pour `associer`, `glisser-deposer` et `puzzle`. Il remplace les comparaisons à `associer`
dans `Jeu` (E9 : 3 à 5 plateaux), `Ecran.unite()` et `fin.html`.

### Schéma des paquets

```yaml
type: rangement
plateaux:
  - debut: "le plus petit"            # M5b, les deux bouts sont obligatoires
    fin: "le plus grand"
    elements: ["8", "12", "21"]       # dans l'ordre juste
    indice: "..."
    explication: "..."                # facultative
---
type: phrase
plateaux:
  - elements: ["Le", "chat", "dort", "."]
    indice: "..."
---
type: tuiles
plateaux:
  - enonce: "..."                     # la définition ; facultatif au CP
    illustration: "..."               # facultative, avec son texte alternatif
    illustrationTexteAlternatif: "..."
    texteAVoixHaute: "..."            # facultatif, dans le bloc Adulte replié
    tuiles: ["ch", "a", "t"]          # dans l'ordre du mot
    enTrop: ["d"]                     # facultatif au CP
    indice: "..."
    explication: "..."                # facultative
```

Un élément et une tuile sont des textes. Le mot est la suite des `tuiles`, sans séparateur.

**Refusé au démarrage** :

| Règle | CP | CM1 | Vérifiée par |
|---|---|---|---|
| M5a : éléments d'un `rangement` | 3 à 5 | 4 à 6 | `Paquet` |
| M5a : éléments d'une `phrase` | 3 à 6 | 4 à 7 | `Paquet` |
| M4a : tuiles, celles en trop comprises **(O1)** | 2 à 5 | au moins 3 | `Paquet` |
| M4a : le mot est donné par | une illustration ou `texteAVoixHaute` | `enonce` (M4b) | `Paquet` |
| M4b : tuiles en trop | 0 ou plus | 1 ou plus | `Paquet` |
| E9 : `nombreDeManches` | 3 à 5, sans dépasser les plateaux du paquet | idem | `Jeu` |
| M6a : en `texte-a-trou`, chaque énoncé a une seule suite de `_`, et c'est `___` ; aucune proposition en image | idem | idem | `Jeu` |

Aux deux niveaux, les constructeurs refusent aussi :

- un plateau dont tous les textes sont identiques : aucun départ n'y serait faux (M5d) ;
- deux éléments identiques dans un `rangement` ;
- un élément de plus de 60 caractères **(O2)** ;
- un mot écrit dans l'`enonce`, l'`indice` ou le texte alternatif de son plateau (E1, M4d), et un `indice` égal à
  l'`enonce` (M4d). La recherche porte sur le mot entier, sans tenir compte des accents ni des majuscules.

**Un plateau n'a qu'un ordre écrit** (M5c). Seules deux tuiles de même texte s'échangent. Une phrase ou un rangement qui
admet un autre ordre est une faute de contenu, vue à la lecture.

### Jugement commun

`Suite(tuiles, attendue)`, dans `domain.mechanic`, porte les textes des tuiles dans l'ordre d'affichage et le texte attendu
à chaque place. `QuestionAOrdonner` et `QuestionAComposer` ont chacune une `Suite` et l'interface
`QuestionASuite extends Question` leur donne les règles ci-dessous. `Partie`, `QuestionEnCours` et `/partie/reponse` ne
changent pas.

**Une réponse donne, pour chaque place dans l'ordre, le rang de sa tuile**, à partir de 0, séparés par une espace. Avec les
tuiles `t`, `d`, `ch`, `a`, le mot « chat » est `"2 3 0"`. Une tuile en trop n'y figure pas.

Tout se calcule depuis la liste des réponses fausses, sur les **textes** des tuiles :

- **Place acquise** : l'une d'elles y mettait le bon texte. Sa tuile y reste (E8).
- **Places refusées** d'une tuile : celles où l'une d'elles mettait ce même texte à tort (E2) **(O3)**.
- **Recevable** : un rang valide par place, tous différents, le bon texte à chaque place acquise, aucune place refusée.
  Sinon l'envoi est sans effet (V7).
- **Juste** : chaque place a le texte attendu.
- `bonneReponse()` prend, pour chaque place, la première tuile libre du bon texte. Elle est toujours recevable et ne
  s'affiche jamais. `reponseAPlacer()` est vide. `QuestionAComposer.mot()` donne le mot à montrer à la fin.
- `erreursAvantRevelation()` vaut 3.

**La révélation n'est possible qu'avec au moins 4 textes de tuile différents.** Chaque erreur retire un texte à chaque place
non acquise. En dessous, l'enfant finit le plateau lui-même et ne perd pas de cœur, comme en `P0503` **(O4)**. Recherche
exhaustive sur 17 formes de plateau, de 2 à 5 places, avec et sans doublon et tuile en trop : le nombre d'erreurs possibles
vaut chaque fois le plus petit de 3 et du nombre de textes différents moins 1.

`melangee` mélange les tuiles. En `glisser-deposer`, si le tirage donne l'ordre juste, la première tuile passe à la fin
(M5d). En `puzzle`, le tirage n'est pas corrigé : un mot de deux tuiles se présenterait toujours à l'envers **(O5)**.

### Écran des suites

`Ecran.rangee()` rend une `Rangee`, l'équivalent de `Plateau` : les places avec leur tuile verrouillée, la réserve, les
marques `Plateau.Marque`, l'état fini et la forme. **La forme se déduit, elle ne s'écrit pas au paquet** : « phrase » pour ce
type ; pour un `rangement`, « rang » si tous les éléments du plateau ont 5 caractères au plus, sinon « colonne ». Le texte attendu d'une place non acquise n'est écrit qu'à la fin du plateau. Les
gabarits sont `jeu/glisser-deposer.html` et `jeu/puzzle.html`, avec chacun son fragment `revision` pour l'écran de fin.

Les marques d'`ADR-0008` servent telles quelles, avec ces différences :

| Marque | Dans une suite |
|---|---|
| `form[data-plateau="ranger"]` | une place reçoit une seule tuile, comme en `relier` |
| `[data-cible="j"]` | la place `j` ; son `button[data-placer]` se nomme « Place 2 sur 5 » |
| `button[data-element="k"]`, `data-refusees` | la tuile `k` et ses places refusées |
| `input[name=reponse]` | rempli place par place, et non élément par élément |

- Ordre du document : verdict, consigne, énoncé et image, places, réserve, « Valider ».
- « Valider » est actif quand toutes les places sont prises. Les tuiles en trop restent dans la réserve. Après un placement,
  le focus va à la première tuile de la réserve s'il reste une place libre, sinon à « Valider ».
- Une tuile posée se nomme « chat, place 2 ». Avec des tuiles en trop, l'écran dit qu'il en restera. Le message d'erreur donne le nombre de places encore à remplir.
- **Toutes les places d'un plateau ont la même taille**, celle de la plus grande tuile du plateau : une place à la taille de
  sa réponse la donnerait. Rien ne bouge au choix ni au placement (`ADR-0009`).
- En `rangement`, `debut` et `fin` restent écrits aux deux bouts dans tous les états (M5b).
- En `puzzle`, `texteAVoixHaute` suit M9h : bloc « Adulte » replié à chaque affichage. À la fin, le mot s'écrit d'un seul
  tenant dans le verdict et dans l'écran de fin.

### Gestes communs

- **Deux appuis suffisent**, comme pour associer (B8) : la tuile, puis sa place. `recreo.js` garde ses
  fonctions : seuls `compter` et le focus de `placer` distinguent `ranger`, et `marquerLesCibles` traite `ranger` comme
  `relier`.
- **Le glisser n'est pas dans ce contrat (O6).** S'il est accepté, il s'ajoute dans `recreo.js` par événements de pointeur et
  finit dans les mêmes fonctions `placer` et `rendre` : ni la réponse, ni le gabarit, ni le serveur ne changent. L'échange
  entre deux places n'existe qu'avec lui, car un appui sur une tuile posée la reprend.
- Le second appui au même endroit dans les 500 ms, la touche maintenue, l'annulation, la reprise d'une tuile posée et
  `data-garde` suivent `ADR-0008`.
- **Le dénombrement** (S3-6) reprend ces verrous. Marquer un objet se fait en un appui, car deux appuis par objet en
  demanderaient plus de 120 pour 60 objets. Le reste de son contrat fait l'objet d'une autre décision, après les critères
  propres de `nadia-prof`.

### Texte à trou

- Règles, réponse et vies sont celles de `QuestionAChoix`. L'enfant répond d'un appui sur un mot, sans « Valider ».
- `jeu/texte-a-trou.html` montre la phrase, puis les propositions sous elle, avec `commun/blocs :: proposition`. Il n'emploie
  ni `Disposition` ni les rouleaux. Les 7 paquets ont 2 à 4 propositions par item.
- Le trou reste affiché pendant tous les essais (M6b). À la confirmation et à la révélation, `Segment` y met le mot juste
  (M6a). Un mot faux n'est jamais écrit dans la phrase.
- Les 7 entrées gardent leur identifiant, leur titre et leur consigne : seule la valeur de `mecanique` change.

### États du contrôle d'écran

| Mécanique | États |
|---|---|
| Glisser-déposer, puzzle | ceux d'associer ; pas de révélé sous 4 textes de tuile différents |
| Texte à trou | ceux du choix |

- Un plateau vide tient au-dessus du bas limite d'`ADR-0009`, sauf si un élément dépasse 20 caractères ou si le plateau a une
  illustration **(O7)**.
- M4c : les places d'un mot ont le même bord haut aux trois fenêtres. À 640 px, il reste 616 px, soit 10 places
  de 54 px avec 8 px entre elles, et moins si une tuile est plus large.
- Les tuiles et éléments suivent les tailles de texte des éléments d'`ADR-0009`.

## Règles exécutables

Elles arrivent avec le code, chacune avec son cas fautif.

| Règle | Où | Story |
|---|---|---|
| Chaque type joué a une mécanique et une famille | `ArchitectureTest`, `MecaniqueTest`, déjà en place | S3-0 |
| Chaque borne et chaque refus du schéma, avec la valeur limite acceptée et la suivante refusée | `CatalogueYamlTest` | S3-0 |
| Places acquises et refusées, réponses recevables, tuiles de même texte, tuiles en trop, erreurs possibles avec 2, 3 et 4 textes | `SuiteTest` | S3-0 |
| M5d : sur 1 000 tirages d'un plateau de 3 éléments, jamais l'ordre juste | `QuestionAOrdonnerTest` | S3-0 |
| Tout jeu servi se joue jusqu'à la réponse, et à la révélation quand elle est possible | `JeuxJouablesTest` | S3-0 |
| Les 7 paquets passent en `texte-a-trou` sans autre écart ; un huitième, ou un mot changé, est refusé | `comparer-contenu-test.py` | S3-0 |
| Gestes, clavier, verrous, tuile en trop laissée en réserve | `GlisserDeposerTest`, `PuzzleTest` | S3-1, S3-2 |
| Le texte attendu d'une place non acquise n'est pas désigné dans le HTML servi | `GlisserDeposerTest`, `PuzzleTest` | S3-1, S3-2 |
| Places de même taille, plateau vide au-dessus du bas limite | `ControleDesItemsTest` | S3-1 |
| M4c sur tous les mots servis | `ControleDesItemsTest` | S3-2 |
| M6a, M6b et E1 à E5 avec deux et trois propositions | `TexteATrouTest` | S3-3 |

Pour se tromper sans être ignoré, un test choisit à chaque erreur la réponse recevable et fausse qui a le moins de places
justes. Sur les 17 formes ci-dessus, cette suite atteint le nombre maximal d'erreurs.

## Conséquences

- S3-0 complète les `switch` sur `Mecanique` et sur les types de `Question` des tests de `bootstrap`
  (`PartieParMecaniqueTest`, `JeuxJouablesTest`, `ControleEcrans`), sinon `bootstrap` ne compile plus (`P0541`).
- Aucun jeu des trois mécaniques n'entre au catalogue avant son gabarit. Jusqu'à S3-3, `comparer-contenu.py` admet `choix`
  et `texte-a-trou` pour les 7 paquets.
- `couples-r11.py` doit connaître `rangement` et `phrase` (type « ordre » de R11) et `tuiles`, que R11 ne nomme pas.
- Le texte alternatif des images d'un puzzle ne nomme pas le mot. Le nom de fichier n'est pas contrôlé : les figures servies
  aujourd'hui portent le leur.
- Un élément en image dans un ordre demandera une nouvelle décision.

## Points ouverts pour `nadia-prof`

Une réponse qui change un point avant S3-0 change cette décision avant le code.

| N° | Pris par défaut | Question |
|---|---|---|
| O1 | Au CP, 2 à 5 tuiles en comptant celles en trop. Au CM1, pas de maximum autre que M4c | Les tuiles en trop comptent-elles dans M4a ? Un maximum au CM1 ? |
| O2 | Texte seul, 60 caractères au plus, comme M2l | Une longueur propre à M4 et M5 ? Des images à ordonner au CP ? |
| O3 | Une place refusée pour une tuile est marquée et inactive, comme M2g | M2d, M2e, M2g et M2i valent-ils pour M4 et M5 ? |
| O4 | Sous 4 textes différents, ni révélation ni cœur perdu, comme `P0503` | Accepté, dont les rangements de 3 éléments au CP ? |
| O5 | Au puzzle, les tuiles peuvent arriver dans l'ordre du mot | Accepté ? |
| O6 | Deux appuis, sans glisser | Accepté pour M4 et M5, comme en B8, ou le glisser en plus (Q1 du design) ? |
| O7 | Plateau vide visible sans défiler, sauf éléments longs ou illustration | M2m vaut-il pour M4 et M5, avec ces exceptions ? |

# ADR-0016 - Contrat de la droite graduée, des images au choix et du support en anglais

- **Date** : 2026-12-31
- **Auteur** : `theo-archi`
- **Statut** : Acceptée, sauf M7b et M7q au CM2, remplacées par `ADR-0018`
- **Remplace** : `ADR-0015`
- **Complète** : `ADR-0008` (contrat), `ADR-0009` (contrôle d'écran, une exception de plus), `ADR-0013` et `ADR-0014`, qui
  restent en vigueur

## Contexte

Le sprint 4 ajoute la droite graduée (M7) et un mot à lire dont les réponses sont des dessins (A1 à A9). `ADR-0015` a été
écrit en même temps que M7g à M7q, M8c à M8f et la section 10 de `criteres-prealables.md`, et s'en écartait (`P1032`).

`ADR-0008` ne connaît comme images à choisir que les œuvres, reconnues au préfixe `oeuvre-` : elles n'ont ni description, ni
nom à comparer au mot. `QLM-CP-10` doit montrer une scène pendant qu'on classe. `LVE-CM1-05` a un support en anglais.

## Décision

### Droite graduée

| `mecanique` | Famille | Type joué | Type de paquet |
|---|---|---|---|
| `droite-graduee` | situer (`DEC-0002`) | `QuestionASituer`, une `Question` | `droite` |

```yaml
type: droite
droites:
  - reperes: ["0", "1"]        # les nombres écrits, deux ou trois ; le premier et le dernier sont les bouts
    pas: "1/4"
    nombres:                   # une question par nombre
      - nombre: "1/2"
        explication: "..."     # facultative
```

Un nombre est un texte : entier avec ou sans espaces de milliers, décimal à virgule, ou fraction `a/b`. Le serveur en
calcule la valeur exacte, en fraction, jamais en virgule flottante. Il en déduit les graduations : le contenu ne les
énumère pas. L'espace des milliers devient insécable à la lecture (M7p). Il n'y a pas de clé `indice`.

**Refusé au démarrage** :

| Règle | Vérifiée par |
|---|---|
| Un texte qui n'est pas un nombre, un pas nul | `QuestionASituer` |
| Moins de deux ou plus de trois repères (M7i), des repères qui ne croissent pas, un repère ou un `nombre` hors d'une graduation | `QuestionASituer` |
| Plus de 11 graduations (M7a, M7b) | `QuestionASituer` |
| Un `nombre` de même valeur qu'un repère de sa droite : la réponse serait écrite | `QuestionASituer` |
| M7a : au CP, une droite autre que 0 à 10 ou 10 à 20 de 1 en 1, ou 0 à 100 de 10 en 10 | `Paquet` |
| M7b : au CM1, un pas autre qu'un entier, `0,1` ou une fraction | `Paquet` |
| M7f : moins de 7 valeurs différentes dans le paquet ; `1/2` et `2/4` en font une | `Paquet` |
| Deux nombres de même valeur sur une même droite | `Paquet` |
| M7f : `nombreDeManches` au-delà du nombre de valeurs différentes | `Jeu` |
| M7q : une droite en fractions (son pas ou l'un de ses nombres s'écrit `a/b`) dont les bouts ne sont pas 0 et 1, ou dont un nombre n'est pas une fraction | `Paquet` |
| M7q : dans un paquet qui a de telles droites, moins de 3 dénominateurs écrits, ou moins d'un tiers de leurs questions où le dénominateur diffère du nombre de parts de la droite | `Paquet` |

M7p (trois pas différents, départs autres que 0) se juge à la lecture.

**Réponse.** Le rang de la graduation, à partir de 0 : `"7"`.

- **Recevable** : un rang de la droite, pas encore essayé. Sinon l'envoi est sans effet (V7). Un repère est recevable, et
  toujours faux.
- **Juste** : la graduation a la valeur du nombre.
- `erreursAvantRevelation()` vaut 3, ou le nombre de graduations moins 1 s'il est plus petit (E3).
- `enonce()` est le nombre. `bonneReponse()` est un rang et ne s'affiche jamais. `reponseAPlacer()` est vide. `melangee` ne
  change rien.
- **L'indice est calculé depuis la dernière erreur** (M7d, M7l) : « Le nombre à placer est plus à droite. », ou « plus à
  gauche ». Il ne donne ni valeur, ni nombre de graduations.

`Question` gagne `indice(List<String> erreurs)`, qui rend `indice()` par défaut. `QuestionASituer` la redéfinit, et son
`indice()` est vide. `QuestionEnCours.indice()` l'appelle avec les erreurs et décide toujours quand l'indice se montre
(`ADR-0008`). `Partie`, `PartieEnSession` et les routes ne changent pas. L'avancement dit « Question ».

**Écran.** `Ecran.droite()` rend une `DroiteGraduee` : pour chaque graduation, son rang, le nombre écrit dessous s'il y en a
un, et sa marque (aucune, essayée, juste, réponse). Les nombres écrits sont les repères et, une fois la question finie, le
nombre placé (M7m). Les graduations essayées gardent leur marque à la révélation, dont la dernière réponse.

Le gabarit est `jeu/droite-graduee.html`, avec son fragment `revision` pour l'écran de fin : la droite et le nombre placé
(M7o). Avant la fin de la question, le HTML ne contient ni la bonne graduation, ni la valeur d'une graduation sans repère
(M7e).

| Marque du gabarit | Rôle |
|---|---|
| `form[data-droite]` | la droite |
| `label[data-graduation="k"]` | une colonne de la bande d'appui ; les colonnes ont la même largeur et se touchent |
| `input[type=radio][name=reponse][value="k"]`, dans ce `label` | la graduation, nommée « Graduation 8 sur 11 » ; `disabled` si elle est essayée (E2) ou la question finie |
| `[data-valider]`, avec `data-garde` | servi `disabled`, activé par `recreo.js` au premier choix |

- **Toucher une colonne choisit la graduation la plus proche** (M7c) : aucun calcul de position dans le JavaScript. Le
  curseur est l'affichage du bouton radio coché. Toucher ailleurs le corrige. Aucun n'est coché à l'arrivée ni après une
  erreur.
- **Au clavier, `recreo.js` traite les flèches gauche et droite** (M7n). Sans curseur, la première flèche coche la graduation
  qui a le focus. Ensuite, elle coche la graduation active voisine, et ne fait rien au bout. Entrée valide, sans code.
- Toucher une graduation essayée ne fait rien : le curseur ne peut pas s'y poser.
- Si `nadia-prof` accepte les deux boutons d'un pas de la proposition de design, ils suivent la même règle que les flèches.

Essai jetable dans Chromium, 11 colonnes sur 616 px : colonnes de 56 px ; un appui à 27 px du centre choisit la graduation,
à 29 px sa voisine. Avec les seuls boutons radio, la première flèche choisit la deuxième graduation, et la flèche droite
au dernier bout revient au premier. Avec la règle ci-dessus, non, et Entrée envoie une fois. Non essayé sur Safari.

Écarté : `input type="range"`. Il a toujours une valeur, donc « rien n'est posé » et « déjà essayée » demanderaient du
JavaScript, et il n'est pas vérifié qu'un appui sur la piste y déplace le curseur sur iPad.

### Images au choix

**Un type de paquet, `mot-image`, joué par la mécanique `choix`.** Le type `question` et le préfixe `oeuvre-` ne changent pas.

```yaml
type: mot-image
items:
  - mot: "salade"
    image: "dessin-a"               # static/illustrations/dessin-a.svg
    texteAlternatif: "..."
    distracteurs:                   # deux ou trois
      - nom: "sandale"
        image: "dessin-b"
        texteAlternatif: "..."
      - nom: "sapin"
        image: "dessin-c"
        texteAlternatif: "..."
    indice: "..."                   # obligatoires (A4)
    explication: "..."
```

`nom` sert aux refus ci-dessous et n'arrive ni à la question ni au HTML. Le schéma n'a pas de `texteAVoixHaute` : l'adulte ne
lit pas le mot (A1).

**Refusé au démarrage**, par `MotEnImage` dans `domain.content` :

| Règle | Refus |
|---|---|
| A1 | un `mot` qui n'est pas tout en lettres minuscules |
| A2 | un nombre d'images autre que 3 ou 4 ; deux noms identiques |
| A2 | un `nom` qui n'a ni deux lettres de suite en commun avec le mot, ni la même longueur à une lettre près différente |
| A5 | aucun `nom` ne commence par la même lettre que le mot |
| A8 | un `indice` qui contient un `nom`, en mot entier |
| A3 | un texte alternatif qui contient un nom de l'item, en mot entier ; deux images ou deux textes alternatifs identiques |
| A3 | un identifiant d'image qui contient un nom de l'item |
| Droits | un identifiant qui commence par `oeuvre-` : c'est une reproduction, du registre |

Accents et majuscules sont ignorés dans ces comparaisons. La règle des lettres est un minimum : « partager une syllabe » se
juge à la lecture, comme A3 (un seul nom possible) et A4. A7 se juge sur les dessins.

`MotEnImage` donne une `QuestionAChoix` dont l'énoncé est le mot. Dans `QuestionAChoix`, la liste `images` d'`Illustration`
remplace le booléen `propositionsEnImages`, qui devient « `images` n'est pas vide ». Le texte alternatif d'une œuvre proposée
reste vide. Règles, réponse, vies et disposition sont celles du choix : révélation à la deuxième erreur avec 3 images, à la
troisième avec 4.

Une image s'annonce « Image 2 : » puis son texte alternatif. Une œuvre garde « Image 2 ».

### Support en anglais

Un item de type `question` accepte `supportAnglais`, à la place de `texteSupport` :

```yaml
supportAnglais:
  texte: "The dog is in the house. The cat is in the street."
  traductions:              # facultatives, dans l'ordre d'affichage
    - mot: "in"
      traduction: "dans"
```

`QuestionAChoix` porte un `Optional<SupportAnglais>`, que `Question` rend vide par défaut comme `tableau()`. Le nom de la clé
dit la langue. `choix.html` et `fin.html` posent `lang="en"` sur le texte et sur chaque `mot`, jamais sur la traduction ni sur
leur bloc (M8f). Les traductions sont sous le texte, « in : dans » (AN2), et restent affichées avec lui (M8b).

**Refusé au démarrage**, par `SupportAnglais`, sauf mention :

| Règle | Refus |
|---|---|
| M8f | `supportAnglais` et `texteSupport` dans le même item (`TypeDePaquet`) |
| AN2 | plus de 5 traductions ; deux fois le même mot ; un `mot` absent du texte, en mot entier |
| AN2 | un `mot` ou une `traduction` égal à la bonne réponse (`QuestionAChoix`) |

Accents et majuscules sont ignorés. Qu'un mot vienne de `cm1-anglais` ou soit traduit se juge à la lecture.

### Scène de `QLM-CP-10`

**Un plateau à associer porte déjà la scène dessinée, sans changement de schéma ni de code** : `categories` accepte
`illustration` et `illustrationTexteAlternatif`, le gabarit sert un SVG quand l'identifiant ne commence pas par `oeuvre-`, et
l'image reste affichée pendant tout le plateau. Ses bornes s'appliquent : 3 à 5 plateaux, 4 à 6 éléments, 2 ou 3 catégories.
Avec 2 ou 3 catégories, il n'y a ni révélation ni cœur perdu (`P0503`).

PO1 demande que tous les plateaux soient joués : `nombreDeManches` est leur nombre. Le démarrage ne le vérifie pas, ni que les
textes taisent les positions (PO5) : c'est à lire.

`ControleDesItemsTest` exempte du bas limite tout plateau illustré (M2m), alors que PO6 veut la scène visible pendant la pose : **un plateau dont
l'illustration est un dessin n'est plus exempté**. Une œuvre le reste. Le 2026-12-31, aucun paquet servi n'est concerné. Si une
scène ne tient pas, la carte-question est le repli admis (section 10), sans changement de contrat.

### États du contrôle d'écran

| Mécanique | États |
|---|---|
| Droite graduée | arrivée, curseur posé, après une erreur, curseur posé après une erreur, trouvé, révélé |
| Images au choix | ceux du choix |

« Curseur posé » s'obtient en appuyant, au premier et au dernier bout. L'état après une erreur se mesure aussi avec une
graduation essayée à chaque bout. « Trouvé » et « révélé » se mesurent avec le nombre à côté de chaque bout : à 28 px,
« 1 000 000 » fait 130 px de large pour des colonnes de 56 px (`P1033`).

**Une exception s'ajoute à la liste d'`ADR-0009`** : les boutons radio d'une même droite se touchent et recouvrent leur
colonne, car M7c applique D4 à la bande et non à chaque graduation. Restent refusés : une colonne de moins de 48 x 48 px, deux
textes superposés, une autre cible à moins de 8 px de la bande.

## Règles exécutables

Elles arrivent avec le code, chacune avec son cas fautif.

| Règle | Où | Story |
|---|---|---|
| `droite-graduee` est de la famille « situer » | `MecaniqueTest`, `ArchitectureTest` | S4-0 |
| Chaque refus des deux schémas, avec la valeur limite acceptée et la suivante refusée | `CatalogueYamlTest` | S4-0 |
| Valeurs égales sous deux écritures, réponses recevables, 3 erreurs, repère recevable et faux | `QuestionASituerTest` | S4-0 |
| M7l : l'indice suit la dernière erreur, à gauche puis à droite, sans chiffre ; les autres questions gardent le leur | `QuestionASituerTest`, `QuestionEnCoursTest` | S4-0 |
| Tout jeu servi se joue jusqu'à la réponse et à la révélation ; chaque image nommée existe | `JeuxJouablesTest` | S4-0 |
| Un mot de `mot-image`, au singulier ou au pluriel, n'est écrit dans aucun autre paquet de CP ni dans sa ligne de `catalogue.yaml` (A1, A9) | `JeuxJouablesTest` | S4-3 |
| A6 : images de 148 px de large au moins, mot et images au-dessus du bas limite | `ControleDesItemsTest` | S4-3 |
| A8 : aucun `nom` dans le HTML servi avant la fin | `ChoixTest` | S4-3 |
| M8f : `lang="en"` sur le texte et les mots, pas sur les traductions, en jeu et à l'écran de fin | `ChoixTest` | S4-3 |
| PO6 : une scène dessinée trop haute est refusée, une œuvre reste exemptée | `ControleDesItemsTest` | S4-3 |
| Nom accessible des images : la description, jamais le nom | `ChoixTest` | S4-3 |
| M7c et M7n au doigt et au clavier : première flèche, bouts, graduation essayée sautée, Entrée ; « Valider » inactif sans curseur (M7g) | `DroiteGradueeTest` | S4-1 |
| M7m et M7o : nombre écrit sous sa graduation, dernière réponse marquée, droite à l'écran de fin | `DroiteGradueeTest` | S4-1 |
| M7k : énoncé, droite et « Valider » au-dessus du bas limite, à l'arrivée et après une erreur | `ControleDesItemsTest` | S4-1 |
| M7e : ni la bonne graduation ni une valeur sans repère dans le HTML servi avant la fin | `DroiteGradueeTest` | S4-1 |
| Colonne de moins de 48 px, repères superposés, bouton trop près de la bande | `EcranTest` | S4-1 |

## Conséquences

- Les `switch` et les listes d'états des tests de `bootstrap` reçoivent `QuestionASituer` dans le même commit (`P0541`).
- Aucun jeu `droite-graduee` n'entre au catalogue avant son gabarit (S4-1), aucun paquet `mot-image` ni
  `supportAnglais` avant S4-3.
- `supportAnglais` compte comme un support pour l'exemption de D6 dans `ControleDesItemsTest`.
- `couples-r11.py` doit connaître `droite` et `mot-image`. `comparer-contenu.py` trouve déjà les dessins d'un paquet neuf
  par la clé `image`.
- Une droite de 11 graduations à deux repères laisse 9 nombres à placer, à trois repères 8.
- Une image proposée sans mot à lire, une droite de plus de 11 graduations ou un support dans une autre langue demande une
  nouvelle décision.

# ADR-0015 - Contrat de la droite graduée et des images au choix

- **Date** : 2026-12-31
- **Auteur** : `theo-archi`
- **Statut** : Remplacée par `ADR-0016`
- **Complète** : `ADR-0008` (contrat), `ADR-0009` (contrôle d'écran, une exception de plus), `ADR-0013` et `ADR-0014`, qui
  restent en vigueur

## Contexte

Le sprint 4 ajoute la droite graduée (M7a à M7f) et un mot à lire dont les réponses sont des dessins (A1 à A4 de
`criteres-prealables.md`). `ADR-0008` ne connaît comme images à choisir que les œuvres, reconnues au préfixe `oeuvre-` :
elles n'ont ni description, ni nom à comparer au mot. `QLM-CP-10` doit montrer une scène pendant qu'on classe.

## Décision

### Droite graduée

| `mecanique` | Famille | Type joué | Type de paquet |
|---|---|---|---|
| `droite-graduee` | situer (`DEC-0002`) | `QuestionASituer`, une `Question` | `droite` |

```yaml
type: droite
droites:
  - reperes: ["0", "1", "2"]   # les nombres écrits ; le premier et le dernier sont les bouts
    pas: "1/4"
    nombres:                   # une question par nombre
      - nombre: "3/4"
        indice: "..."          # obligatoire
        explication: "..."     # facultative
```

Un nombre est un texte : entier avec ou sans espaces de milliers, décimal à virgule, ou fraction `a/b`. Le serveur en
calcule la valeur exacte, en fraction, jamais en virgule flottante. Il en déduit les graduations : le contenu ne les
énumère pas.

**Refusé au démarrage** :

| Règle | Vérifiée par |
|---|---|
| Un texte qui n'est pas un nombre, un pas nul | `QuestionASituer` |
| Moins de deux repères, des repères qui ne croissent pas, un repère ou un `nombre` hors d'une graduation | `QuestionASituer` |
| Plus de 11 graduations (M7a, M7b) | `QuestionASituer` |
| Un `nombre` de même valeur qu'un repère de sa droite : la réponse serait écrite | `QuestionASituer` |
| M7a : au CP, une droite autre que 0 à 10 ou 10 à 20 de 1 en 1, ou 0 à 100 de 10 en 10 | `Paquet` |
| M7b : au CM1, un pas autre qu'un entier, `0,1` ou une fraction | `Paquet` |
| M7f : moins de 7 valeurs différentes dans le paquet ; `1/2` et `2/4` en font une | `Paquet` |
| Deux nombres de même valeur sur une même droite | `Paquet` |

**Réponse.** Le rang de la graduation, à partir de 0 : `"7"`.

- **Recevable** : un rang de la droite, pas encore essayé. Sinon l'envoi est sans effet (V7). Un repère est recevable, et
  toujours faux.
- **Juste** : la graduation a la valeur du nombre.
- `erreursAvantRevelation()` vaut 3, ou le nombre de graduations moins 1 s'il est plus petit (E3).
- `enonce()` est le nombre. `bonneReponse()` est un rang et ne s'affiche jamais. `reponseAPlacer()` est vide. `melangee` ne
  change rien.
- **L'indice est le texte de l'item** (E1). Il rappelle le pas ou situe le nombre par rapport à un repère. Il ne dépend pas
  de la graduation touchée.

`Partie`, `QuestionEnCours`, `PartieEnSession` et les routes ne changent pas. L'avancement dit « Question ».

**Écran.** `Ecran.droite()` rend une `DroiteGraduee` : pour chaque graduation, son rang, son repère s'il est écrit, et sa
marque (aucune, essayée, juste, réponse). Le gabarit est `jeu/droite-graduee.html`, avec son fragment `revision` pour
l'écran de fin. Avant la fin de la question, le HTML ne contient ni la bonne graduation, ni la valeur d'une graduation sans
repère (M7e).

| Marque du gabarit | Rôle |
|---|---|
| `form[data-droite]` | la droite |
| `label[data-graduation="k"]` | une colonne de la bande d'appui ; les colonnes ont la même largeur et se touchent |
| `input[type=radio][name=reponse][value="k"]`, dans ce `label` | la graduation, nommée « Graduation 8 sur 11 » ; `disabled` si elle est essayée (E2) ou la question finie |
| `[data-valider]`, avec `data-garde` | servi `disabled`, activé par `recreo.js` au premier choix |

- **Toucher une colonne choisit la graduation la plus proche** (M7c) : aucun calcul de position dans le JavaScript. Le
  curseur est l'affichage du bouton radio coché. Toucher ailleurs le corrige. Aucun n'est coché à l'arrivée ni après une
  erreur.
- Au clavier, les flèches passent d'une graduation à l'autre et sautent les essayées (D8).
- Toucher une graduation essayée ne fait rien : le curseur ne peut pas s'y poser.
- Si `nadia-prof` accepte les deux boutons d'un pas de la proposition de design, ils cochent la graduation active voisine.
  Le contrat ne change pas.

Essai jetable dans Chromium, 11 colonnes sur 616 px : colonnes de 56 px ; un appui à 27 px du centre choisit la graduation,
à 29 px sa voisine ; les flèches sautent la graduation désactivée. Non essayé sur Safari.

Écarté : `input type="range"`. Il a toujours une valeur, donc « rien n'est posé » et « déjà essayée » demanderaient du
JavaScript, et il n'est pas vérifié qu'un appui sur la piste y déplace le curseur sur iPad.

### Images au choix

**Un type de paquet, `mot-image`, joué par la mécanique `choix`.** Le type `question` et le préfixe `oeuvre-` ne changent pas.

```yaml
type: mot-image
items:
  - mot: "lapin"
    image: "dessin-a"               # static/illustrations/dessin-a.svg
    texteAlternatif: "..."
    distracteurs:                   # deux ou trois
      - nom: "sapin"
        image: "dessin-b"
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
| A3 | un texte alternatif qui contient un nom de l'item, en mot entier ; deux images ou deux textes alternatifs identiques |
| A3 | un identifiant d'image qui contient un nom de l'item |
| Droits | un identifiant qui commence par `oeuvre-` : c'est une reproduction, du registre |

Accents et majuscules sont ignorés dans ces comparaisons. La règle des lettres est un minimum : « partager une syllabe » se
juge à la lecture, comme A3 (un seul nom possible) et A4.

`MotEnImage` donne une `QuestionAChoix` dont l'énoncé est le mot. Dans `QuestionAChoix`, la liste `images` d'`Illustration`
remplace le booléen `propositionsEnImages`, qui devient « `images` n'est pas vide ». Le texte alternatif d'une œuvre proposée
reste vide. Règles, réponse, vies et disposition sont celles du choix : révélation à la deuxième erreur avec 3 images, à la
troisième avec 4.

Une image s'annonce « Image 2 : » puis son texte alternatif. Une œuvre garde « Image 2 ».

### Scène de `QLM-CP-10`

**Un plateau à associer porte déjà la scène dessinée, sans changement de schéma ni de code** : `categories` accepte
`illustration` et `illustrationTexteAlternatif`, le gabarit sert un SVG quand l'identifiant ne commence pas par `oeuvre-`, et
l'image reste affichée pendant tout le plateau. Ses bornes s'appliquent : 3 à 5 plateaux, 4 à 6 éléments, 2 ou 3 catégories.
Avec 2 ou 3 catégories, il n'y a ni révélation ni cœur perdu (`P0503`).

Le démarrage ne vérifie pas que ce texte alternatif tait les positions : c'est à lire.

### États du contrôle d'écran

| Mécanique | États |
|---|---|
| Droite graduée | arrivée, curseur posé, après une erreur, curseur posé après une erreur, trouvé, révélé |
| Images au choix | ceux du choix |

« Curseur posé » s'obtient en appuyant, au premier et au dernier bout. L'état après une erreur se mesure aussi avec une
graduation essayée à chaque bout.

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
| Tout jeu servi se joue jusqu'à la réponse et à la révélation ; chaque image nommée existe | `JeuxJouablesTest` | S4-0 |
| Un mot de `mot-image` n'est écrit dans aucun autre jeu de CP (A1) | `JeuxJouablesTest` | S4-3 |
| Nom accessible des images : la description, jamais le nom | `ChoixTest` | S4-3 |
| M7c au doigt et au clavier, graduation essayée sautée, « Valider » inactif sans curseur | `DroiteGradueeTest` | S4-1 |
| M7e : ni la bonne graduation ni une valeur sans repère dans le HTML servi avant la fin | `DroiteGradueeTest` | S4-1 |
| Colonne de moins de 48 px, repères superposés, bouton trop près de la bande | `EcranTest` | S4-1 |

## Conséquences

- Les `switch` et les listes d'états des tests de `bootstrap` reçoivent `QuestionASituer` dans le même commit (`P0541`).
- Aucun jeu `droite-graduee` n'entre au catalogue avant son gabarit (S4-1), aucun paquet `mot-image` avant S4-3.
- `couples-r11.py` doit connaître `droite` et `mot-image`. `comparer-contenu.py` trouve déjà les dessins d'un paquet neuf
  par la clé `image`.
- Une droite de 11 graduations à deux repères laisse 9 nombres à placer, à trois repères 8.
- Une image proposée sans mot à lire, ou une droite de plus de 11 graduations, demande une nouvelle décision.

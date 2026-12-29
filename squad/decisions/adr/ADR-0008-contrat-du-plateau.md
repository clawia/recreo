# ADR-0008 - Contrat entre contenu et mécanique, avec les plateaux

- **Date** : 2026-12-29
- **Auteur** : `theo-archi`
- **Statut** : Acceptée
- **Remplace** : `ADR-0005`

## Contexte

Le sprint 2 ajoute associer et memory. Une réponse à associer place plusieurs éléments, et le memory n'a ni erreur, ni
indice, ni révélation, ni cœur (V8, M3d). Les critères sont M2a à M2n et M3a à M3m (`criteres-prealables.md`). La
disposition est celle de `design-s02-proposition.md`, corrigée par B4 à B10 (`design-s02.md`) : cet ADR n'en reprend
que ce qui fixe le contrat.

## Décision

### Ce qui ne change pas

- **Une mécanique est une valeur de `Mecanique`** : identifiant de catalogue, famille (`DEC-0002`), type joué.
- **L'état ne s'obtient qu'en jouant.** `QuestionEnCours` n'a pas de constructeur public et applique E1 à E3 et V7. Le
  hasard agit au tirage, jamais à l'affichage.
- **`QuestionEnCours.indice()` décide quand l'indice se montre** : après une erreur tant que l'enfant peut répondre, et à
  la révélation seulement si elle suit la première erreur.
- **Un gabarit de question ne reçoit qu'un `Ecran`.**
- **Le schéma est lu sans tolérance.** Une clé, un type ou une `exigenceDeForme` inconnus, ou un texte sans guillemets que
  YAML lit comme un nombre, empêchent le démarrage. Les clés de relecture de l'auteur sont acceptées par leur nom.
- Dans un paquet `question`, des propositions qui commencent toutes par `oeuvre-` sont des images.

### Types

| `mecanique` | Famille | Type joué | Types de paquet |
|---|---|---|---|
| `associer` | classer | `QuestionAAssocier`, une `Question` | `categories`, `paires` |
| `memory` | mémoriser | `PlateauMemory`, qui n'est pas une `Question` | `memory` |

`Question` et `PlateauMemory` étendent `Manche` : `id()` et `melangee(hasard)`. `Source` et `ItemsEcrits` portent des
`Manche`, `Mecanique.question()` devient `manche()`. `Partie` ne joue que des `Question`.

**Un paquet ne sert pas aux deux mécaniques.** Associer exige une seule cible juste par élément (M2c), un indice et une
explication, et une cible en trop pour relier. Le memory accepte toute paire juste (M3e) et n'a rien de tout cela.
L'auteur recopie les paires, qui sont relues dans leur nouveau plateau (R9).

### Schéma des paquets

Les clés communes d'un paquet ne changent pas. Seules `support`, `illustration` et `illustrationTexteAlternatif` sont
facultatives.

```yaml
type: categories
plateaux:
  - support: ["Premier portrait.", "Second portrait."]  # 1 ou 2 textes
    illustration: "oeuvre-exemple"                      # avec son texte alternatif
    illustrationTexteAlternatif: "..."
    indice: "..."
    explication: "..."
    categories:                                         # affichées dans cet ordre
      - nom: "Nom"
        elements: ["chat", "table"]
---
type: paires
plateaux:
  - indice: "..."
    explication: "..."
    paires:
      - element: {image: "collection-a", texteAlternatif: "Des jetons."}
        cible: "47"
      - element: {image: "collection-b", texteAlternatif: "Des jetons."}
        cible: "46"
    cibleEnTrop: "74"                                   # une seule
---
type: memory
plateaux:
  - paires:
      - cartes: ["6 x 7", "42"]
        lecture: "6 x 7 = 42"                           # M3c
```

Un élément est un texte ou une image. Une cible et une carte sont des textes. `support` et `illustration` sont admis dans
`categories` et `paires`, et restent affichés pendant tout le plateau (Q1, H1).

**Refusé au démarrage** :

| Règle | CP | CM1 | Vérifiée par |
|---|---|---|---|
| M2a : catégories par plateau | 2 ou 3 | 2 à 4 | `Paquet` |
| M2a : éléments à classer | 4 à 6 | 6 à 8 | `Paquet` |
| M2b : paires à relier | 2 à 4 | 2 à 6 | `Paquet` |
| M3a : paires d'un memory | 4 à 6 | 6 à 8 | `Paquet` |
| E9 : `nombreDeManches` d'associer | 3 à 5, sans dépasser les plateaux du paquet | idem | `Jeu` |
| E9 : `nombreDeManches` du memory | 1 | 1 | `Jeu` |

Aux deux niveaux, le constructeur du plateau refuse aussi :

- deux éléments identiques, deux cibles identiques, une catégorie vide (M2c, M2k) ;
- un élément de plus de 60 caractères, ou plus de 6 éléments quand l'un dépasse 20 caractères ou est une image (M2l) ;
- une image dont l'identifiant ou le texte alternatif contient le nom de sa cible ;
- une paire de memory aux deux cartes identiques (M3h), une `lecture` de plus de 60 caractères ;
- un memory qui peut rester bloqué (M3g), voir plus bas.

`domain.mechanic` ignore le niveau : les bornes par niveau sont dans `domain.content`.

### Associer

`melangee` mélange les éléments, et les cibles seulement pour `paires`. Un élément et une cible se désignent ensuite par
leur rang d'affichage, à partir de 0.

**Une réponse reste un texte** : pour chaque élément, dans l'ordre, le rang de sa cible, séparés par une espace. `"2 0 1"`
place le premier élément dans la troisième cible. `QuestionEnCours`, `Partie`, `PartieEnSession` et la route
`/partie/reponse` ne changent pas de règle.

`QuestionAAssocier` calcule tout depuis la liste des réponses fausses :

- **Acquis** : l'élément était juste dans l'une d'elles. Il garde sa cible (M2e).
- **Cibles refusées** d'un élément non acquis : celles de ses réponses fausses (M2g).
- **Recevable** : un rang valide par élément, toutes les cibles différentes pour `paires`, chaque acquis à sa place,
  aucune cible refusée. Sinon l'envoi est sans effet (V7).
- **Juste** : tous les éléments sont à leur place. `bonneReponse()` a le même format et ne s'affiche jamais.
- **`erreursAvantRevelation()` vaut toujours 3** (M2f). `enonce()` est vide : la consigne du jeu suffit.

Chaque erreur retire une cible à chaque élément non acquis. Avec 2 ou 3 cibles, l'enfant ne peut donc pas se tromper trois
fois : le plateau n'est jamais révélé et ne coûte jamais de cœur (`P0503`).

**Écran.** Le serveur rend l'état après chaque « Valider ». Un placement non validé ne vit que dans la page : la recharger
vide les éléments non acquis. Le JavaScript déplace, compte ce qui reste à placer et remplit le champ caché `reponse`. Il
ne juge rien.

| Marque du gabarit | Rôle |
|---|---|
| `form[data-plateau="classer"]` ou `"relier"` | le plateau ; en `relier`, une cible reçoit un seul élément |
| `[data-reserve]`, avec une `[data-place="k"]` par élément à placer | la réserve ; la place d'un élément parti reste vide (B8) |
| `button[data-element="k"]`, `data-refusees="0 2"` | un élément ; un acquis est `disabled` |
| `[data-cible="j"]`, avec un `button[data-placer]` et un `[data-depot]` | une cible ; aucun bouton n'est dans un autre |
| `input[type=hidden][name=reponse]`, `[data-valider]` | l'envoi ; « Valider » est servi `disabled` |

- Ordre du document : verdict, consigne, support, plateau, réserve, « Valider ». Le paysage ne change que la position
  (B4), donc le clavier garde cet ordre.
- Deux appuis, sans glisser (G1). Tant qu'un élément est choisi, les cibles qui lui sont refusées portent une croix, et
  leurs boutons sont `disabled`, comme ceux des cibles prises par un acquis en `relier`.
- L'appui se lit sur `[data-cible]` entière. Un élément choisi va dans la cible touchée, même quand l'appui tombe sur un
  élément déjà posé. Sans élément choisi, cet appui reprend l'élément posé. En `relier`, l'élément remplacé revient à sa
  place dans la réserve. Un appui sur l'élément choisi annule le choix (B8).
- `recreo.js` ignore un second appui au même endroit dans les 500 ms. Éléments, cibles et « Valider » portent
  `data-garde` : le premier appui après un verdict suit A2.
- Un élément posé porte le nom de sa cible dans son nom accessible (M2n).
- Le message d'erreur donne le nombre d'éléments non acquis (M2e). À la révélation, les non acquis portent la marque
  « Réponse » (M2i). La page n'écrit la cible juste d'un élément non acquis qu'à la fin du plateau.
- En `relier`, l'écran dit qu'il restera une cible sans élément (M2j).
- L'avancement et l'écran de fin disent « plateau » au lieu de « question ». Un plateau révélé s'y relit rangé (M2n).

### Memory

`melangee` mélange les cartes. Une carte se désigne par son rang, à partir de 0.

**Deux cartes vont ensemble** quand leurs deux textes sont ceux d'une paire du plateau, même si elles viennent de deux
paires (M3e). Avec 3-7 et 7-3, tout 3 va avec tout 7. Deux cartes liées par le sens sans être déclarées ainsi sont une
faute de contenu, vue à la lecture.

**Le plateau se finit toujours (M3g)** : le constructeur essaie toutes les suites de paires acceptées, en retenant les
ensembles de cartes déjà vus, et refuse le plateau si l'une laisse des cartes sans paire.

`MemoryEnCours`, immuable et sans constructeur public, porte les paires trouvées dans l'ordre, 0 à 2 cartes retournées et
le nombre d'essais sans paire :

| Action | Situation | Effet |
|---|---|---|
| `retourner(carte)` | carte trouvée ou déjà retournée | aucun (M3j) |
| | 0 carte retournée, ou 2 différentes | seule la carte touchée est retournée (M3b) |
| | 1 carte retournée, elles vont ensemble | paire trouvée, compte à 0 |
| | 1 carte retournée, sinon | les deux restent visibles, compte + 1 |
| `montrerUnePaire()` | moins de 6 essais sans paire | aucun |
| | 6 ou plus | la première carte non trouvée et la première qui va avec elle sont trouvées, compte à 0, aucune carte retournée |

- `texte(carte)` est vide pour une carte cachée, et le gabarit n'a pas d'autre accès au texte (M3f). La carte cachée
  s'annonce « Carte 5, cachée ».
- La lecture de la dernière paire s'annonce tant qu'aucune carte n'est retournée. Toutes sont dans la liste (M3k).
- `PartieMemory` porte le jeu et l'état. Elle finit par « Continuer » une fois tout trouvé, puis l'écran de fin dit
  seulement que toutes les paires sont trouvées.
- Routes : `POST /partie/carte` (`partie`, `carte`), `POST /partie/paire` et `POST /partie/fin` (`partie`). Les répéter est
  sans effet : ni compteur d'essais, ni `data-garde` sur les cartes. `data-garde` reste sur les autres boutons.
- **Un appui sur une carte pendant un envoi attend dans `recreo.js`**, qui le rejoue après `htmx:afterSettle`, dans
  l'ordre. La file se vide si l'envoi échoue. Sans elle, htmx 2.0.11 perd l'appui : il n'envoie rien depuis un élément
  retiré de la page. Essai jetable, appuis sur 1, 4, 4 et 2 à 30 ms d'écart, réponse en 150 ms : avec un formulaire, le
  serveur ne reçoit que 1 ; avec un formulaire par carte, il reçoit 1, 4 et 2 mais la page ne montre que 1 ; avec la
  file, tout est reçu et montré.
- Le bandeau a une hauteur fixe, calculée pour une `lecture` de 60 caractères (B9). Il ne contient jamais la lecture d'une
  paire non trouvée, même invisible (M3f).
- La grille a 3 colonnes jusqu'à 6 paires, 4 au-delà. B9 choisit selon la largeur du mot le plus long, que le serveur ne
  mesure pas. Au-delà de 6 paires, un mot trop large est refusé par le contrôle d'écran. L'accord de `nadia-prof` est
  demandé dans `P0504`, avant S2-3.
- La session garde une seule partie, de l'une ou l'autre forme. Un envoi destiné à l'autre forme réaffiche l'écran en cours.
- L'en-tête n'a ni cœurs ni avancement. Une carte retournée est `aria-disabled` et jamais `disabled`, pour garder le focus.
  Le gabarit marque la dernière carte touchée `data-focus` : `recreo.js` y met le focus, sans défiler, avant toute autre
  règle (M3m).

## Règles exécutables

Les règles d'`ADR-0005` gardent leur place. Les nouvelles arrivent avec le code, chacune avec son cas fautif.

| Règle | Où | Story |
|---|---|---|
| Toute `Manche` est jouée par une mécanique, qui a une famille | `ArchitectureTest`, `MecaniqueTest` | S2-1 |
| Chaque borne et chaque refus du schéma, dont `exigenceDeForme` (`P0402`) | `CatalogueYamlTest` | S2-1 |
| Acquis, cibles refusées, réponses recevables, 3 erreurs dès 4 cibles, 1 et 2 erreurs avec 2 et 3 cibles | `QuestionAAssocierTest` | S2-1 |
| M3g : 3-7 avec 7-3 est accepté, a-b avec b-c et c-d est refusé | `PlateauMemoryTest` | S2-1 |
| Tout jeu à associer servi se joue jusqu'à la réponse, et à la révélation dès 4 cibles | `JeuxJouablesTest` | S2-1 |
| Gestes, clavier, verrous et cibles refusées dans le navigateur | `AssocierTest` | S2-2 |
| M2m contre le bas limite d'`ADR-0007`, sauf phrases, images d'œuvres et support | `ControleDesItemsTest` | S2-2 |
| Chaque ligne du tableau de `MemoryEnCours` | `MemoryEnCoursTest` | S2-3 |
| Aucun texte de carte cachée, ni lecture d'une paire non trouvée, dans le HTML servi | `MemoryTest` | S2-3 |
| Des appuis rapides sur trois cartes sont tous joués, une fois chacun (B10) | `MemoryTest` | S2-3 |
| M3a dans tous les états, une carte sur deux lignes au plus | `ControleDesItemsTest` | S2-3 |

Pour se tromper sans être ignoré, un test décale chaque cible juste de 1, puis 2, puis 3 rangs, modulo le nombre de
cibles.

## Conséquences

- Aucun jeu `memory` n'entre au catalogue avant S2-3 : le type se charge, mais aucun écran ne le joue.
- `comparer-contenu.py` lit chaque paquet valide et chaque image dans `round-two`. S2-1 doit admettre un paquet neuf validé
  et une image neuve nommée par un tel paquet. `couples-r11.py` lit `items` et doit connaître `plateaux`.
- Un niveau autre que CP ou CM1 est refusé. Le CE1 demandera une valeur de `Niveau`, une règle de vies et ses bornes.
- Des œuvres à classer (`HDA-CM1-04`) demanderont des noms de fichiers neutres (H5).

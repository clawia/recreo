# ADR-0014 - Contrat du dénombrement

- **Date** : 2026-12-30
- **Auteur** : `theo-archi`
- **Statut** : Acceptée
- **Remplace** : `ADR-0012`
- **Complète** : `ADR-0008` (contrat), `ADR-0009` (contrôle d'écran) et `ADR-0013`, qui restent en vigueur

## Contexte

S3-6 fait marquer des objets, former des paquets de dix, puis choisir un nombre. Les critères sont N1 à N3 et M11a à M11m
(`criteres-prealables.md`), l'écran est fixé par T11 à T14 (`design-s03.md`). Le serveur doit retrouver les paquets de
l'enfant après une erreur (M11i) et ne peut pas croire la page sur M11g.

`ADR-0012` laissait « Quitter » puis « Continuer à jouer » effacer les paquets faits depuis la dernière réponse. M11m le
refuse (`P0761`). C'est la seule règle qui change.

## Décision

### Mécanique et paquet

| `mecanique` | Famille | Type joué | Type de paquet |
|---|---|---|---|
| `denombrer` | choisir (`DEC-0002`) | `QuestionADenombrer`, une `Question` | `collections` |

```yaml
type: collections
collections:
  - nombre: "47"
    distracteurs: ["46", "74"]   # deux
    indice: "..."                # obligatoire
```

L'objet est un jeton dessiné en SVG par le gabarit, le même pour tous les paquets : le schéma ne le choisit pas. Il n'y a
pas de clé `explication` : la phrase de M11j en tient lieu.

**Refusé au démarrage** :

| Règle | Vérifiée par |
|---|---|
| M11a : `nombre` de 21 à 79 | `QuestionADenombrer` |
| M11h : deux distracteurs, d'erreurs différentes | `QuestionADenombrer` |
| M11i : un chiffre dans l'`indice` ; « dix » s'écrit en lettres | `QuestionADenombrer` |
| M11a : 3 ou 4 collections, dont 1 ou 2 au-delà de 60, 200 objets au plus en tout | `Paquet` |
| M11h : chacune des trois erreurs sert au moins une fois | `Paquet` |
| Un niveau autre que CP | `Paquet` |
| M11a : `nombreDeManches` égal au nombre de collections | `Jeu` |

L'erreur visée se déduit du distracteur : `OBJET` (nombre plus ou moins 1), `PAQUET_OUBLIE` (nombre moins 10), `INVERSION`
(chiffres échangés). Tout autre distracteur est refusé. L'inversion l'est aussi quand les unités valent 0 ou sont égales
aux dizaines. Un distracteur ne correspond jamais à deux erreurs : une inversion change le nombre d'un multiple de 9.

`Mecanique.enPlateaux()` reste faux. `Ecran.unite()` rend « Collection » pour `denombrer`.

### Réponse et jugement

**Une réponse porte le nombre, puis, pour chaque objet dans l'ordre, l'emplacement de son paquet, de 0 à 6, ou `-` s'il est
seul**, séparés par une espace. Pour 21 objets : `"21 0 0 0 0 0 0 0 0 0 0 - 2 2 2 2 2 2 2 2 2 2"`. Un emplacement peut
rester vide entre deux paquets.

- **Recevable** : le nombre est proposé et n'est dans aucune réponse fausse ; il y a une valeur par objet ; chaque
  emplacement employé a exactement dix objets ; moins de dix objets sont seuls (M11g). Sinon l'envoi est sans effet (V7).
  Le même nombre avec d'autres paquets n'est donc pas une nouvelle réponse.
- **Juste** : le nombre est celui de la collection.
- `erreursAvantRevelation()` vaut 2 (M11i). `enonce()` et `reponseAPlacer()` sont vides. `melangee` mélange les trois
  nombres.
- `bonneReponse()` range les objets dans l'ordre, dix par emplacement. Elle est recevable et ne s'affiche jamais.
- `explication()` rend la phrase de M11j : « 4 paquets de dix et 7 : 47 », ou « 4 paquets de dix : 40 ».

`QuestionEnCours` gagne `derniereReponse()` : vide au départ, la réponse juste si la question est trouvée, sinon la dernière
fausse. Sans elle, les paquets de l'enfant seraient perdus à la confirmation. `Partie`, `PartieEnSession` et les routes ne
changent pas.

### Partage entre la page et le serveur

Marquer, grouper et défaire ne vivent que dans la page. `recreo.js` compte les marques pour former un paquet, comme il
compte les éléments à placer d'un plateau. Le serveur revérifie les paquets à la réponse.

`Ecran.denombrement()` rend un `Denombrement` : les objets avec leur emplacement, les 7 emplacements, les trois nombres avec
leur état, et si la collection est finie. Il se calcule depuis `derniereReponse()`. Le gabarit est `jeu/denombrer.html`.

| Marque du gabarit | Rôle |
|---|---|
| `form[data-plateau="denombrer"]` | la collection ; reprend les verrous d'`ADR-0008` |
| `button[data-objet="k"]` | un objet, `aria-pressed` ; sa case reste, en pointillés, quand il est dans un paquet |
| `button[data-grouper]` | « Faire un paquet », actif jusqu'à la fin de la collection (T12) |
| `button[data-paquet="e"]` | l'un des 7 emplacements, toujours servis ; `visibility: hidden` quand il est vide (T13) |
| `[data-message="refus"]`, `[data-message="attente"]` | les phrases de T12 et de T14, dans une zone `role="status"` de hauteur fixe, une visible au plus |
| `button[name=reponse][data-nombre="47"]` | un nombre, avec `data-garde` ; un appui envoie, sans « Valider » |

| Geste | Effet |
|---|---|
| Appui sur un objet | marque ou démarque ; le focus y reste (M11l) |
| « Faire un paquet », dix objets marqués | les dix passent en `visibility: hidden` et perdent leur marque ; ils vont au premier emplacement vide ; le focus reste sur le bouton |
| « Faire un paquet », sinon | rien ne bouge ; la phrase de refus s'affiche jusqu'au geste suivant |
| Appui sur un paquet | l'emplacement se vide ; ses objets reviennent marqués, en plus de ceux qui l'étaient ; le focus va au premier d'entre eux |

Après chaque geste, une même fonction met à jour les trois nombres. S'il reste moins de dix objets seuls, elle écrit leur
`value` au format ci-dessus et les active. Sinon, ils sont `disabled` et la phrase d'attente s'affiche, sauf pendant un
refus. Après une erreur, le serveur sert cet état, paquets compris. Les marques d'objets seuls sont alors perdues. Un
nombre déjà essayé reste `disabled` (E2).

- **Le verrou de 500 ms compare les objets, pas la distance** : le seuil de 30 px de `recreo.js` ignorerait deux appuis
  rapides de part et d'autre de l'écart de 8 px. Un second appui sur le même objet reste ignoré.
- Les objets n'ont pas `data-garde` : une marque de trop ne coûte rien.
- **Nom d'un objet** : « Ligne 2, place 5 » (M11d). Le serveur ignore le nombre de colonnes : il sert « Objet », et
  `recreo.js` écrit le nom à l'affichage et au changement de largeur. Un paquet se nomme « Paquet de dix », sans rang.
- Aucun total, nombre de paquets ou nombre d'objets marqués n'est écrit avant la fin, commentaires HTML compris.

### Quitter et continuer

« Quitter » ne charge plus de page dans le dénombrement : la question s'ouvre par-dessus la collection, qui reste dans la
page. Les paquets gardent donc leurs emplacements (M11m), et les marques d'objets seuls restent aussi.

- `jeu/denombrer.html` porte, hors du formulaire, un `<dialog data-quitter>` avec la phrase et les deux boutons de la vue
  « quitter ». « Continuer à jouer » est dans un `<form method="dialog">` : il ferme le dialogue, sans envoi. « Arrêter la
  partie » envoie `/partie/arret`, comme aujourd'hui.
- `recreo.js` : un appui sur « Quitter » appelle `showModal()` si l'écran contient ce dialogue, sinon le lien est suivi. Les
  autres mécaniques et la route `/partie/quitter` ne changent pas.
- Échap ferme aussi le dialogue, et le focus revient sur « Quitter ».
- Recharger la page efface tout depuis la dernière réponse, ce que M11m admet.

Écartés : envoyer chaque paquet au serveur, qui demande une route et un état de plus ; `sessionStorage`, car l'état d'une
partie vit dans la session HTTP (`CLAUDE.md`).

Essai jetable dans Chrome sans interface, sur une page réduite : après « Quitter » puis « Continuer à jouer », l'adresse, le
paquet et une marque sont inchangés, et le focus est sur « Quitter ». Non essayé sur Safari.

### Écran

- Ordre du document : verdict, consigne, collection, « Faire un paquet », message, paquets, nombres. Le paysage ne change
  que la position.
- 11 colonnes sous 700 px de large, 12 à partir de 700 : cases de 48 px, 8 px d'écart. Un paquet mesure 72 x 48 px et
  montre ses dix jetons. Aucun geste ne déplace un autre élément.
- À la confirmation et à la révélation, objets, paquets et nombres sont inactifs, et le nombre juste porte la marque
  « Réponse ». Le verdict donne la phrase de M11j.
- `fin.html` appelle `jeu/denombrer :: revision` : les paquets et les jetons seuls de `bonneReponse()`, puis cette phrase.

### États du contrôle d'écran

Collection entière, dix objets marqués, paquet refusé, paquets finis, après une erreur, trouvé, révélé (R13). Le deuxième,
le troisième et le quatrième s'obtiennent en appuyant dans le navigateur. M11k se mesure contre le bas limite d'`ADR-0009`,
à l'arrivée et paquets finis. Si elle échoue, la plus grande collection descend, jamais sous 61.

## Règles exécutables

Elles arrivent avec le code de S3-6, chacune avec son cas fautif.

| Règle | Où |
|---|---|
| Chaque refus du schéma, avec la valeur limite acceptée et la suivante refusée | `CatalogueYamlTest` |
| Réponses recevables : paquet de 9 ou de 11, dix objets seuls, objet manquant, emplacement 7, nombre déjà essayé avec d'autres paquets ; emplacement vide accepté ; phrase de M11j avec et sans unités | `QuestionADenombrerTest` |
| `derniereReponse()` au départ, après une erreur, trouvée, révélée | `QuestionEnCoursTest` |
| Tout jeu servi se joue jusqu'à la réponse et à la révélation | `JeuxJouablesTest` |
| Chaque ligne du tableau des gestes, au doigt et au clavier ; deux appuis rapides sur deux objets, à 8 px l'un de l'autre | `DenombrerTest` |
| M11i : après une erreur, les paquets sont aux mêmes emplacements, même avec un emplacement vide entre eux | `DenombrerTest` |
| M11m : deux paquets avec un emplacement vide entre eux, « Quitter », « Continuer à jouer », et les paquets sont aux mêmes emplacements ; de même avec Échap. Cas fautif : sans `showModal()`, le lien est suivi et le test échoue | `DenombrerTest` |
| M11d : dans le HTML servi et après les gestes, ni total ni compte dans un texte ou un nom accessible, hors des trois nombres | `DenombrerTest` |
| M11e (aucune ligne complète de 5 ou 10), M11f et M11k | `ControleDesItemsTest` |

## Conséquences

- Les `switch` et les listes d'états des tests de `bootstrap` reçoivent `QuestionADenombrer` dans le même commit (`P0541`).
- `couples-r11.py` et `comparer-contenu.py` doivent connaître le type `collections` : travail de `marc-dev`.
- Aucun jeu `denombrer` n'entre au catalogue avant son gabarit.
- Un autre objet que le jeton, ou une collection de plus de 79 objets, demande une nouvelle décision.

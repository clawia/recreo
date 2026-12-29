# ADR-0006 - Contrôle d'écran aux fenêtres de tablette

- **Date** : 2026-12-29
- **Auteur** : `theo-archi`
- **Statut** : Acceptée. `nadia-prof` et `ines-design` ne l'ont pas encore relue (S2-0)
- **Remplace** : `ADR-0004`, qui garde ses mesures du sprint 1

## Contexte

`DEC-0005` fait de la tablette la seule cible. `ADR-0004` contrôle à 360 x 640, un téléphone, et à 744 x 551, dont la
hauteur vient d'un ordinateur (`DEC-0040` de `round-two`).

## Décision

**Trois fenêtres**, en pixels CSS :

| Fenêtre | Appareil | Source | Pourquoi |
|---|---|---|---|
| 640 x 1024, portrait | Galaxy Tab S9 | descripteur `Galaxy Tab S9` de Playwright 1.66.1 | la plus étroite retenue, mise en page à une colonne |
| 744 x 1133, portrait | iPad mini 6e et 7e génération | `ios-resolution.com`, consulté le 2026-12-29 | l'iPad le plus étroit, mise en page à deux colonnes |
| 1024 x 640, paysage | Galaxy Tab S9 | descripteur `Galaxy Tab S9 landscape` de Playwright 1.66.1 | la plus basse retenue |

Les descripteurs se lisent dans `driver/package/lib/coreBundle.js` de l'artefact Maven
`com.microsoft.playwright:driver:1.66.1`, la version du `pom.xml` parent. L'API Java ne les expose pas : les tailles
sont écrites dans les tests. `recreo.css` passe à deux colonnes à 700 px, d'où deux fenêtres en portrait.

**Écartés** :

- `Nexus 7` (600 x 960) et `Blackberry PlayBook` (600 x 1024) : tablettes du début des années 2010, déjà écartées par
  `ines-design` sur `round-two`.
- `iPad (gen 11)` (656 x 944) : `ios-resolution.com` donne 820 x 1180 pour cet appareil. Les deux sources se
  contredisent, je ne sais pas laquelle est juste. 640 px couvre sa largeur, 1024 x 640 couvre son paysage (944 x 656) en
  hauteur, pas en largeur.
- `Galaxy Z Fold 6` et `7` : téléphones pliants.
- 1024 x 768 (iPad en paysage) : même largeur que 1024 x 640, moins basse.

**Le reste du contrôle ne change pas.** Il tourne dans `mvn verify` : chaque item de chaque jeu du catalogue, dans chaque
fenêtre, sur Chromium, avec 4 navigateurs en parallèle. Un item a trois états (avant réponse, avec l'indice, à la
révélation), ou deux quand une seule erreur révèle la réponse. De vraies erreurs sont jouées et l'écran est celui du
jeu. Le contrôleur du test est absent du fat jar. `controle-ecran.js` refuse ce qui ne tient pas D3, D4, D5 ou E7, et une
image absente.

**La liste des exceptions est fermée.** En ajouter une demande une nouvelle décision.

| Exception | Raison | Ce qui reste refusé |
|---|---|---|
| Un bouton de zone, et ce qu'il porte, recouvre un dessin | l'enfant touche le dessin (P3 de `design-s01.md`) | deux zones superposées, petites ou proches |
| `input[data-saisie]` défile horizontalement (`P0305`) | la réponse refusée se lit en entier dans la liste des refus (M9k) | un autre champ trop étroit |
| Un mot se coupe dans `data-coupure-permise` | M9k permet deux lignes à la réponse tapée | un mot coupé autour |
| La bande des rouleaux (`.bande`) est masquée ou recouverte | décor sans texte | un défaut sur le texte de la proposition |

## Mesure

Copie jetable du commit `e87e283a`, fenêtres changées dans les tests, poste local, 2026-12-29 :

- `ControleDesItemsTest` : 0 défaut sur les jeux servis aux trois fenêtres, en 210 s. `P0404` donne 172 s à deux fenêtres.
- `DesignationTest`, `ChoixTest`, `AccueilTest`, `GestesTest`, `SaisieTest`, `PartieTest` et `PartieParMecaniqueTest` :
  verts.
- `EcranTest` : un échec. Le cas fautif du défilement horizontal, un bloc de 400 px, ne déborde plus à 1024 px.

## Ce que le contrôle ne voit pas

- **Les barres du navigateur.** Les hauteurs sont celles de l'écran entier. 1024 x 640 laisse 128 px aux barres d'un iPad
  de 1024 x 768 et 104 px à celles d'un iPad mini (1133 x 744). Il n'en laisse aucun au Galaxy Tab S9 en paysage. La
  hauteur réelle n'est pas mesurée sur un appareil.
- Le clavier de l'appareil : la fenêtre qui l'imite reste celle de M9l, sans source pour une tablette.
- Un texte masqué par un pseudo-élément CSS ou un `clip-path`, un dessin coupé dans une image.
- L'écran pendant une animation ou un geste, et le défilement après une réponse.
- La confirmation d'une bonne réponse, l'écran de fin et un autre ordre des propositions, pour tous les items.
- Une zone qui ne couvre pas l'élément dessiné qu'elle désigne (M10b).
- Le rendu de Safari sur iPad, la lisibilité, les contrastes et le sens.

`nadia-prof` regarde ces points en jouant (R12).

## Règles exécutables

Elles gardent encore les anciennes fenêtres. S2-0 les change.

| Règle | Où |
|---|---|
| Tous les items sont affichés et sans défaut, un jeu fautif est nommé | `ControleDesItemsTest` |
| Une faute provoquée est détectée, dont un défilement horizontal à 1024 px | `EcranTest` |
| Des zones petites, proches ou superposées sont refusées | `DesignationTest` |
| Deux refus de 20 lettres larges ne créent aucun défaut | `SaisieTest` |

## Conséquences

- Tant que S2-0 n'est pas livrée, la CI verte ne prouve rien pour les fenêtres de cet ADR.
- Le bloc fautif d'`EcranTest` doit dépasser 1024 px, sinon la règle du défilement n'a plus de preuve.
- Une nouvelle mécanique apporte ses cas fautifs dans son commit.
- Un élément caché l'est par `visibility` ou `display`, sinon il compte comme superposé.

# ADR-0004 - Contrôle d'écran de tous les items et ses exceptions

- **Date** : 2026-12-28
- **Auteur** : `theo-archi`
- **Statut** : Remplacée par `ADR-0006`
- **Remplace** : `ADR-0002`, qui garde l'essai de faisabilité et le choix de Chromium

## Contexte

Le contrôle demandé par R13 est dans le dépôt depuis S1-3. `ADR-0002` comptait 66 additions, 0 + 0 compris,
et trois états pour chaque item. La désignation (S1-7) et la saisie (S1-6) ont demandé des exceptions qu'il
n'écrit pas.

## Décision

**Le contrôle tourne dans `mvn verify`** : chaque item de chaque jeu du catalogue, à 360 x 640 et 744 x 551, sur
Chromium, avec 4 navigateurs en parallèle. `controle-ecran.js` lit la position réelle des textes et des
éléments. Il refuse ce qui ne tient pas D4 ou D5, un texte de moins de 20 px (D3) et une image absente.

**Un item a trois états, ou deux** : avant réponse, avec l'indice, à la révélation. Quand une seule erreur
révèle la réponse, l'état avec indice n'existe pas.

**L'écran est celui du jeu.** Le contrôle joue de vraies erreurs, puis donne l'`Ecran` obtenu au gabarit du
jeu. Son contrôleur est dans `bootstrap/src/test`, absent du fat jar.

**La liste des exceptions est fermée.** En ajouter une demande une nouvelle décision.

| Exception | Raison | Ce qui reste refusé |
|---|---|---|
| Un bouton de zone, et ce qu'il porte, recouvre un dessin | l'enfant touche le dessin (P3 de `design-s01.md`) | deux zones superposées, petites ou proches |
| `input[data-saisie]` défile horizontalement (`P0305`) | la réponse refusée reste dans le champ (M9e) et se lit en entier dans la liste des refus (M9k) | un autre champ trop étroit |
| Un mot se coupe dans `data-coupure-permise` | M9k permet deux lignes à la réponse tapée | un mot coupé autour |
| La bande des rouleaux (`.bande`) est masquée ou recouverte | décor sans texte | un défaut sur le texte de la proposition |

## Mesure

Au commit `d05028a9`, compté dans les YAML par un script jetable :

| Type de paquet | Paquets | Items | dont à deux états | Affichages |
|---|---|---|---|---|
| `question` | 112 | 1 778 | 131 | 10 406 |
| `additions-bornees` | 1 | 65 | 0 | 390 |
| `designation` | 2 | 17 | 0 | 102 |
| `saisie` | 2 | 23 | 0 | 138 |
| **Total servi** | **117** | **1 883** | **131** | **11 036** |

Le test y ajoute les 160 affichages des paquets fictifs. En CI, `ControleDesItemsTest` a duré 152,7 s au commit
`5fdd230f` (run 52387815943), avant la désignation et la saisie.

## Ce que le contrôle ne voit pas

`nadia-prof` regarde elle-même, en jouant (R12) :

- un texte masqué par un pseudo-élément CSS ou un `clip-path`, un dessin coupé dans une image ;
- l'écran pendant une animation ou un geste, et le défilement après une réponse (E7) ;
- la confirmation d'une bonne réponse, l'écran de fin et un autre ordre des propositions, pour tous les items ;
- une zone qui ne couvre pas l'élément dessiné qu'elle désigne (M10b) ;
- le clavier de l'appareil, le rendu de Safari sur iPad, la lisibilité, les contrastes et le sens.

## Règles exécutables

| Règle | Où |
|---|---|
| Tous les items sont affichés et sans défaut, un jeu fautif est nommé | `ControleDesItemsTest` |
| Une faute provoquée est détectée, dont un champ étroit sans `data-saisie` | `EcranTest` |
| Des zones petites, proches ou superposées sont refusées | `DesignationTest` |
| Deux refus de 20 lettres larges ne créent aucun défaut à 360 px | `SaisieTest` |

## Conséquences

- Une nouvelle mécanique apporte ses cas fautifs dans son commit.
- Un élément caché l'est par `visibility` ou `display`, sinon il compte comme superposé.

# DEC-0002 - Saisie, désignation, et comptage du plafond de mécaniques

- **Type** : décision de produit
- **Date** : 2026-12-27
- **Auteur** : `camille-po`
- **Statut** : Acceptée, section 3 remplacée par `DEC-0003`

## 1. La saisie et la désignation sont reprises, au sprint 1

Sans elles, `round-three` atteint au plus **115 lignes sur 138** au lieu de 118 (CP 49/59, CM1 66/79).

| Ligne perdue | Paquet | Mécanique |
|---|---|---|
| `FRA-CP-09`, écrire de manière autonome un mot simple | `cp-mot-dicte` | saisie |
| `QLM-CP-11`, situer un lieu ou un objet sur un plan simple | `cp-plan-de-la-classe` | désignation |
| `QLM-CP-14`, situer des événements sur une frise | `cp-frise-de-la-journee` | désignation |

`MAT-CP-05` a un second jeu à choix et ne dépend pas de la saisie. Sur les six jeux de saisie et de
désignation de `round-two`, quatre sont en CP, aucun en CM1. Les deux autres sont hors périmètre.

Les réécrire dans une mécanique à choix, puzzle ou glisser-déposer donnerait un contenu neuf (R9), et
choisir un mot ne fait pas écrire ce mot. Les reprendre garde le texte validé (R1).

Elles viennent en fin de sprint 1, après les critères propres de `nadia-prof`. Si le sprint atteint son
plafond de tokens, elles passent au sprint 2 et l'objectif du sprint 1 devient 115.

## 2. Le plafond se compte par décision demandée à l'enfant

Le plafond de 40 % porte sur des **familles**, pas sur des noms de mécaniques.

| Famille | L'enfant | Mécaniques |
|---|---|---|
| choisir | choisit une réponse parmi des propositions | bandit manchot, texte à trou, quiz |
| classer | range des éléments en catégories ou en paires | associer |
| composer | construit un mot avec des tuiles | puzzle |
| ordonner | met des éléments dans l'ordre | glisser-déposer |
| mémoriser | retrouve des paires cachées | memory |
| situer | place un nombre sur une droite | droite graduée |
| écrire | tape la réponse | saisie |
| désigner | touche une zone d'une image | désignation |

- Un jeu qui pose une question avec une réponse à prendre dans une liste est de la famille « choisir »,
  quels que soient son nom, son décor et son geste, y compris glisser un mot dans un trou.
- Un jeu est une entrée de catalogue servie et validée. Un même paquet compte au plus une fois par
  famille.
- Le calcul se fait par niveau, sur le catalogue, à la clôture du sprint.

## 3. Le seuil n'est pas changé

Il reste à 40 %. Il n'est pas tenable au sprint 4 en l'état : voir `P0104`, qui porte la proposition à
soumettre à l'utilisatrice.

# Backlog

Les numéros V, E, M, D, C, R et G renvoient à `squad/conformite/criteres-prealables.md`. Les lignes et
leurs paquets sont dans [`matrice.md`](matrice.md). Les familles de jeux sont définies dans `DEC-0002`.

## Sprint 1

**Objectif** : 118 lignes sur 138 couvertes (CP 52/59, CM1 66/79). Une ligne est couverte quand son texte
est repris et son couple mécanique et type d'item validé (R15), avec un run de CI vert.

### Ordre et répartition

| Étape | `lea-dev` | `marc-dev` |
|---|---|---|
| 0 | S1-0 avec `theo-archi` | S1-0 avec `theo-archi` |
| 1 | S1-1 partie et vies | S1-2 design |
| 2 | S1-3 jeu à choix | S1-4 import du contenu |
| 3 | S1-6 saisie | S1-5 contrôle d'écran, S1-7 désignation |

`lea-dev` tient le domaine, l'application et les gabarits de jeu. `marc-dev` tient le gabarit commun, le
style, le contenu et les contrôles. S1-6 et S1-7 attendent les critères de `nadia-prof`.

### S1-0 - Contrat entre contenu et mécanique

En tant qu'élève, je veux que chaque jeu lise son contenu de la même façon. Transverse.

- Le schéma YAML est celui de `round-two` (`DEC-0001`).
- Un paquet CP et un paquet CM1 se chargent et se jouent dans un test, sans code propre au paquet.
- Chaque mécanique déclare sa famille de `DEC-0002`, et un test échoue si elle manque.

### S1-1 - Partie et vies

En tant qu'élève, je veux pouvoir me tromper et apprendre la réponse, afin de continuer à m'exercer.
Transverse.

- Des tests côté serveur vérifient V1 à V7 et V9 aux deux niveaux, puis E1 à E5 avec deux et trois
  propositions.
- E9 à E11 sont vérifiés par des tests d'acceptation.
- Aucun message ne contredit V6 ni E6.

### S1-2 - Design

En tant qu'élève, je veux lire et toucher sans peine sur un téléphone ou une tablette. Transverse.

- D1 à D11 et E7 sont tenus aux fenêtres 360 x 640 et 744 x 551.
- Un test calcule le contraste des couleurs déclarées (D1). Un test d'écran vérifie D4 à D6.
- La police est servie par l'application (D2).

### S1-3 - Jeu à choix

En tant qu'élève, je veux choisir ma réponse sur un écran qui montre tout ce qu'il faut pour répondre.

- **Mécanique** : choix, en deux présentations. Rouleaux (M1a à M1d) quand toutes les propositions font 12
  caractères au plus, carte-question sans le mot « aventure » (M8a, M8b) sinon. 76 des 113 paquets à choix
  ont au moins une proposition plus longue.
- **Lignes** : celles des 113 paquets à choix validés.
- E8 ne s'applique pas. E12 est tenu : texte à voix haute, texte support, tableau et image s'affichent.
- D10 : figures, quantités, monnaie et heures sont dessinées.

### S1-4 - Import du contenu validé

En tant qu'élève, je veux retrouver les exercices déjà validés.

- **Lignes** : les lignes « validé » et « validé sous réserve » de la matrice, hors `FRA-CP-09`,
  `QLM-CP-11` et `QLM-CP-14`.
- Les 113 paquets à choix validés sont importés, aucun paquet « non validé ».
- Une comparaison automatique avec `69d13a14` ne trouve aucune différence sur les champs de R1.
- Les validateurs sont génériques : aucune classe de test par paquet.
- R5 et R6 sont tenus avec la liste de réserves [`reserves.md`](reserves.md). R8 pour toute réserve corrigée.

### S1-5 - Contrôle d'écran de tous les items

En tant qu'élève, je veux qu'aucune question ne soit coupée ou cachée. Transverse.

- Le contrôle de R13 tourne en CI sur tous les paquets servis et échoue en nommant paquet, item, largeur
  et état.
- `nadia-prof` peut lister les couples de R11 et leur item le plus long (R12).

### S1-6 - Saisie

En tant qu'élève de CP, je veux écrire moi-même ma réponse, afin de montrer que je sais écrire le mot.

- **Lignes** : `FRA-CP-09`, et `MAT-CP-05` en second jeu. **Mécanique** : saisie.
- `cp-mot-dicte` et `cp-complements-10-saisie` sont importés selon R1.
- Sections 1 à 4, plus les critères propres à la saisie que `nadia-prof` écrit avant le code.

### S1-7 - Désignation

En tant qu'élève de CP, je veux toucher un endroit d'une image, afin de me repérer sur un plan et une
frise.

- **Lignes** : `QLM-CP-11`, `QLM-CP-14`. **Mécanique** : désignation.
- `cp-plan-de-la-classe` et `cp-frise-de-la-journee` sont importés selon R1.
- Sections 1 à 4, plus les critères propres à la désignation que `nadia-prof` écrit avant le code.

### Hors développement

| Tâche | Qui | Quand |
|---|---|---|
| Critères propres à la saisie et à la désignation | `nadia-prof` | avant l'étape 3 |
| Liste des réserves ouvertes des paquets sous réserve (R5), avec celles qui touchent l'exactitude (R6) | `camille-po` | avant S1-4 |
| Audit d'écran par couple (R12) | `nadia-prof` | après S1-5 |

Si le sprint atteint 2 millions de tokens générés, S1-6 et S1-7 passent au sprint 2.

## Sprints suivants

| Sprint | Contenu |
|---|---|
| 2 | Associer et memory (M2, M3, G1, G2), premiers contenus neufs (R9) |
| 3 | Glisser-déposer, puzzle, texte à trou (M4, M5, M6) |
| 4 | Droite graduée et quiz avec support (M7, M8), mesure du plafond de familles (`DEC-0003`) |
| 5 et suivants | Les 20 lignes restantes, puis `MAT-CM1-12` si elle est faisable |

## Questions ouvertes

| Question | Pour | Avant |
|---|---|---|
| `MAT-CM1-12` : une mécanique peut-elle faire poser au moins 3 éléments sur un quadrillage, à axes verticaux et horizontaux, en tenant L1 et L4 ? | `theo-archi` | le planning du sprint 5 |

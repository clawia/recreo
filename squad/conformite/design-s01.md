# Verdict sur la proposition de design du sprint 1

- **Juge** : `nadia-prof`, 2026-12-28, avant le code
- **Objet** : `squad/programme/design-s01-proposition.md` au commit `0bf6b834`
- **Critères** : `criteres-prealables.md`
- **Verdict** : **ACCEPTÉE**, sauf les huit points de la section 2. Chaque refus porte son arbitrage, qui
  remplace le texte de la proposition. Il n'y a pas de second passage : le code suit la proposition corrigée
  par ce fichier, et je juge ensuite l'écran en jouant (R12).

**Base** : lecture, puis une page jetable rendue sous Chromium avec Andika 7.000, les tailles de la
proposition et les textes de `round-two` à `69d13a14`. 2 023 items à choix, à 360 x 640 et 744 x 551 (sans
`cp-rapprocher-deux-oeuvres` ni `cp-additions-jusqu-a-10`). Les images et tableaux n'y sont pas affichés. La
page n'est pas dans le dépôt et n'est pas l'écran livré.

## 1. Les trois questions posées

**Rouleaux : acceptés.** Chaque rouleau porte une proposition et se touche. M1a à M1d et D11 sont tenus : 12
caractères au plus, rotation à l'arrivée seulement, formes sans chiffre, lettre ni signe, ni levier ni nom de
machine. La durée de rotation et la hauteur changent (A2, A3).

**Andika : acceptée, O et 0 compris (D2).** Au rendu, à 28 et 40 px, O est un rond large et 0 un ovale étroit ;
I, l et 1 ont trois formes différentes. Aucun item à choix ne propose O contre 0. Ni zéro barré, ni autre
police. Les empreintes SHA-256 des deux fichiers sont vérifiées.

**Verdict en haut, sous l'en-tête : accepté pour le jeu à choix et la désignation (E7).** Sur les 2 023 items,
en erreur et à la révélation, le verdict, l'indice et "Continuer" tiennent dans la fenêtre. Le plus bas finit
à 354 px sur 640 et à 323 px sur 551. En saisie, le verdict sous le bouton est refusé (A1).

D6 : sur la page jetable, les 809 items concernés finissent au plus bas à 515 px sur 640, et à 551 px avec A3.
Sur l'écran livré, D6 n'est pas tenu pour `cp-position-syllabe` (`P0401`).

## 2. Points refusés et arbitrages

### A1 - Saisie : place du verdict (E7), section 7

Refusé : avec deux réponses refusées, le verdict d'une dictée finit à 658 px sur 640. Le champ activé après
une erreur garde aussi le clavier ouvert, qui cache tout ce qui est sous le bouton.

À appliquer :

- Ordre : en-tête, **verdict**, bloc "Adulte", énoncé, réponses refusées, champ, "Valider".
- Le champ n'est **jamais** activé par la page, ni à l'arrivée ni après une erreur. La réponse refusée reste
  dedans (M9e). L'enfant touche le champ pour la corriger.
- Quand le champ devient actif, la page place le haut de l'énoncé en haut de la fenêtre (M9l). Avec deux refus
  de 20 lettres larges, de l'énoncé au bas du champ, il y a 332 px sur 360.
- Les réponses refusées sont côte à côte quand elles tiennent, sinon l'une sous l'autre.
- Les phrases "Écris ta réponse, puis appuie sur Valider." et "Tu as déjà essayé cette réponse. Change-la."
  s'affichent à la place du verdict, en haut.
- À la révélation, la ligne "La réponse : ..." de la section 4.3 n'est pas affichée : "La bonne réponse" la
  remplace. La réponse de l'enfant est seule dans son élément HTML (M9g).

### A2 - Double appui et rouleau qui tourne (V7), sections 4.3 et 5.1

Refusé : `hx-disabled-elt` ne protège que pendant l'envoi. Le verdict s'insère ensuite au-dessus des
propositions et les descend, de 140 px sur le premier item de
`cp-comparer-nombres`. Le second appui tombe alors sur une autre proposition et compte
une erreur. De même, un appui sur un rouleau qui tourne encore choisit une réponse que l'enfant n'a pas lue.

À appliquer :

- Pendant les **500 ms** qui suivent l'affichage d'un écran de jeu, tout appui ou touche sur une proposition,
  une zone, "Valider" ou "Continuer" est ignoré. Ce délai est le même partout, avec ou sans animation, et n'est
  pas contraire à D9. La page porte un attribut quand il est écoulé, pour que les tests l'attendent.
- Le dernier rouleau s'arrête à **0,5 s** au plus, et non 0,8 s. Toute proposition est donc lisible quand elle
  devient active.
- Le serveur ignore un envoi qui ne correspond plus à la question et au nombre d'essais en cours, et réaffiche
  l'état courant.

### A3 - Hauteur des rouleaux (D5), section 5.1

Refusé : un rouleau de 72 px ne contient pas la réponse à 28 px et "Essayé" à 20 px. Il en faut 81 dans ma
page, et le mot sort du cadre.

À appliquer : **84 px** dès l'arrivée, pour les rouleaux côte à côte et en colonne. L'écran garde ainsi sa
forme entre les essais. Dans la carte-question, 56 px reste un minimum et le bouton grandit avec son contenu.

### A4 - Taille des propositions (D3), sections 4 et 5.2

Refusé : au-delà de 12 caractères, la proposition passe à 20 px. "quatre-vingt-douze", "soixante et onze" ou
"l'interrupteur" sont des nombres et des mots isolés, qui demandent 28 px.

À appliquer : **28 px jusqu'à 20 caractères**, 20 px au-delà. Le seuil de 12 ne sert plus qu'à choisir entre
rouleaux et carte-question. Mesuré : aucun débordement, le plus large ("Auvergne-Rhône-Alpes") fait 298 px.

### A5 - Contour des zones (M10d), section 8

Refusé : un trait encre de 2 px se confond avec le dessin, tracé en `#1c2733`. Autour de l'armoire, on ne voit
qu'un seul rectangle.

À appliquer : trait plein **`--bleu-fonce` de 3 px**, identique pour toutes les zones, au survol aussi. Le focus
garde le contour encre commun. Les états "essayée" et "juste" sont acceptés tels quels.

### A6 - Écran de fin (E10, E12), section 9

Refusé : l'énoncé et la réponse ne suffisent pas à revoir une question. Les 20 items de
`cm1-lire-et-restituer` demandent tous "De quoi parle ce texte ?", et "La réponse : l'image 2" ne dit rien sans
les images.

À appliquer, pour chaque question révélée, avant "La réponse : ..." :

| L'item a | L'écran de fin montre |
|---|---|
| une image | l'image, 120 px de haut au moins |
| des œuvres au choix | l'œuvre modèle et la bonne œuvre, côte à côte, à la place de "La réponse : l'image 2" |
| un texte à voix haute | ce texte, dans le bloc "Adulte" ouvert |
| un texte support ou un tableau | un bouton "Revoir le texte" ou "Revoir le tableau", replié (`<details>`) |
| un mot désigné | l'énoncé avec le mot marqué comme pendant la question |

Au singulier : "Tu as trouvé 1 question du premier coup." et "Tu as joué 1 question."

### A7 - Réponse placée dans l'énoncé (C6), section 4.3

Refusé tel quel : "___, elle est arrivée en retard" deviendrait "donc, elle est arrivée en retard".

À appliquer :

- "___" est remplacé par la réponse. Si le trou commence l'énoncé ou suit un point, un point d'interrogation
  ou un point d'exclamation, la première lettre prend une majuscule **dans l'énoncé seulement**.
- "?" n'est remplacé que si l'énoncé contient "=" et que ce "?" est isolé par des espaces ou par la fin du
  texte. Cette règle ne retient que les opérations des paquets à choix lus.
- Dans tous les autres cas, l'énoncé ne change pas.

### A8 - Clavier après une réponse (D8), sections 4.2 et 4.3

Refusé par omission : l'échange htmx supprime le bouton actif. Un enfant au clavier perd sa place et un lecteur
d'écran n'annonce pas forcément un `role="status"` inséré avec son texte.

À appliquer : après une réponse, le focus va au **bloc du verdict** (`tabindex="-1"`). Après "Continuer", il va
au bloc de l'énoncé. Il ne va jamais de lui-même sur "Continuer", car une touche Entrée maintenue passerait
l'explication. Placer le focus ne fait pas défiler la page, qui est remise en haut.

## 3. Précisions, sans refus

- **P1** Les rouleaux sont côte à côte quand **toutes les propositions du paquet** font 4 caractères au plus, ou
  6 au plus si tous les items du paquet ont un texte à voix haute (`P0401`). La disposition ne change pas d'une
  question à l'autre.
- **P2** Œuvres au choix : chaque image fait au moins 148 px de large à 360 px. Je juge à l'écran si les traits
  de pinceau se voient ; la question porte sur eux.
- **P3** D5 en désignation : un bouton de zone, sa croix et sa pastille peuvent recouvrir le dessin de leur
  propre zone. Deux zones ne se recouvrent jamais. L'exception demandée à `theo-archi` est donc justifiée, comme
  celle de M9k.
- **P4** M10b : un trait peut dépasser de son cadre de 2 px au plus à 360 px. Sur le plan, la chaise du bureau et
  l'armoire sont à 6,7 px l'une de l'autre et D4 en demande 8. D4 l'emporte. Les cadres à corriger
  sont dans `P0201`, complété de quatre écarts.
- **P5** En désignation, "Continuer" est à droite du libellé sous le dessin. Si la place manque, le libellé passe sur
  deux lignes et "Continuer" reste à droite. Après la réponse, la consigne n'est plus affichée, l'énoncé reste
  (`P0421`).

## 4. Accepté sans changement

Couleurs et contrastes : les 14 fonds et les 5 bordures recalculés donnent les valeurs annoncées (D1). Sont
acceptés aussi l'en-tête et les cœurs (V5, V6, D10), les textes des verdicts (E1, E3 à E6), les états des
propositions (E2, D7), l'écran pour quitter (E11), la session perdue, la fin au CM1 à 0 cœur (V4) et le
"Voir le mot" replié (M9h).

## 5. Ce que ce verdict ne couvre pas

Je n'ai pas vu de page réelle, d'image, d'œuvre, de tableau, d'écran de fin, d'animation, ni d'iPad ou de
clavier d'appareil. Je les juge à l'audit (R12). L'arborescence de navigation n'est pas proposée, donc pas jugée.

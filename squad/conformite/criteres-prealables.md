# Critères préalables de nadia-prof

Écrits le 2026-12-27, avant tout code. Un refus de ma part cite un numéro de ce fichier. Ce que je
découvre en plus devient une réserve datée, jamais un refus. M9 (saisie) et M10 (désignation) sont ajoutés le
2026-12-28, avant leur code. Les fenêtres de tablette, M2d à M2n, M3f à M3m et la section 8 sont ajoutés le
2026-12-29, avant le code du sprint 2. G3 à G9, M4e à M4j, M5e à M5j, M6d à M6h, M11 et la section 9 sont ajoutés le
2026-12-30, avant le code du sprint 3. M7g à M7q, M8c à M8f, A5 à A9 et la section 10 sont ajoutés le 2026-12-31, avant le
code du sprint 4. Les sections 11 et 12 et la précision de L3 sont ajoutées le 2027-01-01, avant le code du sprint 5.
La section 14 est ajoutée le 2027-01-01, avant la correction de S7-1. La section 15 est ajoutée le 2027-01-01, avant le code et
les contenus de S7-3 à S7-8. La section 16 est ajoutée le 2027-01-02, avant les contenus de S8-3 à S8-6. La section 17 est
ajoutée le 2027-01-02, avant les contenus de S9-1 à S9-4.

Les sections 1 à 5 citent le CP et le CM1. Les valeurs du CM2 sont en sections 12 et 15.

**Base de l'avis : lecture, pas jeu.** J'ai lu dans `main` le moteur (`GameSession`, `SessionEngine`), les
huit mécaniques, leurs gabarits, `app.css`, les scripts et quelques contenus. Je n'ai lancé ni `main` ni
`round-two`. Les largeurs citées pour `main` sont calculées depuis `app.css`.

**Fenêtres d'audit** : les trois d'`ADR-0009`, **acceptées** le 2026-12-29 : 640 x 1024, 744 x 1133 et 1024 x 640.
« Les trois fenêtres » désigne celles-là dans tout ce fichier. Une taille « à 360 px » de `design-s01.md` se lit
désormais à 640 px. Deux conditions :

- **F1, barres du navigateur.** En 1024 x 640, tout ce qui doit être visible « sans défiler » finit à **551 px au
  plus**, la hauteur déjà tenue au sprint 1. Cette marge de 89 px n'est pas mesurée sur un appareil. Seul indice :
  les descripteurs `Galaxy Z Fold` de Playwright retirent 76 px à la hauteur de l'écran.
- **F2, clavier ouvert.** La fenêtre de M9l devient **1024 x 360**. 360 est ici une hauteur, sans source pour une
  tablette. Mesuré le 2026-12-29 sur l'écran livré, avec deux refus de 20 caractères : de l'énoncé au bas du
  champ, 277 px en calcul et 294 px en dictée, aux trois largeurs. Si le clavier et les barres laissent moins de
  294 px, M9l n'est plus tenu dans ce cas.

F1 et F2 restent une **réserve ouverte** jusqu'à une mesure sur une vraie tablette en paysage. Elle ne bloque pas
S2-0.

## 1. Vies

Dans `main`, chaque erreur retire un cœur et la partie s'arrête à l'erreur qui suit le dernier cœur, sans
indice et sans donner la réponse. L'enfant qui a le plus besoin de s'exercer joue le moins et part sans
savoir. **Je refuse cette règle et j'accepte les cœurs sous la suivante.**

| N° | Critère | CP | CM1 |
|---|---|---|---|
| V1 | Cœurs au départ | 3 | 3 |
| V2 | Un cœur est perdu quand la réponse doit être révélée (E3), pas à chaque erreur. Un cœur au plus par question | oui | oui |
| V3 | Une question trouvée du premier coup rend un cœur, sans dépasser 3 | oui | non |
| V4 | À 0 cœur | la partie continue jusqu'à la dernière question | la partie s'arrête, après la révélation et son bouton "Continuer" |

- **V5** Les cœurs perdus restent visibles, vidés. Pas de cœur brisé. Le nombre restant est lisible sans la
  couleur et annoncé aux lecteurs d'écran.
- **V6** Aucun texte ne dit "perdu", "game over" ou "plus de cœur".
- **V7** Une réponse déjà essayée, une validation incomplète ou un double appui ne coûtent rien.
- **V8** Le memory n'a pas de cœurs : retourner une carte inconnue relève du hasard, pas d'une erreur.
- **V9** La règle est choisie par le niveau du jeu et calculée côté serveur.

Pourquoi l'arrêt au CM1 et pas au CP : trois questions ratées malgré l'aide indiquent à un élève de CM1
qu'il doit revoir ces réponses et recommencer. À 6 ans, l'arrêt coupe surtout l'entraînement à la lecture.

## 2. Erreur, indice, révélation, fin de partie

Communs à toutes les mécaniques, sauf exception écrite en M3 pour le memory.

- **E1** Première erreur : la question reste, l'indice de l'item s'affiche, l'enfant peut réessayer.
  Un indice neuf aide à chercher et ne contient pas la réponse. Les indices déjà validés sur `round-two`
  sont gardés tels quels.
- **E2** Une proposition fausse déjà essayée reste lisible, marquée autrement que par la couleur, et n'est
  plus active.
- **E3** La réponse est révélée à la troisième erreur, ou dès qu'il ne reste qu'une proposition active.
  Donc deux erreurs pour trois propositions et une seule pour deux propositions. Dans ce dernier cas,
  l'indice s'affiche avec la révélation.
- **E4** La révélation montre la bonne réponse à sa place, dans la question ou sur le plateau, avec
  l'explication de l'item quand il en a une. L'enfant avance par un bouton "Continuer", sans minuterie.
- **E5** Une bonne réponse est confirmée **sur sa propre question**, avec l'explication de l'item quand il en
  a une, puis l'enfant appuie sur "Continuer".
  Dans `main`, "Bravo" s'affiche sous la question suivante : refusé.
- **E6** Le message dit vrai : "Presque" est interdit, sauf si le serveur a vérifié que la réponse est
  partiellement juste. Aucun message ne juge l'enfant.
- **E7** Aux trois fenêtres, après chaque réponse, le verdict et l'indice sont visibles sans que l'enfant défile. Un défilement
  automatique convient si la question reste atteignable.
- **E8** Sur un plateau (M2, M4, M5), les éléments bien placés restent en place après une erreur. "Valider"
  n'est actif que lorsque tout est placé.
- **E9** Une partie compte 10 questions au plus, sans répétition. Sur M2, M4 et M5, 3 à 5 plateaux ; au
  memory, un seul. L'avancement s'écrit "Question 3 sur 10".
- **E10** L'écran de fin dit combien de questions ont été trouvées du premier coup et combien ont été
  jouées, en deux phrases séparées. Il montre les questions révélées avec leur réponse. Ni points, ni note,
  ni fraction, ni pourcentage. Boutons "Rejouer" et "Les jeux".
- **E11** Quitter une partie en cours demande une confirmation. Une session perdue affiche une phrase
  simple et un chemin vers les jeux.
- **E12** Le texte que l'adulte lit à voix haute est séparé de ce que l'enfant lit et porte la mention
  "Adulte". Les textes supports, tableaux, images et mots désignés d'un item sont tous affichés.

## 3. Contenu

- **C1** Aucune erreur de fait. Une seule réponse juste, ou toutes les réponses justes acceptées.
- **C2** La tâche travaille la compétence annoncée de la ligne du référentiel, au niveau annoncé.
- **C3** Les distracteurs sont plausibles, de même nature que la réponse, et ne la trahissent pas par la
  longueur ou la grammaire.
- **C4** Une consigne neuve tient en une phrase, de 12 mots au plus au CP et de 20 mots au plus au CM1. Les
  consignes déjà validées sur `round-two` ne sont pas concernées.
- **C5** Pas de stéréotype, de contexte supposé commun à toutes les familles, ni de ton condescendant.
- **C6** Le français est correct et accentué. Dans `main`, "Reessaie" et "coeur" : refusés.

## 4. Design de main

**Accepté** : fond crème, cartes blanches arrondies, couleurs vives, gros boutons, carte-question, cartes à
retourner, tuiles, étoiles et cœurs, titres courts, animations brèves.

- **D1** Contraste d'au moins 4,5 pour tout texte. **Le blanc sur les couleurs de `main` est refusé** :
  2,78 sur le rouge, 2,48 sur le bleu, 2,01 sur le vert, 1,90 sur l'orange. L'encre `#2b2d42` convient sur
  ces quatre fonds (4,86 à 7,09). Une bordure ou un repère nécessaire au jeu atteint 3.
- **D2** Police embarquée dans l'application, identique sur tous les appareils, avec tous les accents et
  "œ", où I, l et 1 se distinguent, ainsi que O et 0. Comic Sans est refusée comme police principale :
  `main` la demande à l'appareil sans la fournir. Une police ronde du même esprit est acceptée.
- **D3** Tailles minimales : 20 px pour tout texte lu par l'enfant, 24 px pour la consigne et la question,
  28 px pour un mot ou un nombre isolé à lire. Les descriptions à 15 px de `main` sont refusées. Pas de
  phrase en capitales ni de texte justifié.
- **D4** Toute cible mesure au moins 48 x 48 px, avec 8 px entre deux cibles.
- **D5** Aux trois fenêtres : aucun défilement horizontal, aucun texte ni mot coupé, aucun élément superposé.
  D'après le calcul, la flèche de retour de `main` recouvre le score : refusé.
- **D6** Aux trois fenêtres, la consigne, la question et toutes les propositions sont visibles sans défiler quand
  l'item n'a ni texte support ni image, que son énoncé fait 80 caractères au plus et qu'il a trois
  propositions de 12 caractères au plus. Le bloc "Adulte" n'est pas un texte support : D6 vise aussi ces items.
  D6 se mesure à l'arrivée de la question ; après une réponse, E7 s'applique.
- **D7** Juste et faux se distinguent par un mot et une forme, pas seulement par la couleur.
- **D8** Tout se joue au doigt et au clavier, avec un indicateur de focus visible.
- **D9** Une animation dure 1,5 s au plus, ne bloque pas la réponse et disparaît si l'appareil demande moins
  de mouvement. Aucun clignotement.
- **D10** Emoji acceptés en décor, jamais seuls pour porter une information. Dans un contenu, seulement si
  l'image ne peut recevoir qu'un nom pour l'enfant. Figures géométriques, quantités, monnaie et heures
  sont dessinées en SVG ou CSS : `main` présente un carré orange comme "rectangle".
- **D11** Pas de référence au jeu d'argent : ni pièce, ni diamant, ni "jackpot", ni "7" de casino, ni
  enseigne de machine à sous.

## 5. Mécaniques

Les sections 1 à 4 s'appliquent à toutes. Aucune n'est refusée, **toutes sont acceptées sous condition**.

| N° | Mécanique | Niveaux | Compétences servies |
|---|---|---|---|
| M1 | Bandit manchot | CP, CM1 | répondre à un calcul, un signe, un mot ou un son isolé |
| M2 | Associer | CP, CM1 | classer, relier deux représentations, vocabulaire |
| M3 | Memory | CP, CM1 | revoir des couples déjà appris ; ne couvre seul aucune ligne |
| M4 | Puzzle | CP, CM1 | encoder ou orthographier un mot |
| M5 | Glisser-déposer | CP, CM1 | ordonner nombres, mots d'une phrase, étapes, événements |
| M6 | Texte à trou | CP, CM1 | mot juste, accord, conjugaison, homophones, compréhension d'une phrase |
| M7 | Droite graduée | CP, CM1 | situer un nombre ; une fraction au CM1 |
| M8 | Quiz aventure | CP, CM1 | question en phrase, texte support, document, image |
| M9 | Saisie | CP ; CM1 pour un nombre (section 16) | écrire un mot dicté, écrire le résultat d'un calcul |
| M10 | Désignation | CP | situer un objet sur un plan, un moment sur une frise |
| M11 | Dénombrer | CP | compter une collection en formant des paquets de dix |

**Gestes (M2, M4, M5)**. `main` n'offre que le glisser natif du navigateur.

- **G1** Tout déplacement se fait aussi en deux appuis : l'élément, puis sa place. Un élément posé se
  reprend.
- **G2** Un geste manqué remet l'élément à sa place et ne compte pas comme une erreur.

**Plateaux à emplacements (M4, M5)**. « Élément » désigne une tuile ou un élément à ranger. E8 s'applique.

| N° | Critère | Vérification |
|---|---|---|
| G3 | Au départ, tous les emplacements sont vides et les éléments sont dans la réserve, tirés au sort. En M5, jamais dans l'ordre juste (M5d). En M4, le tirage peut donner le mot (O5) | Test |
| G4 | Une erreur est un appui sur "Valider" avec au moins un élément mal placé. Un plateau coûte au plus un cœur (V2). Révélation à la troisième validation fausse. Sous 4 textes différents, G6 la rend impossible : accepté (`P0503`) | Test |
| G5 | Un élément est juste quand il est à son rang. Les justes restent, marqués par une forme, et ne bougent plus. Les autres reviennent dans la réserve. Le message dit combien il en reste à replacer | Test et jeu |
| G6 | Quand un élément est choisi, les emplacements déjà refusés pour lui sont marqués par une forme et inactifs (M2g). Un appui dessus ne compte pas | Test et jeu |
| G7 | À la révélation, chaque élément est à sa place. Ceux que l'enfant n'avait pas trouvés portent une marque différente, et l'explication du plateau s'affiche s'il en a une. L'écran de fin montre chaque plateau révélé, rangé | Test et jeu |
| G8 | Plateau vide, aux trois fenêtres : l'énoncé ou l'image, la réserve, tous les emplacements et "Valider" sont visibles sans défiler. Seule exception : un plateau dont un élément dépasse 20 caractères, ou qui a un texte support. Choisir ou poser un élément ne déplace rien d'autre | Test d'écran |
| G9 | Un élément posé annonce son rang ("place 2 sur 4") au lecteur d'écran. Tout se joue au clavier, et le focus reste sur le plateau après une pose | Test et jeu |

**Bandit manchot**

- **M1a** Les rouleaux portent des éléments de 12 caractères au plus, visibles en entier. Une phrase va en
  M6 ou M8, car le rouleau de `main` la coupe.
- **M1b** Les rouleaux tournent à l'arrivée d'une question, jamais après une erreur. `main` les relance.
- **M1c** Les symboles qui défilent ne sont ni des chiffres, ni des lettres, ni des signes.
- **M1d** Le nom affiché à l'enfant n'est pas "bandit manchot".

**Associer**

- **M2a** Pour classer : 4 à 6 éléments et 2 ou 3 catégories au CP, 6 à 8 éléments et 2 à 4 catégories au
  CM1.
- **M2b** Pour relier un à un : 4 paires au plus au CP et 6 au CM1, avec au moins une cible en trop. Sans
  elle, la dernière paire se trouve sans réfléchir.
- **M2c** Un élément n'a qu'une cible juste dans son plateau.

| N° | Critère | Vérification |
|---|---|---|
| M2d | Une erreur est un appui sur "Valider" avec au moins un élément mal placé, quel que soit leur nombre. Un plateau coûte au plus un cœur (V2) | Test |
| M2e | E8 : les éléments justes restent, marqués par une forme, et ne bougent plus. Les autres reviennent dans la réserve. Le message dit combien il en reste à replacer | Test et jeu |
| M2f | E3 sur un plateau : révélation à la **troisième** validation fausse, jamais avant, même avec deux catégories. Replacer soi-même un élément après l'indice est une correction, l'enfant doit pouvoir la faire. Avec 2 ou 3 cibles, M2g rend la troisième erreur impossible : l'enfant finit le plateau lui-même, sans révélation ni cœur perdu. C'est accepté aux deux niveaux (`P0503`) | Test |
| M2g | V7 et E2 sur un plateau : quand un élément est choisi, les cibles déjà refusées pour lui sont marquées par une forme et inactives. Un appui dessus ne compte pas | Test et jeu |
| M2h | Un indice par plateau. Il rappelle comment décider (le critère de la catégorie ou du lien) et ne place aucun élément | Lecture |
| M2i | À la révélation, possible dès 4 cibles (M2f), chaque élément est à sa place. Ceux que l'enfant n'avait pas trouvés portent une marque différente, et l'explication du plateau dit pourquoi | Test et jeu |
| M2j | La cible en trop de M2b est fausse pour tous les éléments et de même nature que les autres. L'écran prévient qu'il en restera une, sans dire laquelle | Lecture et jeu |
| M2k | Aucune catégorie n'est vide à la fin. L'écran n'annonce pas combien d'éléments elle attend. L'ordre de la réserve est tiré au sort | Test |
| M2l | Un élément fait 20 caractères au plus, à 28 px. Une phrase est admise jusqu'à 60 caractères, à 20 px au moins, avec 6 éléments au plus. Une image d'œuvre fait au moins 148 px de large, avec 6 éléments au plus | Test et jeu |
| M2m | Plateau vide : la consigne, les éléments, toutes les cibles et "Valider" sont visibles sans défiler. Exceptions, où défiler est admis : les plateaux de phrases, d'œuvres ou avec un support | Test d'écran |
| M2n | Le nom de chaque cible reste écrit pendant tout le plateau. Pour un lecteur d'écran, un élément posé annonce sa cible. L'avancement et l'écran de fin comptent des plateaux, et E10 montre chaque plateau révélé, rangé | Test et jeu |

**Memory**

- **M3a** 4 à 6 paires au CP, 6 à 8 au CM1, plateau entier visible sans défiler aux trois fenêtres.
- **M3b** Deux cartes différentes restent visibles jusqu'à l'appui suivant de l'enfant. Les 0,8 s de `main`
  ne laissent pas à un élève de CP le temps de lire.
- **M3c** Une paire trouvée reste affichée et se lit ensemble, par exemple "6 x 7 = 42".
- **M3d** Après 6 essais de suite sans paire, un bouton propose de montrer une paire. E1 à E4 et E10 ne
  s'appliquent pas : l'écran de fin dit seulement que toutes les paires sont trouvées.
- **M3e** Deux cartes qui vont ensemble par le sens sont toujours acceptées.

| N° | Critère | Vérification |
|---|---|---|
| M3f | Le contenu d'une carte cachée est absent du HTML, de son nom accessible et des noms de fichiers d'image. Elle s'annonce par sa position | Test sur le HTML servi |
| M3g | Quelles que soient les paires acceptées par M3e, le plateau peut toujours être fini. Un contenu qui ne le permet pas est corrigé | Test et lecture |
| M3h | Les deux cartes d'une paire sont différentes : retrouver deux cartes identiques ne travaille que la mémoire. La consigne dit ce qui va ensemble, par exemple un calcul et son résultat | Test et lecture |
| M3i | Les paires viennent d'un contenu déjà validé et servi ailleurs au même niveau, car le memory n'a pas d'indice. R9 et R10 s'appliquent | Lecture |
| M3j | Une carte ne change jamais de place ni de taille. Une carte déjà retournée ou trouvée ne réagit pas et ne compte pas comme un essai. L'appui qui cache deux cartes différentes retourne aussi la carte cachée touchée | Test et jeu |
| M3k | M3c : la paire se lit réunie au moment où elle est trouvée, puis dans une liste jusqu'à la fin. La liste peut demander de défiler, pas le plateau | Test et jeu |
| M3l | L'aide de M3d n'est jamais imposée. La paire montrée reste affichée comme trouvée, et le compte repart à 0. Deux cartes différentes ne sont pas appelées une erreur. Aucun nombre d'essais n'est affiché, ni en jeu ni à la fin | Test et jeu |
| M3m | Le texte d'une carte est à 28 px au moins, sur deux lignes au plus. Au clavier, le focus reste sur la carte retournée et son contenu est annoncé | Test et jeu |

**Puzzle**

- **M4a** Au CP, une tuile porte un graphème ou une syllabe : "ch" n'est pas séparé en "c" et "h". 2 à 5
  tuiles, dont au moins 2 à placer. Le mot à écrire est donné par une image sans ambiguïté ou par la voix de l'adulte.
- **M4b** Au CM1, une définition donne le mot et au moins une tuile en trop correspond à une erreur
  d'orthographe plausible.
- **M4c** Les emplacements d'un mot tiennent sur une seule ligne à 640 px. Sinon, le mot sort du paquet.
- **M4d** L'image ou la définition est l'énoncé. L'indice de E1 est un autre texte.

| N° | Critère | Vérification |
|---|---|---|
| M4e | Tuiles en trop : 0 ou 1 au CP, 1 ou 2 au CM1. Au CM1, 3 à 8 emplacements. S'il doit rester des tuiles, l'écran dit combien, sans dire lesquelles. "Valider" est actif quand tous les emplacements sont remplis | Test |
| M4f | Deux tuiles qui portent le même texte sont interchangeables, pour le juste comme pour G6 | Test |
| M4g | Une tuile en trop vise l'erreur que le mot fait faire : au CP un graphème concurrent ("on" pour "ou"), au CM1 une graphie de même son ("sion" pour "tion") ou un accent. Aucun autre mot juste pour l'énoncé ne se forme avec les tuiles | Lecture |
| M4h | Tuiles et mot en minuscules, avec leurs accents. Majuscule aux seuls noms propres. Une tuile mesure au moins 48 x 48 px, à 28 px (D4, M4c) | Test d'écran |
| M4i | Avant la fin du plateau, le mot entier n'est ni dans l'énoncé, ni dans l'indice, ni dans le texte alternatif, ni ailleurs dans le texte ou les noms accessibles de la page. Seule exception : le bloc "Adulte", replié (M9h). Ni la définition ni l'indice n'emploie un mot de la même famille | Test pour le mot, lecture pour la famille |
| M4j | À la confirmation et à la révélation, le mot se lit aussi d'un seul tenant, sans séparation entre les tuiles, avec son article s'il en a un | Test et jeu |

Une image que l'enfant peut nommer autrement ("rond" pour "cercle") est accompagnée de la voix de l'adulte. Pour un mot
anglais, le mot français peut servir de définition.

**Glisser-déposer**

- **M5a** 3 à 5 éléments au CP, 4 à 6 au CM1. Une phrase peut avoir une tuile de plus.
- **M5b** Pour un rangement, le sens est écrit aux deux bouts, par exemple "le plus petit" et "le plus
  grand".
- **M5c** Un seul ordre est juste, ou tous les ordres justes sont acceptés. Deux périodes historiques qui se
  chevauchent ne sont pas dans le même plateau.
- **M5d** La disposition de départ n'est jamais l'ordre juste.

« Une tuile de plus » en M5a : une phrase va jusqu'à 6 éléments au CP et 7 au CM1.

| N° | Critère | Vérification |
|---|---|---|
| M5e | Au sprint 3, chaque plateau a un seul ordre juste. Dans un rangement, deux éléments égaux (1/2 et 2/4, 1 m et 100 cm) ou simultanés ne sont pas dans le même plateau | Test pour les doublons de texte, lecture pour le reste |
| M5f | Une suite qui recommence (jours, mois, saisons) a son point de départ écrit. Une suite de jours ne passe pas de dimanche à lundi, une suite de mois ne passe pas de décembre à janvier | Lecture |
| M5g | Aucun élément ne porte son rang : ni date, ni "d'abord", ni numéro. Un plateau de faits datés a une explication, qui donne les dates | Lecture |
| M5h | L'ordre vient des faits, pas des habitudes d'une famille (C5). Un ordre qui peut changer d'une maison à l'autre est donné par un texte support, affiché pendant tout le plateau | Lecture et jeu |
| M5i | Les emplacements d'un rangement sont sur une seule ligne ou une seule colonne. Ceux d'une phrase peuvent aller à la ligne. Les deux bouts de M5b restent écrits pendant tout le plateau, aussi pour des étapes ("au début", "à la fin") | Test d'écran et jeu |
| M5j | Un élément suit M2l : 20 caractères au plus à 28 px, ou 60 au plus à 20 px | Test |

**Texte à trou**

- **M6a** Un seul trou par question. Le mot juste s'affiche dans la phrase, à la confirmation et à la
  révélation.
- **M6b** La phrase reste entière à l'écran pendant tous les essais.
- **M6c** Un distracteur est exclu par la compétence visée, pas par un mot voisin comme "l'" ou "une". Pour les 7 paquets
  repris avec leur texte (R4), M6c n'est pas un motif de refus.

| N° | Critère | Vérification |
|---|---|---|
| M6d | Un mot faux ne reste jamais dans la phrase : après une erreur, le trou est vide et le mot essayé est marqué dans la liste (E2). Si le mot se pose avant "Valider", en changer est libre | Test et jeu |
| M6e | 2, 3 ou 4 propositions, avec E3 : révélation à la première, deuxième ou troisième erreur | Test |
| M6f | En tête de phrase, le mot posé prend sa majuscule ("Donc, elle est arrivée"). La liste garde le texte du YAML | Test |
| M6g | Le trou est un emplacement visible (contraste 3), de même largeur quel que soit le mot juste, et s'annonce "mot à trouver" au lecteur d'écran. Le mot posé est marqué par une forme | Test et jeu |
| M6h | La phrase entière et toutes les propositions sont visibles ensemble sans défiler aux trois fenêtres, à l'arrivée et après une erreur | Test d'écran |

**Droite graduée**

- **M7a** Au CP, 11 graduations au plus, de 1 en 1 (0 à 10, 10 à 20) ou de 10 en 10 (0 à 100). La droite de
  `main` de 0 à 20 donne 21 graduations, soit 29 px au plus chacune à 640 px : refusée.
- **M7b** Au CM1, entiers, dixièmes ou fractions, 11 graduations au plus et au moins deux repères écrits.
- **M7c** L'enfant appuie près de la droite, un curseur se pose sur la graduation la plus proche, il le
  corrige puis valide. D4 s'applique au curseur et à la bande d'appui, pas à chaque graduation.
- **M7d** L'indice dit si le nombre est plus à gauche ou plus à droite, ou rappelle la valeur d'un pas.
- **M7e** Les réponses trouvées ne restent pas écrites à la question suivante. Le nom d'une graduation pour
  un lecteur d'écran donne sa position, pas sa valeur.
- **M7f** Au moins 7 valeurs différentes à placer par paquet. La partie s'arrête quand elles sont épuisées.

| N° | Critère | Vérification |
|---|---|---|
| M7g | Au départ, aucun curseur n'est posé et "Valider" est inactif. Poser ou déplacer le curseur ne coûte rien, seul "Valider" compte | Test et jeu |
| M7h | E2 et V7 sur la droite : une graduation refusée porte une marque de forme et ne peut plus être validée. Révélation à la troisième erreur | Test et jeu |
| M7i | Les deux bouts de la droite sont écrits, et trois nombres au plus en tout. La valeur demandée n'est jamais écrite sur la droite, ni au départ ni après une erreur | Test |
| M7j | Les graduations sont à égale distance, à 48 px au moins l'une de l'autre aux trois fenêtres. La droite est entière, sans défilement horizontal, et ses nombres ne se touchent pas | Test d'écran |
| M7k | L'énoncé, la droite entière et "Valider" sont visibles ensemble sans défiler aux trois fenêtres (F1), à l'arrivée et après une erreur | Test d'écran |
| M7l | L'indice de M7d est calculé depuis la dernière réponse : "plus à droite" est toujours vrai. Il ne donne ni la valeur du curseur, ni le nombre de graduations à parcourir | Test |
| M7m | À la confirmation et à la révélation, le nombre s'écrit sous sa graduation. À la révélation, la dernière réponse de l'enfant reste visible, avec une autre forme | Test et jeu |
| M7n | Au clavier, les flèches déplacent le curseur d'une graduation et Entrée valide. Le curseur s'annonce par sa position, "graduation 4 sur 11" | Jeu |
| M7o | L'écran de fin montre chaque question révélée avec sa droite et le nombre placé | Test et jeu |
| M7p | Au CM1, entiers : au moins trois pas différents dans le paquet, et au moins la moitié des droites ne partent pas de 0. Les milliers ont une espace insécable | Lecture |
| M7q | Au CM1, fractions : droites de 0 à 1, car la ligne s'arrête aux fractions inférieures à 1. Au moins 3 dénominateurs. Dans un tiers des questions au moins, le dénominateur n'est pas le nombre de parts de la droite, comme 1/2 sur une droite en quarts. Sinon l'enfant compte les traits sans penser à la fraction. Deux fractions égales comptent pour une seule valeur (M7f) | Test pour le compte, lecture |

**Quiz aventure**

- **M8a** Le mot "aventure" n'est pas affiché tant que rien n'avance dans une histoire ou un parcours.
- **M8b** Avec un texte support, un document ou une image, la question et le support restent accessibles à
  tous les essais.

Le quiz servi par la carte-question du jeu à choix est **accepté** (sprint 4). Le mot "quiz" n'a pas besoin d'être affiché.
M8a est tenu tant que "aventure" ne l'est pas non plus.

| N° | Critère | Vérification |
|---|---|---|
| M8c | Le support est nécessaire : sans lui, l'enfant ne peut pas choisir la réponse. Il ne contient pas la réponse mot pour mot, sauf pour trouver une information | Lecture |
| M8d | Un support plus long que les supports déjà servis (18 mots au CP, 41 au CM1) fait rejouer le couple avec cet item (R12). Défiler est admis, sans rien perdre de ce qui est déjà choisi ou refusé | Jeu |
| M8e | Après une erreur, l'indice dit quelle partie du support relire ou regarder, sans donner la réponse | Lecture |
| M8f | Un support en anglais est marqué `lang="en"` pour le lecteur d'écran | Test sur le HTML servi |

**Saisie**

Reprise de `round-two` (`DEC-0002`), absente de `main`. Paquets : `cp-mot-dicte`,
`cp-complements-10-saisie`. « Test » : test automatique. « Jeu » : partie jouée aux trois fenêtres.

| N° | Critère | Vérification |
|---|---|---|
| M9a | Sont sans effet sur le verdict : majuscules, accents, espaces, point final. "VELO", "vé lo" et "velo." valent "vélo" | Test |
| M9b | Toute forme de `formesAcceptees` est acceptée : pour 7, "7", "07" et "sept". Un autre nombre, une opération ("10-3") ou une phrase sont refusés | Test sur tous les items |
| M9c | Une réponse juste est confirmée avec la forme de référence : "velo" est accepté et l'écran montre "vélo" | Test |
| M9d | V7 en saisie : un champ vide, ou une réponse déjà refusée au sens de M9a, ne compte pas comme une erreur. Une phrase dit quoi faire | Test |
| M9e | E2 en saisie : les réponses refusées restent lisibles au-dessus du champ, marquées par une forme. La dernière reste dans le champ, où l'enfant la corrige | Test et jeu |
| M9f | E3 en saisie : révélation à la troisième erreur. Le champ disparaît, la dernière réponse de l'enfant et la bonne sont l'une sous l'autre. Pour un calcul, la bonne réponse prend aussi la place du "?" | Test et jeu |
| M9g | Ce que l'enfant a tapé est montré tel quel, seul dans son élément : aucun point ajouté, aucun caractère interprété (`<b>` s'affiche `<b>`) | Test |
| M9h | Avant la fin de la question, le mot dicté n'apparaît que dans le bloc "Adulte", replié à chaque affichage, y compris après une erreur. L'adulte l'ouvre et le referme d'un appui. La consigne à l'adulte reste visible quand il est replié. E12 est alors tenu | Test et jeu |
| M9i | La page demande à l'appareil de ne pas aider : `autocomplete="off"`, `autocorrect="off"`, `autocapitalize="none"`, `spellcheck="false"`. Aucun texte fantôme dans le champ | Test sur le HTML servi |
| M9j | Si toutes les réponses de référence du paquet sont en chiffres, le champ demande le clavier numérique (`inputmode="numeric"`) et reste de type texte. Sinon, clavier de lettres | Test sur le HTML servi |
| M9k | Le champ mesure au moins 48 px de haut, le texte tapé au moins 28 px. Une réponse de 20 lettres se lit en entier dans la liste de M9e aux trois fenêtres, au besoin sur deux lignes | Test d'écran |
| M9l | Dans une fenêtre de 1024 x 360, qui imite le clavier ouvert (F2), l'énoncé et le champ actif sont visibles ensemble. La touche Entrée valide comme le bouton | Test d'écran et jeu |
| M9m | À l'arrivée d'une question dictée, le champ n'est pas activé d'office : le clavier cacherait le bloc de l'adulte | Jeu |
| M9n | L'écran de fin montre, pour une dictée révélée, le mot à écrire, et pour un calcul, l'égalité complète | Test et jeu |

Limite : aucun test ne voit le clavier de l'appareil. Les mots proposés au-dessus du clavier d'une tablette
restent une réserve ouverte de `cp-mot-dicte` (2026-10-21), jamais un motif de refus de S1-6.

**Désignation**

Reprise de `round-two` (`DEC-0002`), absente de `main`. Paquets : `cp-plan-de-la-classe`,
`cp-frise-de-la-journee`.

| N° | Critère | Vérification |
|---|---|---|
| M10a | L'enfant répond d'un seul appui sur une zone. Un appui hors de toute zone, ou un défilement commencé sur le dessin, ne fait rien et ne compte pas | Test et jeu |
| M10b | Chaque zone couvre entièrement l'élément dessiné qu'elle désigne et aucune partie d'un autre. Aucune zone n'en recouvre une autre | Jeu, zones affichées |
| M10c | D4 s'applique à chaque zone aux trois fenêtres : 48 x 48 px et 8 px d'écart. Les cadres du YAML peuvent être corrigés pour cela sans perdre le verdict du texte : R1 ne porte pas sur eux | Test sur toutes les zones |
| M10d | Avant la réponse, toutes les zones ont le même contour visible (contraste 3) et rien ne distingue la bonne, ni au survol, ni au focus | Test et jeu |
| M10e | Ni libellé, ni numéro, ni légende sur le dessin ou à côté avant la réponse. Le libellé du YAML est le nom accessible de la zone | Test et jeu |
| M10f | L'énoncé et le dessin entier sont visibles ensemble sans défiler aux trois fenêtres, à l'arrivée de la question | Test d'écran |
| M10g | E2 en désignation : une zone essayée porte une marque de forme, reste reconnaissable, n'est plus active et s'annonce "déjà essayée". Les marques disparaissent à la question suivante | Test et jeu |
| M10h | E3 en désignation : révélation à la troisième erreur, avec quatre zones comme avec six. La bonne zone est marquée sur le dessin par une forme différente de M10g, visible après un appui au doigt, sans dépendre du focus | Test et jeu |
| M10i | À la confirmation et à la révélation, le libellé de la bonne zone est écrit sous le dessin, par exemple "en haut, au centre" | Test et jeu |
| M10j | Au clavier, les zones se parcourent dans l'ordre du YAML et se valident par Entrée ou Espace | Jeu |
| M10k | Le texte alternatif décrit la disposition réelle du dessin sans nommer aucune zone. Aucun indice ne contient le libellé de la bonne zone | Test pour les noms, lecture pour la disposition |
| M10l | L'écran de fin montre chaque question révélée avec le dessin et la bonne zone marquée | Jeu |

**Textes de la désignation.** Deux réserves de `round-two` touchent l'exactitude : R6 les fait corriger avant
que les paquets soient servis (`P0201`). Les textes ci-dessous sont acceptés d'avance, mot pour mot. Ils sont
les seuls écarts admis dans la comparaison automatique de R1 pour ces deux paquets.

| Paquet, champ | Texte accepté | Réserve | Exigé avant de servir |
|---|---|---|---|
| plan, indice du tableau | "On y écrit pour que toute la classe puisse lire." | `PCL-R2` | **oui** |
| plan, texte alternatif du plan (6 items) | "Plan de la classe vu de dessus, avec six éléments." | `P0424` | non |
| plan, indice du bureau | "C'est là que le maître ou la maîtresse pose ses affaires." | `PCL-R2` | non |
| frise, texte alternatif du soir (4 items) | "Frise de la routine du soir, de gauche à droite : trois places. À la place du milieu, deux moments sont l'un au-dessus de l'autre." | `FRI-R6` | **oui** |
| frise, indice du coucher | "C'est le moment où l'on s'endort, après tout le reste." | `FRI-R7` | non |

Restent ouvertes selon R5 : `PCL-R1` (les indices du plan disent à quoi sert l'objet, pas comment lire le
plan) et `FRI-R3` (le bol du dîner évoque mal le repas du soir). `PCL-R3` à `PCL-R6`, `FRI-R4` et `FRI-R5`
portent sur l'écran de `round-two` et s'éteignent (R7) : M10e, M10g, M10h et M10i les remplacent.

**Dénombrer**

Précise N1 à N3 (section 8) pour S3-6. L'enfant marque des objets, en fait des paquets de dix, puis choisit le nombre.

| N° | Critère | Vérification |
|---|---|---|
| M11a | Un paquet de contenu a 3 ou 4 collections, toutes jouées dans une partie : 21 à 79 objets chacune, une ou deux au-delà de 60, 200 objets au plus en tout. L'avancement et la fin comptent des collections | Test |
| M11b | Un appui marque un objet, un second le démarque. La marque est une forme. Marquer, démarquer ou défaire un paquet ne coûte rien | Test et jeu |
| M11c | L'enfant décide quand son paquet est prêt, par un bouton. S'il n'y a pas dix objets marqués, le paquet ne se forme pas, les marques restent, et une phrase dit de recompter, sans donner le nombre d'objets marqués. Ce n'est pas une erreur | Test et jeu |
| M11d | Avant la réponse, rien ne compte à la place de l'enfant : ni compteur, ni nombre de paquets écrit, ni numéro d'objet, ni total, à l'écran comme au lecteur d'écran. Un objet s'annonce par sa ligne et sa position dans la ligne | Test sur le HTML servi |
| M11e | Au départ, rien ne montre les dizaines : les objets sont identiques, et aucune ligne complète n'en a 5 ou 10, à aucune des trois fenêtres | Test d'écran |
| M11f | Un objet ne change pas de place tant qu'il n'est pas dans un paquet. Un paquet formé montre ses dix objets et n'est jamais coupé. Les objets restants ne bougent pas | Test et jeu |
| M11g | Les nombres proposés deviennent actifs quand il reste moins de dix objets hors des paquets. Avant, une phrase dit de finir les paquets | Test |
| M11h | Trois nombres sont proposés. Les deux faux visent deux erreurs différentes de N3, et chaque erreur de N3 sert au moins une fois dans le paquet de contenu. Pas d'inversion si elle redonne le nombre ou commence par 0 | Test et lecture |
| M11i | Seul un nombre faux est une erreur (E3 : révélation à la deuxième). Les paquets restent. L'indice dit de compter les paquets par dix, puis les objets seuls, sans donner combien il y en a | Test et lecture |
| M11j | À la confirmation et à la révélation, l'écran relie les paquets au nombre, par exemple "4 paquets de dix et 7 : 47" | Test et jeu |
| M11k | Sans défiler, aux trois fenêtres : à l'arrivée, la consigne, toute la collection et le bouton des paquets ; une fois les paquets finis, les paquets, les objets restants et les trois nombres | Test d'écran |
| M11l | Chaque objet est une cible de D4. Au clavier, le focus reste sur l'objet marqué. Deux appuis rapides sur deux objets sont tous les deux pris en compte | Test et jeu |
| M11m | "Quitter" puis "Continuer à jouer" rend les paquets déjà formés, aux mêmes emplacements. Les marques d'objets seuls peuvent être perdues. Recharger la page peut tout effacer depuis la dernière réponse | Test et jeu |

Calcul, pas mesure : avec des cibles de 48 px et 8 px d'écart, 79 objets font 5 lignes de 16 en paysage, soit 272 px de
haut. Si M11k ne tient pas, la plus grande collection descend, sans passer sous 61. Aucun enfant n'a essayé : la durée
de 200 appuis est une réserve ouverte.

## 6. Reprise des verdicts de round-two

**Texte**

- **R1** Un paquet CP ou CM1 garde son verdict sur le texte à deux conditions : son dernier verdict
  portant sur le contenu, écrit sur `round-two` (commit `69d13a14`), est VALIDE ou VALIDE SOUS RESERVE, et
  une comparaison automatique ne trouve aucune différence dans la consigne, les champs lus par l'enfant ou
  l'adulte, l'image et la bonne réponse.
- **R2** Un item modifié est relu seul, les autres gardent leur verdict. Une correction d'orthographe est
  relue par `relecteur-pedagogique`, pas par moi.
- **R3** Dernier verdict sur le contenu REFUSE, absent ou introuvable : le paquet n'est pas repris comme
  validé. Un REFUSE dont tous les motifs portent sur l'écran ou la mécanique commune ne compte pas ici : il
  suit R7.
- **R4** Changer un paquet de mécanique à choix (M1, M6, M8) sans changer un mot garde le verdict du texte.

**VALIDE SOUS RESERVE**

- **R5** Le paquet reste VALIDE SOUS RESERVE et peut être servi. `camille-po` recopie ses réserves ouvertes
  sur le texte. Une réserve dont l'état est incertain est ouverte.
- **R6** Une réserve qui touche l'exactitude (C1) est corrigée avant que le paquet soit servi.
- **R7** Une réserve sur l'écran de `round-two` s'éteint : cet écran n'existe plus et les sections 1 à 5 la
  remplacent. Une réserve sur l'ordre de tirage des questions reste ouverte, car aucun critère ne la
  remplace. Une couverture partielle reste partielle.
- **R8** Une réserve corrigée est relue seule. Quand toutes sont levées, le paquet passe à VALIDE.

**Contenu réécrit**

- **R9** Un contenu réécrit en paires, en plateau ou en droite est un **contenu neuf**. Il ne reprend pas le
  verdict d'origine, qui reste attaché au paquet d'origine. Je relis toutes les paires, plateau par plateau,
  car une paire juste seule peut devenir ambiguë à côté des autres. La couverture est prononcée à nouveau.
- **R10** Un mot validé dans une phrase ne devient pas une paire de mots sans relecture du sens. Les
  synonymes de CM1 ont été acceptés parce que la phrase fixait le sens.

**Écran**

- **R11** L'audit d'écran se fait par **mécanique et type d'item**, pas par paquet. Types : élément court,
  phrase, texte support, tableau, image, œuvres au choix, lecture par l'adulte, paires, catégories, ordre,
  droite. Un item qui en combine plusieurs est audité dans sa combinaison.
- **R12** Pour chaque couple, je joue une partie complète aux trois fenêtres, avec erreur, indice, révélation
  et fin, plus l'item le plus long du couple. Je joue la règle des vies au CP et au CM1. Mon verdict est
  écrit dans `squad/conformite/ecran-<mecanique>.md`.
- **R13** Un contrôle automatique affiche tous les items de tous les paquets servis aux trois fenêtres, avant
  réponse, avec l'indice et à la révélation, et vérifie D5. Sans ce contrôle, je rejoue paquet par paquet.
  États d'un plateau à associer : vide, en partie rempli, complet, après une erreur, élément choisi après
  une erreur, trouvé, révélé (`ADR-0009`). États du memory, sur chaque plateau : caché, une carte
  retournée, deux cartes différentes, paire trouvée, aide proposée, fin. États du puzzle et du glisser-déposer :
  ceux d'associer. États du texte à trou : ceux du choix. États du dénombrement : collection entière, dix objets
  marqués, paquet refusé, paquets finis, après une erreur, trouvé, révélé.
- **R14** Un paquet ajouté à un couple validé n'est pas rejoué. Un changement du gabarit, du style ou des
  règles d'une mécanique fait rejouer les couples touchés.
- **R15** Le Done d'un paquet repris est acquis quand son texte est repris (R1) et son couple validé (R12).
  Avant cela, sa ligne de matrice n'est pas couverte dans `round-three`.

**Cinq paquets de CP refusés le 2026-08-13 (P0102)**

Les cinq textes sont **repris**. Le refus avait un seul motif bloquant, commun au bandit manchot : au clavier,
la partie pouvait être détruite depuis l'écran de révélation. Je l'ai levé le 2026-08-14 après avoir rejoué
une révélation sur chacun des sept jeux d'alors, dont ces cinq
(`FICHE-bandit-manchot-additions-cp.md`, "Reverification exigee par DEC-0026"). La levée n'avait pas été
recopiée dans leurs fiches. E11 et D8 reprennent ce point dans `round-three`. Depuis le verdict sur le
contenu, les items et les consignes n'ont pas changé, sauf une virgule ajoutée dans un indice de
`cp-comparer-nombres`.

| Paquet | Verdict repris | Réserves ouvertes sur le contenu |
|---|---|---|
| `cp-complements-10` | **VALIDE** (2026-08-12) | aucune |
| `cp-comparer-nombres` | VALIDE SOUS RESERVE (2026-08-12) | 1. Une seule inégalité à dizaines égales (`45 ___ 40`). 2. Aucune paire aux chiffres inversés, comme 24 et 42. 3. Les 8 égalités se trouvent sans comparer. Le paquet ne couvre que "comparer" |
| `cp-soustractions` | VALIDE SOUS RESERVE (2026-08-12) | 1. Dans la consigne, "en" ne renvoie à rien. 2. Aucun distracteur ne vise l'inversion des termes. 3. Difficulté constante dans une partie. 4. "1 seul" au lieu de "un seul" dans trois indices |
| `cp-problemes-additifs` | VALIDE SOUS RESERVE (2026-08-12) | 1. Dans les 11 additions, la réponse est toujours le plus grand nombre proposé. 2. "fanent" est trop difficile. 3. Métiers tous masculins, et une grand-mère aux gâteaux. 4. Deux énoncés où un chiffre suit une virgule |
| `cp-le-bon-son` | VALIDE SOUS RESERVE (2026-08-10) | 1. TIMBRE, MONTRE, NOMBRE et MANTEAU sont longs. 2. Une exception peut être tirée avant la règle. 5. DENT et VENT, OMBRE et NOMBRE riment deux à deux. 7. L'explication répète l'indice. Le paquet ne couvre que trois sons |

Les numéros sont ceux des fiches de `round-two`. Aucune de ces réserves ne relève de R6.

**Textes corrigés avant de servir (R6)**

Écrits le 2026-12-28 pour S1-4, sur lecture des YAML et des fiches de `69d13a14`, sans jeu. Les réserves sont
celles de `squad/programme/reserves.md`. La désignation a son propre tableau, en section 5.

Classement des trois réserves laissées ouvertes :

| Réserve | R6 | Motif |
|---|---|---|
| `MAT-R1` | **oui** | L'item 10 demande "un matériau imperméable" et compte le plastique faux. Il est imperméable, et l'item 9 le donne juste pour cette raison |
| `RGA-R1` | **oui pour l'item 8**, non pour les items 9 à 11 | Item 8 : combler la faim n'est pas faux. Items 9 à 11 : les distracteurs sont faux mais peu plausibles, ce qui relève de C3 |
| `EMC-CM1-R5` | non | Aux items 3, 5 et 11, une seule des trois propositions est défendable. L'absence de la peur ou de la tristesse rend le choix trop facile, ce qui relève de C3 |

Application :

- "Item" est le rang dans la liste `items` du YAML de `round-two`, à partir de 1.
- Le texte entre guillemets droits remplace le champ entier, mot pour mot. Pour `distracteurs`, la liste
  entière est donnée, dans l'ordre.
- Un champ absent du tableau ne change pas. Ces lignes sont les seuls écarts admis dans la comparaison de R1
  pour ces paquets. Toutes sont exigées avant de servir.

| Paquet | Réserve | Item | Champ | Texte accepté |
|---|---|---|---|---|
| `cm1-division-posee` | `P0430` | 1 | `enonce` | "Divise 224 par 6." |
| `cm1-division-posee` | `P0430` | 2 | `enonce` | "Divise 299 par 7." |
| `cm1-division-posee` | `P0430` | 3 | `enonce` | "Divise 213 par 4." |
| `cm1-division-posee` | `P0430` | 4 | `enonce` | "Divise 234 par 9." |
| `cm1-division-posee` | `P0430` | 5 | `enonce` | "Divise 323 par 5." |
| `cm1-division-posee` | `P0430` | 6 | `enonce` | "Divise 152 par 8." |
| `cm1-division-posee` | `P0430` | 7 | `enonce` | "Divise 215 par 3." |
| `cm1-division-posee` | `P0430` | 8 | `enonce` | "Divise 177 par 2." |
| `cm1-division-posee` | `P0430` | 9 | `enonce` | "Divise 312 par 9." |
| `cm1-division-posee` | `P0430` | 10 | `enonce` | "Divise 879 par 7." |
| `cm1-division-posee` | `P0430` | 11 | `enonce` | "Divise 351 par 6." |
| `cp-comparer` | `GRA-15` | 9 | `indice` | "Imagine que tu portes chaque animal dans tes bras." |
| `cm1-sciences-nutrition` | `P0410` | 1, 4 | `distracteurs` | "les poumons", "le cœur" |
| `cm1-sciences-nutrition` | `P0410` | 2, 5 | `distracteurs` | "l'estomac", "le cœur" |
| `cm1-sciences-nutrition` | `P0410` | 3, 6 | `bonneReponse` | "le cœur" |
| `cp-deplacements-quadrillage` | `DEP-CP-R1` | 1, 2, 3 | `indice` | "Ici, avancer, c'est ajouter une case. Compte bien." |
| `cp-deplacements-quadrillage` | `DEP-CP-R1` | 4, 5, 6 | `indice` | "Ici, reculer, c'est retirer une case. Compte bien." |
| `cp-deplacements-quadrillage` | `DEP-CP-R1` | 7, 8, 9 | `indice` | "Ici, aller à gauche, c'est retirer une case. Compte bien." |
| `cp-deplacements-quadrillage` | `DEP-CP-R1` | 10, 11, 12 | `indice` | "Ici, aller à droite, c'est ajouter une case. Compte bien." |
| `cp-eps-corps-effort` | `EFF-R8` (`P0202`) | 18 | `distracteurs` | "pour avoir des muscles plus gros", "pour avoir moins soif pendant l'effort" |
| `cp-eps-corps-effort` | `EFF-R6` | 22 | `distracteurs` | "d'être moins fatigué", "d'avoir moins chaud" |
| `cp-eps-regles-jeu-collectif` | `JEU-R11` | 6 | `indice` | "La règle du jeu oblige à faire le plus de passages possible." |
| `cp-mot-manquant` | `PRE-9` | 11 | `enonce` | "Pour dormir dans le noir, Tom ___ la lumière." |
| `cp-mot-manquant` | `PRE-9` | 11 | `indice` | "Il appuie sur le bouton, et la lampe ne brille plus." |
| `cp-qlm-matiere` | `MOB-R4` | 3 | `enonce` | "Un crayon de couleur peut se tailler. En quelle matière est-il souvent fait ?" |
| `cp-qlm-matiere` | `MOB-R4` | 3 | `indice` | "Cette matière vient des arbres." |
| `cp-qlm-objets-numeriques` | `NUQ-CP-R1` | 11 | `bonneReponse` | "parce que l'eau peut abîmer l'intérieur du téléphone" |
| `cp-qlm-objets-numeriques` | `NUQ-CP-R1`, `P0202` | 11 | `distracteurs` | "parce que l'eau peut faire fondre l'écran", "parce que l'eau peut faire rétrécir le téléphone" |
| `cp-qlm-objets-numeriques` | `NUQ-CP-R1` | 11 | `indice` | "Le téléphone contient de petites pièces qui ne doivent pas être mouillées." |
| `cm1-eps-roles` | `EPS-CM1-R5` | 5 | `enonce` | "À la balle au capitaine, l'observateur coche une case à chaque fois qu'une passe est attrapée sans que le ballon touche le sol. Le ballon de Léa rebondit une fois au sol, puis Malo l'attrape. Que fait l'observateur ?" |
| `cm1-eps-roles` | `EPS-CM1-R5` | 6 | `enonce` | "Au basket-ball, l'observateur note une croix chaque fois qu'un joueur avance de plus de deux pas sans faire rebondir le ballon. Hugo avance de quatre pas en tenant le ballon sans le faire rebondir. Que note l'observateur ?" |
| `cm1-grands-nombres` | E | 12 | `indice` | "Les trois derniers chiffres se lisent ensemble, comme un seul nombre." |
| `cm1-grands-nombres` | E | 26 | `indice` | "Les centaines de mille sont les mêmes : compare le chiffre suivant." |
| `cm1-sciences-etapes-developpement` | `DEV-R2` | 3 | `enonce` | "Une jument adulte donne naissance à son premier poulain. Quelle étape suivra, bien plus tard, dans sa vie ?" |
| `cm1-sciences-evolution-objet-technique` | `EVO-CM1-R3` | 2 | `distracteurs` | "le courant électrique a laissé la place à la flamme", "la bougie a laissé la place au feu de cheminée" |
| `cm1-sciences-evolution-objet-technique` | `EVO-CM1-R2` | 5 | `enonce` | "Autrefois, un moulin à farine tournait grâce à la force de l'eau d'une rivière. Qu'est-ce qui a changé dans la façon de faire tourner un moulin à farine ?" |
| `cm1-sciences-evolution-objet-technique` | `EVO-CM1-R2` | 5 | `bonneReponse` | "la roue à eau a laissé la place à un moteur électrique" |
| `cm1-sciences-evolution-objet-technique` | `EVO-CM1-R2` | 5 | `distracteurs` | "le moteur électrique a laissé la place à une roue à eau", "la roue à eau a laissé la place à un cheval" |
| `cm1-sciences-evolution-objet-technique` | `EVO-CM1-R2` | 5 | `indice` | "Aujourd'hui, un moulin à farine peut fonctionner loin de toute rivière." |
| `cm1-sciences-familles-materiaux` | `MAT-R1` | 10 | `enonce` | "On veut fabriquer une bouteille réutilisable des centaines de fois. Il faut un matériau qui ne garde pas le goût du dernier liquide versé. Lequel choisir ?" |
| `cm1-sciences-familles-materiaux` | `MAT-R1` | 10 | `indice` | "Un pot de confiture bien lavé ne sent plus la confiture : il est souvent fait de ce matériau." |
| `cm1-sciences-mouvement` | `MVT-CM1-R1` | 5 | `indice` | "Un objet avance par rapport à un repère quand il s'en éloigne ou s'en rapproche." |
| `cm1-sciences-regimes-alimentaires` | `RGA-R1` | 8 | `distracteurs` | "à le faire grandir plus vite que les autres enfants", "à guérir une blessure" |
| `cm1-sciences-usages-numeriques` | `USN-CM1-R5` | 7 | `distracteurs` | "parce que le site devient alors plus lent à charger", "parce que cette date ne pourra plus servir sur un autre site" |
| `cm1-sciences-usages-numeriques` | `USN-CM1-R5` | 10 | `distracteurs` | "parce que l'appareil perd alors sa connexion à internet", "parce que cette application devient payante après quelques jours" |
| `cp-decrire-une-oeuvre` | `P0590` | 1 | `illustrationTexteAlternatif` | "Un hippopotame debout sur ses quatre pattes. On voit son ombre sous lui." |
| `cp-decrire-une-oeuvre` | `P0590` | 2 | `illustrationTexteAlternatif` | "Des gens coupent de hautes tiges. D'autres mangent, assis sous un arbre." |
| `cp-decrire-une-oeuvre` | `P0590` | 3 | `illustrationTexteAlternatif` | "Une pièce avec un lit, deux chaises et une petite table." |
| `cp-decrire-une-oeuvre` | `P0590` | 4 | `illustrationTexteAlternatif` | "Un visage à l'écorce épaisse, avec des branches coupées. Des fruits sont posés sur la tête." |
| `cp-decrire-une-oeuvre` | `P0590` | 5 | `illustrationTexteAlternatif` | "De l'eau se dresse très haut au-dessus de barques. Au loin, une montagne." |
| `cp-decrire-une-oeuvre` | `P0590` | 6 | `illustrationTexteAlternatif` | "De grands animaux à longue crinière avancent ensemble. Des hommes les mènent." |
| `cp-decrire-une-oeuvre` | `P0590` | 7 | `illustrationTexteAlternatif` | "Des gens marchent sur des pavés, sous des parapluies, entre de hauts immeubles." |
| `cp-decrire-une-oeuvre` | `P0415` | 8 | `enonce` | "Que fait cette personne ?" |
| `cp-decrire-une-oeuvre` | `P0415` | 8 | `illustrationTexteAlternatif` | "Une personne est assise près d'une fenêtre. Elle tient un objet au ventre rond et au long manche." |
| `cp-decrire-une-oeuvre` | `P0415` | 8 | `bonneReponse` | "de la musique" |
| `cp-decrire-une-oeuvre` | `P0415` | 8 | `distracteurs` | "de la peinture", "du jardinage" |
| `cp-decrire-une-oeuvre` | `P0415` | 8 | `indice` | "Regarde l'objet que la personne tient dans ses mains." |

Pour `cm1-conjugaison-present` (`P0003`), les 25 indices sont remplacés aux mêmes conditions, et la clé
`indicesNommentLaReponse` est retirée du YAML pour qu'ils s'affichent. C'est aussi un écart admis. L'enfant
part d'un verbe qu'il sait conjuguer et trouve lui-même la terminaison.

| Item | Champ | Texte accepté |
|---|---|---|
| 1 | `indice` | "'Il' désigne une seule personne. Le verbe est 'aller' : avec 'ils', on dirait 'ils vont'." |
| 2, 10 | `indice` | "Avec 'nous', pense à 'nous dansons' : la fin du verbe est la même." |
| 3, 11 | `indice` | "Avec 'vous', pense à 'vous dansez' : la fin du verbe est la même." |
| 4 | `indice` | "Avec 'je', pense à 'je dis' : la dernière lettre du verbe est la même." |
| 5 | `indice` | "Avec 'elles', pense à 'elles dansent' : la fin du verbe est la même." |
| 6 | `indice` | "Avec 'tu', pense à 'tu danses' : la fin du verbe est la même." |
| 7 | `indice` | "Avec 'je', pense à 'je danse' : la fin du verbe est la même." |
| 8 | `indice` | "Avec 'tu', pense à 'tu choisis' : la fin du verbe est la même." |
| 9 | `indice` | "Avec 'elle', pense à 'elle danse' : la fin du verbe est la même." |
| 12 | `indice` | "Avec 'ils', pense à 'ils dansent' : la fin du verbe est la même." |
| 13 | `indice` | "'Demain' annonce le futur. Avec 'je', pense à 'je danserai' : la fin du verbe est la même." |
| 14 | `indice` | "'Demain' annonce le futur. Avec 'tu', pense à 'tu danseras' : la fin du verbe est la même." |
| 15 | `indice` | "'Demain' annonce le futur. Avec 'elle', pense à 'elle dansera' : la fin du verbe est la même." |
| 16 | `indice` | "'Demain' annonce le futur. Avec 'nous', pense à 'nous danserons' : la fin du verbe est la même." |
| 17 | `indice` | "'Demain' annonce le futur. Avec 'vous', pense à 'vous danserez' : la fin du verbe est la même." |
| 18 | `indice` | "'Demain' annonce le futur. Avec 'ils', pense à 'ils danseront' : la fin du verbe est la même." |
| 19 | `indice` | "'Autrefois' annonce l'imparfait. Avec 'je', pense à 'je dansais' : la fin du verbe est la même." |
| 20 | `indice` | "'Autrefois' annonce l'imparfait. Avec 'tu', pense à 'tu dansais' : la fin du verbe est la même." |
| 21 | `indice` | "'Autrefois' annonce l'imparfait. Avec 'il', pense à 'il dansait' : la fin du verbe est la même." |
| 22 | `indice` | "'Autrefois' annonce l'imparfait. Avec 'nous', pense à 'nous dansions' : la fin du verbe est la même." |
| 23 | `indice` | "'Autrefois' annonce l'imparfait. Avec 'vous', pense à 'vous dansiez' : la fin du verbe est la même." |
| 24 | `indice` | "'Autrefois' annonce l'imparfait. Avec 'ils', pense à 'ils dansaient' : la fin du verbe est la même." |
| 25 | `indice` | "'Maintenant' annonce le présent. Avec 'elle', pense à 'elle danse' : la fin du verbe est la même." |

Ces indices lèvent trois réserves du paquet : n° 2 du 2026-08-10, n° 2 et n° 3 du 2026-08-11.

Trois textes s'écartent de la correction proposée dans la fiche :

- `JEU-R11` : la phrase de la fiche donnait la réponse, ce que E1 interdit pour un indice neuf.
- `EPS-CM1-R5`, item 6 : Hugo garde ses quatre pas au lieu de trois. L'écart avec la limite reste net.
- `MOB-R4` : l'objet change, car "souvent" laissait la porte en métal défendable. L'indice suit l'objet.

R8 est tenu ainsi :

- **Relecture** : chaque tableau est ma relecture de chaque texte corrigé, dans son item entier. Un texte importé
  mot pour mot n'est pas relu une seconde fois. Tout autre texte revient à la relecture (R2).
- **Levée** : une réserve est levée par le commit d'import, quand la comparaison de R1 y trouve ses lignes du
  tableau et aucun autre écart.
- **Levée partielle** : `RGA-R1` reste ouverte pour les items 9 à 11. `RGA-R2` ne porte plus que sur l'item 11,
  car la phrase qu'elle visait à l'item 8 disparaît.
- **Statut** : aucun de ces paquets ne passe à VALIDE, chacun garde au moins une autre réserve ouverte.

## 7. Lignes non couvrables que les mécaniques de main pourraient débloquer

| Ligne | Réponse | Motif |
|---|---|---|
| `MAT-CM1-11` figures planes | **Non** | Aucune mécanique de `main` ne fait tracer à la règle, à l'équerre ou au compas, et c'est la part propre au CM1. Reconnaître et nommer un carré est l'exercice de CP |
| `MAT-CM1-12` symétrie axiale | **Sous condition** | Poser des éléments sur un quadrillage fait utiliser la symétrie sans tracer. Conditions L1 à L4 |
| `FRA-CM1-05` relire son texte | **Non** | L'enfant corrigerait une phrase donnée, pas son propre texte. Cette tâche est déjà la ligne `FRA-CM1-10`, où un jeu à trou ou à tuiles peut servir |
| `ART-CP-07` raconter par des images | **Non** | Remettre des images dans l'ordre fait retrouver l'histoire d'un autre, pas raconter la sienne, et une histoire libre n'a pas de réponse vérifiable. Un tel jeu peut servir `QLM-CP-14` |

Pour `MAT-CM1-12`, qui peut alors être couverte en entier :

- **L1** L'enfant complète lui-même la figure en posant au moins 3 éléments sur un quadrillage. Choisir parmi
  des figures déjà complétées ne suffit pas.
- **L2** Les axes verticaux et horizontaux sont tous deux présents, et des éléments sont à des distances
  différentes de l'axe.
- **L3** Au moins un tiers des questions porte sur la reconnaissance : dire si une droite est un axe de
  symétrie, avec des contre-exemples comme la diagonale d'un rectangle. Ces questions peuvent former un second paquet,
  servi par le jeu à choix. Le tiers se compte alors sur les questions des deux paquets réunis, et la ligne n'est
  couverte que quand les deux sont validés et au catalogue.
- **L4** Le quadrillage respecte D4 et D5 aux trois fenêtres, et les gestes G1 et G2. Un élément posé par glissement au
  lieu de symétrie reçoit un indice sur la distance à l'axe.

## 8. Lignes visées au sprint 2

Avis du 2026-12-29 sur les quatre lignes nouvelles de `backlog.md` (`e87e283a`), avant leur contenu. Base : lecture
du référentiel, des trois paquets sans verdict et de mes arbitrages de `round-two` (`69d13a14`). Aucun fait d'un
futur paquet n'est validé ici.

| Ligne | Forme proposée | Avis |
|---|---|---|
| `MAT-CP-01` | relier une collection dessinée à son nombre | **REFUSE pour couvrir la ligne**. Admis comme exercice, la ligne reste « en cours » |
| `QLM-CP-16` | relier un mode de vie d'ici à son équivalent d'ailleurs | **REFUSE**. Forme acceptée à la place : classer, conditions Q1 à Q5 |
| `HDA-CM1-01` | classer les mots d'une description | **VALIDE SOUS RESERVE** des conditions H1 à H4 |
| `HDA-CM1-04` | classer des œuvres par époque et civilisation | **VALIDE SOUS RESERVE** des conditions H5 à H9. Œuvres décrites par des mots : **REFUSE** |

**`MAT-CP-01`**. La ligne va jusqu'à 100. Y dénombrer demande de marquer ce qu'on a compté et de faire des paquets
de dix. Relier un dessin fixe à un nombre ne fait faire ni l'un ni l'autre. Je maintiens `DEN-2`
(`ARBITRAGE-PREALABLE-s39-den-longueur-monnaie-solides.md` de `round-two`, section 1). Pour couvrir la ligne :

- **N1** L'enfant agit sur la collection : il marque les objets et forme lui-même les paquets de dix.
- **N2** Les collections vont au-delà de 20, et une partie d'entre elles au-delà de 60.
- **N3** Il donne ensuite le nombre. Les nombres proposés visent les erreurs de comptage : un objet de plus ou de
  moins, un paquet de dix oublié, dizaines et unités inversées.

Comme simple exercice à relier : objets dessinés en SVG (D10), paquets de dix visibles et jamais coupés par la
largeur de l'écran, mêmes distracteurs que N3.

**`QLM-CP-16`**. Prendre « ici » comme point de départ fait de l'ailleurs un écart à une norme, et un trait par pays
fait un stéréotype. Relier une maison à une maison ne fait pas non plus comparer. Forme acceptée : deux courts
portraits d'enfants, puis 4 à 6 faits à classer en trois catégories : "Les deux", "Seulement" le premier enfant,
"Seulement" le second.

- **Q1** Les deux portraits restent accessibles pendant tout le plateau. L'adulte peut les lire (E12). Chaque fait
  s'y vérifie, l'enfant n'a rien à savoir d'avance.
- **Q2** Un portrait décrit un enfant et un lieu précis, jamais les habitants d'un pays en général. Il donne au moins
  deux traits.
- **Q3** Le paquet sert les quatre domaines de la ligne : habitat, alimentation, école, déplacements. Il montre au
  moins trois pays autres que la France, et au moins un plateau ne contient pas la France.
- **Q4** Chaque plateau a au moins un fait commun. Aucun mot ne classe les vies, comme "pauvre", "encore" ou
  "moderne". Aucune question ne porte sur la vie de l'enfant qui joue.
- **Q5** Chaque fait sur un pays a sa source, en commentaire du YAML.

**`HDA-CM1-01`**. Le paquet source est refusé comme tel : aucune œuvre n'y est montrée.

- **H1** Une œuvre par plateau, affichée pendant tout le plateau et inscrite au registre
  `oeuvres-domaine-public.yaml`.
- **H2** Un plateau a 3 des cinq catégories, plus "Ne va pas avec cette œuvre" avec au moins un élément. Sans
  elle, l'enfant classe des mots sans regarder. Les 4 catégories de M2a sont tenues.
- **H3** Chacune des cinq catégories est sur au moins deux plateaux. Le paquet a donc 4 ou 5 plateaux, tous joués
  dans une partie.
- **H4** Un élément n'a qu'une catégorie défendable : "toile", "papier" ou "or" seuls en ont deux. Support, format et
  matière viennent de la fiche du musée. La couleur ne porte jamais seule la réponse d'un plateau.

**`HDA-CM1-04`**. La ligne dit « à partir d'éléments observés ». Le paquet source, sans image, est refusé comme tel.

- **H5** Chaque élément est une image. Ni titre, ni auteur, ni date, ni pays n'est écrit avant la révélation, y
  compris dans le texte alternatif et le nom du fichier.
- **H6** Au moins 12 œuvres ou objets différents et 5 époques ou civilisations, avec au moins deux éléments pour
  chacune. Le registre a 12 œuvres : une d'Égypte antique, deux du Japon et neuf d'Europe, du XVIe au XIXe siècle.
  Il manque donc des images, avec leur preuve de droits (`ReproductionsLibresTest`).
- **H7** Un plateau classe soit par époque, soit par civilisation, jamais les deux.
- **H8** Un détail visible à la taille affichée permet de situer chaque œuvre. L'indice dit quoi regarder,
  l'explication nomme ce détail.
- **H9** Attribution et date viennent de la fiche du musée. Pas de copie romaine d'une œuvre grecque, ni d'œuvre dans
  un style repris à une autre époque.

Si H6 n'est pas tenu à temps, la ligne sort du sprint.

## 9. Lignes visées au sprint 3

Avis du 2026-12-30 sur `backlog.md` (`7c5ef3e2`), avant le code. Base : lecture du référentiel, des paquets sources et de
mes arbitrages de `round-two` (`69d13a14`), et vue des 12 œuvres du registre. Aucun contenu futur n'est validé ici.

| Ligne | Forme proposée | Avis |
|---|---|---|
| `MAT-CP-01` | grouper par dix, puis choisir le nombre | **VALIDE SOUS RESERVE** de N1 à N3 et M11. La ligne peut alors être couverte en entier : lire, écrire et décomposer sont servis par `cp-nombres-jusqu-a-100` |
| `HDA-CM1-04` | classer des images d'œuvres | **VALIDE SOUS RESERVE** de H5 à H12 |
| `FRA-CP-05` | puzzle de syllabes | **REFUSE pour couvrir la ligne** |
| `MAT-CP-10` | glisser-déposer (sprint 5) | **REFUSE** avec M5. Autre forme acceptée sous conditions |

**Réponses aux points ouverts d'`ADR-0010`** (`7353de03`), écrit en même temps que ces critères :

| N° | Réponse |
|---|---|
| O1 | Au CP, 2 à 5 tuiles, celle en trop comprise, une au plus, et au moins 2 à placer (`P0760`). Au CM1, 3 à 8 emplacements, plus 1 ou 2 tuiles en trop (M4e) |
| O2 | Accepté (M5j). Pas d'image à ordonner au sprint 3 |
| O3 | Oui : G4 à G7 |
| O4 | Accepté, dont les rangements de 3 éléments au CP |
| O5 | Accepté |
| O6 | Accepté : deux appuis suffisent. Le glisser peut s'ajouter, avec G2 |
| O7 | Accepté pour les éléments longs. **Refusé pour l'illustration du puzzle** : l'image et les tuiles se voient ensemble (G8). La proposition de design calcule 400 px en paysage |

**À ajouter au contrat** : le type `phrase` admet un élément en trop, comme `tuiles`. Sans lui,
`cm1-phrase-ponctuee-glisser` ne fait choisir ni majuscule ni ponctuation (C2).

La proposition de design (`282b2a4e`) n'est pas jugée ici. Ses 84 objets et ses 10 tuiles dépassent M11a et M4e. Sa boîte à
dix cases compte jusqu'à dix à la place de l'enfant, ce que M11c et M11d refusent.

**`HDA-CM1-04`**. H5 à H9 restent. S'y ajoutent :

- **H10** Au moins 3 plateaux de 6 images (M2a, M2l), dont au moins un par civilisation et un par époque. Deux plateaux
  qui posent la même question ont au plus deux images communes.
- **H11** Les époques sont celles de `HG-CM1-01`. Elles découpent l'histoire vue d'Europe : une œuvre du Japon ne va que
  dans un plateau par civilisation.
- **H12** J'accepte chaque image à 148 px de large, avant l'écriture des plateaux.

H8 sur les 12 œuvres du registre, vues à 300 px au plus :

| Avis | Œuvres |
|---|---|
| Un détail situe l'œuvre | `oeuvre-hippopotame`, `oeuvre-grande-vague`, `oeuvre-averse-sur-le-pont`, `oeuvre-autoportrait-leyster`, `oeuvre-jeune-femme-aiguiere`, `oeuvre-rue-sous-la-pluie` |
| Refusée pour cette ligne : seul le style la situe, ou elle est trop sombre | `oeuvre-moissonneurs`, `oeuvre-quatre-saisons`, `oeuvre-marche-aux-chevaux`, `oeuvre-femme-au-luth`, `oeuvre-chambre`, `oeuvre-champ-de-ble` |

Six œuvres et les 5 images demandées en font 11, et l'époque contemporaine n'en a qu'une. H6 en demande 12. **Il manque
donc 6 images et non 5** : la sixième est de l'époque contemporaine, avec un détail qui la date (un train, une usine). Une
image refusée se remplace.

H12, jugé le 2026-12-30 sur les fichiers servis (`60daa916`), réduits à 148 px de large. Les 12 images sont **acceptées**.
Le détail est ce que l'indice fait regarder et que l'explication nomme (H8).

| Image | Époque ou civilisation | Détail visible à 148 px |
|---|---|---|
| `oeuvre-01` | Moyen Âge | texte et notes écrits à la main sur parchemin, grandes lettres décorées |
| `oeuvre-02` | Égypte antique | corps de lion, tête humaine, coiffe à larges pans |
| `oeuvre-03` | Grèce antique | vase à figures noires sur fond orange. La scène ne se lit pas à cette taille : ni l'indice ni l'explication n'en parlent |
| `oeuvre-04` | époque contemporaine | locomotive à vapeur, grosse cheminée |
| `oeuvre-05` | Grèce antique | vase à figures noires sur fond orange, deux combattants aux boucliers ronds |
| `oeuvre-06` | Moyen Âge | vitrail : morceaux de verre colorés tenus par des traits de plomb, roi couronné |
| `oeuvre-hippopotame` | Égypte antique | animal bleu, plantes dessinées sur le corps |
| `oeuvre-grande-vague` | Japon | vague aux contours dessinés, montagne au loin, écriture japonaise |
| `oeuvre-averse-sur-le-pont` | Japon | pluie en traits fins, chapeaux larges sur un pont de bois, écriture japonaise |
| `oeuvre-autoportrait-leyster` | Temps modernes | grande collerette blanche, coiffe |
| `oeuvre-jeune-femme-aiguiere` | Temps modernes | grande coiffe blanche, longue robe |
| `oeuvre-rue-sous-la-pluie` | époque contemporaine | chapeaux hauts de forme, hauts immeubles |

`oeuvre-04` ne va que dans un plateau par époque : elle est américaine, et aucune autre image ne l'est (H6). Le compte de H6
est atteint : 12 images, deux par époque ou civilisation. Les plateaux et les textes alternatifs restent à juger, et
`P0750` à traiter avant.

**`FRA-CP-05`**. Décoder, c'est partir d'un mot écrit inconnu et trouver ce qu'il dit. Au puzzle, l'image ou la voix donne
le mot d'abord (M4a) et l'enfant l'écrit : c'est encoder, donc `FRA-CP-09`, déjà couverte. Sans image ni voix, rien ne
dit quel mot former. `cp-assemblage-syllabique` ne couvre pas la ligne non plus : "TO - MA - TE" et "TOMATE" se
rapprochent à l'œil, sans lire. Ses mots peuvent servir au puzzle de `FRA-CP-09`.

Forme acceptée à la place, pour un autre sprint : l'enfant lit un mot écrit et choisit son image.

- **A1** Le mot est régulier, en minuscules, et n'est écrit dans aucun autre jeu de CP. L'adulte ne le lit pas avant la fin.
- **A2** Trois ou quatre images. Les noms des images fausses partagent une syllabe ou presque toutes les lettres avec le
  mot, comme "lapin" et "sapin" : la première lettre seule ne suffit pas.
- **A3** Chaque image ne peut recevoir qu'un nom. Son texte alternatif la décrit sans la nommer.
- **A4** L'indice découpe le mot en syllabes. L'explication le relit.

**`MAT-CP-10`**. Reste à servir « se repérer et se déplacer ». Ranger des éléments (M5) ne fait ni l'un ni l'autre. Accepté
sous conditions :

- **K1** L'enfant pose un objet sur la case demandée, et déplace un pion case par case en suivant des consignes. Les deux
  tâches sont dans le paquet.
- **K2** Le départ et l'orientation sont dessinés. "Avancer" n'est pas employé sans dire vers où.
- **K3** Quadrillage de 6 x 6 cases au plus, avec D4, D5, G1 et G2. Un pas repris avant "Valider" ne coûte rien.

`theo-archi` peut étudier ce geste avec celui de `MAT-CM1-12` (L1, L4).

**Paquets de S3-4 et S3-5 à surveiller**, d'après leur seule ligne dans le backlog :

| Paquet | Condition |
|---|---|
| `cm1-sciences-chaine-glisser` | M5a demande 4 maillons. La source n'en enchaîne que 3 (gland, écureuil, renard). Chaque chaîne a un seul ordre, et le sens est écrit : "est mangé par" |
| `cm1-periodes-glisser` | Il n'y a que 5 périodes, donc une seule suite. Au moins 2 plateaux rangent des traces ou des faits, un par période |
| `cm1-phrase-ponctuee-glisser` | La ligne porte sur la majuscule et la ponctuation : chaque plateau a un élément en trop, un mot sans sa majuscule ou un autre signe, dans la limite de 7. M4e s'y applique |
| `cp-frise-glisser`, `cp-qlm-hygiene-glisser` | M5h : pas de "se brosser les dents" avant ou après le petit-déjeuner sans texte support |
| `cp-qlm-saisons-glisser` | M5f : la saison de départ est écrite |
| `cp-figures-puzzle` | "cercle" demande la voix de l'adulte (M4a) |
| `cp-digraphes-puzzle` | La tuile en trop de M4g est obligatoire, sinon le digraphe est donné |

## 10. Lignes visées au sprint 4

Avis du 2026-12-31 sur `backlog.md` (`500792f7`), avant le code. Base : lecture du référentiel, des quatre paquets sources de
`round-two` et de mes arbitrages. Aucun contenu futur n'est validé ici.

| Ligne | Forme proposée | Avis |
|---|---|---|
| `FRA-CP-05` | lire un mot, choisir son image | **VALIDE SOUS RESERVE** de A1 à A9 |
| `EMC-CP-04` | lire une scène, choisir la réaction | **REFUSE** avec cette seule tâche. **VALIDE SOUS RESERVE** avec deux tâches : EC1 à EC6 |
| `QLM-CP-10` | classer les objets d'une scène dessinée | **VALIDE SOUS RESERVE** de PO1 à PO7 |
| `FRA-CM1-01` | lire un texte, choisir l'essentiel | **VALIDE SOUS RESERVE** de LI1 à LI6, couverture partielle |
| `LVE-CM1-05` | lire un message en anglais, répondre en français | **VALIDE SOUS RESERVE** de AN1 à AN5. Second lexique : **non exigé** |

**`FRA-CP-05`**. A1 à A4 restent (section 9). S'y ajoutent :

- **A5** Au moins une image fausse a un nom qui commence par la même lettre que le mot. Sinon la première lettre suffit.
- **A6** Trois images par question suffisent. Chacune fait au moins 148 px de large, et le mot et toutes les images sont
  visibles ensemble sans défiler aux trois fenêtres (F1).
- **A7** Je vois chaque dessin avant l'écriture du YAML. S'il peut recevoir deux noms, il est remplacé. Aucune lettre n'est
  dessinée dans l'image.
- **A8** Le nom d'une image n'est écrit nulle part avant la fin de la question.
- **A9** Un mot retenu n'est écrit dans aucun paquet de CP, y compris ceux de ce sprint : `cp-emc-differences-choix`,
  `cp-qlm-position-associer` et les droites.

Mots retenus. Le 2026-12-31, aucun n'est dans les textes des paquets de CP ni dans leurs lignes de `catalogue.yaml`, au
singulier comme au pluriel (comparaison par script). "lapin" et "sapin" y sont déjà : "lapin" n'est pas utilisé, "sapin"
sert seulement d'image fausse, car son nom n'est pas affiché.

| Mot | Indice (A4) | Images fausses | De rechange | À dessiner avec soin (A3) |
|---|---|---|---|---|
| cabane | ca - ba - ne | banane, canard | carotte | en planches, dans un arbre : sinon "maison" |
| salade | sa - la - de | sandale, sapin | savon | une salade entière, verte |
| carotte | ca - rot - te | cabane, botte | canard | |
| pantalon | pan - ta - lon | panda, ballon | papillon | |
| poule | pou - le | poupée, loupe | ampoule | avec un œuf : sinon "coq" |
| loupe | lou - pe | louche, poule | toupie | |
| mouche | mou - che | mouton, bouche | louche | grise, gros yeux, sans rayures : sinon "abeille" |
| cochon | co - chon | coquillage, bouchon | torchon | |
| râteau | râ - teau | radis, gâteau | bateau | |
| château | châ - teau | chapeau, gâteau | chameau | avec des tours |

Cela fait 26 dessins : 10 mots et 16 images fausses qui ne sont pas aussi des mots. Mots de réserve, dans cet ordre :
"parachute" (parapluie, parasol), "dragon" (drapeau, wagon), "poubelle" (poupée, échelle). "lavabo" est écarté : son image
se dit aussi "évier". "pirate", "tulipe" et "limonade" aussi : leurs images fausses sont trop éloignées, ou leur image se
dit "fleur" ou "verre".

**`EMC-CP-04`**. La ligne a deux moitiés : les personnes sont différentes, et aucune différence ne justifie de traiter
quelqu'un moins bien. Choisir la réaction ne sert que la seconde. Mon arbitrage de `round-two` (s31) demandait déjà une
seconde tâche, sur des différences individuelles nommées.

- **EC1** Deux tâches : dire ce qui est différent, ou pareil, entre deux enfants (3 questions au moins), et choisir la
  réaction qui convient (6 au moins). 10 questions au moins en tout.
- **EC2** Chaque différence est celle d'un enfant nommé, jamais d'un groupe. Le goût ne suffit pas : au moins 3 questions
  portent sur autre chose, comme la taille, les lunettes, la façon de parler ou la main qui écrit. Ni origine, ni
  religion, ni couleur de peau, ni argent, ni famille.
- **EC3** Une seule réaction est défendable. "Jouer chacun à son jeu" peut l'être : ce n'est jamais une réponse fausse. Les
  réponses fausses sont des réactions réelles d'enfants, pas des caricatures, et la bonne n'est ni la plus longue ni la
  seule gentille par son ton.
- **EC4** Une scène arrive une fois. L'exclusion répétée est la ligne `EMC-CP-03`. L'enfant qui écarte et l'enfant écarté
  changent d'une scène à l'autre, filles et garçons.
- **EC5** Aucune question ne porte sur l'enfant qui joue, ni sur ce qu'il ressent. L'indice fait penser à l'enfant de la
  scène, sans morale.
- **EC6** Scène de 25 mots au plus, en deux ou trois phrases. L'adulte peut la lire (E12).

**`QLM-CP-10`**. La ligne peut être couverte en entier : l'enfant emploie le mot en le donnant à un objet qu'il voit.

- **PO1** Les huit mots de la ligne servent de catégories. Une paire de contraires par plateau, donc 4 plateaux au moins,
  tous joués dans une partie. 4 à 6 objets par plateau (M2a).
- **PO2** La catégorie nomme son repère : "à gauche de l'arbre". Le repère est dessiné, unique, au même endroit pendant tout
  le plateau.
- **PO3** Pour gauche et droite, le repère n'a ni face ni dos : un arbre, pas un enfant ni un animal, dont la gauche n'est
  pas celle de l'enfant qui regarde. Pour devant et derrière, la face du repère est tournée vers l'enfant.
- **PO4** Chaque objet a une seule place défendable. Un objet "derrière" est caché en partie mais se reconnaît. "loin" est
  au moins trois fois plus éloigné du repère que "près". Un objet "au-dessus" n'est ni à côté ni de travers.
- **PO5** L'image porte la position. Ni la consigne, ni le nom de l'objet, ni l'indice, ni le texte alternatif ne la
  donnent. Le texte alternatif nomme le repère et les objets. Un enfant qui ne voit pas l'écran ne peut donc pas jouer :
  réserve ouverte, pas un motif de refus.
- **PO6** La scène entière reste visible pendant que l'enfant pose un objet. Chaque objet s'y reconnaît à la taille
  affichée et n'a qu'un nom (D10). Je vois les scènes avant l'écriture du YAML.
- **PO7** L'indice dit comment regarder, par exemple "Trouve d'abord l'arbre, puis l'objet."

Si un plateau ne peut pas porter la scène, j'accepte la carte-question : la scène, "Où est le ballon ?" et trois positions,
avec PO1 à PO7 et 10 questions au moins. "choisir" passerait alors à 59 entrées sur 86 au CP, soit 68,6 %, sous le plafond
de `DEC-0003`.

**`FRA-CM1-01`**. Mention obligatoire à la matrice : "restituer l'essentiel seul ; la longueur croissante n'est pas servie".

- **LI1** Au moins 10 textes, de 45 à 70 mots. L'enfant les lit seul : pas de bloc "Adulte".
- **LI2** Deux tâches : choisir le titre, et choisir la phrase qui résume le texte (3 textes au moins).
- **LI3** Chaque réponse fausse est vraie dans le texte, mais n'en est qu'un détail. Une réponse absente du texte se trouve
  sans comprendre.
- **LI4** Dans la moitié des textes au moins, la première phrase seule ne donne pas la réponse.
- **LI5** Les trois réponses ont la même forme et une longueur voisine. Dans la source, "Mila retrouve le propriétaire d'un
  chat" est la seule phrase parmi trois : à reprendre.
- **LI6** Chaque fait d'un texte documentaire a sa source en commentaire du YAML (C1). Dans la source, "Un volcan est une
  montagne" est inexact : à corriger.

**`LVE-CM1-05`**. En 2026-09, je demandais un second lexique avant d'ouvrir la ligne. Je lève cette condition : les noms de
`cm1-anglais` sont servis par trois jeux (choix, memory, puzzle), et AN2 règle les mots que l'enfant n'a jamais vus.

- **AN1** Les trois natures de la ligne sont lues : consigne, message, courte description, 3 textes au moins de chacune. 10
  questions au moins.
- **AN2** Tous les noms viennent de `cm1-anglais`. Tout autre mot est donné avec sa traduction sous le texte, par exemple
  "in : dans", sauf "hello", "yes" et "no". 5 mots traduits au plus par texte, et aucun n'est la réponse à lui seul.
- **AN3** L'anglais est correct et naturel, avec "the" quand il le faut. La source l'évite à cause d'un test de `round-two`
  absent de `round-three`. Un texte a 2 à 4 phrases, sauf une consigne, qui peut n'en avoir qu'une.
- **AN4** Le texte porte au moins deux informations de même nature, et une réponse fausse est l'autre information. Sinon
  reconnaître un seul mot suffit.
- **AN5** Question et réponses en français. Aucune question sur la grammaire, et personne ne doit prononcer l'anglais.

**Points du relecteur sur des paquets servis**. Avis dans les fiches `cm1-mesures-glisser`, `cm1-mesures-associer`,
`cp-semaine-glisser` et `cp-qlm-saisons-glisser`.

## 11. Page d'accueil (S5-1)

Base : lecture de la section « Sprint 5 » de `backlog.md`, des écrans actuels (`945a15cc`) et de mes verdicts de `round-two`
(`ARBITRAGE-PREALABLE-accueil-par-matiere.md`, `FICHE-accueil-par-matiere.md`). Rien n'est joué. « Écran de choix » désigne
l'accueil, le choix de la classe, le choix de la matière et toute liste de jeux. Les critères D1 à D9 s'y appliquent, D6 excepté.

| N° | Critère | Vérification |
|---|---|---|
| AC1 | L'accueil montre trois entrées : "Par classe", "Par matière", "Tous les jeux". Elles sont visibles ensemble sans défiler aux trois fenêtres (F1). Aucune n'est déjà choisie. Un pictogramme n'est pas exigé | Test d'écran |
| AC2 | Le choix de la classe dit "Choisis ta classe.", celui de la matière "Choisis une matière.". Le mot "niveau" n'est écrit nulle part : pour un enfant, c'est le facile et le difficile | Test |
| AC3 | Les classes vont de la plus petite à la plus grande, sans mot ni signe de difficulté. Elles sont visibles ensemble sans défiler, comme AC1 | Test et test d'écran |
| AC4 | Libellés des matières : Français, Maths, Questionner le monde, Sciences, Histoire-géographie, Vivre ensemble, Anglais, Arts plastiques, Musique, Histoire des arts, Sport. Cet ordre est le même partout, une matière absente est sautée | Test |
| AC5 | Chaque matière a son mot écrit et son pictogramme. La couleur ne la désigne jamais seule. Les 11 pictogrammes de `round-two` sont acceptés. Un dessin modifié repasse devant moi avant le code | Test pour la présence, jeu |
| AC6 | Aucune teinte de matière n'est grise, car elle paraîtrait inactive. Aucune n'entre dans un écran de jeu, où la couleur sert au juste et au faux | Jeu |
| AC7 | Une liste filtrée écrit en titre la classe ou la matière choisie, les deux dans le parcours par classe. Dans le parcours par matière, les jeux sont groupés sous le nom de leur classe | Test et jeu |
| AC8 | "Tous les jeux" groupe les jeux par classe ou par matière, dans les ordres d'AC3 et d'AC4, avec le nom de chaque groupe écrit. Chaque carte porte sa classe en texte | Test |
| AC9 | Deux cartes d'un même écran ne se confondent pas : leurs textes diffèrent par un mot au moins, pas seulement par la ponctuation | Test sur le catalogue servi |
| AC10 | Le retour mène à l'écran de choix précédent et porte un mot, pas une flèche seule. Le retour et "Tous les jeux" sont visibles à l'arrivée sans défiler, toujours à la même place. La liste entière peut se passer du second, qui est son titre | Test et jeu |
| AC11 | Après une partie finie, arrêtée ou perdue, "Les jeux" et "Arrêter la partie" mènent à l'accueil, pas à la liste entière. La classe et la matière ne sont pas retenues : l'enfant suivant ne doit pas trouver une liste déjà filtrée | Test et jeu |
| AC12 | Le nom d'une entrée, d'une classe, d'une matière ou d'un jeu est à 24 px au moins, entier, sur deux lignes au plus, sans mot coupé | Test d'écran |
| AC13 | Au clavier, l'ordre de parcours est celui de la lecture, et la carte qui a le focus n'est jamais cachée, par exemple par un bandeau fixe. Le pictogramme est muet pour le lecteur d'écran, car le mot le dit déjà | Jeu |
| AC14 | Aucun texte ne compare l'enfant, sa classe ou ses résultats. Ni score, ni étoile, ni jeu "recommandé" | Lecture et jeu |

- **AC9.** Six paires sont dans `P1163`. Deux autres, au CP, ne diffèrent que par le point d'interrogation : "Nom ou verbe"
  et "Un ou plusieurs". Dans chaque paire, les deux mécaniques diffèrent. J'accepte une seconde ligne sur la carte qui dit ce
  que l'enfant fait, ou un titre changé. Un titre changé est un écart admis pour R1 et passe par `relecteur-pedagogique`.
- **Défiler** est admis pour le choix de la matière et pour les listes de jeux. Ce n'est pas un motif de refus.
- **CP** : l'adulte peut lire "Questionner le monde". Le pictogramme porte la reconnaissance.

Le verdict va dans `ecran-accueil.md`. Je joue les trois parcours aux trois fenêtres, jusqu'à la fin d'une partie et au
retour à l'accueil.

### Accordéons par matière

Ajouté le 2027-01-01, après lecture du code de `07eedb9a` et avant de jouer. Par décision de l'utilisatrice, `/matieres`
montre un accordéon fermé par matière et le clic y montre ses jeux. Je juge la réalisation, pas ce principe.

| Critère | Ce que la demande remplace |
|---|---|
| AC7 | Dans le parcours par matière seulement : la matière n'est plus le titre de l'écran, son bandeau la porte au-dessus de ses jeux. Le groupement sous le nom de la classe reste exigé. Le parcours par classe ne change pas |
| AC10 | Depuis les jeux d'une matière, "Retour" mène à l'accueil : il n'y a plus d'écran entre les deux. Depuis "Tous les jeux", il rend `/matieres` |

AC2, AC4 à AC6, AC9, AC11 à AC14 s'appliquent à `/matieres`, accordéons fermés et ouverts. S'y ajoutent :

| N° | Critère | Vérification |
|---|---|---|
| AC15 | À l'arrivée, tous les accordéons sont fermés et aucun jeu n'est visible, y compris après une partie | Test et jeu |
| AC16 | Toucher le bandeau n'importe où l'ouvre, le toucher encore le ferme. Le bandeau touché ne bouge pas, les jeux s'affichent dessous | Jeu |
| AC17 | Une forme, pas seulement une couleur, dit si l'accordéon est ouvert ou fermé, avec un contraste de 3 au moins. Le lecteur d'écran reçoit cet état | Jeu |
| AC18 | Accordéon ouvert, chaque jeu est sous le bandeau de sa matière et sous le nom de sa classe, CP avant CM1. Tous les jeux de la matière y sont | Test et jeu |

Défiler reste admis. Un jeu affiché sous le bas de la fenêtre à l'ouverture n'est pas un motif de refus.

## 12. CM2 (S5-3)

Base : lecture des critères, de `Paquet.java`, `Partie.java` et `JeuxJouablesTest.java` (`945a15cc`). `competences-cm2.md`
n'existe pas encore : ce qui dépend du programme est écrit comme une condition.

**Vies : la règle du CM1 est confirmée.** V1 : 3 cœurs. V2 : un cœur perdu à la révélation. V3 : aucun cœur rendu. V4 : la
partie s'arrête à 0 cœur, après la révélation et son bouton "Continuer". Le motif de la section 1 vaut au CM2 : trois réponses
révélées malgré l'aide disent qu'il faut les revoir et recommencer. Une règle plus dure réduirait l'entraînement de ceux qui en
ont le plus besoin. V5 à V9 ne changent pas.

**Valeurs au CM2**, pour chaque critère des sections 1 à 6 qui distingue les niveaux :

| Critère | Valeur au CM2 |
|---|---|
| V1 à V4 | Celles du CM1 |
| C4, consigne | Une phrase, 20 mots au plus. Aucune consigne du CM2 n'est reprise de `round-two` : toutes sont concernées, quelle que soit la mécanique |
| M1 à M8, niveaux | Ouvertes au CM2 |
| M9 saisie, M10 désignation, M11 dénombrer | Fermées au CM2. M9 et M10 s'ouvrent si une ligne le demande, après mes critères et avant le code : M9a accepte "velo" pour "vélo", ce qui ne convient pas à l'orthographe du CM2. M11 reste au CP |
| M2a, classer | 6 à 8 éléments, 2 à 4 catégories |
| M2b, relier | 6 paires au plus, avec une cible en trop au moins |
| M2f | Inchangé |
| M3a, memory | 6 à 8 paires |
| M3i | Les paires viennent d'un contenu déjà validé et servi au CM2. Le premier jeu du CM2 ne peut donc pas être un memory |
| M4b, M4e, M4g, puzzle | Une définition ; 3 à 8 emplacements ; 1 ou 2 tuiles en trop, qui portent une graphie de même son ou un accent |
| M5a, ranger | 4 à 6 éléments. Une phrase va jusqu'à 7, l'élément en trop compris |
| M7b, droite | 11 graduations au plus, deux repères au moins. Pas : DC1, DC2 et DC7 (section 15) |
| M7p, entiers | Celle du CM1 |
| M7q, fractions | DC3 à DC6 (section 15) |
| M8d, support | Le premier support du CM2 fait rejouer le couple. Ensuite, tout support plus long que le plus long déjà joué au CM2 |
| R1, reprise | Sans objet : tout contenu du CM2 est neuf et relu en entier (R9) |
| R12 | Je joue aussi la règle des vies sur le premier jeu du CM2 |

Les bornes de plateau restent celles du CM1 : la difficulté du CM2 vient du contenu, et un plateau plus grand tiendrait moins
bien dans les 551 px de F1. Les sections 7 à 10 portent sur des lignes du CP et du CM1 et ne s'appliquent pas au CM2.

| N° | Critère | Vérification |
|---|---|---|
| NV1 | Le CM2 est nommé dans le code partout où le niveau change une règle. Il n'hérite pas d'une valeur parce qu'il n'est pas le CP, comme le ferait aujourd'hui `boolean cp` dans `Paquet.java` | Lecture de la liste donnée par S5-5 |
| NV2 | Chaque borne du tableau a un test au CM2 : la valeur limite acceptée et la première refusée. Un dénombrement au CM2 est refusé | Test |
| NV3 | C4 est vérifié sur les consignes du CM2 pour toutes les mécaniques. `JeuxJouablesTest` ne le fait aujourd'hui que pour associer et memory | Test, avec un cas fautif de 21 mots au CM2 |
| NV4 | Un message d'erreur sur un paquet du CM2 dit "CM2", pas "CM1" | Test |
| NV5 | Droites qui dépendent du programme : les lignes sont écrites, la section 15 fixe les règles | DC1 à DC8 : test. DL1 à DL7 : lecture |
| NV6 | C2 au CM2 : l'item travaille ce que la ligne du CM2 ajoute au CM1. Un paquet du CM1 dont seul le niveau change est refusé | Lecture |

Aucun élève de CM2 n'a joué. La longueur de 20 mots et l'arrêt à 0 cœur sont un jugement d'enseignante, pas une mesure.

## 13. Référentiels du sprint 6 : critères non écrits

Écrit le 2027-01-01 **après** la réécriture des référentiels (`P1310`, F1). Ce n'est pas un critère préalable.

- **Étape non faite.** Je n'ai écrit aucun critère avant les lots S6-1 à S6-8. Elle n'était pas sans objet : le process
  ne dispense pas un sprint de référentiels.
- **Ce qui existait avant les lots** : R-1 à R-6 et G1 à G12 de [`backlog.md`](../programme/backlog.md), commit `32c3470c`
  à 19:02:54 ; premier commit d'un lot, `b6c2b468`, à 19:14:28. Ce sont les critères du planning, pas les miens.
- **Ils ne remplacent cette étape qu'en partie.** Ils portent sur la source, le rattachement, les codes et la présence
  d'une couverture jugée. Aucun ne demande de vérifier que l'intitulé est fidèle au texte, ni que le motif
  « atteignable » ou « non couvrable » est juste.
- **Usage dans les fiches** : `emc`, `francais`, `histoire-geo` et `maths` citent R-1 à R-6 ; `arts`, `eps`, `langues` et
  `qlm-sciences` ne les citent pas.

Aucun critère n'est ajouté après coup et les huit verdicts ne changent pas. Ils ont été rendus sans critères préalables
de ma part.

## 14. S7-1 : réponses justes comptées fausses dans `cm1-sciences-chaine-alimentaire`

Écrit le 2027-01-01, avant toute correction du YAML. Base : lecture des 11 items à `297d96c6` et pages de Wikipédia lues
le même jour, en français sauf mention « en ». Critère en cause : C1.

| Item | Proposition comptée fausse | Constat | Page |
|---|---|---|---|
| 1 | « le mulot » | vraie : graines « d'arbres comme le chêne » | Apodemus sylvaticus |
| 1 | « le renard » | vraie : les glands sont cités parmi les fruits qu'il consomme | Renard roux |
| 2 | « la chouette » | vraie : prédateurs de l'écureuil, « rapaces diurnes et nocturnes » ; « owls » | Écureuil roux ; Red squirrel (en) |
| 3 | « des glands » | vraie : les léporidés sont cités parmi les prédateurs des glands. Le lapin n'est pas nommé | Gland (fruit) |
| 4 | « la chouette » | vraie : « Sa plus grosse proie est le lapin de garenne, le plus souvent juvénile » | Chouette hulotte ; Lapin de garenne |
| 5 | « l'écureuil » | vraie : même relation qu'à l'item 2 | Écureuil roux ; Red squirrel (en) |
| 9 | « ils risqueraient de manquer de nourriture » | défendable : plus nombreux, les lapins peuvent manquer d'herbe. Raisonnement de ma part, sans page | |
| 6, 7, 8, 10, 11 | toutes | aucune réponse juste comptée fausse | |

**Textes acceptés d'avance.** Le texte remplace le champ entier, mot pour mot. Un champ absent ne change pas.

| Paquet | Réserve | Item | Champ | Texte accepté |
|---|---|---|---|---|
| `cm1-sciences-chaine-alimentaire` | `P1220` | 1 | `distracteurs` | "la chouette", "l'épervier" |
| `cm1-sciences-chaine-alimentaire` | `P1220` | 2 | `distracteurs` | "le lapin", "le chevreuil" |
| `cm1-sciences-chaine-alimentaire` | `P1220` | 3 | `distracteurs` | "des vers de terre", "des chenilles" |
| `cm1-sciences-chaine-alimentaire` | `P1220` | 4 | `distracteurs` | "le chevreuil", "la mésange" |
| `cm1-sciences-chaine-alimentaire` | `P1220` | 5 | `distracteurs` | "le renard", "les glands" |
| `cm1-sciences-chaine-alimentaire` | `P1220` | 9 | `distracteurs` | "ils resteraient aussi peu nombreux qu'avant", "ils disparaîtraient à leur tour" |

Sources des textes neufs : Chouette hulotte (proies animales seulement), Épervier d'Europe (oiseaux), Chevreuil d'Europe
(« mammifère herbivore »), Lapin de garenne (« herbivore »). Item 9 : jugement de ma part, remplacé par F4 en section 15.

| N° | Critère | Vérification |
|---|---|---|
| CA1 | Item 1 : les deux distracteurs changent. Remplacer le mulot seul laisse « le renard », qui est vrai : refusé | Diff du YAML |
| CA2 | Items 2, 3, 4, 5 et 9 : corrigés aussi. Si un seul reste, le paquet n'est pas VALIDE : R6 interdit de servir un défaut de C1 | Diff du YAML |
| CA3 | Un autre texte est admis si une source citée dans la fiche montre que la proposition est fausse, et s'il respecte C3. « La mésange » est refusée à l'item 1 : elle mange des graines d'arbres (Mésange charbonnière) | Lecture de la source |
| CA4 | Énoncés, bonnes réponses, indices et items 6, 7, 8, 10 et 11 ne changent pas en S7-1. S7-8 change ensuite six champs, item 10 compris (section 15) | `comparer-contenu.py` au code 0, avec ces seuls écarts de plus |
| CA5 | Aucune proposition n'est coupée ni superposée aux trois fenêtres | `ControleDesItemsTest` sur ce paquet |
| CA6 | Je joue les items modifiés, avec erreurs, jusqu'à la révélation et à la fin de partie | Verdict dans `cm1-sciences-chaine-alimentaire.md` |

`CHA-R1` (distracteurs trop faciles, item 6 d'abord) reste ouverte et ne bloque pas S7-1.

## 15. Premiers jeux du CM2 et retrait du million (S7-2)

Écrit le 2027-01-01, avant tout code et tout contenu de S7-3 à S7-8. Base : « Sprint 7 » de
[`backlog.md`](../programme/backlog.md) (T-1 à T-8), `competences-cm2.md` en mathématiques et en français, les deux PDF du
programme qu'ils citent, relus ce jour (SHA-256 identiques ; maths p. 5 à 11, français p. 14 à 20), `Paquet.java` et
`QuestionASituer.java` à `942fe4a6`. Rien n'est joué. Les sections 1 à 5 et 12 s'appliquent ; ce qui suit s'y ajoute.

### Lecture des lignes à la droite graduée

| Ligne | Décision |
|---|---|
| `MAT-CM2-02` | La droite place des entiers jusqu'à 999 999 999 |
| `MAT-CM2-04` | Aucun paquet de droite ne la cite : passer de 7/4 à 1 + 3/4 se joue au choix ou à relier. Elle justifie seulement les fractions supérieures à 1 |
| `MAT-CM2-05` | La droite place des fractions, de 0 à un entier |
| `MAT-CM2-09` | Aucun paquet de droite ne la cite : les relations entre unités se jouent au choix ou à relier. Elle justifie seulement les centièmes et les millièmes |
| `MAT-CM2-10` | La droite place des décimaux et des fractions décimales, toujours sur un pas écrit à virgule |

- **Les centièmes ne suffisent pas.** Le CM1 va déjà jusqu'aux centièmes (p. 6), le CM2 ajoute les millièmes (p. 10). Un
  paquet `-10` sans millième ne travaillerait rien que le CM2 ajoute (NV6). Le pas de 0,001 est donc admis.
- **Les fractions supérieures à 1 ne suffisent pas non plus.** Elles sont déjà au CM1 (p. 6). Le CM2 ajoute les dénominateurs
  de 21 à 60 (p. 10), d'où DL2.
- **Parts non servies par la droite**, à nommer dans les verdicts : repérer un point (donner le nombre d'une graduation
  montrée) et placer une somme comme 1 + 3/4 (`P1401`).

### Règles de droite vérifiées par le code

Au CM2 seulement. Les règles du CP et du CM1 ne changent pas. DC1 à DC8 remplacent M7b et M7q au CM2. Restent vraies au CM2
les règles communes : deux ou trois repères, 11 graduations au plus, repères et nombres sur une graduation, 7 valeurs
différentes au moins, pas deux nombres de même valeur sur une droite.

La **forme** d'une droite est celle de l'écriture de son pas : entier (`100`), fraction (`1/4`) ou à virgule (`0,01`). Le pas
`1/10` est une fraction, le pas `0,1` est à virgule, même si leur valeur est égale.

Notation des exemples : bouts et repères, pas, nombres, comme dans `CatalogueYamlTest`. Un exemple d'une seule droite est à
compléter par d'autres droites justes, pour que seule la règle citée soit en cause.

| N° | Règle | Droite acceptée | Première refusée |
|---|---|---|---|
| DC1 | Pas entier : tous les repères et tous les nombres s'écrivent en entiers. 12/4 n'y est pas admis : chaque fraction y vaudrait un entier, et DC6 ne contrôlerait plus rien | 0 à 900 000 000, pas 100 000 000, placer 700 000 000 | 0 à 10, pas 1, placer 12/4 |
| DC2 | Pas en fraction : il s'écrit `1/b`, avec b de 2 à 10. Sinon l'unité n'a pas un nombre entier de parts, ou le saut n'est pas une part | 0 à 2, pas 1/5, placer 8/5 | 0 à 2, pas 2/5, placer 8/5 |
| DC3 | Pas en fraction : la droite part de 0 et finit à un entier, 1 au moins. Tous les repères s'écrivent en entiers | 0 à 5, pas 1/2, placer 7/2 (11 graduations) | 1 à 3, pas 1/5, placer 8/5 ; et 0 à 3/2, pas 1/4, placer 5/4 |
| DC4 | Pas en fraction : tous les nombres s'écrivent en fractions | 0 à 2, pas 1/2, placer 3/2 | 0 à 2, pas 1/2, placer 1,5 |
| DC5 | Parmi les questions des droites à pas en fraction du paquet, un tiers au moins place un nombre strictement supérieur à 1 | 3 questions sur 9 | 3 questions sur 10 |
| DC6 | Parmi les mêmes questions, 3 dénominateurs écrits au moins, et un tiers au moins où le dénominateur n'est pas le nombre de parts de **l'unité**, le b de DC2 (`P1491`) | 3 questions sur 9 | 3 questions sur 10 |
| DC7 | Pas à virgule : 0,1, 0,01 ou 0,001, et aucun autre. Le pas se compare par sa valeur : `0,10` est accepté comme `0,1`, car l'enfant ne le voit jamais | 12,34 à 12,35, pas 0,001, placer 12,347 | 12,34 à 12,341, pas 0,0001, placer 12,3407 ; 0 à 0,2, pas 0,02, placer 0,06 |
| DC8 | Pas à virgule : les repères s'écrivent en entiers ou à virgule, et les nombres en entiers, à virgule ou en fraction de dénominateur 10, 100 ou 1 000. Ces fractions ne comptent ni dans DC5 ni dans DC6, et la droite n'a pas à partir de 0 | 0,3 à 0,4, pas 0,01, placer 37/100 et 0,32 | 0,2 à 0,3, pas 0,01, placer 1/4 ; et 3/10 à 4/10, pas 0,01, placer 0,37 |

Paquets entiers pour les limites de DC5 et DC6, à recopier dans le test. Seule la règle citée refuse.

| Règle | Acceptée | Refusée |
|---|---|---|
| DC5 | `0 2\|1/4\|1/4 1/2 3/4 3/2 7/4+0 1\|1/10\|1/5 3/5+0 3\|1/3\|2/3 4/3` | la même, 9/10 ajouté à la droite de 0 à 1 |
| DC6, le tiers | `0 2\|1/4\|1/4 3/4 5/4 7/4 3/2+0 2\|1/3\|1/3 4/3+0 1\|1/10\|1/5 3/5` | la même, 2/3 ajouté à la droite de 0 à 2 en tiers |
| DC6, les 3 dénominateurs | `0 2\|1/4\|1/4 1/2 3/4 5/4 3/2 7/4+0 5\|1/2\|10/4 7/2+0 3\|1/3\|4/3` | `0 2\|1/4\|1/4 1/2 3/4 5/4 3/2 7/4+0 5\|1/2\|10/4 7/2` |
| DC6, `P1491` | | `0 2\|1/4\|1/4 3/4 5/4 7/4+0 2\|1/3\|2/3 4/3+0 2\|1/5\|3/5 7/5` |

**Limites T-2 et T-3.** Trois droites restent refusées par des règles existantes : 0 à 3 par 1/4 (13 graduations), 2,3 à 2,5
par 0,01 (21), 12,3 à 12,4 par 0,001 (101). Une droite en centièmes couvre donc un dixième au plus, une droite en millièmes un
centième au plus. Une droite peut passer un dixième : 2,35 à 2,45 par 0,01 est admise. T-2 est vérifiée par
`ControleDesItemsTest` : 0 à 900 000 000 par 100 000 000 a 10 graduations et tient dans la borne ; 9 000 000 à 10 000 000
par 100 000 en a 11 avec un repère de 10 caractères et est refusée.

**Tests CM2 actuels à changer en S7-3.** Le paquet `0 1|1/4|1/4 1/2 3/4+0 1|1/10|1/5 3/5 4/5 9/10`, accepté aujourd'hui au CM2,
est refusé par DC5. Les refus ci-dessous restent des refus, mais par DC5 : aucun de ces paquets ne place un nombre supérieur à 1.
Ils sont dans `lesDroitesSontBornees` et dans `unRefusDeBornesDeDroitesOuDeDenombrementNommeLeNiveau`, qui attendent :

- « va de 0 à 1 » et « au CM2, une droite en fractions » pour `0 2|1/4|1/4 1/2 3/4+0 1|1/10|1/5 3/5 4/5 9/10` : DC3 accepte
  désormais la droite de 0 à 2, le message attendu devient celui de DC5 ;
- « au moins 3 dénominateurs » et « un tiers », deux paquets sur la seule droite de 0 à 1 par 1/10 : ils enfreignent aussi DC6.
  Pour tester DC6 seule, prendre les paquets du tableau ci-dessus.

### Règles de droite vérifiées à la lecture

| N° | Critère |
|---|---|
| DL1 | `-02` : M7p (trois pas différents, la moitié des droites ne partent pas de 0). La moitié au moins des nombres placés dépassent 999 999. Aucun nombre écrit au-delà de 999 999 999. 9 000 000 à 9 900 000 par 100 000 est acceptée, 0 à 1 000 000 000 est refusée |
| DL2 | `-05` : dénominateurs de 60 au plus. Deux questions au moins ont un dénominateur de 21 à 60, sur une fraction simple à réduire. 45/30 sur une droite de 0 à 2 par 1/2 est acceptée. 90/72 est refusée |
| DL3 | `-05` : au-delà de 1, l'explication donne le nombre de parts de l'unité, puis l'entier et le reste. « De 0 à 1, il y a 4 parts égales. 7/4, c'est 1 et 3/4. » L'erreur visée prend toute la droite pour l'unité |
| DL4 | `-10` : une droite au moins en centièmes et une au moins en millièmes. Pas de droite à pas en fraction. Une droite au moins est au-delà de 1. Seulement des dixièmes et des centièmes : refusé |
| DL5 | `-10` : deux fractions décimales au moins, dont une sur une droite en centièmes ou en millièmes. Un décimal s'écrit sans zéro final inutile : 2,4, pas 2,40 |
| DL6 | L'explication compte les sauts depuis un nombre écrit sur la droite et nomme le saut en mots : « un centième ». Elle n'emploie pas « la virgule se déplace » |
| DL7 | Un paquet de droite cite une seule des lignes `-02`, `-05`, `-10` |

### Critères communs aux contenus de S7-4 à S7-7

| N° | Critère |
|---|---|
| CC1 | NV6 : la moitié au moins des questions, ou des éléments sur un plateau, travaillent la colonne « Le CM2 ajoute ». Un quart suffit pour `MAT-CM2-04`, `-05`, `-06` et `-11` et pour `FRA-CM2-19`, `-23` et `-31`, où le texte demande surtout de renforcer le CM1. À la droite, DL1, DL2 et DL4 fixent cette part. Le reste peut consolider. Aucun item ne vient d'un paquet du CM1 |
| CC2 | Chaque part de la colonne « Parts » a un item au moins dans les paquets de la ligne. Une part absente est nommée dans le verdict, et la ligne n'est pas couverte en entier |
| CC3 | En mathématiques, aucun distracteur n'a la valeur de la bonne réponse : 6/8 à côté de 3/4, ou 2,50 à côté de 2,5, est refusé. Même refus entre deux cibles à relier ou deux éléments à ranger (M2c, M5e) |
| CC4 | Chaque distracteur de calcul ou de grammaire vient d'une erreur que le développeur sait nommer. Un nombre au hasard est refusé |
| CC5 | L'indice rappelle la règle ou la première étape. L'explication donne la raison, pas seulement le résultat |
| CC6 | Une explication ne dit ni « la virgule se déplace », ni « on ajoute un zéro » : les chiffres changent de rang. Elle n'emploie pas le produit en croix |
| CC7 | Tous les résultats sont recalculés par script avant mon verdict, et je refais ce calcul |

### S7-4 : nombres

| Ligne | Le CM2 ajoute | Parts | Refusé |
|---|---|---|---|
| `-01` | la classe des millions | lire, écrire, décomposer, valeur d'un chiffre | Un paquet sans zéro intercalé, comme 30 005 060. Une faute d'accord : « deux cents millions » et « quatre-vingts millions », mais « deux cent mille ». Deux conventions de trait d'union dans un paquet |
| `-02` | les nombres de 7 à 9 chiffres | comparer, encadrer, intercaler, ordonner | Un encadrement sans sa précision (« entre deux millions qui se suivent »). Un rangement où le nombre de chiffres suffit |
| `-03` | des diviseurs d'un nombre jusqu'à 100, tous les diviseurs d'un nombre jusqu'à 30, diviseurs communs jusqu'à 30, multiples communs de deux nombres inférieurs à 15 | multiples, diviseurs, diviseurs communs, multiples communs | Un critère de divisibilité autre que 2, 5 et 10. Un élément à classer juste dans deux catégories : 20 avec « multiples de 2 » et « multiples de 5 » |
| `-04` | les dénominateurs de 21 à 60 | représenter, lire ou écrire ; fraction vers entier et fraction ; l'inverse | Un dessin dont les parts ne sont pas égales, ou dont l'unité n'est pas identifiable quand la fraction dépasse 1 |
| `-05`, hors droite | les dénominateurs de 21 à 60 | comparer, encadrer entre deux entiers | Une comparaison qui exige un calcul hors du CM2. Sont admis : même dénominateur, même numérateur, un dénominateur multiple de l'autre, position par rapport à 1/2 ou à un entier |
| `-06` | les dénominateurs de 21 à 60 et le calcul par un multiple commun | additionner, soustraire | Un paquet où tous les dénominateurs d'un même calcul sont égaux. L'erreur « 1/2 + 1/3 = 2/5 » doit servir de distracteur une fois au moins |
| `-07` | la fraction non unitaire d'une quantité et le produit d'un entier et d'une fraction | produit, fraction d'une quantité, fraction d'une grandeur avec son unité | Une fraction de quantité sans signification, comme 2/3 de 10 enfants. Le tiers ou le quart seuls : c'est le CM1 |
| `-08` | les millièmes | fraction décimale vers virgule, l'inverse, lecture en mots | Un paquet sans zéro intercalé, comme 7/100 = 0,07 |
| `-09` | les millièmes | relations entre unités, partie entière, arrondi à l'entier | Un arrondi d'un nombre à égale distance de deux entiers, comme 2,5. Un paquet où l'arrondi est toujours égal à la partie entière |
| `-10`, hors droite | les millièmes | comparer, encadrer, intercaler, ordonner ; décimaux et fractions décimales | Un paquet où le nombre qui a le plus de chiffres est toujours le plus grand : 3,8 et 3,125 doivent s'y opposer |

Les limites T-4 à T-8 s'appliquent. Les fractions s'écrivent `a/b`, comme au CM1.

### S7-6 : calcul

| Ligne | Le CM2 ajoute | Parts | Refusé |
|---|---|---|---|
| `-11` | la moitié des nombres impairs jusqu'à 15 | tables, moitiés, relations entre fractions, écritures décimales | « 1/3 = 0,33 », faux. |
| `-12` | × et ÷ par 100 et 1 000 sur un décimal | multiplier, diviser | Un résultat au-delà des millièmes |
| `-13` | deux décimaux à additionner, un entier ajouté avec retenue, 48, 49, ..., 98, 99 à ajouter ou à soustraire | entier et décimal (ajouter, soustraire), deux décimaux à additionner, 8, 9, ..., 98, 99 | Une soustraction de deux décimaux, ou d'un entier à un décimal avec retenue : le texte ne les demande pas (p. 11, `P1402`) |
| `-14` | dizaines, centaines ou milliers entre eux, diviser par 4 ou par 8 | produit, distributivité, division | Une division qui ne tombe pas juste. Un facteur de plus de 9 dizaines, centaines ou milliers |
| `-15` | toute la ligne | double, moitié, × 5, × 50 | Un nombre de plus de deux chiffres après la virgule |
| `-16` | les décimaux et la division | une estimation pour deux opérations différentes au moins | Le résultat exact parmi les propositions. Un distracteur dont l'écart au résultat exact n'atteint pas 3 fois celui de la bonne réponse |
| `-17` | deux paires de parenthèses | une paire, deux paires | Un calcul qui suppose la priorité de × sur + : 3 + 4 × (2 + 1). Un calcul dont le résultat ne change pas sans les parenthèses, de gauche à droite : (2 + 3) × 4. Ce résultat sans parenthèses est l'un des distracteurs |
| `-18` | le multiplicateur de deux chiffres ou plus | | Un paquet où la place de la virgule suffit toujours à trouver. Il faut aussi des erreurs de table ou de retenue |
| `-19` | le quotient décimal | dividende entier, dividende décimal | Un quotient qui ne finit pas, ou qui dépasse les millièmes. Un diviseur de plus d'un chiffre |

`-18` et `-19` : une question demande le résultat. Le verdict dit que la technique posée n'est pas servie.

### S7-7 : français

Chaque phrase est lue en entier par l'enfant. Le mot ou le groupe à analyser est toujours donné dans sa phrase, et il est
nommé ou recopié, pas seulement coloré. La terminologie est celle du programme (p. 16).

| Ligne | Le CM2 ajoute | Parts | Refusé |
|---|---|---|---|
| `-18` | les sens figurés ou abstraits | trois mots polysémiques au moins, deux sens chacun | Un sens qu'aucun dictionnaire cité dans la fiche ne donne. Deux sens qui conviennent à la même phrase |
| `-19` | l'homonyme et la formation des mots rapprochée du sens | radical, préfixe, suffixe, synonyme, antonyme, homonyme | Un faux préfixe (« image » avec im-). Un synonyme hors contexte (R10) ou d'une autre nature |
| `-23` | le sujet inversé | sujet, sujet inversé, groupe verbal, groupe circonstanciel | Un paquet où « qui est avant le verbe » suffit toujours |
| `-24` | l'attribut, et COD contre COI | attribut, COD, COI | « du pain » ou « des pommes » sans explication de l'article. Un lieu exigé par le verbe (« aller à l'école ») donné comme COI. Un attribut avec le seul verbe être |
| `-25` | toute la ligne | temps, lieu, cause | Un complément qui a deux lectures (« à la fête », « au dîner »). Un complément donné hors de sa phrase s'il en dépend. T-6 : 6 éléments |
| `-27` | la préposition et la conjonction de subordination | ces deux classes, et trois autres au moins | Un mot hors phrase qui a deux natures (« ferme », « avant »). « que » ou « qui » pronom relatif donné comme conjonction |
| `-28` | la fonction et les variations | sujet, complément, personne, nombre | « nous », « vous » ou « elle » hors phrase. « le », « la », « les » ou « leur » déterminant compté comme pronom |
| `-30` | toute la ligne | phrase simple, phrase complexe | Un paquet où la phrase la plus longue est toujours la complexe. Il faut une phrase simple avec un infinitif et une avec un temps composé, qui compte pour un seul verbe |
| `-31` | les variations particulières (-al, -eux, -eau, x du pluriel), en contexte | classes qui varient, accord en genre, accord en nombre | Un adjectif qui peut s'accorder avec deux noms (« des boîtes de chocolat noir(es) ») |
| `-32` | le sujet inversé et l'attribut | verbe, verbe avec sujet inversé, attribut | Un sujet qui admet deux accords (« une foule de gens », « la plupart ») |
| `-33` | toute la ligne | être, avoir, un verbe du 1er et un du 2e groupe aux deux temps ; les huit autres verbes une fois au moins ; deux temps | Faire nommer le temps d'une forme ambiguë : « il finit », « il dit » sont au présent et au passé simple. « je chantais » comme distracteur de « je chantai » sans rien qui fixe le temps |
| `-34` | le plus-que-parfait | auxiliaire et participe, forme négative aux deux temps | « personne », qui se place après le participe. À ranger : un mot qui peut changer de place (« hier »). Moins de la moitié au plus-que-parfait |

`-31`, `-32` et `-33` : un distracteur est une forme qui existe ou une erreur que les enfants écrivent. L'accord du participe
passé avec avoir relève de `-35` : aucun item n'en dépend. Avec être, l'accord est juste partout où il apparaît.

### S7-8 : le million sort du CM1

Les textes ci-dessous remplacent le champ entier, mot pour mot. Les espaces des milliers et celle du deux-points sont
insécables. Un champ absent ne change pas. Un autre texte repasse devant moi avant le code.

**Textes acceptés d'avance, S7-8** : `cm1-grands-nombres` et `cm1-sciences-chaine-alimentaire`, comparés à round-two. Ces lignes
s'appliquent après celles de la section 14 et l'emportent sur elles.

| Paquet | Réserve | Item | Champ | Texte accepté |
|---|---|---|---|---|
| `cm1-grands-nombres` | `P1175` | 7 | `enonce` | "Écris en chiffres : deux cent quatre mille soixante." |
| `cm1-grands-nombres` | `P1175` | 7 | `bonneReponse` | "204 060" |
| `cm1-grands-nombres` | `P1175` | 7 | `distracteurs` | "240 060", "204 600" |
| `cm1-grands-nombres` | `P1175` | 7 | `indice` | "Écris d'abord le nombre de mille, puis trois chiffres pour le reste." |
| `cm1-grands-nombres` | `P1175` | 14 | `enonce` | "Lis ce nombre : 605 080." |
| `cm1-grands-nombres` | `P1175` | 14 | `bonneReponse` | "six cent cinq mille quatre-vingts" |
| `cm1-grands-nombres` | `P1175` | 14 | `distracteurs` | "six cent cinquante mille quatre-vingts", "six cent cinq mille huit cents" |
| `cm1-grands-nombres` | `P1175` | 14 | `indice` | "Lis d'abord la classe des mille, puis les trois derniers chiffres ensemble." |
| `cm1-grands-nombres` | `P1210` | 23 | `enonce` | "Compare 99 999 et 100 000." |
| `cm1-grands-nombres` | `P1210` | 23 | `indice` | "Compte d'abord les chiffres de chaque nombre." |
| `cm1-sciences-chaine-alimentaire` | `P1500` | 2 | `indice` | "Ce prédateur chasse au sol, dans la forêt." |
| `cm1-sciences-chaine-alimentaire` | `P1500` | 4 | `indice` | "Ce prédateur chasse le lapin, et aussi l'écureuil." |
| `cm1-sciences-chaine-alimentaire` | `P1500` | 9 | `indice` | "Sans celui qui les chasse, des animaux peuvent se multiplier davantage." |
| `cm1-sciences-chaine-alimentaire` | `P1500` | 9 | `distracteurs` | "ils resteraient aussi nombreux qu'avant", "ils disparaîtraient à leur tour" |
| `cm1-sciences-chaine-alimentaire` | `P1404` | 10 | `indice` | "Sans celle qui les chasse la nuit, des animaux peuvent se multiplier davantage." |
| `cm1-sciences-chaine-alimentaire` | `P1404` | 10 | `distracteurs` | "ils resteraient aussi nombreux qu'avant", "ils quitteraient la forêt à leur tour" |

Relecture de S7-1 (`P1500`), les quatre écarts sont retenus avec le texte du relecteur :

| Écart | Motif |
|---|---|
| F1, item 4 | Les items sont tirés au hasard : un indice ne renvoie pas à un autre item |
| F2, item 9 | « ce qui » ne désigne pas un animal |
| F3, item 2 | Le pied d'un arbre est au sol : l'opposition n'aide pas à chercher |
| F4, item 9 | L'énoncé ne dit pas que les lapins sont peu nombreux. Le distracteur neuf vise l'erreur « rien ne change » et reste faux (C1) |

`cm1-grands-nombres-glisser` et `cm1-droite-entiers`, neufs, ne sont pas comparés à round-two :

| Paquet | Ce qui change | Valeur acceptée |
|---|---|---|
| `cm1-grands-nombres-glisser` | plateau 4, `elements` | "99 999", "999 000", "999 090", "999 900", "999 999" |
| `cm1-grands-nombres-glisser` | plateau 4, `explication` | "99 999 a cinq chiffres, les autres en ont six : c'est le plus petit." |
| `cm1-droite-entiers` | première droite, `reperes` | "0", "500 000", "900 000" |
| `cm1-droite-entiers` | première droite, troisième nombre | "800 000", à la place de 900 000 |
| `cm1-droite-entiers` | son `explication` | "800 000 est à 1 saut de 100 000 avant 900 000." |

Dans les trois paquets du million, `competence` devient "Lire, écrire, décomposer et comparer les nombres entiers jusqu'à 999 999".

| N° | Critère | Vérification |
|---|---|---|
| MI1 | Aucun autre champ ne change dans les quatre paquets | Diff des YAML |
| MI2 | Ni « million » ni `1 000 000` dans les trois paquets du million, quelle que soit l'espace | Recherche |
| MI3 | La droite a 10 graduations, 10 valeurs différentes restent dans le paquet, trois droites sur quatre ne partent pas de 0 | Calcul et chargement |
| MI4 | Aucun item coupé ni superposé, aux trois fenêtres | `ControleDesItemsTest` sur les quatre paquets |
| MI5 | Je rejoue les items changés, avec erreurs, jusqu'à la révélation et à la fin de partie | Verdict dans les quatre fiches |

Aucun élève de CM2 n'a joué. Les seuils de cette section (moitié, quart, tiers, deux items, 3 fois l'écart) sont des
jugements d'enseignante, pas des mesures.

## 16. Sprint 8 : lignes neuves du CP et du CM1, dettes de S8-2

Écrit le 2027-01-02, avant tout contenu de S8-3 à S8-6. Base : « Sprint 8 » de
[`backlog.md`](../programme/backlog.md), les quatre référentiels et les PDF qu'ils citent, relus ce jour (SHA-256
identiques ; maths CP p. 4 à 9, CM1 p. 5 à 9 ; français CP p. 16, 17 et 20, CM1 p. 14 et 16 à 18), `Paquet.java`,
`QuestionAAssocier.java`, `QuestionAOrdonner.java`, `LecturePlateaux.java` à `c76ffeaa`. Rien n'est joué. Les sections 1 à 5
s'appliquent ; ce qui suit s'y ajoute.

### Mécaniques changées

| Ligne | Proposé | Décision |
|---|---|---|
| `MAT-CP-12` | ranger | **Saisie** : « De 2 en 2 : 14, 16, 18, ? ». Ranger 14, 16, 18, 20 se fait en comparant les nombres, sans compter de 2 en 2 : c'est `MAT-CP-02`. À défaut, choix |
| `FRA-CM1-29` | classer | **Choix**. Classer ne fait pas passer d'un type ou d'une forme à l'autre, que la ligne demande |
| `FRA-CM1-41` | ranger | **Choix**. Ranger ne sert que la négation : rien à l'écran ne demande l'infinitif |
| `MAT-CM1-32` | saisie | **Saisie acceptée au CM1, pour un nombre seulement**. `P1167` ne la fermait que pour l'orthographe. `Paquet` la refuse encore (`P1681`). Si elle n'est pas ouverte à temps, choix, sans repasser devant moi |

Les 24 autres mécaniques sont acceptées. « choisir » passe à 61 jeux sur 100 au CP et 66 sur 102 au CM1 (64,7 %), sous le
plafond de 70 % (`DEC-0003`), si tous les paquets sont servis.

### Critères communs aux 28 paquets

| N° | Critère |
|---|---|
| CS1 | CC3, CC4, CC5 et CC7 (section 15) valent ici, et CC6 au CM1 |
| CS2 | Choix et saisie : 12 items au moins, 10 joués. Plateaux : le nombre minimal de la ligne, 3 à 5 joués. Un paquet peut en avoir plus que la partie |
| CS3 | Chaque part de la ligne a le nombre d'items ou d'éléments écrit ci-dessous. Une ligne sans ce compte n'est pas couverte |
| CS4 | Aucun item déjà présent dans un paquet du même niveau. Un mot peut revenir, pas la même question |
| CS5 | La consigne est unique pour tout le jeu. Si le lien demandé change d'un plateau à l'autre, l'élément le dit (« double de 6 ») ou un `support` d'une phrase le dit (« Ici, relie chaque mot à son contraire. »). L'indice ne suffit pas : il n'arrive qu'après une erreur |
| CS6 | Saisie d'un nombre : la consigne dit « en chiffres ». M9b n'exige alors ni l'écriture en lettres, ni le zéro initial au-delà de 9 |
| CS7 | Au CP, une phrase à lire fait 8 mots au plus, sauf un énoncé de problème. Consigne : C4 |
| CS8 | La bonne réponse n'est pas toujours la plus longue, la plus grande ou la première de la liste écrite |

### S8-3 : nombres et calcul du CP

Nombres et résultats de 0 à 100.

| Ligne | Parts et minimum | Refusé, puis exigé | Non servi |
|---|---|---|---|
| `MAT-CP-12`, saisie | De 1 en 1, de 2 en 2, de 10 en 10, à rebours de 1 en 1 : 3 items chacun. Le pas et le sens sont écrits, 3 nombres sont donnés, un seul « ? » | Partir toujours de 0, d'un nombre pair ou d'une dizaine : 2 suites de 2 en 2 partent d'un nombre impair, 2 suites de 10 en 10 d'un nombre comme 7. Moins de 4 items au-delà de 60. Moins de 3 passages de dizaine | La suite récitée à l'oral |
| `MAT-CP-13`, choix | Donner le rang dans une liste ou une file : 6. Nombre d'éléments qui précèdent : 4. Lire ou écrire un ordinal : 2. Dont 4 items au-delà de « dixième » et « vingtième » une fois | Une file sans origine ni sens. Demander l'élément qui occupe un rang : c'est `MAT-CP-14`. **Exigé** : pour le nombre de personnes devant, le rang lui-même est un distracteur | Rien |
| `MAT-CP-15`, choix | « + », « - », « = » à placer : 3 chacun. Calcul qui va avec une petite histoire : 3. Dont 2 égalités avec un calcul des deux côtés, ou le calcul à droite : 5 + 3 = 4 + 4, 9 = 6 + 3 | Un nombre 0 avec « + » ou « - » : 7 + 0 et 7 - 0 sont égaux. Deux signes possibles. Une suite « 47 + 3 = 50 + 5 », fausse d'après le programme, comme réponse juste | Rien |
| `MAT-CP-18`, relier | 3 plateaux de 4 paires. Ajouter : 5. Soustraire : 5. Six dizaines différentes au moins, dont une de 60 ou plus | Plus de 3 calculs sur une dizaine entière. Deux calculs de même résultat. Un plateau où le chiffre des unités suffit à relier. **Exigé** : la cible en trop vient d'une dizaine prise pour une unité (34 + 20 donne 36) ou du mauvais sens | Rien |
| `MAT-CP-19`, relier | 3 plateaux de 4 paires, éléments « double de 6 », « moitié de 46 ». Doubles de 1 à 10 : 3. Doubles de 20 à 50 : 2. Moitiés de 2 à 20 : 3. Moitiés de 40, 60, 80, 100 : 1. Moitié d'un autre nombre pair, à décomposer : 3 | Moitié d'un nombre impair. Au-delà de 20, moitié d'un nombre dont le chiffre des dizaines est impair (36, 50) : le CP n'apprend pas la moitié de 30. Dire qu'un double « ajoute 2 ». **Exigé** : chaque plateau mêle doubles et moitiés | Rien |
| `MAT-CP-20`, saisie | Nombre à deux chiffres plus un nombre de 1 à 9 : 6, dont 3 qui changent de dizaine et 2 avec 9. Deux nombres à deux chiffres : 6, dont 3 avec retenue | Une somme au-delà de 100. Plus de 2 items avec une dizaine entière. Une somme déjà dans les tables (7 + 8) | Rien |
| `MAT-CP-21`, choix | 12 problèmes, trois structures au moins : deux changements dans le même sens, deux changements de sens contraires, un tout dont on cherche une partie. 3 items chacune | Une donnée, un résultat intermédiaire ou final au-delà de 30. Plus de 35 mots. Un problème qui se résout en une étape, une donnée inutile. **Exigé** : à chaque fois, un distracteur est le résultat après une seule étape et l'autre vient d'une opération prise pour l'autre | Rien |

`MAT-CP-21` : l'adulte peut lire l'énoncé (E12). Les prénoms varient, filles et garçons.

### S8-4 : nombres et calcul du CM1

| Ligne | Parts et minimum | Refusé, puis exigé | Non servi |
|---|---|---|---|
| `MAT-CM1-14`, classer | 5 plateaux de 6 à 8. Multiples de 2, de 5, de 10 : 3 plateaux. Multiple ou diviseur : 2 plateaux, par exemple « Multiple de 8 », « Diviseur de 8 », « Ni l'un ni l'autre ». La moitié des nombres des 3 premiers ont 3 chiffres ou plus | Les catégories « multiple de 2 » et « multiple de 10 » ensemble : 20 va dans les deux. Le nombre de la catégorie (8) et 0 comme éléments. « Multiple de 12 » : 10 au plus. Un diviseur à reconnaître au-delà de 10. Un autre critère que 2, 5 et 10. **Exigé** : des catégories séparées, « Multiple de 2, pas de 10 », « Multiple de 5, pas de 10 », « Multiple de 10 », et 3 nombres pièges, comme 507 ou 251 | Rien |
| `MAT-CM1-15`, relier | 4 plateaux de 4 à 6. Fraction vers somme, somme vers fraction, encadrement (« entre 1 et 2 ») : 4 paires chacun. 4 dénominateurs au moins, 20 au plus | Une fraction égale à un entier (8/4). Deux éléments de même valeur sur un plateau. Un encadrement qui convient à deux éléments. **Exigé** : l'erreur « 7/4 = 7 + 1/4 » ou « 1 + 4/3 » sert une fois | Rien |
| `MAT-CM1-21`, relier | 3 plateaux de 4 à 6. Écriture décimale : 8 paires, dont 1/2, 1/4, 3/4, 1/10 et 1/5. Relations : 5 paires, comme 1/2 et 2/4, ou 1/4 + 1/4 et 1/2 | 1/3 = 0,33, faux. 1/8 : 0,125 dépasse les centièmes. Un dénominateur au-delà de 20, sauf 100. 1/2 et 5/10 parmi les éléments d'un plateau. **Exigé** : l'erreur « 1/4 = 1,4 » ou « 0,4 » sert une fois | Rien |
| `MAT-CM1-22`, relier | 3 plateaux de 4 à 6. Multiplier : 6. Diviser : 6. Chaque plateau mêle les deux, avec des chiffres communs : 4,5 × 10 et 4,5 ÷ 10 | Un résultat au-delà des centièmes. Plus de 2 nombres entiers à diviser. 3,4 et 3,40 sur un plateau. **Exigé** : un résultat avec un zéro après la virgule, comme 0,5 ÷ 10 = 0,05, 2 fois | Rien |
| `MAT-CM1-26`, choix | Une paire de parenthèses. Trois formes au moins : a - (b + c), a - (b - c), a × (b + c), a ÷ (b × c)... 3 items chacune | Un calcul dont le résultat ne change pas sans les parenthèses, de gauche à droite : (2 + 3) × 4. Un calcul qui suppose la priorité de × : 3 + 4 × (2 + 1). Une division qui ne tombe pas juste. Deux paires : c'est le CM2. **Exigé** : le résultat sans les parenthèses est un distracteur | Rien |
| `MAT-CM1-32`, saisie | 12 programmes de 2 à 4 étapes, la moitié à 3 ou plus. Nombre de départ donné. Chaque étape agit sur « le résultat ». Un même programme sert avec deux nombres, 2 fois. Entiers de 0 à 1 000, quatre opérations présentes | Chercher le nombre de départ : c'est `MAT-CM1-31`. Une étape qui peut se lire de deux façons (« ajoute le double »). Un résultat négatif. **Exigé**, en choix : les distracteurs sont une étape oubliée et deux étapes inversées | Rien |
| `MAT-CM1-33`, choix | Dire la règle : 4. Nombre suivant : 5. Motif suivant : 3, écrit en lettres (AB, AABB, AAABBB). Règles : ajouter, soustraire, multiplier. 4 termes donnés au moins, 3 pour un motif | 1, 2, 4 : deux règles conviennent. Un distracteur défendable. Un motif raconté par des mots ou des quantités : c'est une suite de nombres. **Exigé** : un distracteur vrai pour les deux premiers termes seulement (3, 6, 12, 24 et « ajouter 3 ») sert 2 fois | Les motifs dessinés : aucune image neuve ce sprint |

### S8-5 : français du CP

| Ligne | Parts et minimum | Refusé, puis exigé | Non servi |
|---|---|---|---|
| `FRA-CP-29`, ranger | 5 plateaux de 3 à 5 mots. Bouts : « début de l'alphabet », « fin de l'alphabet ». 3 plateaux ont des premières lettres toutes différentes, 1 a deux mots de même première lettre | Deux mots qu'on ne sépare qu'à la troisième lettre. Un mot qui commence par une lettre accentuée ou par œ. Quatre lettres qui se suivent (a, b, c, d) sur plus d'un plateau | Manier un dictionnaire |
| `FRA-CP-31`, relier | 4 plateaux de 3 ou 4. Mots de même sens : 6 paires. Contraires : 6 paires. CS5 : l'élément le dit (« contraire de lourd »), ou un plateau n'a qu'un lien et un `support` le dit | Une cible en trop qui convient à un élément. Deux synonymes parmi les cibles. Un mot à plusieurs contraires sans contexte : « clair », « doux ». « synonyme » ou « antonyme » dans la consigne | Rien |
| `FRA-CP-32`, classer | 4 plateaux de 4 à 6, catégories « accent aigu », « accent grave », « accent circonflexe ». 4 mots pour chacune. é ; è et à ; deux de â, ê, ô | Un mot à deux accents (« élève »). ç, ë, ï : ce ne sont pas des accents du programme. Un mot écrit avec ou sans accent selon les rectifications de 1990 (« boîte », « île », « goût »). Le signe montré dans le nom de la catégorie : l'enfant comparerait deux dessins | Rien |
| `FRA-CP-33`, puzzle | 11 plateaux, 5 joués, tableau ci-dessous : s, c, g, puis am, em, om, im, et deux mots en n | Une tuile en trop sans rapport avec la règle. Seulement des mots en m : l'enfant répondrait toujours m. « bonbon ». Un mot écrit dans la consigne ou l'indice (M4i) | Rien |
| `FRA-CP-35`, classer | 5 plateaux de 4 à 6. Types : 3 plateaux, 4 phrases pour chacun. Forme négative, oui ou non : 1. Forme exclamative, oui ou non : 1 | Un type et une forme dans les mêmes catégories : « Tu ne viens pas ? » va dans les deux. Une phrase en « ! » sur un plateau de types. « Tu ranges. » et « Range. » sans que l'explication les distingue. Catégories : « Elle raconte », « Elle demande », « Elle donne un ordre » admises, le terme exact est alors dans l'explication | Rien |
| `FRA-CP-36`, classer | 4 plateaux de 4 à 6. Un plateau avec « un » ou « une », deux sans déterminant, un avec des adjectifs (petit, petite) | « l' » et « les » devant le nom. Un mot qui a les deux genres : « élève », « livre », « tour ». Un adjectif de même forme aux deux genres (« rouge »). Un métier ou un jouet attaché à un sexe. Une règle fausse : « un mot en e est féminin ». **Exigé** : 2 noms masculins en e | Rien |
| `FRA-CP-39`, relier | 4 plateaux de 3 ou 4. être et avoir, les six personnes chacun : 12 paires | Deux pronoms de même forme sur un plateau (il et elle, il et on). être et avoir sur un plateau, sauf si l'élément a un trou qui n'en admet qu'un (« Ils ... faim. »). Une cible en trop qui convient à un élément : avec « tu », « est » convient si ni il, ni elle, ni on n'y sont | Rien |

Plateaux acceptés d'avance pour `FRA-CP-33`. La voix de l'adulte donne le mot (« Le mot est valise. »).

| Part | Mot | Tuiles | En trop |
|---|---|---|---|
| s | valise | va, li, se | sse |
| s | tasse | t, a, sse | se |
| c | cinéma | ci, né, ma | si |
| g | pigeon | p, i, ge, on | g |
| g | gare | g, a, re | ge |
| am | jambe | j, am, be | an |
| em | tempête | t, em, pê, te | en |
| om | pompe | p, om, pe | on |
| im | timbre | t, im, bre | in |
| en | tente | t, en, te | em |
| on | montagne | m, on, ta, gne | om |

Un autre mot est admis s'il sert la même part. L'explication dit la règle : « Devant m, b et p, on écrit am. » ; « Entre deux
voyelles, un seul s se lit z. »

### S8-6 : français du CM1

Chaque mot à analyser est donné dans sa phrase, entre guillemets.

| Ligne | Parts et minimum | Refusé, puis exigé | Non servi |
|---|---|---|---|
| `FRA-CM1-25`, choix | 6 mots au moins, deux disciplines chacun : « sommet », « produit », « racine », « milieu », « opération », « volume »... Sens dans une phrase : 8 items. Phrase où le mot a le sens d'une discipline : 4 items | Un sens sans dictionnaire cité en commentaire du YAML. Deux sens possibles dans la phrase. Un distracteur qui n'est pas un sens du mot, plus d'une fois par item | L'emploi dans ses propres phrases |
| `FRA-CM1-27`, relier | 5 plateaux de 4 à 6 : familles, préfixes, suffixes, et sens (du mot précis au mot général, « marteau » et « outil ») ; un cinquième au choix. CS5 par un `support` | Synonymes et contraires : c'est `FRA-CM1-11`. Un faux préfixe (« image »), une fausse famille (« mer » et « merci ») comme réponse juste. Un sens de préfixe faux pour le mot : « revenir » n'est pas toujours « venir de nouveau » | Rien |
| `FRA-CM1-29`, choix | Reconnaître les trois types : 3. Les deux formes : 2. Effet sur le lecteur : 3. Passer d'un type ou d'une forme à l'autre : 4 | Un type et une forme parmi les propositions d'une même question. Une transformation qui change aussi le temps, la personne ou le sens. Une négation sans « ne » comme réponse juste | La transformation dite à l'oral |
| `FRA-CM1-31`, choix | Verbe conjugué : 4. Groupe sujet entier : 4. Type du sujet : 4, les trois types présents | Un sujet inversé : c'est le CM2. Un impératif. Un verbe toujours à la deuxième place. **Exigé** : 2 phrases avec un infinitif, et un distracteur qui coupe le groupe sujet | Rien |
| `FRA-CM1-34`, classer | 4 plateaux de 6. « article », « possessif », « démonstratif » : 2 plateaux. « déterminant », « conjonction de coordination », « adverbe » : 2 plateaux, avec 3 conjonctions et 4 adverbes différents | « le », « la », « les », « leur » pronoms. « du », « des » et « au » venus de « de » ou « à ». « donc », classé aussi adverbe. « fort » ou « bien » s'ils ont une autre nature dans la phrase. « son », « car », « or » hors phrase | Rien |
| `FRA-CM1-40`, puzzle | 5 plateaux, 3 emplacements : le radical en deux tuiles, la terminaison en une (é, ée, és, ées ; i, ie... ; u, ue...), plus deux autres terminaisons en trop. Les quatre accords sont présents | Une tuile « s » seule : le nombre de places donnerait l'accord. Sujet je, tu, nous, vous, on. Un verbe pronominal. Un participe avec avoir. Plus d'un sujet fille et garçon ensemble | Rien |
| `FRA-CM1-41`, choix | Auxiliaire et participe passé : 4. Infinitif : 4, dont 2 du troisième groupe. Négation bien placée : 4, avec « ne ... pas » et une autre (jamais, plus). être et avoir servent tous les deux | « personne », qui suit le participe. Deux ordres justes. Une question de négation qui ne dit pas « à l'écrit » | Rien |

`FRA-CM1-40` : M4i est levé pour la famille du mot. L'énoncé donne l'infinitif, par exemple « Les filles sont ... à l'heure.
(arriver) ». La forme à écrire n'y est pas.

### S8-2 : séparateur à l'écran de fin (`P1443`, `P1450`)

Entre un élément et sa cible, **une flèche vers la droite** remplace le deux-points : le dessin `droite` de
`commun/icones.html`, pour relier comme pour classer. « = » et le tiret sont refusés : ce sont des signes d'opération.

| N° | Critère | Vérification |
|---|---|---|
| ES1 | Aucun deux-points ajouté après un élément, texte ou image. Le texte de l'élément et celui de la cible ne changent pas : le point final d'une phrase reste | Test sur le HTML servi |
| ES2 | La flèche est un dessin, masqué au lecteur d'écran, qui entend « va avec » à la place. Une espace sépare ce texte de l'élément et de la cible | Test sur le HTML servi |
| ES3 | La flèche n'est jamais seule en fin de ligne : elle reste avec le premier mot de la cible (`P0884`). Contraste de 3 au moins | Jeu |
| ES4 | D5 aux trois fenêtres, à la fin de `cm2-double-moitie-associer` et de `cm2-mots-sens-associer`, toutes réponses fausses | Jeu, verdict dans `ecran-associer.md` |

### S8-2 : intitulés (`P1402`, `P1423`)

Textes retenus, d'après les p. 9 et 11 du programme. Ils sont écrits dans `competences-cm2.md` et `matrice.md` avec cette section.

| Ligne | Intitulé |
|---|---|
| `MAT-CM2-03` | Trouver des multiples et des diviseurs d'un nombre entier (critères de divisibilité par 2, 5 et 10 ; des diviseurs d'un nombre jusqu'à 100 ; tous les diviseurs d'un nombre jusqu'à 30 ; diviseurs communs à deux nombres jusqu'à 30 ; multiples communs à deux nombres inférieurs à 15). |
| `MAT-CM2-13` | Calculer mentalement : ajouter un entier à un décimal, soustraire un entier d'un décimal sans retenue, ajouter deux décimaux inférieurs à 10 à un chiffre au plus après la virgule, ajouter ou soustraire 8, 9, 18, 19, ..., 98, 99 à un nombre. |

Les paquets servis tiennent ces deux intitulés en entier, d'après leurs fiches. Le statut de `-13` revient à `camille-po`.

### Questions non posées à l'utilisatrice

Aucune ne bloque : le contenu retenu n'en dépend pas.

| Question | Choix fait |
|---|---|
| Orthographe de 1990 ou orthographe d'avant pour les accents | Aucun mot dont l'accent change |
| Les motifs dessinés de `MAT-CM1-33` suffisent-ils à laisser la ligne « en cours » ? | Motifs évolutifs écrits en lettres : la part est servie, les dessins sont nommés non servis |

Les minimums de cette section sont des jugements d'enseignante, pas des mesures. Aucun élève n'a joué ces paquets.

## 17. Sprint 9 : lignes neuves du CP et du CM1

Écrit le 2027-01-02, avant tout contenu de S9-1 à S9-4. Base : « Sprint 9 » et la « Faisabilité » du sprint 8 de
[`backlog.md`](../programme/backlog.md), les quatre référentiels et les PDF qu'ils citent, relus ce jour (SHA-256
identiques ; maths CP p. 5, 9, 25 et 26, CM1 p. 5 à 9 et 26 ; français CP p. 5, 14, 16, 17 et 20, CM1 p. 16 à 18),
`Paquet.java`, `QuestionAAssocier.java`, `QuestionASaisir.java`, `QuestionAChoix.java`, `Segment.java` et `TypeDePaquet.java`
à `bed6de2a`. Rien n'est joué. Les sections 1 à 5 s'appliquent ; ce qui suit s'y ajoute.

### Mécaniques du sprint 9

Les 28 lignes sont servables : aucune ligne de réserve n'est appelée. Une mécanique change (`P1710`).

| Ligne | Proposé | Décision |
|---|---|---|
| `FRA-CM1-35` | relier | **Choix**. La ligne demande de distinguer pronom sujet et pronom complément. À relier, une cible ne sert qu'une fois : « sujet » et « complément » ne peuvent pas être les cibles. Le référentiel prévoit choix ou classer |
| `MAT-CM1-31` | saisie, égalité à trou | **Saisie gardée**, avec les deux autres parts de la ligne : nombre inconnu écrit par une lettre, problèmes algébriques |

La répartition devient : choisir 17, classer 6, écrire 5. « choisir » passe à 76 jeux sur 120 au CM1 (63,3 %), sous le
plafond de 70 %, si les deux sprints sont servis en entier.

| Mécanique | Lu dans le code, suffisant pour les lignes | Non vérifié, `theo-archi` n'étant pas passé |
|---|---|---|
| Choix | 2 propositions au moins, aucune borne de niveau | Hauteur d'écran avec trois phrases en propositions (`FRA-CP-27`, `-34`, `-37`, `FRA-CM1-30`) : le test de D6 ne lit que les propositions de 12 caractères au plus |
| Saisie | Ouverte au CP, et au CM1 si toutes les réponses sont en chiffres | Énoncé de problème dans la fenêtre de 1024 x 360 (M9l) |
| Relier | 2 à 4 paires au CP, 2 à 6 au CM1, une cible en trop | Largeur des cibles de 5 à 9 lettres au CP, et de plus de 17 caractères au CM1 |
| Classer | CP : 2 ou 3 catégories, 4 à 6 éléments. CM1 : 2 à 4 catégories, 6 à 8 éléments, 6 avec des phrases. Support de 2 textes au plus | Hauteur d'un plateau de 6 éléments avec un support, en paysage |

La présence des dessins △ ▢ ○ dans la police embarquée n'est pas vérifiée : le contenu les évite. La durée d'un run à
270 jeux ne l'est pas non plus.

### Critères communs aux 28 paquets du sprint 9

| N° | Critère |
|---|---|
| CT1 | CS1 à CS8 (section 16) valent ici. CS4 vise aussi les 28 paquets du sprint 8 |
| CT2 | K-8 : un énoncé fait deux phrases au plus, question comprise. « Il y a 4 boîtes de 5 crayons. Combien y a-t-il de crayons en tout ? » |
| CT3 | Un énoncé de saisie fait 120 caractères au plus. La réponse s'écrit sans espace : « 1000 ». L'unité est dans la question, pas dans la réponse |
| CT4 | Saisie, énoncé avec « = » : le « ? » à remplacer est entre deux espaces ou à un bout de l'énoncé. Collé à une parenthèse, il n'est pas remplacé par la réponse (`P1711`). Le « ? » qui termine une question a une espace insécable devant lui, sinon la réponse prend sa place |
| CT5 | Plateaux et saisie : les espaces devant « : ; ! ? » et dans les guillemets sont insécables dans le YAML |
| CT6 | Un mot à analyser est entre guillemets dans sa phrase, ou la phrase est en `support` |
| CT7 | Au CP, ces mots sont refusés partout, au singulier et au pluriel, car `cp-mot-image-choix` les fait lire : cabane, salade, carotte, pantalon, poule, loupe, mouche, cochon, râteau, château |
| CT8 | Choix : trois propositions, sauf là où la ligne en admet deux. Si la question est « Quelle phrase est bien écrite ? », aucune autre proposition n'est une phrase correcte, même de sens différent |

### S9-1 : français du CP

| Ligne | Parts et minimum | Refusé, puis exigé | Non servi |
|---|---|---|---|
| `FRA-CP-13`, choix | Trouver la lettre muette avec un mot de la famille donné (« gro... », pense à « grossir ») : 6. Trouver le mot qui explique la lettre : 4. Choisir le mot qui va dans une phrase : 2. Quatre lettres différentes, dont t, d et s | Un mot dont la famille trompe : « abri » et « abriter », « bijou » et « bijoutier », « numéro » et « numéroter ». Un mot sans famille qui aide : « souris », « toujours ». Une lettre qui s'entend (« sac »). Une famille douteuse : « bras » et « bracelet ». **Exigé** : dans la deuxième part, un distracteur commence comme le mot sans être de sa famille (« chatouille » pour « chat ») | La lecture à voix haute |
| `FRA-CP-27`, choix | Dire quel mot ou quelle phrase se dit plutôt entre amis, ou plutôt en classe : 6. Choisir pour une situation donnée : 6. Cinq paires de mots au moins, comme « rigoler » et « rire », « bouquin » et « livre ». Deux propositions admises | Traiter le mot familier de faute ou de « mal parler ». Gros mot, accent, façon de parler d'une région ou d'un pays. « J'sais pas » : l'enfant lit encore lettre à lettre. Une différence qui tient seulement à tu ou vous, ou à « s'il te plaît ». « Que dis-tu à un ami ? » quand le mot courant convient aussi : demander ce qui se dit **plutôt** entre amis | Rien |
| `FRA-CP-28`, choix | Un même mot, deux sens, dans deux phrases (« il tombe », « la nuit tombe ») : 6, trois mots au moins. Expression imagée (« vert de peur ») : 6, quatre expressions au moins | Les termes « sens propre », « sens figuré », « polysémie ». Un sens sans dictionnaire cité en commentaire du YAML. Une expression qui moque un corps ou un peuple. **Exigé** : pour chaque expression, le sens mot à mot est un distracteur | Rien |
| `FRA-CP-30`, classer | 4 plateaux de 4 à 6, un par critère : thème, classe (nom, verbe, adjectif), famille, forme (même début ou même fin). Un `support` nomme le critère (CS5) | Un mot à sa place dans deux catégories : « table » avec école et cuisine, « marche » avec nom et verbe, « orange » avec nom et adjectif. « dentelle » rangée hors de la famille de « dent ». **Exigé** : sur le plateau des familles, les deux familles se ressemblent (« chat » et « chant ») | La justification |
| `FRA-CP-34`, choix | Majuscule seule en cause : 3. Ponctuation finale seule en cause : 3, dont un « ? » et un « ! ». Sens seul en cause : 3. Les trois mêlés : 3 | Une phrase qui commence par c, o, s, u, v, w, x ou z : sa majuscule a le même dessin que la minuscule. Un prénom au début. Une phrase sans verbe (« Quelle chance ! »). « ... » à la fin. **Exigé** : chaque distracteur a un seul défaut ; une virgule à la fin sert une fois | Rien |
| `FRA-CP-37`, choix | Nombre dans le groupe nominal : 4. Genre dans le groupe nominal : 4. Sujet et verbe : 4. Seulement -e, -s et -ent | Pluriel en -x ou -aux, adjectif de même forme aux deux genres, adjectif de couleur tiré d'un nom. « Le petit chat saute. » comme distracteur de « Les petits chats sautent. » : elle est juste. **Exigé** : 2 accords qui ne s'entendent pas (« saute », « sautent ») ; chaque distracteur a une seule marque fausse, oubliée ou en trop (CS8, `P1712`) | Rien |
| `FRA-CP-38`, relier | 4 plateaux de 3 ou 4. Sens (« le chien », « aboie ») : 3 paires. Groupe nominal, singulier ou pluriel, et son verbe : 4. Un pronom avec -ons, -ez, -s et -ent : une paire chacun | être et avoir : c'est `FRA-CP-39`. « je » et « il », ou « il » et « elle », sur un plateau : même forme. Une cible juste pour deux éléments, ou une cible en trop juste pour un. **Exigé** : 2 plateaux ont le même verbe partout, pour que seule la terminaison décide | Rien |

### S9-2 : nombres et calcul du CM1

| Ligne | Parts et minimum | Refusé, puis exigé | Non servi |
|---|---|---|---|
| `MAT-CM1-13`, choix | Relations (« combien de dizaines dans 3 450 ? », « 25 centaines, c'est... ») : 6. Dénombrer une collection rangée en milliers, centaines, dizaines : 3. Comparer deux collections ainsi décrites : 3. 2 nombres de 5 ou 6 chiffres | Plus de 3 items où chaque rang a moins de dix unités : « 3 milliers 4 centaines » se lit sans convertir. Deux collections égales sans la réponse « autant ». **Exigé** : le chiffre des dizaines (5) est un distracteur du nombre de dizaines (345), 2 fois | Construire une collection |
| `MAT-CM1-16`, choix | Somme, même dénominateur : 4. Différence, même dénominateur : 4. Un dénominateur multiple de l'autre : 4, dont une différence. 2 résultats supérieurs à 1. Dénominateurs de 20 au plus, ou 100 pour une fraction décimale | Deux dénominateurs dont aucun n'est multiple de l'autre : c'est le CM2. Un résultat négatif. Deux propositions égales, comme 2/4 et 1/2 (CC3). Demander de simplifier. **Exigé** : l'erreur 2/5 + 1/5 = 3/10 sert 3 fois | Rien |
| `MAT-CM1-17`, saisie | Quantité : 6. Grandeur avec son unité, trois grandeurs au moins : 6. Fraction écrite en lettres : 6, en chiffres (1/5) : 4. Cinq dénominateurs différents, de 2 à 10 | Une fraction autre que 1/b : c'est le CM2. Un résultat non entier. « la moitié » plus de 2 fois. Un résultat égal au dénominateur (un quart de 16). **Exigé** : une même quantité sert avec deux fractions, 2 fois | Rien |
| `MAT-CM1-18`, relier | 4 plateaux de 4 à 6. Fraction décimale vers virgule : 4. Virgule vers fraction : 4. Somme (3 + 7/10 + 5/100) vers virgule : 3. Lettres (« trois dixièmes ») vers chiffres : 4. 3 nombres supérieurs à 1 | Au-delà des centièmes. 0,5 et 0,50 sur un plateau. « trois virgule cinq » comme seule lecture. Les paires de `cm1-fractions-decimales-relier`. **Exigé** : 2 zéros intercalés (7/100 et 0,07) ; l'erreur 7/100 = 0,7 ou 35/10 = 0,35 est une cible en trop 2 fois | Représenter par un dessin |
| `MAT-CM1-19`, choix | Relations (23 dixièmes, c'est 2 unités et 3 dixièmes) : 3. Décomposer une fraction décimale supérieure à 1 : 3. Partie entière : 3. Arrondi à l'entier : 3 | Arrondir un nombre à égale distance de deux entiers (2,5). **Exigé** : 2 arrondis à l'entier supérieur, avec la partie entière en distracteur ; un arrondi où les centièmes trompent (3,48 donne 3) | Rien |
| `MAT-CM1-23`, choix | Ajouter ou soustraire à un décimal des unités, dizaines ou centaines : 4. Des dixièmes ou centièmes : 4. Ajouter ou soustraire 8, 9, 18, 19, 28, 29, 38 ou 39 : 4. Autant d'additions que de soustractions | Une retenue dans les 8 premiers. Plus de 9 unités d'un rang à ajouter ou à soustraire. Un résultat au-delà des centièmes. **Exigé** : l'erreur de rang (3,45 + 0,2 = 3,47) 3 fois ; l'erreur de correction (+ 20 + 1 pour + 19) 2 fois | Rien |
| `MAT-CM1-24`, saisie | × 4 : 3. × 8 : 3. × 5 : 3. Distributivité : 3, dont une avec l'étape à compléter : « 7 × 12 = (7 × 10) + ? » | Un autre facteur de 10 ou moins : c'est la table. Un facteur qui finit par 0, plus d'une fois. Une écriture qui suppose la priorité de × : 7 × 10 + 7 × 2, sans parenthèses. « (7 × ?) » (CT4). **Exigé** : 2 nombres impairs multipliés par 5 ; l'explication donne la procédure (doubler deux fois ; × 10 puis moitié) | Rien |

### S9-3 : grammaire du CM1

| Ligne | Parts et minimum | Refusé, puis exigé | Non servi |
|---|---|---|---|
| `FRA-CM1-30`, choix | Reconnaître la tournure : 4, avec « est-ce que », inversion du sujet et ordre de la phrase gardé. Passer d'une tournure à une autre : 6, dont 2 avec un mot interrogatif. Point d'interrogation à mettre : 2 | Appeler fausse la tournure « Tu viens ? ». Une transformation qui change le temps, la personne ou le sens. **Exigé** : « Est-ce que viens-tu ? », « Vient il ? » et « Aime-il ? » servent de distracteurs, chaque erreur une fois | L'intonation |
| `FRA-CM1-32`, choix | Complément d'objet ou complément circonstanciel : 4. Direct ou indirect : 4. Manipulations : 4, dont déplacer et remplacer par un pronom | Faire nommer temps, lieu ou cause : le programme dit « sans les distinguer ». Un lieu exigé par le verbe (« aller à Paris »). « du pain », « des pommes » comme objet sans préposition. « On peut le supprimer, donc il est circonstanciel » : on dit aussi « Il mange. ». L'attribut. **Exigé** : 2 circonstanciels sans préposition (« Il lit le soir. ») | Rien |
| `FRA-CM1-35`, choix | Pronom sujet ou complément, dans une phrase : 4. Remplacer un groupe sujet : 3. Remplacer un groupe objet par le, la, l' ou les : 3. Par lui ou leur : 2 | « le », « la », « les », « leur » déterminants. Les pronoms en et y. Un temps composé : l'accord du participe avec avoir n'est pas au CM1. À qui renvoie un pronom : c'est `FRA-CM1-03`. **Exigé** : un même groupe sujet puis objet (« Le chien dort. », « Je vois le chien. »), 2 fois ; « lui » pour un nom féminin, 1 fois | Rien |
| `FRA-CM1-36`, classer | 4 plateaux de 6 à 8, la phrase en `support`. « déterminant », « nom noyau », « adjectif épithète » : 3. « groupe nominal », « autre groupe » : 1. Un adjectif avant le nom et un après | Un groupe nominal coupé (« petit chien ») comme élément : deux réponses. Deux éléments de même texte, que le code refuse. Un adjectif attribut, un complément du nom. Un élément sans catégorie. **Exigé** : sur chaque plateau, un groupe nominal sujet et un autre qui ne l'est pas | Rien |
| `FRA-CM1-38`, choix | Nom noyau qui commande l'accord : 4, dont 2 avec un autre nom (« les portes du garage »). Changer le genre : 3. Changer le nombre : 3. Dans une phrase, verbe compris : 2 | Un féminin qui est un autre mot (« cheval », « jument »). Un adjectif qui peut aller avec deux noms. Deux transformations justes : dire « au pluriel » ou « au féminin ». Plus d'un pluriel en -x ou -aux. **Exigé** : chaque distracteur oublie une variation | La justification rédigée |
| `FRA-CM1-39`, classer | 5 plateaux de 6. « nom », « verbe » : 3, avec le même mot dans les deux. « pluriel du nom », « personne du verbe » : 2, avec les terminaisons -s et -ent | Un mot sans contexte, ou une phrase à deux sens. Une explication fausse : « après « les », c'est un nom ». **Exigé** : 2 éléments avec un pronom devant le verbe (« tu les portes ») et le nom en regard (« les portes ») ; 6 mots différents au moins | Rien |
| `FRA-CM1-42`, classer | 5 plateaux de 6. « radical », « marque de temps », « marque de personne » : 3, avec deux formes en `support` et leurs morceaux en éléments ; imparfait en -ai- et en -i-, futur en -r-. « radical de l'infinitif », « radical qui change » : 2, l'infinitif entre parenthèses | La marque de temps d'un présent : il n'y en a pas. Le « e » du futur donné seul : il reste au radical (« chante », « r », « as »). Un verbe en -ayer (« paie », « paye ») ou le futur d'un verbe en é : deux écritures. « nous étudiions ». **Exigé** : quatre familles parmi -cer, -ger, -yer, -eler, -eter, e muet et é ; « ai » marque de temps sur un plateau, marque de personne sur un autre | Rien |

### S9-4 : problèmes et mesures

| Ligne | Parts et minimum | Refusé, puis exigé | Non servi |
|---|---|---|---|
| `MAT-CP-14`, choix | Nombre à un rang d'une liste : 3. Lettre d'une suite qui se répète : 4. Forme, écrite en mot (« rond, carré, triangle, rond... ») : 3. Nombre d'une suite de 2 en 2 ou de 10 en 10 : 2. Deux périodes écrites au moins. 6 items demandent un rang non écrit, dont le vingtième une fois | Demander le rang : c'est `MAT-CP-13`. Plus de 2 suites à deux éléments. Une suite qui peut continuer autrement. Un signe dessiné. **Exigé** : l'élément juste avant ou juste après est un distracteur | Les symboles dessinés |
| `MAT-CP-17`, saisie | Trouver le tout, avec des parts égales : 9. Sens du mot « fois » : 3 (« 5 + 5 + 5, c'est combien de fois 5 ? »). Tout de 30 au plus | Le signe « × » : le CP écrit des additions. Un partage : le CP cherche seulement le tout. « 2 fois » dans plus de 3 items. Une donnée inutile. **Exigé** : l'indice fait penser à l'addition répétée, sans l'écrire ; 2 explications disent pourquoi additionner les deux nombres est faux | Rien |
| `MAT-CP-23`, choix | Choisir cm ou m, ou la longueur plausible : 5. Un mètre et cent centimètres : 4. Longueurs de référence : 3 | Plus de 100 cm à calculer. Un objet de taille variable (« un chien », « un arbre »). La taille d'un enfant. Deux longueurs plausibles : d'une proposition à l'autre, le rapport est de 5 au moins. **Exigé** : comparer 1 m et un nombre de cm, comme 90 cm, 1 fois | Mesurer avec une règle |
| `MAT-CM1-28`, saisie | Parties-tout : 6, dont 3 où l'on cherche une partie. Comparaison : 6, 2 pour chaque inconnue (la différence, la plus grande quantité, la plus petite). 4 items au-delà de 1 000 | Deux étapes : c'est `MAT-CM1-07`. Une donnée inutile. « Plus, donc on ajoute » dans un indice. **Exigé** : 2 énoncés avec « de plus » où l'on soustrait, 1 avec « de moins » où l'on ajoute | Les réponses à virgule |
| `MAT-CM1-29`, choix | Parties-tout : 6, 2 pour chaque inconnue (le tout, la valeur d'une part, le nombre de parts). Comparaison : 6, 2 pour chaque inconnue, avec « fois plus » et « fois moins » | Une division qui ne tombe pas juste. Deux étapes. **Exigé** : dans chaque comparaison, l'erreur additive (« 3 de plus » pour « 3 fois plus ») est un distracteur ; 1 énoncé avec « fois moins » où l'on multiplie | Rien |
| `MAT-CM1-31`, saisie | Égalité à trou : 5, dont 2 avec un calcul de chaque côté (178 - ? = 6 × 8). Nombre écrit par une lettre (« a + 15 = 40. Combien vaut a ? ») : 4. Problème algébrique : 3 | La lettre x, qui se lit ×, et les lettres l et o. Deux inconnues sans ce qu'il faut pour les trouver. Deux « ? » à remplacer dans une égalité. Une réponse négative ou à virgule. **Exigé** : des trous au début et au milieu ; un problème où l'on retrouve le nombre de départ | Le symbole dessiné : une lettre suffit à la ligne |
| `MAT-CM1-50`, choix | Dire si la situation est proportionnelle : 5, dont 3 qui ne le sont pas. Résoudre par « 3 fois plus d'objets, 3 fois plus cher » : 7, dont 2 par « fois moins » | Un tableau, le produit en croix, une suite de nombres sans grandeur. La taille d'un enfant selon son âge. Une situation à reconnaître qui ne dit pas que chaque objet coûte autant. Plus de 2 items où le prix d'un seul est un entier. **Exigé** : dans chaque problème, l'erreur additive (4 pains à 7 €, donc 12 pains à 15 €) est un distracteur | Rien |

### Questions du sprint 9 non posées à l'utilisatrice

Aucune ne bloque : le contenu les évite.

| Question | Choix fait |
|---|---|
| Les symboles dessinés de `MAT-CP-14` et `MAT-CM1-31` exigent-ils une image ou une police vérifiée ? | Lettres, nombres, et formes écrites en mots. La part dessinée est nommée non servie |
| `MAT-CM1-28` demande-t-elle des réponses à virgule ? | Entiers seulement. Le programme admet les décimaux dans les problèmes (p. 8), l'intitulé de la ligne ne les exige pas |
| Jusqu'où montrer le langage familier à un enfant de CP ? | Mots familiers courants, jamais présentés comme une faute |
| Orthographe de 1990 pour les verbes en -eler, -eter et en é | Seulement des formes à une écriture : « appeler », « jeter », et pas de futur des verbes en é |

Les minimums de cette section sont des jugements d'enseignante, pas des mesures. Aucun élève n'a joué ces paquets.

## 18. Sprint 10 : lignes neuves du CP et du CM1

Écrit le 2027-01-02, avant tout contenu de S10-1 à S10-4. Base : « Sprint 10 » de
[`backlog.md`](../programme/backlog.md), les référentiels et les PDF qu'ils citent, relus ce jour (SHA-256 identiques ;
maths CM1 p. 7, 17 et 24 ; français CM1 p. 14, 17 et 18 ; sciences cycle 2 p. 5, 6, 8 et 9, cycle 3 p. 4, 5, 10, 11 et 17 ;
histoire-géographie cycle 2 p. 3 et 6 ; EMC p. 7, 8, 11 et 12 ; musique p. 48 et 49), `Paquet.java`,
`QuestionAAssocier.java`, `QuestionAOrdonner.java`, `QuestionAChoix.java` et `Tableau.java` à `5ca201fd`. Rien n'est joué.
Les sections 1 à 5 s'appliquent ; ce qui suit s'y ajoute.

### Mécaniques du sprint 10

Les 28 lignes sont servables. Trois mécaniques changent (`P1860`), les 25 autres sont acceptées.

| Ligne | Proposé | Décision |
|---|---|---|
| `MAT-CM1-49` | ranger | **Classer**. Deux évènements de même probabilité n'ont pas d'ordre : ranger ne peut pas servir l'équiprobabilité |
| `QLM-CP-26` | ranger | **Choix**. Jours et mois sont déjà rangés (`cp-semaine-glisser`, `cp-qlm-saisons-glisser`). Ranger ne sert ni la structure du calendrier, ni l'usage d'un emploi du temps |
| `QLM-CP-18` | relier | **Classer**. À relier, une cible ne sert qu'une fois : il faudrait 4 milieux différents, sans animal qui vive dans deux. Classer met plusieurs êtres vivants dans le sol et dans la mare, les deux milieux de la ligne |

La répartition devient : choisir 9, classer 18, composer 1. « choisir » est à 71 jeux sur 121 au CP (58,7 %) et à 82 sur
137 au CM1 (59,9 %), si les sprints 8 à 10 sont servis en entier.

| Mécanique | Accepté par le code | Non vérifié, `theo-archi` n'étant pas passé |
|---|---|---|
| Classer, CP | 2 ou 3 catégories, toutes employées, 4 à 6 éléments | Hauteur avec un support, en paysage |
| Classer, CM1 | 2 à 4 catégories, toutes employées, 6 à 8 éléments ; 6 dès qu'un élément dépasse 20 caractères | La même |
| Relier | 2 à 4 paires au CP, 2 à 6 au CM1, une cible en trop et une seule | Largeur des cibles : voir CU3 |
| Puzzle, CM1 | 3 à 8 tuiles à placer, 1 ou 2 en trop, un énoncé qui donne le mot | Rien |
| Choix | 2 propositions au moins, `tableau` admis | Hauteur d'un tableau de 5 lignes au CP |

Élément : 60 caractères au plus. Support : 2 textes au plus.

### Critères communs aux 28 paquets du sprint 10

| N° | Critère |
|---|---|
| CU1 | CT1 à CT8 (section 17) valent ici, sauf CT3 et CT4, sans saisie. CS4 vise aussi les paquets des sprints 8 et 9 |
| CU2 | Classer : chaque élément n'a qu'une catégorie possible pour un adulte qui discute. Si la réponse est « ça dépend », l'élément est refusé. Aucune catégorie n'a plus des deux tiers des éléments d'un plateau |
| CU3 | Relier : le texte long est l'élément, le mot court est la cible. Cible de 14 caractères au plus au CP, 17 au CM1 |
| CU4 | Un élément ne contient ni le mot de sa catégorie, ni un mot de sa famille, sauf si la ligne l'admet |
| CU5 | EMC et questionner le monde : `EMC-1` à `EMC-9`. Un personnage nommé agit, l'enfant n'est jamais « tu » dans une situation. Les erreurs et les bons gestes viennent autant de filles que de garçons |
| CU6 | K-11 : une source par fait en commentaire du YAML, ou la page du programme. « Fait connu » n'est pas une source |
| CU7 | EMC : un distracteur est une réponse qu'un enfant pourrait croire, pas une méchanceté. L'indice et l'explication ne grondent pas |

### S10-1 : mathématiques et français du CM1

| Ligne | Parts et minimum | Refusé, puis exigé | Non servi |
|---|---|---|---|
| `MAT-CM1-25`, choix | Somme, différence, produit : 3 chacun. Quotient : 1. Repérer un résultat impossible sans calculer : 2. 2 items avec des nombres à virgule | Le résultat exact parmi les propositions d'un ordre de grandeur. Deux propositions dans un rapport de moins de 2 pour un produit ou un quotient, ou que deux arrondis corrects donnent toutes les deux. « Combien font... ? » : la question dit « à peu près ». **Exigé** : l'erreur d'un zéro en trop ou en moins (39 × 21, 80 ou 8 000 pour 800) 3 fois ; l'explication donne les nombres arrondis | Rien |
| `MAT-CM1-34`, relier | 5 plateaux de 4 à 6. Longueur d'un objet : 5 paires. Distance : 3. Masse : 6. Référence (1 litre d'eau, 1 kg) : 4. Unités : mm, cm, m, km, g, kg, t, une fois chacune au moins | Un objet de taille variable (« un chien », « un arbre », « un livre »). Une mesure plausible pour deux éléments du plateau. Convertir : c'est `cm1-mesures`. **Exigé** : 2 plateaux où le même nombre sert avec trois unités (2 mm, 2 m, 2 km), pour que l'unité décide ; une source pour chaque masse ou distance réelle | Rien |
| `MAT-CM1-48`, classer | 6 plateaux de 6 à 8. « dû au hasard », « pas dû au hasard » : 1. « issue possible », « pas une issue » : 2, l'expérience en `support`, toutes ses issues parmi les éléments. « impossible », « possible, pas certain », « certain » : 1. « peu probable », « une chance sur deux », « probable » : 2. Pièce, dé, sac de boules ou cartes : trois au moins | « possible » et « certain », ou « possible » et « probable », comme catégories d'un plateau : ce qui est certain est possible. « peu probable » pour plus d'une chance sur deux, et l'inverse : le programme fixe ce seuil (p. 24). Un évènement de la vie (« il pleuvra demain »). « pile a plus de chances après trois faces ». **Exigé** : le `support` dit la composition du sac ou les faces du dé ; une issue présente plusieurs fois dans le sac est donnée une seule fois | Rien |
| `MAT-CM1-49`, classer | 5 plateaux de 6 à 8. Comparer deux issues selon le sac, « rouge a plus de chances », « bleu a plus de chances », « autant de chances » : 2. Comparer des évènements d'un dé à une chance sur deux : 1. « toutes les issues ont la même chance », « pas la même chance » : 2 | Des fractions comme probabilités. Un jeu d'argent. Les mêmes évènements que `MAT-CM1-48`. Une pièce ou un dé truqué sans le dire. **Exigé** : 3 éléments à deux issues seulement sans une chance sur deux (« 1 rouge et 5 bleues ») ; « 1 rouge et 1 bleue » et « 5 rouges et 5 bleues » sur un plateau, même réponse ; l'explication dit « deux issues, mais pas une chance sur deux » 2 fois | Rien |
| `FRA-CM1-26`, choix | Sens par la formation : 4. Par la phrase : 4. Par les deux : 4. Préfixe 3 fois, suffixe 3 fois, tous différents | Un mot du paquet `FRA-CM1-25` ou `-27`. Un mot courant au CM1 : il n'est pas inconnu. Une phrase qui ne permet pas de trancher. Une formation qui trompe comme bonne réponse. **Exigé** : un dictionnaire cité pour chaque sens ; un distracteur vient d'une mauvaise lecture du mot ; l'explication montre le morceau ou l'indice de la phrase | Rien |
| `FRA-CM1-28`, puzzle | 8 plateaux. Préfixe, radical, suffixe : 5. Mot à régularité : 3, parmi m devant p ou b, s ou ss entre voyelles, g ou ge, lettre finale muette. Trois suffixes et trois préfixes différents | Un mot rare. Deux mots justes avec les tuiles. Une tuile en trop sans rapport. Un mot d'une seule orthographe possible à l'oreille : rien n'est à savoir. Un mot écrit de deux façons (1990). **Exigé** : la tuile en trop est une erreur d'élève, comme « amment » pour « emment » ; l'énoncé définit le mot sans un mot de sa famille (M4i), et l'explication donne cette famille | Rien |
| `FRA-CM1-37`, classer | 6 plateaux de 6 à 8. « variable », « invariable » : 2, chaque mot dans une phrase en `support` ou en élément. Critères, « genre et nombre », « personne et temps », « ne varie pas » : 2, avec adjectif, déterminant et verbe. Déterminants, « masculin singulier », « féminin singulier », « pluriel » : 2, articles, possessifs et démonstratifs | Un nom sous « genre et nombre » s'il n'a qu'un genre (« table »). Un possessif ou un pronom sur un plateau de critères : mon et ton changent avec la personne, il et elle avec le genre. « mon amie », « l' », « leur », « notre ». « tout ». Un adverbe qui est aussi un nom ou un adjectif sans contexte. **Exigé** : 2 mots invariables en s (« toujours », « dans ») ; « cet » 1 fois | Rien |

### S10-2 : questionner le monde et EMC du CP

Mots courts, à la portée d'un enfant qui lit encore peu.

| Ligne | Parts et minimum | Refusé, puis exigé | Non servi |
|---|---|---|---|
| `QLM-CP-18`, classer | 4 plateaux de 4 à 6, catégories « dans le sol », « dans la mare », « dans les arbres ». Sol : 4 êtres vivants. Mare : 6. Arbres : 4. Dont 2 plantes de la mare | Un être qui vit dans deux milieux : grenouille, canard, libellule, fourmi, araignée, escargot. Une plante sous « dans le sol » ou « dans les arbres ». Un abri fait par l'homme. Un animal qui n'est pas de France. **Exigé** : 2 êtres proches de milieux différents, comme le têtard et le ver de terre ; l'explication dit à quoi sert le milieu | La sortie, le dessin d'observation |
| `QLM-CP-20`, classer | 4 plateaux de 4 à 6. « protège la nature », « abîme la nature » : 2. « seul », « à plusieurs » : 2, l'élément dit qui agit (« Aya ferme le robinet. », « La classe plante une haie. »). Eau, déchets, plantes, animaux : deux gestes chacun | La maison ou la famille d'un enfant. Ramasser du verre ou un objet coupant. Un geste discuté ou sans effet visible. « C'est mal. » **Exigé** : sur les plateaux « seul », « à plusieurs », tous les gestes protègent, et l'explication dit que les deux comptent | Le geste réel |
| `QLM-CP-22`, classer | 6 plateaux de 4 à 6. Les six groupes du programme (p. 8) : fruits et légumes ; viandes, poissons et œufs ; produits laitiers ; féculents et céréales ; matières grasses ; boissons. 3 aliments chacun, sur 4 plateaux. Origine, « animal », « plante », « minéral » : 2 plateaux, minéral avec l'eau et le sel | Un aliment à sa place dans deux groupes du plateau : lait avec boissons, beurre avec produits laitiers, pomme de terre et légumes secs avec fruits et légumes, jus de fruits avec fruits. Un plat composé. Bon ou mauvais pour la santé. Ce que l'enfant mange. Alcool. **Exigé** : 2 aliments transformés à l'origine moins visible (pain, fromage) | Rien |
| `QLM-CP-24`, classer | 4 plateaux de 4 à 6, une journée d'un personnage chacun, l'heure ou le moment dans l'élément (« À 10 h, Léo court. »). 3 catégories au plus par plateau. « sommeil », « activité physique », « travail de la tête », « repos » : 3 éléments chacun | La sieste, la lecture pour le plaisir, un écran, un jeu de société : deux catégories. Comparer deux enfants. Une heure de coucher donnée comme règle. Un repas. **Exigé** : sur chaque plateau, les moments viennent d'une seule journée, et l'explication dit que l'on alterne activité et repos | L'observation de sa propre journée |
| `QLM-CP-26`, choix | 12 items au moins. Structure (12 mois, 7 jours, 24 heures, du plus court au plus long) : 5. Lire un emploi du temps en `tableau`, 5 lignes sur 2 colonnes au plus : 4. Date ou jour à partir d'une date (« Lundi, c'est le 4. Quel jour est le 6 ? ») : 3 | Les questions de `cp-semaine` et de `cp-qlm-saisons`. « Un mois a 4 semaines », « un mois a 30 jours » : c'est faux pour presque tous. La date du jour réel. Un énoncé qui dépend d'un dessin. **Exigé** : 1 item où le 1er du mois n'est pas un lundi ; 2 items où l'on cherche le jour à partir de l'activité, 2 où l'on cherche l'activité | La roue des jours dessinée |
| `QLM-CP-28`, relier | 4 plateaux de 3 ou 4. L'usage est l'élément (« On y emprunte des livres. »), le lieu la cible. Lieux de l'école : 7 paires, dont cour, couloir, toilettes, cantine, portail. Lieux et repères de la commune : 6 | Un lieu qui a deux des usages du plateau : la cour et le gymnase pour courir. « Dans ton école », « ta commune » (`EMC-6`). Une enseigne ou une marque. Les rôles de `cp-emc-roles-ecole-commune`. **Exigé** : école et commune sur des plateaux séparés | Les repères réels de l'enfant |
| `EMC-CP-15`, classer | 4 plateaux de 4 à 6. « droit », « devoir » : 2. Ranger un devoir sous le droit qu'il protège, « apprendre », « être en sécurité », « donner son avis » : 2. Un devoir différent par élément | Un devoir donné comme prix du droit : un enfant qui oublie un devoir garde ses droits. Une punition. Un devoir d'adulte. Les phrases de `cp-emc-droits-enfant`. **Exigé** : l'explication relie le devoir au droit des autres (« Je me tais, et les autres peuvent apprendre. ») | Rien |

### S10-3 : EMC du CP et du CM1

| Ligne | Parts et minimum | Refusé, puis exigé | Non servi |
|---|---|---|---|
| `EMC-CP-16`, choix | 12 items. Le besoin est dit par le personnage (« J'ai froid », dit Léo.). Besoin du corps : 3. Aide pour apprendre : 3. Calme ou repos : 3. Compagnie ou réconfort : 3 | Deviner le besoin : il est exprimé. Une situation de danger, ou l'adulte à qui parler : c'est `cp-emc-alerte` et `EMC-CP-03`. Une réponse juste qui exige de l'argent. Deux réponses utiles (`EMC-5`). **Exigé** : 2 items où la personne demande à être seule, et où l'écouter est la bonne réponse ; un distracteur gentil mais à côté du besoin, 4 fois | Le besoin de l'enfant |
| `EMC-CP-19`, classer | 5 plateaux de 4 à 6. « danger », « pas de danger » : 2. « prudent », « pas prudent », un personnage agit : 3. Rue, eau, électricité ou feu, produits et médicaments, hauteur : deux éléments chacun | Une conséquence racontée : blessure, mort. Une manière de faire que l'enfant pourrait essayer. Un danger tenant à l'allure d'une personne. « Il traverse au feu vert » : dire le bonhomme vert et le regard. Un adulte imprudent. Les situations de `cp-emc-alerte`. **Exigé** : 3 éléments sur le trajet à pied ; l'explication donne le geste prudent | Le comportement réel |
| `EMC-CP-20`, classer | 4 plateaux de 4 à 6. « à une personne », « à tous » : 2. « les autres peuvent s'en servir », « les autres ne peuvent plus » : 2, après le geste d'un personnage. École et commune : 4 objets chacune | Un objet sans propriétaire clair (« un ballon »). Dire ce que coûte une réparation. Une punition. **Exigé** : 2 paires du même objet, à une personne puis à tous (« le livre de Léo », « le livre de la bibliothèque ») ; une maladresse n'est pas rangée avec un geste fait exprès | Le soin réel |
| `EMC-CP-21`, choix | 12 items. Respecter l'intimité d'un autre (porte des toilettes, vestiaire, journal) : 4. Dire non pour soi (une bise, une photo) : 4. Adulte à qui parler quand quelque chose gêne : 4, trois adultes différents | Un contact sur le corps décrit, un secret imposé par un adulte, un auteur désigné, même dans un distracteur (`EMC-3`). Une question sur le corps ou la famille de l'enfant. « Il aurait dû dire non. » **Exigé** : dire non est un droit, jamais un devoir ; une explication dit que l'on peut en parler même longtemps après ; garçons et filles dans les trois parts | La conscience de soi |
| `EMC-CM1-13`, classer | 5 plateaux de 6. « civisme », « pas du civisme » : 2, pour la définition. « agit pour tous », « agit pour soi, sans gêner », « gêne les autres » : 3. Classe, école, vie quotidienne, en ligne, environnement : 4 éléments chacun | Une opinion, un parti, une religion. Un acte civique qui enfreint une règle. Le vote des enfants aux élections. Les phrases de `cm1-emc-regles-vie-collective`. **Exigé** : 3 éléments permis mais sans rapport avec le bien public ; l'explication reprend « pour le bien de tous et dans le respect des règles » | Rien |
| `EMC-CM1-14`, choix | 12 items. Ce que dit le principe (toute personne, sans condition, sans la mériter ni la perdre) : 4. Ce qu'il demande dans une situation : 5. Ce qui lui est contraire : 3 | Un trait attribué à un groupe, même dans un distracteur (`EMC-4`). Une violence détaillée. La pitié ou la charité comme bonne réponse. Une dignité due à la politesse, au travail ou à l'âge. **Exigé** : un texte cité (Déclaration universelle de 1948, article 1) ; 2 items sur une personne qui a mal agi et garde sa dignité | Rien |
| `EMC-CM1-15`, choix | 12 items. Ce qu'est l'empathie : 3. Ce qu'un personnage ressent, et l'indice qui le montre : 3. Ce qu'elle implique, écouter et demander : 3. Ce qu'elle permet, aider, apaiser, ne pas blesser : 3 | Nommer seulement une émotion : c'est `cm1-emc-emotion-ressentir-agir`. « Et toi ? » (`EMC-1`). Une émotion ambiguë (`EMC-2`). Dire qu'avoir de l'empathie, c'est être d'accord ou tout accepter. Une fille consolante, un garçon dur, toujours. **Exigé** : 2 items où l'autre ressent autre chose que ce que le personnage ressentirait | L'empathie de l'enfant |

### S10-4 : sciences, musique et grammaire du CM1

| Ligne | Parts et minimum | Refusé, puis exigé | Non servi |
|---|---|---|---|
| `SCI-CM1-22`, classer | 5 plateaux de 6 à 8. « se dissout dans l'eau », « ne se dissout pas » : 3, avec sel, sucre, colorant en poudre, sable, café moulu (p. 4). Limite, « tout se dissout », « il en reste au fond » : 2, la mesure en `support` (« Dans 100 mL d'eau, 36 g de sel au plus se dissolvent. ») | « fond » pour « se dissout », « disparaît » : la matière est toujours là. Farine, lait en poudre, cacao : ils troublent l'eau sans se dissoudre vraiment. « café » sans « moulu » : le soluble se dissout. Un liquide. Une quantité à moins de 20 % de la limite. **Exigé** : 3 éléments où le volume d'eau change (« 50 g dans 200 mL ») ; la limite sourcée, avec sa température ; l'explication donne le critère du filtre | L'expérience |
| `SCI-CM1-24`, classer | 4 plateaux de 6 à 8. Matériaux sous « transparent », « translucide », « opaque » : 3, 4 matériaux différents pour chacun. Ce que l'on voit ou ce que fait la lumière (« On voit une forme floue. ») : 1 | Un matériau sans précision : « plastique », « verre », « papier », « tissu », « eau ». Dire « verre lisse », « papier calque », « eau claire ». « opaque » pour « foncé ». Translucide donné pour « coloré ». **Exigé** : 1 transparent coloré et 1 opaque blanc ; l'explication dit si la lumière passe et si l'on voit nettement | L'observation réelle |
| `SCI-CM1-27`, choix | 12 items. Définition : 3. Même espèce ou non d'après la descendance donnée dans l'énoncé : 5. Ressemblance qui trompe : 4, deux races d'une espèce, mâle et femelle différents, deux espèces qui se ressemblent | Loup et chien, corneille noire et corneille mantelée, canards, ours : leurs petits peuvent être féconds. « ne peuvent pas avoir de petits » pour deux espèces : l'âne et la jument ont un mulet, presque toujours stérile. Toute race humaine. La reproduction humaine. **Exigé** : le mulet 1 fois ; l'explication dit « des petits qui peuvent se reproduire à leur tour » | Rien |
| `SCI-CM1-29`, classer | 4 plateaux de 6. « fécondation interne », « fécondation externe » : 1. « ovipare », « vivipare » : 1. Les deux ensemble, « interne, ovipare », « interne, vivipare », « externe, ovipare » : 2. 10 animaux au moins ; l'élément donne le fait qui décide, pas le mot | Requin, vipère, guppy, hippocampe, salamandre, ornithorynque : ovovivipares ou cas à part. L'espèce humaine. « pond, donc fécondation externe ». « poisson » ou « serpent » sans espèce. Une scène d'accouplement. **Exigé** : 3 ovipares à fécondation interne, dont un oiseau et un insecte ; un oiseau et un poisson sur le même plateau ; l'explication dit que tous les vivipares donnés ont une fécondation interne | Rien |
| `SCI-CM1-35`, relier | 4 plateaux de 4 à 6, un besoin par plateau, dit en `support`. Boire, se déplacer (p. 17), et deux autres. Le contexte est l'élément, l'objet la cible | Un objet qui convient à deux contextes : une gourde va à l'école et en randonnée. Le contexte donne alors sa contrainte (« boire en marchant, sans ouvrir le sac »). Dire qu'un objet, un pays ou une époque est moins bien. Une marque. **Exigé** : l'explication nomme la contrainte qui décide ; 2 contextes opposés par plateau | Rien |
| `MUS-CM1-12`, relier | 4 plateaux de 4 à 6. Le sens est l'élément, le mot la cible. Les huit mots de la ligne : une fois chacun. Un exemple pour six d'entre eux (« de plus en plus vite » et « tempo ») | « nuances » et « intensité » sur un plateau : les deux parlent de fort et de doux. « tempo » et « durée » si le sens ne les sépare pas. « haut » pour « fort ». Une œuvre à connaître. Les mots de `cp-musique-vocabulaire`. **Exigé** : hauteur et intensité ensemble 1 fois, avec « aigu » et « fort » ; l'explication sépare les deux | L'emploi sur un extrait entendu |
| `FRA-CM1-33`, choix | 12 items, le mot entre guillemets dans sa phrase. Dire si l'on donne la nature ou la fonction : 4, deux propositions admises. Donner la nature : 3. Donner la fonction : 3. Ce que chaque notion veut dire : 2 | L'attribut : c'est le CM2. Une question qui ne dit pas laquelle des deux elle demande, hors de la première part. Deux natures, ou deux fonctions, justes. Temps, lieu ou cause à nommer. Les phrases de `FRA-CM1-32` et de `-34`. **Exigé** : un même mot avec deux fonctions, 2 fois ; une même fonction avec deux natures (nom, pronom), 1 fois ; une nature sert de distracteur à une fonction, 3 fois | Rien |

### Questions du sprint 10 non posées à l'utilisatrice

Aucune ne bloque : le contenu les évite.

| Question | Choix fait |
|---|---|
| `EMC-CP-21` : jusqu'où parler du corps à un enfant de CP ? | La règle d'intimité, le droit de dire non, l'adulte à qui parler. Aucun contact décrit |
| `QLM-CP-22` : le porc, l'alcool, les régimes | Aucun n'est cité. Une viande est dite par l'animal, poulet ou bœuf |
| `SCI-CM1-35` : la perfusion, que le programme cite | Évitée : un enfant peut la vivre |
| `QLM-CP-26` : un emploi du temps en tableau est-il un dessin au sens de K-8 ? | Non : il s'écrit en texte. Si le tableau ne tient pas à l'écran, deux phrases le remplacent |

Les minimums de cette section sont des jugements d'enseignante, pas des mesures. Aucun élève n'a joué ces paquets.

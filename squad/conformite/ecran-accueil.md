# Audit d'écran : accueil et écrans de choix (S5-1, A-8)

- **Juge** : `nadia-prof`, 2027-01-01, sprint 5
- **Objet** : `bootstrap/target/recreo.jar`, construit depuis `be0bd833` avec le JDK 25
- **Critères** : AC1 à AC14 (`criteres-prealables.md`, section 11), W1 à W7 (`design-s05.md`), aux trois fenêtres d'`ADR-0009`
- **Verdict** : **VALIDE SOUS RESERVE**. Rien à corriger avant le Done. Les réserves sont en section 4
- **Dernier rejeu** : `07eedb9a`, accordéons par matière, ci-dessous. Il remplace ce que les sections suivantes disent du
  parcours par matière

Chromium 159 sans fenêtre, piloté par script, doigt simulé, captures relues en partie. À chaque fenêtre : les 33 écrans de
choix, puis les trois parcours.

## Rejeu sur `07eedb9a` : accordéons par matière

2027-01-01, `nadia-prof`. **Verdict : VALIDE SOUS RESERVE**, rien à corriger avant le Done. Les accordéons fermés sont une
décision de l'utilisatrice, je juge leur réalisation. Critères : `criteres-prealables.md`, section 11, « Accordéons par
matière », commités (`de823905`) avant de jouer et après lecture du code. Ils disent ce que la demande remplace d'AC7 et
d'AC10.

Jar construit depuis `07eedb9a` avec le JDK 25, tests non lancés. Chromium 159 sans fenêtre, doigt simulé, un navigateur
neuf par fenêtre.

| Critère | Constat, aux trois fenêtres |
|---|---|
| AC2, AC4, AC5 | Tenus : "Choisis une matière", 11 bandeaux dans l'ordre, mot et pictogramme ensemble |
| AC7 remplacé, AC18 | Tenus : 174 jeux, sous leur bandeau et sous "CP" puis "CM1" |
| AC9 | **Non tenu pour une paire** quand deux accordéons sont ouverts (`P1174`). Aucun doublon dans une même matière |
| AC10 remplacé | Tenu : "Retour" mène à l'accueil, et depuis "Tous les jeux" à `/matieres` |
| AC11, AC15 | Tenus : fin de partie et "Arrêter la partie" mènent à `/`. Tout est fermé à l'arrivée, après une partie, après un arrêt et après le bouton précédent du navigateur |
| AC12 | Tenu : `controle-ecran.js` sans défaut, tout fermé, chaque accordéon ouvert seul, tous ouverts |
| AC13 | Tenu : Tab suit la lecture et saute les jeux fermés, Entrée ouvre, focus de 4 px visible |
| AC14 | Tenu |
| AC16 | Tenu : les 11 bandeaux s'ouvrent et se ferment au bord gauche, au milieu et au bord droit, sans bouger |
| AC17 | Tenu : chevron vers le bas fermé, vers le haut ouvert, contraste de 8,37 au moins. Chromium expose l'état ouvert ou fermé |

**Partie jouée** à chaque fenêtre, depuis l'accordéon Maths : "Les petites additions", 10 questions, une juste, une corrigée
après une erreur, huit révélées, écran de fin. Un jeu de Français a été ouvert, quitté, repris, arrêté, non joué. Aucune
erreur du navigateur, sauf le 404 attendu de `/matieres/maths`.

Réserves :

1. `P1174` : "Décrire une œuvre" est écrit sur deux cartes, en Arts plastiques (CP) et en Histoire des arts (CM1). Non
   bloquant : il faut ouvrir les deux matières pour les voir ensemble, et chacune est sous son bandeau et sa classe.
2. En paysage, à partir d'"Histoire-géographie", la première carte finit sous 551 px à l'ouverture : l'enfant doit défiler
   pour la voir en entier. Le chevron montre que le toucher a agi. Admis par les critères.

Non rejoués : le parcours par classe, les autres jeux, un lecteur d'écran et une vraie tablette. La CI n'est pas consultée.

## Rejeu sur `5612437c`

2027-01-01, `nadia-prof`, après `P1167`, `P1169` et `P1170`. **Verdict maintenu : VALIDE SOUS RESERVE**, rien à corriger.
Jar construit depuis `5612437c` avec le JDK 25, tests non lancés. Chromium 159 sans fenêtre, doigt simulé, un navigateur
neuf par fenêtre, aux trois fenêtres.

| Point | Constat, aux trois fenêtres |
|---|---|
| Trois parcours de la section 1 | Rejoués à l'identique, mêmes sorties vers `/`. Additions : une juste, une corrigée après une erreur, huit révélées. Memory : toutes les paires. Synonymes : ouvert, quitté, repris, arrêté |
| Premier jeu d'un navigateur neuf (`P1169`) | L'adresse est `/partie`. Aucune adresse ni redirection de la visite ne contient `jsessionid`. Avec `;jsessionid=` d'une partie ouverte et sans cookie, aucune carte ne s'affiche |
| Carte "Range : vivant, objet ou matière" (`P1170`) | Présente une fois dans la classe CP, dans la matière et dans la liste entière. Deux lignes à 24 px, "matière" seul sur la seconde. L'ancien titre n'y est plus. Elle ouvre le bon plateau, non joué |
| `Paquet` (`P1167`) | Le jar démarre et la liste entière montre 174 cartes. Aucun jeu de saisie ou de désignation rejoué |
| `controle-ecran.js` | 21 écrans par fenêtre, aucun défaut. Aucune erreur du navigateur |

Non rejoués : les 33 écrans de choix en entier, le clavier (AC13), la place des boutons (AC10).

## 1. Parcours joués, à chaque fenêtre

| Parcours | Jeu | Joué | Sortie |
|---|---|---|---|
| Par classe : CP, Maths | "Les petites additions" | 10 questions : une juste, une corrigée après une erreur, huit révélées, écran de fin | "Les jeux" mène à `/` |
| Par matière : Maths | "Le memory des tables" (CM1) | toutes les paires, écran de fin | "Les jeux" mène à `/` |
| Tous les jeux | "Relie les synonymes" (CM1) | ouvert, "Quitter", "Continuer à jouer", "Quitter" ; plateau non joué | "Arrêter la partie" mène à `/` |
| Aucune partie en cours | | `/partie` dit "La partie s'est arrêtée." | "Les jeux" mène à `/` |

## 2. Critères

| Critère | Constat |
|---|---|
| AC1 | Tenu : trois entrées de même rang, la dernière finit à 383 px |
| AC2, AC7 | Tenus, avec les titres de W3 |
| AC3 | Tenu : CP puis CM1, bas à 247 px. Le CM2 n'a pas de jeu servi, donc pas de tuile |
| AC4, AC5 | Tenus : libellés et ordre demandés, mot et pictogramme ensemble, 11 pictogrammes identiques à ceux de `round-two` (`69d13a14`) |
| AC6 | Tenu : aucune teinte grise, aucune teinte de matière dans le jeu de choix joué |
| AC8 | Tenu : groupes par matière, CP avant CM1, classe écrite sur chaque carte |
| AC9 | Tenu : aucun doublon sur un même écran, ponctuation et majuscules ignorées |
| AC10 | Tenu : "Retour" et "Tous les jeux" à la même place sur tous les écrans d'une fenêtre, bas à 68 px. Depuis la liste entière, le retour rend l'écran d'où l'on vient |
| AC11 | Tenu pour les quatre sorties du tableau. Après une partie, la liste entière est complète et son retour mène à l'accueil |
| AC12 | Tenu : tous les noms à 24 px au moins, sur deux lignes au plus. `controle-ecran.js` sans défaut sur les écrans de choix |
| AC13 | Tenu : ordre de lecture au clavier, focus visible et jamais caché, pictogrammes à texte alternatif vide. Un jeu s'ouvre au clavier seul depuis l'accueil |
| AC14 | Tenu : ni score, ni étoile, ni comparaison, ni jeu recommandé sur les écrans de choix |

| Point | Constat |
|---|---|
| W1, W2 | Appliqués : 2 colonnes à 640 et 744 px, 3 à 1024 px, pour les tuiles et les cartes. "Histoire-géographie" tient sur une ligne |
| W3, W4, W5 | Appliqués |
| W6 | Appliqué pour le CP et le CM1 |
| W7 | Appliqué : pas de seconde ligne, titres changés |

Pendant les 0,3 s d'apparition de l'écran de fin, `controle-ecran.js` mesure des boutons de 45 px. Remesuré 2 s après
l'affichage : 56 px, 8 px d'écart, aucun défaut aux trois fenêtres.

## 3. Titres de `P1163`

**VALIDE**, les neuf. Chacun dit ce que l'enfant fait ou le jeu qu'il ouvre, en accord avec la consigne, et tient sur deux
lignes au plus aux trois fenêtres. La réserve de la section 4 de `design-s05.md` est levée par "Le memory du pluriel".

## 4. Réserves

1. Levée : "Vivant ou pas", trop proche de "Vivant ou pas vivant" au CP, a changé de titre. Avis et mesure dans `P1170`.
2. Levée : l'identifiant de session n'est plus dans l'adresse au premier jeu (`P1169`), vérifié au rejeu.
3. Aucun essai sur une vraie tablette ni avec un lecteur d'écran.

## 5. Ce que ce verdict ne couvre pas

- Le CM2 dans les deux parcours : couvert par `AccueilFictifTest`, non joué.
- Les contrastes : non remesurés sur l'écran livré.
- Le Done technique : le run 53135723130 était en cours à la rédaction.

## 6. Relecture des textes (F1 de `P1172`)

- **Relecteur** : `relecteur-pedagogique`, 2027-01-01, sources à `5612437c`, écrans non joués
- **Lu** : `accueil.html`, `matieres.yaml`, `jeu/page.html`, et la barre "Retour" / "Tous les jeux" de `commun/blocs.html`.
  Titres de jeux : section 3 et `P1170`
- **Constat** : aucune faute d'orthographe, d'accent ou de ponctuation. Aucun texte modifié

Deux doutes de fond, sans correction demandée :

| Code | Texte | Doute |
|---|---|---|
| R1 | "Les jeux" (écran de partie arrêtée) | Le lien mène à l'accueil (AC11), qui propose aussi "Tous les jeux" : deux libellés proches, deux destinations |
| R2 | "recreo" (titre de l'accueil) | Écrit sans majuscule ni accent. À garder si c'est le nom de marque ; la CI cherche cette balise exacte |

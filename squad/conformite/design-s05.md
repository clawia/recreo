# Verdict sur la proposition de design du sprint 5

- **Juge** : `nadia-prof`, 2027-01-01, avant le code
- **Objet** : `squad/programme/design-s05-proposition.md` au commit `126d2515`
- **Critères** : AC1 à AC14 (`criteres-prealables.md`, section 11) au même commit ; S5-1, A-5, A-9 et A-10 (`backlog.md`)
- **Verdict** : **VALIDE SOUS RESERVE** des points W1 à W7. La grille des tuiles et celle des cartes sont refusées et
  remplacées (W1, W2). Chaque point remplace le texte de la proposition. Il n'y a pas de second passage : le code suit la
  proposition corrigée par ce fichier, et je juge ensuite l'écran en jouant.

| Section | Verdict |
|---|---|
| 1. Écrans | **VALIDE SOUS RESERVE** de W3 |
| 2. Barre du haut | **VALIDE SOUS RESERVE** de W4 |
| 3. Accueil | **VALIDE** |
| 4. Tuiles | **VALIDE SOUS RESERVE** de W5. Grille **REFUSEE**, remplacée par W1 |
| 5. Bandeau et cartes | **VALIDE SOUS RESERVE** de W5 et W6. Grille **REFUSEE**, remplacée par W2 |
| 6. Teintes et données | **VALIDE** |
| 7. Q1, seconde ligne | **REFUSEE**, sans objet (W7) |
| 7. Q2, pas de pictogramme | **ACCEPTEE** (AC1) |

**Base** : lecture, puis des pages jetables rendues sous Chromium avec `recreo.css`, Andika, les pictogrammes de `round-two`,
les 174 jeux du catalogue et les huit titres de `P1163`, aux trois fenêtres d'`ADR-0009`. Les pages ne sont pas dans le
dépôt et ne sont pas l'écran livré.

## 1. Points à changer

- **W1 - Grille des tuiles (AC12, D5).** À 4 colonnes, "Histoire-géographie" fait 234 px de large dans une tuile de 170 px
  à 744 et de 224 px à 1024. Le mot sort de la tuile, recouvre "Sciences" et sort de la page à 744 px au CM1 (`P1164`).
  Grille : **2 colonnes sous 900 px, 3 à partir de 900 px**, pour les classes et les matières. Mesuré ainsi : tuiles de
  301, 353 et 303 px, chaque libellé sur une ligne.
- **W2 - Grille des cartes (AC12).** À 744 px, 3 colonnes donnent des cartes de 231 px, et neuf titres passent sur trois
  lignes, par exemple "Les nombres entiers sur la droite". Même grille que W1 : 2 colonnes sous 900 px, 3 au-delà. Mesuré :
  aucun titre sur plus de deux lignes, aux trois fenêtres.
- **W3 - Titre de `/jeux`.** "Tous les jeux", comme la proposition et A-5. La contrainte de `squad/sprints/s05.md` qui
  garde "Les jeux" est à corriger (`P1165`). Les titres "Choisis ta classe" et "Choisis une matière" sont acceptés sans point
  final, et "CP : choisis une matière" aussi. L'espace avant les deux-points est insécable.
- **W4 - Retour de `/jeux` (AC10, AC11, A-10).** La proposition cite l'arrivée sur `/jeux` après une partie : ce cas n'existe
  plus, car toute sortie de jeu mène à `/`. Le reste de la règle est accepté : retour à l'écran d'où vient l'enfant, à
  l'accueil si l'adresse ne le dit pas.
- **W5 - Pictogramme muet (AC13).** Sur la tuile et le bandeau, le pictogramme a un texte alternatif vide. La proposition
  n'en dit rien.
- **W6 - Ordre des classes (AC3).** "De CP à CM1" devient : de la plus petite classe à la plus grande, CM2 compris. Cela vaut
  pour les tuiles, les intertitres et les cartes de "Tous les jeux".
- **W7 - Titres en double (AC9, A-9).** La seconde ligne "Choisir", "Relier" ou "Ranger" n'est pas codée. `camille-po` change
  un titre dans chacune des huit paires (`P1163`). Vérifié avec ces titres : aucun doublon dans une classe, ni entre deux
  classes d'une même matière. Les cartes de `/matieres/<matière>` se passent donc de pastille.

## 2. Critères

| Critère | Constat |
|---|---|
| AC1, AC3 | Tenus : l'accueil finit à 383 px ; trois classes à 381 px au plus avec W1, pour 551 en paysage |
| AC2, AC7 | Tenus, avec W3 |
| AC4, AC5 | Tenus : libellés, ordre et 11 pictogrammes de `round-two` |
| AC6 | Tenu : aucune teinte grise, les jeux ne changent pas. Contrastes recalculés, égaux à ceux du tableau |
| AC8 | Tenu avec W6 : groupes par matière, classe écrite sur chaque carte |
| AC9 | Tenu par les titres de `P1163` (W7) |
| AC10, A-5 | Tenus, avec W4 |
| AC11, A-10 | Hors de la proposition. Jugés sur l'écran livré |
| AC12 | Non tenu par la proposition, tenu avec W1 et W2 |
| AC13 | Pas d'élément collé en haut : accepté. Pictogramme : W5. Clavier à jouer |
| AC14 | Tenu : aucun score, aucune étoile, aucun jeu recommandé |

## 3. Pour le code

- La classe CSS `bandeau` existe déjà pour le memory (`recreo.css`, hauteur de 136 px). Le bandeau de matière prend un autre
  nom, sinon l'un des deux écrans change.
- Cas à mettre au contrôle d'écran (A-7) : "Histoire-géographie" à 744 et 1024 px, et un titre de jeu sur trois lignes, qui doit
  être refusé.

## 4. Réserve, sans effet sur ce verdict

Au CP, trois jeux s'appellent "Un ou plusieurs ?", "Range : un ou plusieurs" et "Un et plusieurs" (memory). AC9 est tenu,
mais le premier et le dernier ne diffèrent que par "ou" et "et", qu'un lecteur débutant peut confondre. `camille-po` décide
si `memory-pluriel-cp` change aussi de titre.

## 5. Ce que ce verdict ne couvre pas

Ni l'écran livré, ni le doigt sur un appareil, ni le clavier, ni la qualité des huit nouveaux titres, que je juge après
`relecteur-pedagogique`. Le verdict de l'écran ira dans `ecran-accueil.md`.

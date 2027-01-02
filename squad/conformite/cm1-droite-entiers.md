# Texte : cm1-droite-entiers

- **Juge** : `nadia-prof`, 2026-12-31, sprint s04, puis 2027-01-02, story S7-8
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-droite-entiers.yaml` et sa ligne de `catalogue.yaml`, `c860ba79`, puis `00c896d1`, puis première droite et `competence` à `c06df2dc`
- **Source** : contenu neuf (R9), relu nombre par nombre, avant fusion. Écran : `ecran-droite-graduee.md`
- **Critères** : `criteres-prealables.md` (section 3, M7b, M7f, M7i, M7p ; section 15, MI1 à MI5)
- **Verdict** : **VALIDE**. DRE-R1 levée le 2026-12-31 (R8). DRE-1 (`P1106`), motif du refus rendu sur `776e13d1`, est levé
- **Couverture** : `MAT-CM1-01`, déjà couverte. Exercice de plus.

## Réserve levée

- **DRE-R1** (C1), doute F3 du relecteur : "Les grands nombres sur la droite" annonçait de grands nombres, et deux questions sur
  dix placent 420 et 480. Le titre lu dans la liste des jeux à `bd84c02c` est "Les nombres entiers sur la droite".

## Relu

- DRE-1 (M7p) : tous les milliers des explications ont une espace U+00A0, aucune espace simple entre deux chiffres.
- Explications : les 10 comptent les sauts depuis un nombre écrit sur la droite. Départ, pas, sens et nombre de sauts
  recalculés par script : exacts.
- M7p, le reste : quatre pas (100 000, 1 000, 100, 10), et trois droites sur quatre ne partent pas de 0.
- M7b et M7i : 10 graduations sur la première droite, 11 sur les autres, deux ou trois nombres écrits, aucun nombre demandé parmi eux. Rangs recalculés par script.
- M7f : 10 valeurs différentes, 10 questions.
- Titre et consigne : acceptés.

## S7-8 : première droite

- MI1, MI2 : le diff avec `de1d4f87` ne touche que `competence`, deux repères, le troisième nombre et son explication, aux valeurs
  acceptées. Ni « million » ni 1 000 000.
- MI3 : 10 graduations de 0 à 900 000, 10 valeurs différentes dans le paquet, trois droites sur quatre ne partent pas de 0.
- MI4 : `ControleDesItemsTest#aucunItemNEstCoupeNiSuperpose` sur les quatre paquets de la story, 1 test passé.
- « 800 000 est à 1 saut de 100 000 avant 900 000. » : juste. Les explications de 200 000 et 700 000 partent de 0 et de 500 000,
  toujours écrits.
- MI5 : jar construit depuis `c06df2dc`, six parties à chacune des trois fenêtres d'`ADR-0009`. À chacune, 200 000, 700 000 et
  800 000 sont trouvés du premier coup, essayés sur chacune des neuf mauvaises graduations, et révélés à la troisième erreur.
  L'indice donne le bon côté à chaque erreur relevée. Fin atteinte à la dixième question et à la troisième révélation, chaque
  question révélée relue sur sa droite.

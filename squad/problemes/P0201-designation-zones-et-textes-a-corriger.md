# P0201 - Désignation : zones et textes de round-two à corriger avant import

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-28, sprint s01
- Propriétaire : `marc-dev`, dans S1-7

## Symptôme

Importés tels quels, `cp-plan-de-la-classe` et `cp-frise-de-la-journee` ne tiennent ni D4, ni M10b, ni R6.

## Preuve

Lu dans `round-two` à `69d13a14` : les deux YAML, `illustrations/plan-classe.svg`,
`illustrations/frise-soir-routine.svg` et les deux fiches `FICHE-designation-*`. Tailles calculées pour un
dessin de 336 px de large, soit 12 px de marge à 360 px.

1. **Fenêtre du plan** : elle est dessinée de x = 94 à 100, sa zone va de 68 à 86. L'enfant qui touche la
   fenêtre dessinée touche hors de la zone.
2. **Coin lecture** : la pile de livres commence à y = 72, sa zone à y = 76.
3. **Écarts de 2 %** entre zones : 6,7 px entre bureau et armoire, entre armoire et porte, et entre les six
   moments de la journée ; 3,4 px entre brosse à dents et pyjama. D4 en demande 8.
4. **Indice du tableau** (`PCL-R2`) : « C'est ce que la maîtresse regarde le plus souvent. » est faux.
5. **Texte alternatif de la frise du soir** (`FRI-R6`) : il annonce quatre moments de gauche à droite, le
   dessin en montre deux l'un au-dessus de l'autre, et c'est la relation demandée aux items 10 et 11.
6. **Quatre dessins dépassent de leur zone**, positions lues dans Chromium, en % du dessin et sans l'épaisseur
   du trait : la chaise du bureau descend à 47 (zone jusqu'à 46), le déjeuner va jusqu'à 66,3 (66), la brosse à
   dents descend à 51,2 (50), la lune du coucher commence à 70,7 (71).

## Cause

Les points 1 à 3 et 6 viennent des cadres écrits dans les YAML. Les points 4 et 5 sont des réserves de
`round-two` restées ouvertes ; elles touchent l'exactitude, donc R6 s'applique.

## Correction

- Points 1 à 3 et 6 : corriger les cadres selon M10b et M10c. Le dessin ne change pas. Entre la chaise et
  l'armoire, il n'y a que 6,7 px : la tolérance P4 de `squad/conformite/design-s01.md` s'applique, avec une zone
  du bureau qui finit à 46,6 et une zone de l'armoire qui commence à 49.
- Frise du soir, cadres possibles : brosse à dents de y = 10 à 51,3, pyjama de y = 56,1 à 86. Ils font 8,06 px
  d'écart et au moins 48 px de haut.
- Points 4 et 5 : reprendre les textes du tableau « Textes de la désignation » de
  `squad/conformite/criteres-prealables.md`.

Fait dans S1-7 : les cadres sont corrigés dans les deux YAML et les quatre textes du tableau sont repris,
dont les deux non exigés. `comparer-contenu.py` compare 115 paquets à `69d13a14` sans écart. La chaise du
bureau dépasse sa zone de 0,4 % sans le trait, comme prévu ci-dessus, et de 0,8 % (2,7 px à 360 px) trait
compris, au-delà des 2 px de P4.

### Décision de `nadia-prof`, 2026-12-29

**Les 2,7 px sont acceptés, pour la chaise seulement.** Les cadres sont ceux que j'avais donnés ci-dessus : mon
calcul oubliait l'épaisseur du trait. Trait compris, 3,7 px séparent la chaise de l'armoire à 360 px. Avec les 8 px
de D4, les deux dépassements font ensemble au moins 4,3 px : aucun cadre ne tient 2 px de chaque côté sans changer
le dessin. L'armoire dépasse déjà de 1,7 px.

Joué aux deux fenêtres, zones affichées : un appui au milieu de la chaise répond "bureau". Un appui sur son trait
du bas, ou entre la chaise et l'armoire, ne fait rien et ne compte pas. M10b est vérifié en jouant
(`squad/conformite/ecran-designation.md`).

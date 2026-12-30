# P0892 - Le mot "cercle" est écrit au-dessus de ses tuiles

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s03
- Propriétaire : `marc-dev`, routage par `sofia-sm`

## Symptôme

Dans `puzzle-figures-cp`, la consigne pour l'adulte, "Pour le cercle, dites le mot sans l'épeler.", est visible pendant tout
le jeu. Au plateau du cercle, l'enfant peut recopier la réponse. M4i le refuse : le mot n'est écrit que dans la partie
repliée du bloc « Adulte ».

## Preuve

Joué à `9a60ee68`, aux trois fenêtres : "cercle" est dans le texte visible de la page à l'arrivée et après chaque erreur. Les
9 autres jeux de puzzle n'ont aucun mot visible.

## Cause

- `catalogue.yaml`, `consigneAdulte` de `puzzle-figures-cp`. `nadia-prof` avait accepté cette consigne à la lecture, sans la
  confronter à M4i.
- `PuzzleTest.leMotNEstEcritNullePartAvantLaFinDuPlateau` joue un plateau fictif : les jeux servis n'y entrent pas.

## Correction

1. Texte accepté d'avance : `consigneAdulte: "Si le bouton « Voir le mot » est là, dites ce mot sans l'épeler."`, avec des
   espaces insécables dans les guillemets. Seul le plateau du cercle a ce bouton.
2. Une vérification sur tous les jeux de puzzle servis : aucun mot à former dans la consigne ni dans la consigne pour l'adulte.

Appliqué par `marc-dev` : le texte 1, et la vérification 2 dans `Jeu`, au chargement (`JeuTest`). Rejoué par
`nadia-prof` à `18c52de4`, aux trois fenêtres : aucun mot visible avant la fin de son plateau (`ecran-puzzle.md`).

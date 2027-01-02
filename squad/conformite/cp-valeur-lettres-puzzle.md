# Texte : cp-valeur-lettres-puzzle

- **Juge** : `nadia-prof`, 2027-01-02, sprint s08 (S8-5)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-valeur-lettres-puzzle.yaml` et sa ligne de `catalogue.yaml`, `6a96fb05`.
  Contenu neuf (R9), relu en entier
- **Critères** : `criteres-prealables.md` (sections 2, 3, 5 et 16). Écran : `ecran-puzzle.md`
- **Verdict** : **VALIDE**
- **Couverture** : `FRA-CP-33`. Toutes les parts : s (2), c (1), g (2), am, em, om, im (1 chacun), en et on devant t (1 chacun).

## Accepté

- Les 11 mots, leurs tuiles et leurs tuiles en trop sont ceux acceptés d'avance. Chaque tuile en trop vise la règle du plateau.
- Les 11 règles énoncées sont exactes. « Devant m, b et p » et les deux mots en n empêchent de répondre toujours m.
- Aucun indice ne contient le mot dicté, vérifié aussi à l'écran (M4i).
- « jambe » a les mêmes tuiles dans `cp-qlm-corps-puzzle`. La question change, une devinette là-bas, un mot dicté ici : admis (CS4).
- Titre, consigne et consigne de l'adulte : acceptés.

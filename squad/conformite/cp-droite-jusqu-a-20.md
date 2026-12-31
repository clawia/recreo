# Texte : cp-droite-jusqu-a-20

- **Juge** : `nadia-prof`, 2026-12-31, sprint s04
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-droite-jusqu-a-20.yaml` et sa ligne de `catalogue.yaml`, `776e13d1`
- **Source** : contenu neuf (R9), relu nombre par nombre, avant fusion. Écran : `ecran-droite-graduee.md`
- **Critères** : `criteres-prealables.md` (section 3, M7a, M7f, M7i)
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CP-02`, déjà couverte. Exercice de plus.

## Relu

- M7a : deux droites de 11 graduations, 0 à 10 et 10 à 20, de 1 en 1. Rang de chaque nombre recalculé par script.
- M7f : 10 valeurs différentes, 10 questions. M7i : deux nombres écrits, les bouts, et aucun nombre demandé parmi eux.
- Explications : le nombre d'avant est exact dans les 10. De 1 en 1, "vient juste après" est vrai.
- Titre et consigne : acceptés. "ligne" évite "droite", qu'un élève de CP peut lire comme le côté droit (U5 de
  `design-s04.md`).

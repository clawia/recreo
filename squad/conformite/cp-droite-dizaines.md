# Texte : cp-droite-dizaines

- **Juge** : `nadia-prof`, 2026-12-31, sprint s04
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-droite-dizaines.yaml` et sa ligne de `catalogue.yaml`, `c860ba79`
- **Source** : contenu neuf (R9), relu nombre par nombre, avant fusion. Écran : `ecran-droite-graduee.md`
- **Critères** : `criteres-prealables.md` (section 3, M7a, M7f, M7i)
- **Verdict** : **VALIDE**. DIZ-1 (`P1105`), motif du refus rendu sur `776e13d1`, est levé
- **Couverture** : `MAT-CP-02`, déjà couverte. Exercice de plus.

## Relu

- DIZ-1 (C1) : les 9 explications disent "quand on compte de 10 en 10". Elles sont exactes, recalculées par script, et ne
  contredisent plus `cp-droite-jusqu-a-20`, où "vient juste après" vaut de 1 en 1.
- M7a : deux droites de 0 à 100, de 10 en 10, 11 graduations. Rang de chaque nombre recalculé par script.
- M7f : 9 valeurs différentes, 9 questions. M7i : deux puis trois nombres écrits, aucun nombre demandé parmi eux.
- Titre et consigne : acceptés.

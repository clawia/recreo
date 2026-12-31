# Texte : cm1-droite-fractions

- **Juge** : `nadia-prof`, 2026-12-31, sprint s04
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-droite-fractions.yaml` et sa ligne de `catalogue.yaml`, `776e13d1`
- **Source** : contenu neuf (R9), relu nombre par nombre, avant fusion. Écran : `ecran-droite-graduee.md`
- **Critères** : `criteres-prealables.md` (section 3, M7b, M7f, M7i, M7q)
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CM1-06`, moitié « repérage sur une droite numérique », pour le texte. La mention de couverture partielle ne sort de la
  matrice qu'après le verdict d'écran

## Relu

- M7q : quatre droites de 0 à 1, en 4, 8, 10 et 6 parts. 7 dénominateurs écrits (2, 3, 4, 5, 6, 8, 10). Pour 4 questions
  sur 11 (1/2, 1/5, 4/5, 1/3), le dénominateur n'est pas le nombre de parts : le tiers est tenu dans le paquet. Une partie
  tire 10 questions sur 11 : elle en a 3 ou 4.
- M7f : 11 valeurs différentes. M7b et M7i : 5 à 11 graduations, seuls 0 et 1 sont écrits.
- Rang de chaque fraction et égalités 1/2 = 2/4, 1/5 = 2/10, 4/5 = 8/10, 1/3 = 2/6 recalculés par script : exacts.
- Explications : elles comptent des parts, pas des traits, et partent de 0.
- Titre et consigne : acceptés.

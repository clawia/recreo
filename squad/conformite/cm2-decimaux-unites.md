# Texte : cm2-decimaux-unites

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-4)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-decimaux-unites.yaml` et sa ligne de `catalogue.yaml`, `0e1fed06`
- **Source** : contenu neuf (R9), relu en entier. Écran : `ecran-choix.md`
- **Critères** : `criteres-prealables.md` (sections 3, 12 et 15, CC1 à CC7, ligne `-09`)
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CM2-09`. Toutes les parts : relations entre unités (items 1 à 5), partie entière (6, 7),
  arrondi à l'entier (8 à 12).

## Relu

- Les 12 réponses sont vérifiées, 7 par script et 5 à la main : exactes. 7 items sur 12 ont des millièmes (CC1).
- Aucun nombre n'est à égale distance de deux entiers. L'arrondi diffère de la partie entière pour 9,96, 12,503 et 0,809.
- 23,499 vise l'arrondi chiffre après chiffre.
- Indices, explications, titre et consigne : acceptés.

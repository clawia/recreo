# Texte : cp-signes-calcul-choix

- **Juge** : `nadia-prof`, 2027-01-02, sprint s08
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-signes-calcul-choix.yaml`, `c3176ac4`, et son entrée de `catalogue.yaml`
- **Source** : aucune, contenu neuf
- **Critères** : `criteres-prealables.md`, section 16 (CS1 à CS8, ligne `MAT-CP-15`)
- **Verdict du texte** : **VALIDE**
- **Écran** : `ecran-choix.md`, sprint 8

## Relu

- « + », « - », « = » à placer : 3 chacun. Petites histoires : 3. Les 3 items « = » ont un calcul des deux côtés ou à droite, ou
  un calcul à gauche et son résultat.
- Une seule réponse possible à chaque item, aucun 0 avec « + » ou « - », aucune chaîne « 47 + 3 = 50 + 5 ».
- Distracteurs : l'autre opération, le signe « = », les nombres dans l'ordre inverse (« 2 - 6 »).
- Les égalités des explications sont recalculées par script, justes.
- Couverture : `MAT-CP-15` en entier, quand l'écran sera validé. Il est **refusé** à `bec79413` (`P1625`).

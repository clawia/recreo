# Texte : cm2-comparer-entiers

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-4)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-comparer-entiers.yaml` et sa ligne de `catalogue.yaml`, `0e1fed06`
- **Source** : contenu neuf (R9), relu en entier. Écran : `ecran-choix.md`
- **Critères** : `criteres-prealables.md` (sections 3, 12 et 15, CC1 à CC7, ligne `-02`)
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CM2-02`. Parts servies : comparer (items 1 à 3), encadrer (4 à 7), intercaler (8, 9),
  ordonner (12). Placer et repérer ne sont pas servis ici et reviennent à S7-5
  (repérer : `P1401`).

## Relu

- Les 12 réponses sont recalculées, et une seule proposition convient à chaque item. Les nombres ont 7 à 9 chiffres (CC1).
- Chaque encadrement dit sa précision. 9 999 999 s'oppose à 45 900 000 : le plus de 9 n'est pas le plus grand.
- Items 10 et 11, le nombre juste après ou juste avant : acceptés, la retenue traverse tous les rangs.
- Indices, explications, titre et consigne : acceptés.

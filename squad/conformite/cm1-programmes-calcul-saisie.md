# Texte : cm1-programmes-calcul-saisie

- **Juge** : `nadia-prof`, 2027-01-02, sprint s08 (S8-4)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-programmes-calcul-saisie.yaml` et sa ligne de `catalogue.yaml`, `0dae7957`
- **Source** : contenu neuf (R9), relu en entier. Écran : `ecran-saisie.md`
- **Critères** : `criteres-prealables.md` (sections 3, 5 et 16, ligne `MAT-CM1-32`)
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CM1-32`. Aucune part non servie

## Relu

- Les 12 résultats sont justes, recalculés par script. Chaque étape donne un entier de 0 à 1 000.
- 5 programmes de 2 étapes, 5 de 3, 2 de 4. Les quatre opérations servent. Deux programmes servent avec deux nombres : 4 et 9, 6 et 11.
- Après la première étape, chaque étape dit « le résultat » : une seule lecture possible.
- **Consigne « puis écris le résultat en chiffres » : acceptée.** « Le résultat » nomme aussi celui de chaque étape, mais l'énoncé finit
  par « Quel nombre obtiens-tu ? » et reste affiché pendant tous les essais. CS6 est tenu.
- Indices, explications et titre : acceptés.

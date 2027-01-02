# Texte : cm1-multiples-diviseurs-classer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s08 (S8-4)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-multiples-diviseurs-classer.yaml` et sa ligne de `catalogue.yaml`, `0dae7957`
- **Source** : contenu neuf (R9), relu en entier. Écran : `ecran-associer.md`
- **Critères** : `criteres-prealables.md` (sections 3, 5 et 16, ligne `MAT-CM1-14`)
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CM1-14`, les deux parts : multiples de 2, de 5 et de 10 (plateaux 1 à 3), multiple ou diviseur (4 et 5). Aucune part non servie

## Relu

- Les 40 nombres sont dans leur seule catégorie juste, recalculés par script. 8 éléments par plateau, ni 0, ni le nombre de la catégorie.
- Plateaux 1 à 3 : 20 nombres sur 24 ont 3 chiffres. Pièges : 507, 251, 503, 301 et 657.
- Plateaux 4 et 5 : multiples jusqu'à 7 fois le nombre, et 1 parmi les diviseurs.
- Indices, explications, titre et consigne : acceptés.

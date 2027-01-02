# Texte : cm1-calculs-parentheses-choix

- **Juge** : `nadia-prof`, 2027-01-02, sprint s08 (S8-4)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-calculs-parentheses-choix.yaml` et sa ligne de `catalogue.yaml`, `0dae7957`
- **Source** : contenu neuf (R9), relu en entier. Écran : `ecran-choix.md`
- **Critères** : `criteres-prealables.md` (sections 3, 5 et 16, ligne `MAT-CM1-26`)
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CM1-26`. Aucune part non servie

## Relu

- Les 12 résultats sont justes, recalculés par script. Une paire de parenthèses, quatre formes de 3 items.
- Sans les parenthèses, de gauche à droite, le résultat change toujours, et il est l'un des distracteurs des 12 items. L'autre oublie
  le dernier nombre.
- Aucun calcul ne suppose la priorité de ×. Les divisions tombent juste.
- CS8 : la bonne réponse est 6 fois la plus petite et 6 fois la plus grande. Elle n'est jamais entre les deux.
- Indice, explications, titre et consigne : acceptés.

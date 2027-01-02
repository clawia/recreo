# Texte : cm2-parentheses-choix

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-6)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-parentheses-choix.yaml`, `07441886`. Contenu neuf (R9), relu en entier
- **Critères** : `criteres-prealables.md` (sections 2, 3, 12 et 15). Écran : `ecran-choix.md`
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CM2-17`, les deux parts : une paire, deux paires. Aucune part non servie

## Relu

- Les 14 résultats sont justes, recalculés par script.
- Aucun calcul ne suppose la priorité de × sur +. Sans les parenthèses, de gauche à droite, le résultat change toujours, et il est
  l'un des distracteurs des 14 items.
- CC1 : 8 items sur 14 ont deux paires, dont 2 emboîtées.
- CC4 : l'autre distracteur est une étape donnée pour le résultat, sauf à l'item 9, où 35 est 50 - (20 - 5).
- Les indices disent par où commencer, sans le résultat. Explications, titre et consigne : acceptés.

# Texte : cm2-decimaux-10-100-1000-associer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-6)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-decimaux-10-100-1000-associer.yaml`, `07441886`. Contenu neuf (R9), relu en entier
- **Critères** : `criteres-prealables.md` (sections 2, 3, 12 et 15). Écran : `ecran-associer.md`
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CM2-12`, les deux parts : multiplier, diviser. Aucune part non servie

## Relu

- Les 16 paires sont justes, recalculées par script. Aucun résultat ne dépasse les millièmes.
- CC1 : 13 éléments sur 16 multiplient ou divisent par 100 ou 1 000.
- CC6 : indice et explications parlent du rang des chiffres, jamais de virgule qui se déplace ni de zéro ajouté.
- Cibles en trop : 30,5 (zéro glissé dans 3,5), 427 (42,7 × 10), 24 (2,4 × 10).
- Plateau 3 : 2,04, 2,4 et 20,4 s'opposent. Lire les chiffres sans leur rang ne suffit pas.
- Titre et consigne : acceptés.

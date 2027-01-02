# Texte : cm1-classes-mots-classer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s08 (S8-6)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-classes-mots-classer.yaml` et sa ligne de `catalogue.yaml`, `7cca7597`.
  Contenu neuf (R9), relu en entier
- **Critères** : `criteres-prealables.md` (sections 2, 3 et 16, CS1 à CS8, ligne `-34`). Écran : `ecran-associer.md`
- **Verdict** : **VALIDE**
- **Couverture** : `FRA-CM1-34`, en entier

## Relu

- Les 24 classements sont justes, chaque mot est lu dans sa phrase.
- Deux plateaux article, possessif, démonstratif ; deux plateaux déterminant, conjonction de coordination, adverbe.
- 4 conjonctions (mais, ou, et, car) et 4 adverbes (vite, toujours, souvent, bientôt). Ni « du », ni « des », ni « donc ».
- L'indice des plateaux 1 et 2 est corrigé selon `P1651`.

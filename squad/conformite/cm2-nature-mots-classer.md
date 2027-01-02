# Texte : cm2-nature-mots-classer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-7)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-nature-mots-classer.yaml` et sa ligne de `catalogue.yaml`, `73b17394`.
  Contenu neuf (R9), relu en entier
- **Critères** : `criteres-prealables.md` (sections 2, 3, 12 et 15, CC1 à CC5, ligne `-27`). Écran : `ecran-associer.md`
- **Verdict** : **VALIDE**
- **Couverture** : `FRA-CM2-27`. Préposition, conjonction de subordination, et quatre autres classes : adverbe, déterminant, adjectif,
  verbe. Ni le nom ni le pronom n'y sont ; les pronoms personnels sont dans `cm2-pronoms-classer`.

## Relu

- Les 18 classements sont justes, chaque mot est lu dans sa phrase.
- CC1 : 12 éléments sur 18 sont des prépositions ou des conjonctions de subordination.
- « que » est une conjonction dans « Je crois que tu as raison ». Aucun pronom relatif n'est classé.
- L'explication oppose les deux classes : un groupe, ou une proposition avec un verbe conjugué.
- Indice, titre et consigne : acceptés.

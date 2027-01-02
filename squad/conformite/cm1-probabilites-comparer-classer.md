# Texte : cm1-probabilites-comparer-classer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s10 (S10-1)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-probabilites-comparer-classer.yaml` et sa ligne de `catalogue.yaml`, `897dd751`
- **Source** : contenu neuf (R9), relu en entier. Écran : `ecran-associer.md`
- **Critères** : `criteres-prealables.md` (sections 3, 5 et 18, ligne `MAT-CM1-49`)
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CM1-49` : comparer deux issues (2 plateaux), comparer à une chance sur deux (1), équiprobabilité (2). Aucune part non servie

## Corrigé avant le verdict

- R2 de `P1811` : « Moins d'une chance sur deux », « Plus d'une chance sur deux ».

## Relu

- 5 plateaux, chaque sac et chaque évènement recomptés. Aucun évènement de `cm1-hasard-classer`.
- **CU4, « Rouge a plus de chances »** : accepté. La ligne de la section 18 demande ces catégories et ces sacs. Chaque sac nomme les
  deux couleurs, dans le même ordre : le mot « rouge » ne donne pas la réponse.
- « Deux issues, mais pas une chance sur deux » est dit aux plateaux 4 et 5.

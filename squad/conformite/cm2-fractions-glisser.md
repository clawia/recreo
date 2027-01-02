# Texte : cm2-fractions-glisser

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-4)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-fractions-glisser.yaml` et sa ligne de `catalogue.yaml`, `0e1fed06`
- **Source** : contenu neuf (R9), relu en entier. Écran : `ecran-glisser-deposer.md`
- **Critères** : `criteres-prealables.md` (sections 3, 12 et 15, CC1 à CC7, ligne `-05`)
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CM2-05`. Part servie : comparer. Placer et repérer ne sont pas servis ici et reviennent à S7-5
  (repérer : `P1401`).

## Relu

- Les 4 ordres sont recalculés : stricts et uniques. Chaque plateau a des dénominateurs de 21 à 60 (CC1), aucun ne dépasse 60.
- Plateau 2 : même numérateur, l'erreur « plus grand dénominateur, plus grande fraction » donne l'ordre inverse.
- Indices, explications, bouts, titre et consigne : acceptés.

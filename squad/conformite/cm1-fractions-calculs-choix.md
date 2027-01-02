# Texte : cm1-fractions-calculs-choix

- **Juge** : `nadia-prof`, 2027-01-02, sprint s09 (S9-2)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-fractions-calculs-choix.yaml` et sa ligne de `catalogue.yaml`, `d229a4fc`
- **Source** : contenu neuf (R9), relu en entier. Écran : `ecran-choix.md`
- **Critères** : `criteres-prealables.md` (sections 3, 5, 16 et 17, ligne `MAT-CM1-16`)
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CM1-16`. Aucune part non servie

## Relu

- Les 13 résultats sont justes, recalculés par script. Aucune question n'a deux propositions égales.
- Même dénominateur : 4 sommes, 4 différences. Un dénominateur multiple de l'autre : 5, dont 2 différences.
- 9/7 et 12/10 dépassent 1. Dénominateurs de 20 au plus, et 100 pour une fraction décimale.
- L'erreur 2/5 + 1/5 = 3/10 sert dans les 4 sommes de même dénominateur.
- Aucune simplification demandée : 12/10 et 5/10 restent tels quels.
- Indices, explications, consigne et titre : acceptés.

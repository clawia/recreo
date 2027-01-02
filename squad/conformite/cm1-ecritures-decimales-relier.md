# Texte : cm1-ecritures-decimales-relier

- **Juge** : `nadia-prof`, 2027-01-02, sprint s09 (S9-2)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-ecritures-decimales-relier.yaml` et sa ligne de `catalogue.yaml`, `d229a4fc`
- **Source** : contenu neuf (R9), relu en entier. Écran : `ecran-associer.md`
- **Critères** : `criteres-prealables.md` (sections 3, 5, 16 et 17, ligne `MAT-CM1-18`)
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CM1-18`. Non servi : représenter par un dessin

## Relu

- Les 20 paires sont justes, recalculées par script. Les 6 cibles d'un plateau ont toutes une valeur différente.
- Fraction vers virgule, virgule vers fraction, somme vers virgule, lettres vers chiffres : 5 paires chacune.
- Zéros intercalés : 0,07, 0,03, 0,09, 3,07 et 3,05. Cibles en trop : 0,7 pour 7/100, 0,35 pour trente-cinq dixièmes.
- **Plateau 3, doute 3 de `P1720` : gardé tel quel.** « 3 + 7/10 + 5/100 » est la forme écrite dans le critère. Recopier les chiffres échoue pour « 3 + 7/100 » et « 3 + 5/100 » : 3,7 et 3,5 sont sur le plateau. « 7 + 5/100 + 3/10 » n'ajouterait rien : 7,35 est la seule cible qui commence par 7.
- Indices, explications, consigne et titre : acceptés.

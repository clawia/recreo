# Texte : cm1-fractions-decimales-relier

- **Juge** : `nadia-prof`, 2027-01-02, sprint s08 (S8-4)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-fractions-decimales-relier.yaml` et sa ligne de `catalogue.yaml`, `0dae7957`
- **Source** : contenu neuf (R9), relu en entier. Écran : `ecran-associer.md`
- **Critères** : `criteres-prealables.md` (sections 3, 5 et 16, ligne `MAT-CM1-21`)
- **Verdict** : **REFUSE**
- **Couverture** : `MAT-CM1-21`. Sans objet tant que le paquet est refusé. Les deux parts sont présentes

## Motif

**La consigne est fausse en paysage (`P1632`).** « Lis la ligne du haut, puis relie. » À 1024 x 640, la phrase est à gauche du
plateau, sur deux lignes. La ligne du haut est celle des deux premières cibles.

## Correction

Consigne dans `catalogue.yaml` : « Lis la phrase, puis relie. » Texte accepté d'avance, mot pour mot. Rien ne change dans le YAML du
paquet. Après correction, je rejoue le jeu.

## Accepté

- Les 13 paires sont justes, recalculées par script, sans deux valeurs égales parmi les éléments d'un plateau.
- Écriture décimale : 8 paires, dont les cinq fractions exigées. Relations : 5 paires. « 1/4 = 0,4 » sert au plateau 1.
- CS5 : le support dit le lien, qui change au plateau 3. Supports, indices, explications et titre : acceptés.

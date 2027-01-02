# Texte : cm1-fractions-sommes-relier

- **Juge** : `nadia-prof`, 2027-01-02, sprint s08 (S8-4)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-fractions-sommes-relier.yaml` et sa ligne de `catalogue.yaml`, `0dae7957`, puis `c1e3e4e6`
- **Source** : contenu neuf (R9), relu en entier. Écran : `ecran-associer.md`
- **Critères** : `criteres-prealables.md` (sections 3, 5 et 16, ligne `MAT-CM1-15`)
- **Verdict** : **VALIDE** le 2027-01-02, après un refus le même jour (`dd25fa1e`, qui garde les motifs complets)
- **Couverture** : `MAT-CM1-15`, les trois parts : les deux sens et l'encadrement. Aucune part non servie

## Motifs levés

Textes de `c1e3e4e6` identiques aux textes acceptés d'avance. Rien d'autre n'a changé dans le paquet. Recalculés par script, rejoués
aux trois fenêtres le 2027-01-02, sans défaut.

- **C2 (`P1633`)** : aux plateaux 1, 2 et 4, chaque dénominateur sert à deux éléments. Aucune paire ne se trouve par le seul
  dénominateur, contre 9 sur 12.
- **Consigne (`P1632`)** : « Lis la phrase, puis relie. » est juste aux trois fenêtres.

## Relu

- Les 16 paires sont justes, sans deux valeurs égales sur un plateau. Dénominateurs : 2, 3, 4, 5, 6 et 8.
- Fraction vers somme : 8 paires. Somme vers fraction : 4. Encadrement : 4. L'erreur « 7/4 = 7 + 1/4 » sert au plateau 1.
- CS5 : le support dit le lien à chaque plateau. Supports, indices, explications et titre : acceptés.

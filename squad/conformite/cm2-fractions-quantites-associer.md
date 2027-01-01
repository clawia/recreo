# Texte : cm2-fractions-quantites-associer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-4)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-fractions-quantites-associer.yaml` et sa ligne de `catalogue.yaml`, `0e1fed06`
- **Source** : contenu neuf (R9), relu en entier. Écran : `ecran-associer.md`
- **Critères** : `criteres-prealables.md` (sections 3, 12 et 15, CC1 à CC7, ligne `-07`)
- **Verdict** : **REFUSE**
- **Couverture** : `MAT-CM2-07`. Sans objet tant que le paquet est refusé. C'est le seul de la ligne.

## Motif

**C2 et C3, le plateau 1 se fait sans multiplier.** Les quatre calculs ont quatre dénominateurs différents (7, 5, 9, 8), et
chacun ne va qu'avec la cible de même dénominateur. Ce plateau est le seul à porter la part « produit d'un entier et d'une
fraction » : elle n'est donc pas travaillée (CC2).

Les 12 résultats sont justes. Les plateaux 2 et 3, l'indice et l'explication du plateau 1, le titre et la consigne sont
acceptés sans changement : quantité en euros, grandeur en mètres, fractions non unitaires.

## Correction

Un seul dénominateur au plateau 1. Le commentaire d'en-tête devient : « Cibles en trop : entier ajouté au numérateur, une seule
part comptée. »

```yaml
  - indice: "3 × 2/7, c'est 3 fois 2 septièmes."
    explication: "Le nombre de parts est multiplié, la taille des parts ne change pas."
    paires:
      - element: "3 × 2/7"
        cible: "6/7"
      - element: "2 × 4/7"
        cible: "8/7"
      - element: "4 × 3/7"
        cible: "12/7"
      - element: "5 × 2/7"
        cible: "10/7"
    cibleEnTrop: "5/7"
```

Ces textes sont acceptés d'avance, mot pour mot, espaces U+00A0 comprises. Ils sont recalculés par script et joués aux trois
fenêtres, sans défaut. Je relis le seul diff.

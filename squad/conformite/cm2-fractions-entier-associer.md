# Texte : cm2-fractions-entier-associer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-4)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-fractions-entier-associer.yaml` et sa ligne de `catalogue.yaml`, `0e1fed06`
- **Source** : contenu neuf (R9), relu en entier. Écran : `ecran-associer.md`
- **Critères** : `criteres-prealables.md` (sections 3, 12 et 15, CC1 à CC7, ligne `-04`)
- **Verdict** : **REFUSE**
- **Couverture** : `MAT-CM2-04`. Sans objet tant que le paquet est refusé. Les deux passages sont dans
  `cm2-fractions-ecrire`. « Représenter » n'est pas servie (`P1422`).

## Motif

**C2 et C3, la plupart des paires se trouvent sans calculer.** Il suffit d'apparier les dénominateurs pour 8 éléments sur 12 :

| Plateau | Trouvés par le seul dénominateur |
|---|---|
| 1 | 37/30 et 7/4 |
| 2 | 2 + 1/21, 1 + 11/40 et 3 + 1/2 |
| 3 | 47/45, 71/35 et 9/2 |

C'est le motif du refus de `cm1-mesures-associer` au sprint 2 (`6d21f30d`).

Les 12 égalités sont justes. Les trois indices, les explications des plateaux 1 et 2, le titre et la consigne sont acceptés.

## Correction

Chaque dénominateur sert à deux éléments au moins. Le commentaire d'en-tête devient : « Cibles en trop : chiffres du
numérateur séparés, entier ajouté au numérateur. »

```yaml
plateaux:
  - indice: "Cherche combien d'unités entières la fraction contient."
    explication: "53/25, c'est 50/25 et encore 3/25, soit 2 unités et 3/25."
    paires:
      - element: "27/25"
        cible: "1 + 2/25"
      - element: "52/25"
        cible: "2 + 2/25"
      - element: "28/25"
        cible: "1 + 3/25"
      - element: "53/25"
        cible: "2 + 3/25"
    cibleEnTrop: "5 + 3/25"
  - indice: "Écris d'abord l'entier avec le même dénominateur que la fraction."
    explication: "1 vaut 24/24, et 24/24 + 5/24 = 29/24."
    paires:
      - element: "1 + 5/24"
        cible: "29/24"
      - element: "2 + 5/24"
        cible: "53/24"
      - element: "1 + 7/24"
        cible: "31/24"
      - element: "3 + 1/24"
        cible: "73/24"
    cibleEnTrop: "6/24"
  - indice: "Cherche combien d'unités entières la fraction contient."
    explication: "72/35, c'est 70/35 et encore 2/35, soit 2 unités et 2/35."
    paires:
      - element: "47/45"
        cible: "1 + 2/45"
      - element: "92/45"
        cible: "2 + 2/45"
      - element: "37/35"
        cible: "1 + 2/35"
      - element: "72/35"
        cible: "2 + 2/35"
    cibleEnTrop: "3 + 7/35"
```

Ces textes sont acceptés d'avance, mot pour mot, espaces U+00A0 comprises. Ils sont recalculés par script et joués aux trois
fenêtres, sans défaut. Je relis le seul diff.

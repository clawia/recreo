# Texte : cm1-fractions-sommes-relier

- **Juge** : `nadia-prof`, 2027-01-02, sprint s08 (S8-4)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-fractions-sommes-relier.yaml` et sa ligne de `catalogue.yaml`, `0dae7957`
- **Source** : contenu neuf (R9), relu en entier. Écran : `ecran-associer.md`
- **Critères** : `criteres-prealables.md` (sections 3, 5 et 16, ligne `MAT-CM1-15`)
- **Verdict** : **REFUSE**
- **Couverture** : `MAT-CM1-15`. Sans objet tant que le paquet est refusé. Les deux sens et l'encadrement sont présents

## Motifs

**1. C2, des paires se trouvent sans calculer (`P1633`).** Aux plateaux 1, 2 et 4, chaque dénominateur ne sert qu'à un élément.

| Plateau | Trouvés par le seul dénominateur |
|---|---|
| 1 | 5/3, 9/2 et 13/5 |
| 2 | 1 + 1/3, 2 + 1/4 et 3 + 1/2 |
| 4 | 23/10, 17/6 et 16/5 |

Soit 9 éléments sur 12. C'est le motif du refus de `cm2-fractions-entier-associer` au sprint 7 (`7a6616ac`).

**2. La consigne est fausse en paysage (`P1632`).** « Lis la ligne du haut, puis relie. » À 1024 x 640, la phrase est à gauche du
plateau, sur deux lignes. La ligne du haut est celle des deux premières cibles.

## Correction

Consigne dans `catalogue.yaml` : « Lis la phrase, puis relie. »

Les paires et la cible en trop des plateaux 1, 2 et 4 deviennent :

```yaml
  # plateau 1
    paires:
      - element: "7/4"
        cible: "1 + 3/4"
      - element: "9/4"
        cible: "2 + 1/4"
      - element: "7/3"
        cible: "2 + 1/3"
      - element: "5/3"
        cible: "1 + 2/3"
    cibleEnTrop: "7 + 1/4"
  # plateau 2
    paires:
      - element: "1 + 1/3"
        cible: "4/3"
      - element: "3 + 1/3"
        cible: "10/3"
      - element: "1 + 5/6"
        cible: "11/6"
      - element: "2 + 1/6"
        cible: "13/6"
    cibleEnTrop: "5/6"
  # plateau 4
    paires:
      - element: "11/8"
        cible: "1 + 3/8"
      - element: "21/8"
        cible: "2 + 5/8"
      - element: "16/5"
        cible: "3 + 1/5"
      - element: "13/5"
        cible: "2 + 3/5"
    cibleEnTrop: "1 + 11/8"
```

Ces textes sont acceptés d'avance, mot pour mot. Ils sont recalculés par script, pas encore joués. Après correction, je relis le
diff et je rejoue le jeu.

## Accepté

- Les 16 paires actuelles sont justes. Le plateau 3, les supports (CS5), les indices, les explications et le titre ne changent pas.
- L'erreur « 7/4 = 7 + 1/4 » sert au plateau 1.

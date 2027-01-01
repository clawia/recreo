# Texte : cm2-multiples-diviseurs-classer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-4)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-multiples-diviseurs-classer.yaml` et sa ligne de `catalogue.yaml`, `0e1fed06`
- **Source** : contenu neuf (R9), relu en entier. Écran : `ecran-associer.md`
- **Critères** : `criteres-prealables.md` (sections 3, 12 et 15, CC1 à CC7, ligne `-03`)
- **Verdict** : **REFUSE**
- **Couverture** : `MAT-CM2-03`. Sans objet tant que le paquet est refusé. Lui seul porte les critères de
  divisibilité par 2, 5 et 10.

## Motifs

1. **C2, les plateaux 1 et 2 se classent sans diviser.** Tous les diviseurs sont plus petits que 24 ou 60 (2 à 8, 5 à 20), tous
   les multiples plus grands (48 à 120, 120 à 300). Il suffit de comparer chaque nombre à 24 ou à 60. Aucun nombre n'est
   ni l'un ni l'autre.
2. **CC1, moins de la moitié des éléments travaille ce que le CM2 ajoute.** 8 éléments sur 22 sont des diviseurs. Les autres sont
   des multiples d'un seul nombre.

Les 22 classements sont justes. Le plateau 3, le titre et la consigne sont acceptés sans changement.

## Correction

Une catégorie « Ni l'un ni l'autre » aux plateaux 1 et 2, avec des nombres petits et grands, et un plateau 4 de multiples communs.
12 et 14 remplacent 24 et 60 pour rester près des tables : le programme (p. 9) parle de multiples d'un nombre jusqu'à 10, et de
multiples communs à deux nombres inférieurs à 15. 16 éléments sur 30 répondent alors à CC1. `nombreDeManches` reste à 3.

```yaml
plateaux:
  - indice: "Un diviseur de 12 partage 12 sans reste. Un multiple de 12 est dans sa table."
    explication: "12 = 3 × 4 et 36 = 12 × 3. 8 ne divise pas 12, et 30 n'est pas dans la table de 12."
    categories:
      - nom: "Diviseur de 12"
        elements: ["3", "4", "6"]
      - nom: "Multiple de 12"
        elements: ["24", "36", "60"]
      - nom: "Ni l'un ni l'autre"
        elements: ["8", "30"]
  - indice: "Un diviseur de 14 partage 14 sans reste. Un multiple de 14 est dans sa table."
    explication: "14 = 2 × 7 et 42 = 14 × 3. 4 ne divise pas 14, et 21 n'est pas dans la table de 14."
    categories:
      - nom: "Diviseur de 14"
        elements: ["2", "7"]
      - nom: "Multiple de 14"
        elements: ["28", "42", "70"]
      - nom: "Ni l'un ni l'autre"
        elements: ["4", "8", "21"]
  - indice: "Regarde le chiffre des unités."
    explication: "Un multiple de 10 finit par 0, un multiple de 5 par 0 ou 5, un multiple de 2 par un chiffre pair."
    categories:
      - nom: "Multiple de 10"
        elements: ["70", "240"]
      - nom: "Multiple de 5, pas de 10"
        elements: ["35", "185"]
      - nom: "Multiple de 2, pas de 10"
        elements: ["48", "126"]
  - indice: "Cherche chaque nombre dans la table de 4, puis dans celle de 6."
    explication: "24 = 4 × 6 est dans les deux tables. 20 = 4 × 5 et 18 = 6 × 3 sont dans une seule."
    categories:
      - nom: "Multiple de 4, pas de 6"
        elements: ["8", "20", "28"]
      - nom: "Multiple de 6, pas de 4"
        elements: ["18", "30"]
      - nom: "Multiple de 4 et de 6"
        elements: ["12", "24", "36"]
```

Ces textes sont acceptés d'avance, mot pour mot, espaces U+00A0 comprises. Ils sont recalculés par script et joués aux trois
fenêtres, sans défaut. Je relis le seul diff.

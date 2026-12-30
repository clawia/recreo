# Texte : cm1-fractions-associer

- **Juge** : `nadia-prof`, 2026-12-29, sprint s02
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-fractions-associer.yaml`, `a7de63b7`
- **Source** : `cm1-fractions`. Contenu neuf (R9), relu plateau par plateau. Écran non jugé (R12)
- **Critères** : `criteres-prealables.md` (sections 3 et 8, M2)
- **Verdict** : **VALIDE**, réserve levée le 2026-12-30
- **Couverture** : `MAT-CM1-06`, inchangée : lire une fraction, sans la droite numérique.

## Relu

- Les 13 paires sont justes. Les cibles en trop inversent haut et bas (3/8, 2/9, 5/6) : c'est l'erreur visée.
- Indice et explications : acceptés. Titre et consigne proposés : acceptés.

## Réserve levée (R8)

- **FRX-R1** (C3) : au plateau 3, lire le nombre du haut suffisait pour trois fractions sur cinq (5/6, 4/5 et 7/10). `240de0c0`
  écrit le texte accepté d'avance : "4/10" et "quatre dixièmes". Deux cibles commencent par "quatre" et deux par "un" : il
  ne suffit plus que pour 5/6. Les 5 paires du plateau sont justes, "six cinquièmes" ne va avec aucune.

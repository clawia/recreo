# Texte : cm1-mesures-glisser

- **Juge** : `nadia-prof`, 2026-12-30, sprint s03
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-mesures-glisser.yaml`, `d1532068`
- **Source** : `cm1-mesures`. Contenu neuf (R9), relu plateau par plateau. Écran non jugé (R12)
- **Critères** : `criteres-prealables.md` (sections 3, 5 (M5) et 9)
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CM1-08`, déjà couverte. Exercice de plus.

## Relu

- Ordre des 5 plateaux recalculé par script après conversion : strictement croissant, aucune paire égale (M5e).
- Chaque plateau mêle deux unités au moins : ranger les nombres sans convertir donne un ordre faux.
- Conversions des indices et des explications : exactes.
- Titre et consigne proposés : acceptés.

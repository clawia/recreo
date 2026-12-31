# Texte : cm1-mesures-glisser

- **Juge** : `nadia-prof`, 2026-12-30, sprint s03
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-mesures-glisser.yaml`, `6381f5f3`
- **Source** : `cm1-mesures`. Contenu neuf (R9), relu plateau par plateau. Écran : `ecran-glisser-deposer.md`
- **Critères** : `criteres-prealables.md` (sections 3, 5 (M5) et 9)
- **Verdict** : **VALIDE**. MES-R1 levée le 2026-12-31 (R8)
- **Couverture** : `MAT-CM1-08`, déjà couverte. Exercice de plus.

## Relu

- Ordre des 5 plateaux recalculé par script après conversion : strictement croissant, aucune paire égale (M5e).
- Chaque plateau mêle deux unités au moins : ranger les nombres sans convertir donne un ordre faux.
- Conversions des indices et des explications : exactes.
- Titre et consigne proposés : acceptés.

## Réserve levée

- **MES-R1** : écrire "cl" et "ml" au lieu de "cL" et "mL", aux 10 endroits du paquet. Les deux écritures sont correctes, mais
  l'enfant lit "cl" et "ml" dans `cm1-mesures` et `cm1-mesures-associer`, pour la même ligne. "L" seul reste en majuscule,
  comme dans ces deux paquets. Aucun autre changement. Vérifié : les 10 endroits sont changés, et eux
  seuls.

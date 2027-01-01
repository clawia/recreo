# Texte : cm2-fractions-comparer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-4)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-fractions-comparer.yaml` et sa ligne de `catalogue.yaml`, `0e1fed06`
- **Source** : contenu neuf (R9), relu en entier. Écran : `ecran-choix.md`
- **Critères** : `criteres-prealables.md` (sections 3, 12 et 15, CC1 à CC7, ligne `-05`)
- **Verdict** : **VALIDE SOUS RESERVE**
- **Couverture** : `MAT-CM2-05`. Parts servies : comparer (items 1 à 7), encadrer entre deux entiers (8 à 12).
  Placer et repérer ne sont pas servis ici et reviennent à S7-5 (repérer : `P1401`).

## Réserve

- **FRC-R1** (E1, CC5) : l'indice des items 1 et 2 est « Regarde les dénominateurs et les numérateurs, puis compare à 1/2 ou à 1. »
  À l'item 2, 7/23, 7/32 et 7/45 sont toutes plus petites que 1/2 : suivre la fin de l'indice n'aide pas. À remplacer par :
  - item 1 : "Les parts ont la même taille : compare leur nombre."
  - item 2 : "On prend 7 parts chaque fois : compare la taille des parts."

  Acceptés d'avance, espace U+00A0 comprise, et joués aux trois fenêtres sans défaut.

## Relu

- Les 12 réponses sont recalculées, et une seule proposition convient à chaque item. Chacun a un dénominateur de 22 à 50 (CC1).
- Comparaisons admises par la section 15 : même dénominateur, même numérateur, multiple, position par rapport à 1/2 ou à un
  entier.
- Autres indices, explications, titre et consigne : acceptés.

# Texte : cp-figures-puzzle

- **Juge** : `nadia-prof`, 2026-12-30, sprint s03
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-figures-puzzle.yaml`, `1345b5e8`, et sa consigne
  pour l'adulte dans `catalogue.yaml`, `18c52de4`
- **Source** : `cp-figures-planes`. Contenu neuf (R9), relu plateau par plateau. Écran : `ecran-puzzle.md`
- **Verdict** : **VALIDE**. `P0892` et les réserves FIP-R1 à FIP-R4 sont levés
- **Critères** : `criteres-prealables.md` (sections 3, 5 (M4) et 9)
- **Couverture** : `MAT-CP-11`, déjà couverte. Exercice de plus : nommer une figure dessinée.

## Relu

- Les 4 dessins, lus dans le code des SVG, sont bien un carré, un rectangle, un triangle et un cercle. Le texte
  alternatif ne nomme pas la figure. Le cercle a la voix de l'adulte (M4a).
- Plateau 1, explications et consigne proposées : acceptés.
- Consigne de l'adulte : la première écrivait le mot du plateau 4 (M4i, `P0892`). Celle de `18c52de4` est le texte accepté.

## Réserves levées (R8)

Relu sur `1345b5e8`, comparé à `d3c8db7b` : textes identiques aux textes acceptés d'avance, aux espaces insécables près.

- **FIP-R1** (C1), plateau 2 : l'indice donne un mot repère, « maman », et ne compte plus les écritures du son.
- **FIP-R2** (M4a, E1), plateau 3 : la tuile "tri" est une syllabe, et l'indice aide à choisir entre "an" et "en".
- **FIP-R3** (E1), plateau 4 : l'indice ne donne plus la réponse.
- **FIP-R4** (titre) : le titre proposé est "Le nom des figures".

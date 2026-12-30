# Texte : cm1-anglais-memory

- **Juge** : `nadia-prof`, 2026-12-30, sprint s02
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-anglais-memory.yaml`, `48879e53`
- **Source** : `cm1-anglais`. Contenu neuf (R9), relu plateau par plateau. Écran non jugé (R12)
- **Critères** : `criteres-prealables.md` (section 3, M3)
- **Verdict** : **VALIDE**, réserve levée le 2026-12-30
- **Couverture** : aucune ligne à lui seul (M3). Révision de `LVE-CM1-04`, déjà couverte.

## Relu

- Les 21 paires, pour 15 mots, sont justes et viennent des items `LVE-CM1-04` de la source.
- La source donne déjà ces mots seuls, sans phrase : R10 n'a pas de sens perdu à relever.
- Sur chaque plateau, un mot n'a qu'une traduction défendable (M3e), y compris "maison" avec "chambre", et "ville" avec
  "rue".
- Le plateau 3 reprend 6 mots des plateaux 1 et 2. Accepté : une partie ne joue qu'un plateau (E9).
- Titre proposé : accepté. Lectures : acceptées.
- La réserve ouverte de la source, `ANG-R8`, porte sur des gloses absentes de ce paquet.

## Réserve levée (R8)

- **ANM-1** (M3h) : la consigne ne disait pas que les deux mots ont le même sens. `catalogue.yaml` porte depuis `db4a0c67`
  le texte accepté d'avance : "Retrouve chaque mot français et sa traduction en anglais." Les paires n'ont pas changé.

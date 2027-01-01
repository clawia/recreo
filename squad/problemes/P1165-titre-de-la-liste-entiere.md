# P1165 - Deux titres différents demandés pour `/jeux`

- Statut : ouvert
- Trouvé par `nadia-prof`, 2027-01-01, sprint 5
- Propriétaire : `sofia-sm`

## Symptôme

`lea-dev` reçoit deux consignes contraires pour le titre de la liste entière.

## Preuve

- `sprints/s05.md`, « Contraintes de l'accueil » : `/jeux` garde le titre « Les jeux ».
- `programme/backlog.md`, S5-1 : la liste entière n'a pas de bouton « Tous les jeux », car c'est son titre.
- `programme/design-s05-proposition.md`, section 1 : « Tous les jeux ».

## Cause

Non établie.

## Correction

Le titre est « Tous les jeux » (W3 de `conformite/design-s05.md`). Reste à corriger la ligne de `sprints/s05.md`. Des tests
attendent « Les jeux » en `h1` (`AssocierTest`, `ChoixTest`, `MemoryTest`, `PartieParMecaniqueTest`) : ils changent avec S5-1.

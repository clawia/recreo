# P1010 - Deux critères du sprint 4 que les contrôles actuels ne peuvent pas satisfaire

- Statut : résolu
- Trouvé par `theo-archi`, le 2026-12-31, au planning du sprint s04
- Propriétaire : `theo-archi`

## Symptôme

- S4-3 demandait une ligne au registre des droits pour chaque image à choisir.
- S4-0 n'admettait que des écarts de texte pour S4-6, alors que `FRI-R3` change un dessin.

## Preuve

- `ReproductionsLibresTest` ne lit que `static/oeuvres/`, attend un `.jpg` par entrée du registre, la licence CC0-1.0 et
  un auteur mort avant 1900 (ou une oeuvre anonyme d'avant 1900). Un dessin SVG du dépôt y échoue.
- `comparer-contenu.py`, `ecarts_images` : une image présente à `69d13a14` et différente est un écart. Le bol du dîner est
  dans `frise-soir-routine.svg`, présent à `69d13a14`.

## Cause

Critères écrits sans lire ces deux contrôles.

## Correction

Les deux critères sont corrigés dans `squad/programme/backlog.md`. L'outil et le contrat restent à faire en S4-0.

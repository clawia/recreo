# P0661 - La saisie et la désignation ne sont pas rejouées après S2-0

- Statut : ouvert
- Trouvé par `yanis-qa`, le 2026-12-30, sprint s02
- Propriétaire : `nadia-prof`, routage par `sofia-sm`

## Symptôme

S2-0 demande que `nadia-prof` rejoue les couples que le changement de gabarit ou de style touche (R14). Les couples de
saisie et de désignation n'ont que leur audit du sprint 1, aux anciennes fenêtres.

## Preuve

- `squad/conformite/ecran-choix.md`, « Rejeu du sprint 2 » : « Non rejoué : la saisie et la désignation, dont la consigne
  a le même style ».
- `ecran-saisie.md` et `ecran-designation.md` : dernier commit `21cda96b`, 2026-12-29, sprint s01.

## Cause

Le rejeu a porté sur le jeu à choix.

## Correction

Rejouer les couples de saisie et de désignation aux trois fenêtres d'`ADR-0009`, avant le Done pédagogique (étape 9).

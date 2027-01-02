# P1432 - Un item du CM1 dans la droite de fractions du CM2

- Statut : résolu
- Trouvé par `nadia-prof`, le 2027-01-02, sprint 7 (S7-5)
- Propriétaire : `lea-dev`

## Symptôme

`cm2-droite-fractions` place 1/3 de 0 à 1 par 1/6, avec la même explication que `cm1-droite-fractions`. CC1 l'interdit.

## Preuve

Comparaison par script des droites du CM1 et du CM2 à `55a93e5e` (repères, pas, nombre) : un seul item commun.

## Cause

Non établie.

## Correction

Texte accepté dans `squad/conformite/cm2-droite-fractions.md`, DRF2-1, appliqué par `lea-dev` le 2027-01-02.
Tests ciblés et contrôle d'écran verts en local, pas de run CI.

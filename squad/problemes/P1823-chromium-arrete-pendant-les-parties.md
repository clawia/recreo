# P1823 - Chromium s'arrête pendant les parties jouées par script

- Statut : abandonné
- Trouvé par, le, dans quel sprint : `nadia-prof`, 2027-01-02, sprint 10
- Propriétaire : `nadia-prof`

## Symptôme

Le script s'arrête sur `cp-qlm-calendrier-choix`, avec 4 navigateurs en parallèle.

## Preuve

`playwright._impl._errors.Error: Page.screenshot: Target crashed`.

## Cause

Inconnue.

## Correction

Aucune. Les parties manquantes sont jouées avec 3 navigateurs, sans arrêt ni défaut. À rouvrir si l'arrêt revient.

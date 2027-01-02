# P1175 - Deux questions du CM1 portent sur « un million », passé au CM2

- Statut : résolu
- Trouvé par `nadia-prof`, 2027-01-01, mesure d'écart
- Propriétaire : `camille-po`

## Symptôme

Le jeu des grands nombres du CM1 demande d'écrire et de reconnaître « un million ».

## Preuve

`contenu/cm1-grands-nombres.yaml`, lignes 36 et 66. Le programme en vigueur borne le CM1 à 999 999 et place les
millions au CM2 (`programme/ecarts/mathematiques.md`, `MAT-CM1-01`).

## Cause

Le référentiel CM1 suit un texte remplacé (`P1166`).

## Correction

S7-8, `c06df2dc` : les cinq cas sont remplacés, verdicts de `nadia-prof` dans `conformite/cm1-grands-nombres.md` et
`ecran-droite-graduee.md`, run [53231756129](https://github.com/clawia/recreo/actions/runs/53231756129) vert sur
`748afa4b`. Les trois paquets sont sortis de `programme/jeux-a-revoir.md`.

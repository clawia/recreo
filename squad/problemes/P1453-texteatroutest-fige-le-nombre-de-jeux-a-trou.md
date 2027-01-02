# P1453 - TexteATrouTest fige le nombre de jeux à trou
- Statut : résolu
- Trouvé par `lea-dev`, le 2027-01-02, au sprint 7 (S7-7)
- Propriétaire : `lea-dev`

## Symptôme

Les deux jeux à trou de S7-7 font échouer `TexteATrouTest.laPhraseEtSesPropositionsSontVisiblesSansDefiler`.

## Preuve

`TexteATrouTest.laPhraseEtSesPropositionsSontVisiblesSansDefiler:211 expected: <8> but was: <10>`, run local après
l'intégration de `round-three`.

## Cause

Le test attend le nombre de jeux à trou servis au moment de son écriture.

## Correction

La valeur attendue passe à 10. `TexteATrouTest` (5 tests) vert en local.

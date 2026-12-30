# P0890 - Un test de partie au glisser-déposer a échoué une fois

- Statut : résolu
- Trouvé par `lea-dev`, le 2026-12-30, sprint s03
- Propriétaire : `lea-dev`, routage par `sofia-sm`

## Symptôme

`GlisserDeposerTest.auCpLaPartieContinueSansCoeurEtUnPremierCoupEnRendUn` : le plateau est déjà révélé quand le test veut
encore poser « 34 ».

## Preuve

Vu une fois, au run lancé avant les corrections (contrôle renforcé seul) : `Timeout 30000ms exceeded`, `element is not
enabled`, `aria-label="34, place 4 sur 4, réponse"`. D'autres constructions tournaient sur le poste. Passe au run suivant,
après les corrections.

Même forme au `mvn -B verify` suivant : `AssocierTest.laTroisiemeErreurReveleEtLaFinRelitLesPlateauxRanges`, « Valider »
resté inactif pendant 30 s.

## Cause

`attendre()` patientait 550 ms fixes après un envoi. Le nouvel écran n'accepte les appuis que 500 ms après son
arrivée : au-delà d'environ 30 ms d'aller-retour, le geste suivant partait sur l'ancien écran ou était ignoré.

Reproduit en allongeant de 150 ms la minuterie de `recreo.js` : 22 échecs sur 38 dans `PuzzleTest`,
`GlisserDeposerTest` et `AssocierTest`, dont `auCpLaPartieContinueSansCoeurEtUnPremierCoupEnRendUn` au même endroit (`reveler`, puis `poser`). La forme
exacte vue sur `AssocierTest` (« Valider » inactif) n'est pas reproduite : ce test échoue plus tôt, à la ligne 210.

## Correction

Celle de `P0844`.

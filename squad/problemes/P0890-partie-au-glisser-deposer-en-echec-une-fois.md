# P0890 - Un test de partie au glisser-déposer a échoué une fois

- Statut : ouvert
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

Non connue.

## Correction

Aucune.

# P0002 - `actions/checkout@v4` vise Node.js 20, déprécié

- Statut : résolu
- Trouvé par `theo-archi`, le 2026-12-27, dans le sprint 0
- Propriétaire : `theo-archi`

## Symptôme

La CI est verte, avec un avertissement sur chaque job.

## Preuve

Run 52183648923 : `Node.js 20 is deprecated. The following actions target Node.js 20 but are being
forced to run on Node.js 24: actions/checkout@v4`.

## Cause

Le workflow épingle une version majeure ancienne de l'action.

## Correction

`actions/checkout@v7` dans les deux jobs, dernière version publiée (v7.0.1).

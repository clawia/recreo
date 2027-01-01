# P1290 - Deux contrôles de codes n'ont pas de cas fautif

- Statut : ouvert
- Trouvé par `theo-archi`, 2027-01-01, sprint 6 (`ADR-0017`)
- Propriétaire : `marc-dev`, avec T1 à T4 de S6-9

## Symptôme

`totaux-couverture-test.py` reste vert si l'on supprime de `totaux-couverture.py` le refus d'un code en double dans les
référentiels, ou celui d'un code inconnu cité par `paquets.md`.

## Preuve

`test_contradictions` n'a aucun cas de référentiel en double ni de code inconnu dans `paquets.md`. Sur une copie
temporaire de `squad/programme`, l'outil refuse pourtant les deux :

- `MAT-CP-08 : deux fois dans les referentiels` ;
- `cp-comparer : ligne inconnue MAT-CP-99`.

## Cause

Non établie.

## Correction

Un cas fautif par contrôle dans `totaux-couverture-test.py`, qui cherche le message attendu et pas seulement une erreur.

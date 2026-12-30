# P0803 - Un mvn verify local dure 31 minutes

- Statut : ouvert
- Trouvé par `marc-dev`, le 2026-12-30, sprint s03
- Propriétaire : `yanis-qa`

## Symptôme

`mvn -B verify` local passe 30 min 28 s dans `bootstrap`, sur 30 min 50 s au total.

## Preuve

Branche `s03-collections`, JDK 25.0.2 : `ControleDesItemsTest` 1 194 s. `P0404` mesurait 461,6 s pour cette classe
et 12 min 32 s pour le build.

## Cause

Non cherchée. Ni la part du contenu ajouté depuis `P0404`, ni celle de la charge du poste ne sont mesurées.

## Correction

Aucune.

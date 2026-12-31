# P0902 - Les tableaux « Faits » sont écrits dans la fiche et dans le paquet

- Statut : ouvert
- Trouvé par `relecteur-pedagogique`, le 2026-12-30, sprint s03
- Propriétaire : `nadia-prof`, routage par `sofia-sm`

## Symptôme

Le même tableau est tenu à deux endroits, contre la règle « un fait est écrit à un seul endroit ». `5697304d` a corrigé
une phrase du tableau dans le paquet.

## Preuve

`cm1-periodes-glisser` et `cm1-faits-dates-glisser` : section « Faits » de `squad/conformite/<paquet>.md` et commentaire
du YAML.

## Cause

`HIS-3` demande la source de chaque fait en commentaire du paquet, et la fiche de `nadia-prof` porte sa vérification.

## Correction

Aucune. À faire au sprint 4 : `nadia-prof` garde un seul tableau, et la fiche ou le paquet y renvoie.

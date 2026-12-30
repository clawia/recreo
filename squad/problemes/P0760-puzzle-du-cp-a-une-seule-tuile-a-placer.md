# P0760 - Un puzzle du CP peut n'avoir qu'une tuile à placer

- Statut : ouvert
- Trouvé par `lea-dev`, le 2026-12-30, sprint s03 ; écrit par `theo-archi`
- Propriétaire : `theo-archi` pour la décision, puis un développeur ; routage par `sofia-sm`, avant S3-5

## Symptôme

Au CP, un plateau d'une tuile à placer et d'une tuile en trop est accepté au démarrage. L'enfant choisit une tuile sur deux,
il ne construit pas un mot.

## Preuve

Essai jetable sur `541c7f19` : un `Paquet` de niveau CP avec `tuiles: ["eau"]` et `enTrop: ["o"]` se construit sans erreur.
`Paquet.verifierLePuzzle` (`836448aa`) borne au CP le total des tuiles, de 2 à 5, et non les tuiles à placer. Aucun paquet
`tuiles` n'est encore servi.

## Cause

Le cas n'a pas été décidé. `ADR-0011` recopie la réponse O1 de `nadia-prof`, « 2 à 5 tuiles, celle en trop comprise ». Ni O1,
ni M4a, M4e ou T8 ne parlent d'une seule tuile à placer. Le code suit l'ADR.

## Correction

Tranché par `nadia-prof` le 2026-12-30 : **au CP, au moins 2 tuiles à placer**, avec ou sans tuile en trop (M4a et O1 de
`criteres-prealables.md`). Avec une seule, l'enfant choisit un graphème, il n'encode pas un mot. Le total reste de 2 à 5.

Reste à faire avant S3-5 : `theo-archi` remplace la borne d'`ADR-0011` par une nouvelle décision ; `Paquet` la contrôle ;
`CatalogueYamlTest` refuse « CP, 1, 0 » et « CP, 1, 1 », et accepte « CP, 2, 0 ».

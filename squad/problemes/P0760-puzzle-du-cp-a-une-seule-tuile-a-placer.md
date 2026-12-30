# P0760 - Un puzzle du CP peut n'avoir qu'une tuile à placer

- Statut : ouvert
- Trouvé par `lea-dev`, le 2026-12-30, sprint s03 ; écrit par `theo-archi`
- Propriétaire : `nadia-prof` ; routage par `sofia-sm`, avant S3-5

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

À décider par `nadia-prof` : faut-il au moins 2 tuiles à placer au CP ? `theo-archi` le propose, car `DEC-0002` définit
« composer » comme construire un mot avec des tuiles. Si oui, une nouvelle décision remplace la borne d'`ADR-0011`, avec un
contrôle dans `Paquet` et le cas « CP, 1, 1 » refusé dans `CatalogueYamlTest`. Si non, `ADR-0011` et le code restent.

# P0581 - Un paquet hors catalogue n'est chargé par aucun contrôle

- Statut : ouvert
- Trouvé par `marc-dev`, le 2026-12-29, sprint s02
- Propriétaire : `theo-archi`

## Symptôme

Un paquet de `contenu/` absent de `catalogue.yaml` peut enfreindre le schéma sans qu'aucun test échoue.

## Preuve

`CatalogueYaml.lireLesJeux` ne lit que les paquets nommés par le catalogue. `comparer-contenu.py` lit le YAML sans les
validateurs du domaine.

## Cause

Le chargement part du catalogue.

## Correction

Rien pour S2-4 : les 17 paquets ont été chargés par un essai jetable, avec leurs entrées ajoutées au catalogue puis
retirées (`JeuxJouablesTest`, 698 tests, 0 échec). Le défaut disparaît pour eux à leur entrée au catalogue.

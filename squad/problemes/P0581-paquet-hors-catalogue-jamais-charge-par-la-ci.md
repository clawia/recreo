# P0581 - Un paquet hors catalogue n'est chargé par aucun contrôle

- Statut : résolu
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

Aucun contrôle ajouté : la CI est rouge tant qu'un paquet de `contenu/` est hors catalogue. `comparer-contenu.py`, lancé
par le job « Garde-fous du depot », refuse un paquet sans verdict (« paquet sans validation ») et un paquet validé sans
jeu (« aucun jeu pour »). Au catalogue, le paquet est chargé par `CatalogueYaml` dans `mvn verify`.

- Cas fautifs : `test_un_paquet_sans_verdict_est_refuse` et `test_le_jeu_d_un_paquet_neuf_est_admis_et_exige` de
  `comparer-contenu-test.py`. Sur le worktree de `s02-paires`, le 2026-12-30, l'outil sort en erreur : 5 paquets memory
  sans validation.
- Reste : sur une branche, une faute de schéma ne se voit qu'à l'entrée au catalogue, donc parfois après le jugement du
  texte. Elle ne peut pas être dans `round-three` avec une CI verte.

# P0003 - Un paquet sans indice à montrer après une erreur

- Statut : résolu
- Trouvé par `theo-archi`, le 2026-12-28, dans le sprint 1
- Propriétaire : `nadia-prof`

## Symptôme

Les 25 questions de `cm1-conjugaison-present` n'affichent aucun indice après la première erreur, alors que
E1 en demande un.

## Preuve

Le paquet déclare `indicesNommentLaReponse: true` à `69d13a14`. Son commentaire cite `nadia-prof`
(2026-08-13) : ces indices nomment la bonne réponse et ne doivent jamais s'afficher. La réserve n° 2 du
2026-08-10, « L'indice donne la réponse », est ouverte.

## Cause

E1 garde « tels quels » les indices validés sur `round-two`, sans parler de ceux que `round-two` cachait.

## Correction

Décision de `nadia-prof`, 2026-12-28 : **les 25 indices sont réécrits** et s'affichent selon E1. Les cacher
laisserait l'enfant sans aide après une erreur.

Les textes sont dans la section 6 de `squad/conformite/criteres-prealables.md`. `marc-dev` les a appliqués à
l'import S1-4 et a retiré la clé `indicesNommentLaReponse` du YAML : le paquet servi affiche les nouveaux
indices. `squad/outils/marc-dev/comparer-contenu.py` le vérifie en CI.

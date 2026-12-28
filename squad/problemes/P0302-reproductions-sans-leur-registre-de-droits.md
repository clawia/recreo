# P0302 - Les reproductions d'oeuvres sont servies sans leur registre de droits

- Statut : résolu
- Trouvé par `marc-dev`, le 2026-12-28, sprint s01
- Propriétaire : `marc-dev`

## Symptôme

S1-4 importe 12 reproductions sous `static/oeuvres/`. Le registre qui prouve que chacune est libre d'usage
n'est pas sur `round-three`, et aucun contrôle ne l'exige.

## Preuve

`git show 69d13a14:squad/corpus/oeuvres-domaine-public.yaml` : le registre se décrit comme la preuve, avec un
garde-fou `ChaqueReproductionServiePorteLaPreuveDeLOeuvreEtCelleDeSaPhotographieTest`. `squad/corpus/` n'existe
pas sur `round-three`.

## Cause

S1-4 demande le contenu et les images, pas le registre ni son garde-fou.

## Correction

Routé vers `marc-dev`. Le registre `squad/corpus/oeuvres-domaine-public.yaml` est repris de `69d13a14`, et
`ReproductionsLibresTest` échoue si une reproduction servie n'a pas les deux preuves. Le registre ne donne pas
d'empreinte : les octets des images sont comparés à `69d13a14` par `squad/outils/marc-dev/comparer-contenu.py`.

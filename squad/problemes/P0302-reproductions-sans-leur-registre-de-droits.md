# P0302 - Les reproductions d'oeuvres sont servies sans leur registre de droits

- Statut : ouvert
- Trouvé par `marc-dev`, le 2026-12-28, sprint s01
- Propriétaire : `sofia-sm`, à router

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

À décider : reprendre le registre et un contrôle générique sur `round-three`, ou y renvoyer par un document.

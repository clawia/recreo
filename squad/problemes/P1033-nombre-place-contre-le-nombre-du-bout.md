# P1033 - Le nombre placé recouvre le nombre du bout de la droite

- Statut : résolu, le 2026-12-31
- Trouvé par `theo-archi`, le 2026-12-31, au sprint 4
- Propriétaire : `ines-design`, avant S4-1

## Symptôme

M7m écrit le nombre sous sa graduation, M7j interdit que deux nombres se touchent. `design-s04-proposition.md` met les
nombres sur une seule rangée et aligne ceux des bouts vers l'intérieur. À côté d'un bout, les deux se recouvrent.

## Preuve

Largeurs mesurées dans Chromium, Andika 28 px : « 1 000 000 » 130 px, « 900 000 » 106 px, « 100 » 49 px. Une colonne fait
56 px à 640 px de large avec 11 graduations. L'écran n'est pas codé.

## Cause

La proposition ne traite que les repères, pas le nombre ajouté à la fin de la question.

## Correction

`design-s04-proposition.md`, section 1 : le nombre placé a sa propre rangée, sous celle des repères. La proposition reste
à juger par `nadia-prof`. Non mesuré : l'écran n'est pas codé, `ADR-0016` fait mesurer ce cas en S4-1, et la hauteur
ajoutée est à vérifier contre M7k.

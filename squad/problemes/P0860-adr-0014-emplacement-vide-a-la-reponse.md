# P0860 - Les gestes ne laissent pas d'emplacement vide dans une réponse

- Statut : ouvert
- Trouvé par `lea-dev`, le 2026-12-30, au sprint 3 (S3-6)
- Propriétaire : `theo-archi`

## Symptôme

`ADR-0014`, règle de `DenombrerTest` pour M11i : « après une erreur, les paquets sont aux mêmes emplacements, même avec un
emplacement vide entre eux ». Un enfant ne peut pas envoyer une telle réponse.

## Preuve

`recreo.js` place un paquet au premier emplacement vide (T13). Les nombres s'activent quand il reste moins de dix objets
seuls, donc avec autant de paquets que la collection en contient : ils occupent alors les premiers emplacements sans trou.

## Cause

La règle de l'ADR décrit un état que ses propres gestes n'atteignent pas. Elle reste vraie de « Quitter » (M11m), avant
la fin des paquets.

## Correction

Aucune dans le code : le serveur accepte un emplacement vide. `DenombrerTest` écrit la valeur du bouton avant de l'envoyer
pour M11i, et passe par les gestes pour M11m. La phrase de l'ADR se corrige par une nouvelle décision, ou reste.

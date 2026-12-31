# P0860 - Les gestes ne laissent pas d'emplacement vide dans une réponse

- Statut : résolu, le 2026-12-31 (sprint 4)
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

Aucune, ni dans le code ni par une nouvelle décision. La règle d'`ADR-0014` porte sur le serveur, qui accepte un emplacement
vide et le rend au même endroit après une erreur. Elle est vérifiée :

- `QuestionADenombrerTest`, `uneReponseAvecSesPaquetsDeDixEstRecevable` : une réponse avec un emplacement vide est recevable ;
- `DenombrerTest`, `apresUneErreurLesPaquetsRestentEtLaSecondeRevele` : la valeur du bouton est écrite avant l'envoi, et les
  emplacements sont les mêmes après l'erreur ;
- `DenombrerTest`, `quitterPuisContinuerRendLesPaquets` : M11m passe par les gestes.

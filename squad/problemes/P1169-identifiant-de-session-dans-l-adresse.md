# P1169 - L'identifiant de session est dans l'adresse au premier jeu

- Statut : ouvert
- Trouvé par `nadia-prof`, 2027-01-01, sprint 5 (audit de l'accueil)
- Propriétaire : `theo-archi`

## Symptôme

Au premier jeu ouvert dans un navigateur, l'adresse devient `/partie;jsessionid=...`. Une adresse copiée ouvre la partie
d'un autre enfant.

## Preuve

Jar de `be0bd833` :

- `POST /jeux/memory-tables-cm1` sans cookie répond `Location: /partie;jsessionid=...`.
- Cette adresse, demandée sans cookie, affiche les 16 cartes de la partie. `/partie` sans cookie n'en affiche aucune.

`JeuController` redirigeait déjà vers `/partie` à `945a15cc`, avant l'accueil. Ce commit n'a pas été rejoué.

## Cause

Le serveur écrit l'identifiant dans l'adresse tant que le navigateur n'a pas renvoyé le cookie. Le réglage en cause n'a pas
été cherché.

## Correction

À décider. Sans effet sur le verdict de l'accueil.

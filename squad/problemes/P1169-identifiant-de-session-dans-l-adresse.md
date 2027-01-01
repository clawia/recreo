# P1169 - L'identifiant de session est dans l'adresse au premier jeu

- Statut : résolu
- Trouvé par `nadia-prof`, 2027-01-01, sprint 5 (audit de l'accueil)
- Propriétaire : `marc-dev`

## Symptôme

Au premier jeu ouvert dans un navigateur, l'adresse devient `/partie;jsessionid=...`. Une adresse copiée ouvre la partie
d'un autre enfant.

## Preuve

Jar de `be0bd833` :

- `POST /jeux/memory-tables-cm1` sans cookie répond `Location: /partie;jsessionid=...`.
- Cette adresse, demandée sans cookie, affiche les 16 cartes de la partie. `/partie` sans cookie n'en affiche aucune.

`JeuController` redirigeait déjà vers `/partie` à `945a15cc`, avant l'accueil. Ce commit n'a pas été rejoué.

## Cause

Aucun réglage du suivi de session n'existait. Par défaut, Tomcat accepte l'identifiant dans l'adresse et l'y écrit à la
redirection tant que le navigateur n'a pas renvoyé le cookie.

## Correction

`server.servlet.session.tracking-modes=cookie` dans `bootstrap/src/main/resources/application.properties`.
`PartieTest.lIdentifiantDeSessionNEstJamaisDansLAdresse` vérifie la redirection et qu'une adresse avec `;jsessionid=`
n'ouvre pas la partie sans cookie. Avant la correction, il échouait avec `/partie;jsessionid=...`.

# P0401 - D6 : sous le bloc "Adulte", les propositions sortent de la fenêtre à 360 x 640

- Statut : ouvert
- Trouvé par `yanis-qa`, le 2026-12-29, sprint s01
- Propriétaire : `lea-dev` pour l'écran, `nadia-prof` si elle juge que D6 ne vise pas ces items

## Symptôme

À l'arrivée d'une question de `cp-position-syllabe`, à 360 x 640, les propositions ne sont pas toutes visibles
sans défiler.

## Preuve

`ControleDesItemsTest.lesQuestionsSansSupportTiennentSansDefiler` : les 18 items du paquet finissent à 765 px
pour 640. Partie jouée sur le fat jar, question 1 : la première proposition commence à 486 px, la suivante est
coupée par le bas de la fenêtre.

## Cause

Le bloc "Adulte" (consigne à l'adulte et texte à voix haute, environ 185 px) s'ajoute à un énoncé de cinq
lignes et à trois rouleaux en colonne de 84 px. D6 exclut les items avec texte support ou image, pas ceux que
l'adulte lit. La mesure du verdict de design (515 px au plus) a été faite sur une page jetable, pas sur
l'écran livré.

## Correction

À faire. Aucun code de production modifié par `yanis-qa`. Le test reste rouge jusque-là.

Le test rouge est dans le commit 72c00a2e, branche s01-qa, non fusionne.

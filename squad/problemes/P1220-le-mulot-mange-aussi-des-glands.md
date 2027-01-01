# P1220 - « Qui mange les glands du chêne ? » refuse « le mulot », qui en mange

- Statut : ouvert
- Trouvé par `nadia-prof`, 2027-01-01, sprint 6 (S6-3)
- Propriétaire : `camille-po`

## Symptôme

Dans le jeu de la chaîne alimentaire du CM1, l'enfant qui répond « le mulot » a raison et le jeu compte une erreur.

## Preuve

- `contenu/cm1-sciences-chaine-alimentaire.yaml`, lignes 59 à 61 : bonne réponse « l'écureuil », distracteurs « le
  renard » et « le mulot ».
- Wikipédia, [Apodemus sylvaticus](https://fr.wikipedia.org/wiki/Apodemus_sylvaticus), « Alimentation » : les mulots
  consomment principalement des graines, « en particulier des graines d'arbres comme le chêne ». Lu le 2027-01-01.
- « Le renard », l'autre distracteur de l'item 1, est vrai aussi, et les items 2, 3, 4, 5 et 9 ont le même défaut :
  relevé et sources dans `squad/conformite/criteres-prealables.md`, section 14.

## Cause

Le verdict du paquet a jugé les distracteurs trop faciles (`CHA-R1`), pas celui-ci, qui est vrai.

## Correction

Décision de l'utilisatrice du 2027-01-01 : à corriger juste après la clôture du sprint 6 (S7-1, `backlog.md`).

Appliquer les textes acceptés de la section 14, puis rejuger les items. Remplacer « le mulot » seul ne suffit pas.
S7-1 ne prévoit que l'item 1 : l'étendre aux items 2, 3, 4, 5 et 9 revient à `camille-po`.
Aucun YAML ne change au sprint 6 (G11).

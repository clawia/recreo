# P1250 - Deux jeux d'EPS portent sur l'effort, absent du CP et du cours moyen

- Statut : ouvert
- Trouvé par `nadia-prof`, 2027-01-01, sprint 6 (S6-6)
- Propriétaire : `camille-po`

## Symptôme

`cp-eps-corps-effort` (22 items) et les items 1 à 9 de `cm1-eps-effets-activite` demandent les effets de l'effort,
l'échauffement ou l'hydratation. Le programme d'EPS en vigueur ne les place ni au CP ni au cours moyen.

## Preuve

- Objectifs du CP et du cours moyen : tables « Objectifs du texte » de `conformite/referentiels-s06-eps.md`. Aucun ne
  porte sur l'effort.
- Destinations : sciences au CE2 (annexe 1 de l'arrêté du 5 juin 2026, p. 10) ; EPS en sixième (annexe 2 de l'arrêté du
  22 avril 2026, p. 8).
- Sciences au CM2, à la rentrée 2027 (annexe 2 de l'arrêté du 5 juin 2026, p. 15) : « Associer l'augmentation de
  l'activité cardiaque lors d'un effort physique aux besoins accrus des muscles ». Le référentiel CM2, écrit pour
  2026-2027, n'a pas de ligne pour cet objectif (G3).

## Cause

Les référentiels d'avant ne suivaient pas le texte en vigueur (`P1168`).

## Correction

Les deux jeux restent servis (G10) et sont listés dans `programme/jeux-a-revoir.md`. Les retirer du catalogue ou les garder est un choix visible de l'enfant : à arrêter avec l'utilisatrice avant la première story du sprint 7 sur ces jeux. La ligne de sciences du CM2 s'écrit avec le référentiel CM2 du texte de 2027.

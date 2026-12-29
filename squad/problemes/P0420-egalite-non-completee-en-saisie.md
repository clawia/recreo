# P0420 - Saisie d'un calcul : la réponse ne prend pas la place du "?"

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : `lea-dev`

## Symptôme

Dans `cp-complements-10-saisie`, l'énoncé reste "9 + ? = 10" après une bonne réponse et à la révélation.
L'écran de fin montre "9 + ? = 10" puis "La réponse : 1", pas l'égalité complète. M9f, M9n et E4 ne sont pas
tenus.

## Preuve

Parties jouées sur `bootstrap/target/recreo.jar`, Chromium, à 360 x 640 et 744 x 551. Même résultat sur chaque
question dont j'ai relevé l'énoncé ou l'écran de fin.

## Cause

Les 11 énoncés du paquet ont une espace insécable avant "?". `Segment.INCONNUE` n'admet que l'espace ordinaire et
prend tout "?" qui suit une espace insécable pour de la ponctuation. Le jeu fictif de `SaisieTest`
("3 + ? = 10", espace ordinaire) ne reproduit pas ce cas.

Lu dans les YAML, pas joué : 50 énoncés de jeux à choix ont la même forme, "=" ou "+" puis espace insécable puis
"?". Ce sont `cm1-division-posee` (11), `cm1-multiplication-posee` (11),
`cm1-multiplications-divisions-10-100` (25) et `cp-nombres-jusqu-a-100` (3).

## Correction

`Segment.INCONNUE` remplace aussi le "?" qui suit "=", "+", "-", "×" ou "÷" et une espace, ordinaire ou insécable.
Les YAML ne changent pas. `SegmentTest` et le jeu fictif de saisie ont l'espace insécable.

Effet mesuré sur le contenu servi avec `Segment` : 50 énoncés à choix gagnent l'égalité complétée à la confirmation et à
la révélation (`cm1-division-posee` 11, `cm1-multiplication-posee` 11, `cm1-multiplications-divisions-10-100` 25,
`cp-nombres-jusqu-a-100` 3), ainsi que les 11 de `cp-complements-10-saisie`. Aucun énoncé ne perd son
remplacement. Leur écran de fin à choix ne change pas.

Rejoué et accepté par `nadia-prof`, sauf `cm1-division-posee`, qui affiche "224 ÷ 6 = 37 reste 2" : réserve `P0430`.

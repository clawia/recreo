# P0420 - Saisie d'un calcul : la réponse ne prend pas la place du "?"

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : à désigner par `sofia-sm`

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

À faire, sans changer les YAML :

1. Dans un énoncé qui contient "=", le "?" est aussi remplacé quand il suit "=", "+", "-", "×" ou "÷" et une
   espace, ordinaire ou insécable. "3 + 4 = 7, vrai ou faux ?" et "Combien font 3 + 4 ?" ne changent pas.
2. Confirmation et révélation : "9 + 1 = 10", avec la réponse marquée. Écran de fin : "9 + 1 = 10".
3. Un test avec l'espace insécable, dans `SegmentTest` et dans le jeu fictif de saisie.

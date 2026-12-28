# P0303 - Un signe "<" placé dans l'énoncé et souligné se lit "≤"

- Statut : ouvert
- Trouvé par `lea-dev`, le 2026-12-28, sprint s01
- Propriétaire : `nadia-prof`

## Symptôme

À la confirmation et à la révélation, la réponse remplace "___" en gras souligné (design, section 4.3). Avec
"<" ou ">", l'enfant voit "8 ≤ 15" ou "15 ≥ 8".

## Preuve

Capture à 360 px de `cp-comparer-nombres` (textes de `69d13a14`), item 1, à la révélation : "8 ___ 15" affiche
un "<" gras avec un trait dessous.

## Cause

Le soulignement de `.reponse-placee` touche le bas du signe.

## Correction

Proposée, non appliquée : sans soulignement et sur fond `--designe` quand la réponse est "<", ">" ou "=".

# P0430 - "224 ÷ 6 = 37 reste 2" : le signe "=" est faux quand il y a un reste

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : `marc-dev`

## Symptôme

Après la réponse, `cm1-division-posee` affiche "224 ÷ 6 = 37 reste 2". 224 ÷ 6 n'est pas égal à 37, et "37 reste 2"
n'est pas un nombre. L'égalité juste est 224 = 6 × 37 + 2. Coupée en fin de ligne, la première ligne se lit
"224 ÷ 6 = 37".

## Preuve

Les 11 items joués à 360 et 744 px, à la confirmation et à la révélation. Coupure vue sur "224 ÷ 6" à 360 px, et sur
"879 ÷ 7" à 360 et 744 px.

## Cause

L'énoncé validé sur `round-two` est "224 ÷ 6 = ?". `P0420` met la réponse à la place du "?".

## Correction

Texte accepté d'avance, `enonce` des 11 items : "Divise 224 par 6.", avec les nombres de chaque item. Rien d'autre ne
change : la consigne demande déjà le quotient et le reste, et sans "=" l'écran ne remplace plus rien. Les 11 lignes
s'ajoutent au tableau "Textes corrigés avant de servir (R6)" de `criteres-prealables.md` dans le même commit que le YAML.

Réserve non bloquante : le quotient et le reste affichés sont justes, et l'énoncé est un texte déjà validé (R1).

Pas de correction au sprint 1.

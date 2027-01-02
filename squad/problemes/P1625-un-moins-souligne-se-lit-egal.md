# P1625 - Un « - » placé dans l'énoncé et souligné se lit « = »

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2027-01-02, sprint 8 (S8-3)
- Propriétaire : `marc-dev`, routage par `sofia-sm`

## Symptôme

Dans `cp-signes-calcul-choix`, à la confirmation et à la révélation, « 9 - 4 = 5 » montre un « - » avec un trait dessous : deux traits,
comme « = ». Le « + » est souligné aussi. **Écran refusé** (`ecran-choix.md`, sprint 8).

## Preuve

Jar construit depuis `bec79413`, capture à 640 x 1024 de la révélation de « 9 ? 4 = 5 ».

## Cause

`templates/jeu/supports.html`, fragment `enonce`, ne pose `reponse-placee--signe` que pour « < », « > » et « = » (`P0303`). Depuis `P1623`,
« + » et « - » sont aussi placés dans l'énoncé.

## Correction

À faire. Attendu : la même classe pour « + » et « - ». Un nombre placé reste souligné. Un test sur le HTML servi. `nadia-prof` rejoue la
confirmation et la révélation des items à signe.

# P1623 - Une suite de nombres garde son « ? » après la réponse

- Statut : résolu
- Trouvé par `nadia-prof`, le 2027-01-02, sprint 8 (S8-3)
- Propriétaire : `marc-dev`, routage par `sofia-sm`

## Symptôme

Dans `cp-suites-nombres-saisie`, l'énoncé reste « De 2 en 2, en montant : 14, 16, 18, ? » après la bonne réponse, à la révélation et à
l'écran de fin. E4 n'était pas tenu (`ecran-saisie.md`, sprint 8).

Même effet, en réserve seulement, sur les items à signe de `cp-signes-calcul-choix` : « 50 ? 20 = 30 ».

## Preuve

Jar construit depuis `c946c146`, les 12 suites jouées à 640 x 1024, 744 x 1133, 1024 x 640 et 1024 x 360.

## Cause

`Segment.INCONNUE` ne remplace un « ? » qui suit une espace insécable qu'après « = », « + », « - », « × » ou « ÷ ». Ici il suit une virgule,
et l'espace est insécable depuis `P1620`. Recherche dans les paquets servis : seuls les 12 énoncés de ce paquet ont une virgule,
une espace, puis « ? ».

## Correction

`Segment.MANQUANT` place la réponse sur un « ? » final après une virgule, et sur un « ? » entre deux nombres (la réserve sur
les signes, même cause), avec ou sans « = ». Trois cas dans `SegmentTest`. YAML inchangé. Tests ciblés et contrôle d'écran des
deux paquets verts. Rejoué par `nadia-prof` à `bec79413` :
les suites sont validées. Le signe placé souligné est refusé : `P1625`.

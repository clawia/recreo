# P1741 - Indices trompeurs et phrases trop longues dans S9-4

- Statut : résolu
- Trouvé par `nadia-prof`, le 2027-01-02, sprint 9 (S9-4), à `e49bd57d`
- Propriétaire : `nadia-prof`

## Symptôme

1. `cm1-egalites-inconnues-saisie` : pour « 120 - m = 45 », l'indice « Fais le calcul à l'envers » conduit à 120 + 45.
   Pour « ? + 257 = 600 », « 8 × ? = 72 » et « ? - 135 = 265 », « Calcule d'abord le côté complet » ne demande rien : ce
   côté est déjà un nombre.
2. `cp-metre-centimetre-choix` : pour le pas d'un adulte, l'indice fait choisir entre un doigt et une rue. Les deux sont faux.
3. Les trois paquets du CP : des indices et des explications dépassent 8 mots par phrase (CS7). « Compte les formes un par un ».
4. `cm1-problemes-additifs-saisie`, `cm1-proportionnalite-choix` : « 12400 », « 1200 g » sans espace de millier.
5. `cm1-problemes-multiplicatifs-choix` : espaces sécables dans les guillemets.

## Preuve

`git show e49bd57d`, lu en entier et compté par script.

## Cause

Un même indice repris pour des items de structure différente. Aucun test ne compte les mots d'une phrase.

## Correction

Textes corrigés dans les sept YAML, avant la partie jouée. La réponse de référence reste sans espace (CT3) : l'écran montre
« 10550 », puis « 10 550 » dans l'explication. Accepté.

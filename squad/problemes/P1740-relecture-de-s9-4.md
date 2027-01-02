# P1740 - Relecture de S9-4
- Statut : résolu
- Trouvé par `relecteur-pedagogique`, le 2027-01-02, au sprint 9
- Propriétaire : `relecteur-pedagogique`

## Symptôme

Dans les sept paquets de `0130b1ff` :

1. `cp-metre-centimetre-choix` : sur « à peu près 1 mètre » et « à peu près 1 centimètre », la bonne réponse est
   la plus longue des trois.
2. Même paquet : l'indice de « 100 centimètres, c'est la même longueur que... » oriente vers « 100 mètres ».
3. `cm1-problemes-additifs-saisie` : l'indice de comparaison demande « qui » pour des altitudes, des prix et des
   villes.
4. Des tournures peu claires dans `cm1-problemes-multiplicatifs-choix`, `cm1-proportionnalite-choix`,
   `cm1-egalites-inconnues-saisie` et `cp-suites-rang-choix`.

## Preuve

`git show 0130b1ff`.

## Cause

Rédaction du premier jet.

## Correction

Textes corrigés dans les YAML. Résultats recalculés : aucun écart. `catalogue.yaml` : aucun écart. L'ordre des
propositions est mélangé par le code (`Question.melangee`).

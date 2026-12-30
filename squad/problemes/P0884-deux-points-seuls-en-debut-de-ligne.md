# P0884 - Un signe seul en début de ligne dans deux jeux repris de round-two

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s03
- Propriétaire : `marc-dev`, routage par `sofia-sm`

## Symptôme

À 640 x 1024, un signe précédé d'une espace ordinaire passe seul à la ligne, comme dans `P0613` :

- `cm1-conjugaison-present`, item 17 du YAML, indice : le ":" qui suit "'vous danserez'" ;
- `cm1-sciences-familles-materiaux`, item 10 du YAML, énoncé : le "?" de "Lequel choisir ?".

## Preuve

Joué à `f50f3ff9`. Aucun autre cas sur les 151 items du texte à trou, joués aux trois fenêtres. Les jeux à choix ne sont
rejoués qu'en partie.

## Cause

Les textes gardent l'espace ordinaire avant le signe. `PonctuationTest` ne porte pas sur le choix et le texte à trou, et
`controle-ecran.js` ne regardait pas où passait un signe.

Le contrôle renforcé relève le défaut à plus d'endroits que l'audit, qui n'avait rejoué les jeux à choix qu'en partie :
`cm1-mesures`, `cm1-perimetre`, `cm1-problemes-durees`, `cp-comparer`, `cp-problemes-additifs`.

## Correction

Règle de mise en page à la lecture des jeux à choix et à trou (`TypeDePaquet.insecable`) : l'espace avant « : ; ! ? » » et
après « « » est insécable dans l'énoncé, l'indice, l'explication, le texte support et la part désignée. Les fichiers de
contenu ne changent pas, donc R1 non plus.

Contrôle : `controle-ecran.js` refuse un signe seul en début de ligne ou un « « » seul en fin de ligne, aux tailles
jouées. Cas fautifs dans `EcranTest`, lecture tenue par `CatalogueYamlTest`.

Rejoué par `nadia-prof` à `9a60ee68` : les 7 jeux à trou et 18 jeux à choix, sans défaut.

# P1731 - Relecture de S9-3 : écarts non corrigés

- Statut : résolu
- Trouvé par `relecteur-pedagogique`, le 2027-01-02, sprint 9
- Propriétaire : `lea-dev`, arbitrage `nadia-prof`

## Symptôme

Trois écarts de fond restaient dans les paquets de S9-3 à `ddd30e2a`.

## Preuve

1. `cm1-accords-transformer-choix`, items 1 à 4 : « du », « des », « Un » et « ce » ne sont pas des noms, la question
   demande un nom (C3).
2. `cm1-nom-ou-verbe-classer`, plateaux 1 et 2 : l'indice demande de mettre la phrase au passé, ce qui ne se fait pas
   avec « Voici une « ferme ». » et mal avec « Ouvre la « porte ». ».
3. `cm1-complements-choix`, dernier item : « mange » n'est pas un groupe, la question demande un groupe (C3).

## Cause

Les phrases des items 1 à 4 n'ont que deux noms. L'indice vaut pour les verbes conjugués, pas pour tous les noms.

## Correction

1. Énoncés et distracteurs :
   - « Les portes du garage de ma tante » : `garage`, `tante`.
   - « La couverture des livres de Léo est bleue. » : `livres`, `Léo`.
   - « Un panier de pommes mûres sur la table » : `panier`, `table`.
   - « Les feuilles du chêne de la cour sont jaunes. » : `chêne`, `cour`.
2. Le plateau 3 a le même défaut (« Ouvre les portes. »). Indice des plateaux 1 et 2 : « Un verbe change avec le temps : hier, il
   chantait. Un nom ne change pas ainsi. » Indice du plateau 3 : « Un verbe change avec le temps : hier, tu chantais. « Les » se
   place devant un nom ou devant un verbe. »
3. Question : « Quel groupe peut-on déplacer ? », distracteurs `une pomme`, `Sami`. Avec « mettre au début », « Sami », déjà en
   tête, se défendait.

Arbitré et appliqué par `nadia-prof` à `11e3c664`, puis rejoué aux trois fenêtres d'`ADR-0009`.

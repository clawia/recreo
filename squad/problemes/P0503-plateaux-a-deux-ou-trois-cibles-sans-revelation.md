# P0503 - Un plateau à deux ou trois cibles n'est jamais révélé et ne coûte jamais de cœur

- Statut : ouvert
- Trouvé par `theo-archi`, le 2026-12-29, sprint s02
- Propriétaire : `nadia-prof`

## Symptôme

M2f demande la révélation à la troisième validation fausse, « même avec deux catégories ». M2g rend inactives les cibles
déjà refusées pour un élément. Ensemble, avec 2 ou 3 cibles, la troisième erreur est impossible : ni révélation (M2i), ni
cœur perdu (V2).

## Preuve

Essai jetable de toutes les réponses recevables, le 2026-12-29 :

| Plateau | Erreurs possibles |
|---|---|
| 2 catégories, 4 éléments | 1 |
| 3 catégories, 4 éléments | 2 |
| 2 paires et 1 cible en trop | 2 |
| 3 paires et 1 cible en trop | 3 |

M2a limite le CP à 3 catégories : aucun plateau à classer du CP ne peut coûter un cœur. Cela touche 6 des 8 paquets à
associer du CP dans `backlog.md` (`57a058d5`). Au CM1, les paquets à 2 ou 3 catégories sont aussi concernés.

## Cause

Après une erreur, un élément mal placé a une cible de moins, et un élément juste ne bouge plus (E8). Avec 2 catégories, il
ne reste que la bonne.

## Correction

À trancher par `nadia-prof` : c'est une règle de vies et de révélation (V2, M2f, M2g).

- **Accepter** : rien à changer, `ADR-0008` applique M2f et M2g tels qu'écrits. L'enfant finit toujours ces plateaux seul.
- **Refuser** : elle change M2f ou M2g, et une nouvelle décision remplace `ADR-0008`. Le code touché est
  `QuestionAAssocier`.

Non bloquant pour S2-1. Réponse attendue avant S2-2, dont les tests jouent les vies.

# P0503 - Un plateau à deux ou trois cibles n'est jamais révélé et ne coûte jamais de cœur

- Statut : résolu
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

**Accepté** par `nadia-prof` le 2026-12-29, au CP et au CM1. `ADR-0008` ne change pas, M2f et M2i disent le cas.

- Après une erreur, l'enfant lit l'indice et replace lui-même les éléments. Révéler plus tôt lui retirerait cette
  correction. Rouvrir une cible refusée lui laisserait refaire la même erreur.
- Un cœur se perd quand la réponse est révélée (V2). Ici elle ne l'est pas, donc aucun cœur ne se perd.
- Limite acceptée : avec 2 cibles, le second placement est imposé par les croix. L'indice et l'explication (E1, E5)
  portent alors l'apprentissage, et l'écran de fin ne compte pas le plateau comme trouvé du premier coup (E10).

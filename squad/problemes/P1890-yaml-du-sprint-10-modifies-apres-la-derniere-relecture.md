# P1890 - 22 paquets du sprint 10 modifiés après la dernière relecture
- Statut : résolu
- Trouvé par `sofia-sm`, le 2027-01-02, au sprint 10 (intégration)
- Propriétaire : `relecteur-pedagogique`

## Symptôme

Des YAML changés par `nadia-prof` après le dernier commit `[REL]` de leur branche n'ont pas repassé par le relecteur
(action A2 de la rétro du sprint 9).

## Preuve

`git diff --name-only <dernier [REL]> <branche>` sur les YAML ajoutés par la branche :

| Lot | Dernier `[REL]` | Changement suivant | Paquets |
|---|---|---|---|
| S10-1 | `74861271` | `897dd751` | 6 : hasard, longueurs-masses, mots-composer, ordre-grandeur, probabilites-comparer, variables-invariables |
| S10-2 | `3577eb11` | `61a69759` | 2 : `cp-emc-droits-devoirs-classer`, `cp-qlm-aliments-classer` |
| S10-3 | `ac7a511e` | `b5296409` | les 7 |
| S10-4 | `a3d73d26` | `965c3e1e` | les 7 |

## Cause

Aucun passage du relecteur n'est lancé entre la correction et le verdict.

## Correction

`relecteur-pedagogique`, le 2027-01-02 : diffs des 22 paquets et du catalogue relus entre les commits du tableau.
Aucune faute certaine d'orthographe ou de clarté, aucun YAML changé.

La cause reste : aucun passage du relecteur n'est prévu entre la correction et le verdict.

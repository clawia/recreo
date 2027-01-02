# P1210 - Le million est dans trois paquets du CM1, pas dans deux questions

- Statut : résolu
- Trouvé par `nadia-prof`, 2027-01-01, sprint 6 (S6-2)
- Propriétaire : `camille-po`

## Symptôme

`P1175` cite deux questions de `cm1-grands-nombres`. Une troisième question, un plateau et une droite de deux autres
paquets emploient aussi 1 000 000, hors du CM1.

## Preuve

Dans `adapters/adapter-content/src/main/resources/contenu/` :

| Paquet | Ligne | Contenu |
|---|---|---|
| `cm1-grands-nombres.yaml` | 103 | « Compare 999 999 et 1 000 000. » |
| `cm1-grands-nombres-glisser.yaml` | 33 | 1 000 000 parmi les nombres à ranger |
| `cm1-droite-entiers.yaml` | 12 | droite de 0 à 1 000 000 |

## Cause

La mesure d'écart n'a cherché que les mots « un million » dans un seul paquet.

## Correction

S7-8, `c06df2dc` : les cinq cas sont remplacés, verdicts de `nadia-prof` dans `conformite/cm1-grands-nombres.md` et
`ecran-droite-graduee.md`, run [53231756129](https://github.com/clawia/recreo/actions/runs/53231756129) vert sur
`748afa4b`. Les trois paquets sont sortis de `programme/jeux-a-revoir.md`.

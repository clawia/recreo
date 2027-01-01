# P1431 - Relecture de la droite du CM2 : trois formulations
- Statut : résolu
- Trouvé par `relecteur-pedagogique`, le 2027-01-02, au sprint 7 (S7-5)
- Propriétaire : `lea-dev`

## Symptôme

| N° | Fichier | Texte à `48b37db0` | Texte proposé |
|---|---|---|---|
| E1 | `cm2-droite-grands-nombres.yaml`, 999 999 994 | « ... est à 4 sauts de un après 999 999 990. » | « ... est à 4 sauts d'une unité après 999 999 990. » |
| E2 | `catalogue.yaml`, `droite-decimaux-cm2` | « Les millièmes sur la droite » | « Jusqu'aux millièmes sur la droite » |
| E3 | `catalogue.yaml`, `droite-fractions-cm2` | « Les fractions au-delà de 1 sur la droite » | « Les fractions avant et après 1 sur la droite » |

Les nombres du texte proposé en E1 gardent leurs espaces U+00A0.

## Preuve

- E1 : lecture. « de un » fait un hiatus, et « un » se lit comme un article. « une unité » nomme le saut en mots (DL6).
- E2 : sur les 12 nombres de `cm2-droite-decimaux`, 6 sont sur une droite en millièmes, 4 en centièmes, 2 en dixièmes.
- E3 : sur les 12 nombres de `cm2-droite-fractions`, 4 sont inférieurs à 1 (3/4, 33/55, 40/48, 1/3).

## Cause

E1 : DL6 appliquée au pas de 1. E2 et E3 : le titre décrit une partie du paquet.

## Correction

`lea-dev`, le 2027-01-02 : E1 à E3 appliqués. Tests ciblés et contrôle d'écran des trois paquets verts en local, pas de run CI.

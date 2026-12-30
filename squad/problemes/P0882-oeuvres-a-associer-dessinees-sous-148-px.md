# P0882 - Six œuvres à associer sont dessinées sous 148 px de large

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s03
- Propriétaire : `lea-dev`, routage par `sofia-sm`

## Symptôme

Dans `associer-hda-epoques-civilisations-cm1`, les œuvres en hauteur sont plus étroites que les 148 px demandés par M2l, la
taille à laquelle les images ont été acceptées (H12).

## Preuve

Joué à `f50f3ff9`. Largeur de l'image dessinée, identique aux trois fenêtres, hauteur 148 px :

| Image | Largeur en px |
|---|---|
| `oeuvre-10` | 102 |
| `oeuvre-07` | 111 |
| `oeuvre-01` | 112 |
| `oeuvre-05` | 117 |
| `oeuvre-09` | 130 |
| `oeuvre-11` | 132 |

`oeuvre-04` fait 147 px : accepté. Les cinq autres font 148 px ou plus.

## Cause

`recreo.css` : `.element img[src*="/oeuvres/"]` fixe la hauteur à 148 px avec `object-fit: contain`. Le cadre fait 148 px de
large, pas l'image dedans. `controle-ecran.js` mesure le cadre, donc la CI ne voit pas le défaut.

## Correction

Attendu : chaque œuvre dessinée sur 148 px de large au moins, aux trois fenêtres, dans la réserve et une fois posée. La plus
haute demande 215 px. Défiler est admis sur ce plateau (M2m). Le contrôle mesure l'image dessinée.

# P0882 - Six œuvres à associer sont dessinées sous 148 px de large

- Statut : résolu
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

`recreo.css` : `.element img[src*="/oeuvres/"]` fixait la hauteur à 148 px avec `object-fit: contain`. `controle-ecran.js`
mesurait le cadre, pas l'image dessinée.

## Correction

L'image garde ses proportions, sur 148 px de large au moins, 216 px de haut et 222 px de large au plus. Les œuvres carrées
passent de 148 à 216 px de côté et le plateau s'allonge : défiler est admis (M2m).

Contrôle : la largeur mesurée est celle du dessin. Cas fautif dans `EcranTest`.

Rejoué par `nadia-prof` à `9a60ee68` : 148 à 222 px de large aux trois fenêtres. Mesures dans `ecran-associer.md`.

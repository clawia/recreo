# P0893 - Au puzzle, trois tuiles touchent leur bordure une fois justes

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s03
- Propriétaire : `lea-dev`, routage par `sofia-sm`

## Symptôme

Dans une place, les lettres de "trom", "enne" et "bour" vont jusqu'à la bordure de la tuile quand elle est juste ou révélée. Le
texte reste lisible. Même défaut que `P0612`, sur les côtés.

## Preuve

Joué à `9a60ee68`, aux trois fenêtres. Écart entre le texte et l'intérieur de la bordure, du côté le plus proche :

| Tuile | Jeu | Posée, bordure de 3 px | Juste ou révélée, bordure de 5 px |
|---|---|---|---|
| "trom" | `puzzle-instruments-cp` | 2 px | 0 px |
| "enne" | `puzzle-geographie-cm1` | 2 px | 0 px |
| "bour" | `puzzle-instruments-cp` | 2,1 px | 0,1 px |
| "bain" | `puzzle-geographie-cm1` | 4,3 px | 2,3 px |

`controle-ecran.js` ne signale rien : le texte ne sort pas de son bloc.

## Cause

La place fait 70 à 74 px de large et la bordure passe de 3 à 5 px. Lecture des mesures, le style n'est pas analysé.

## Correction

`recreo.css` : au puzzle, une tuile juste ou révélée garde une bordure de 3 px dans la mise en page et un contour de
5 px rentré de 3 px. La taille des tuiles et des places ne change pas.

Contrôle : `controle-ecran.js` exige 2 px entre le texte et la bordure dessinée. Cas fautif « trom » dans `EcranTest`.
Rejoué par `nadia-prof` à `01bd2df1` : 2 px tenus.
La correction a changé le contour des tuiles révélées : `P1161`.

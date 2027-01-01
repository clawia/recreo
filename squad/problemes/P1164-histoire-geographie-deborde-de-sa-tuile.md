# P1164 - "Histoire-géographie" déborde de sa tuile, neuf titres de jeux sur trois lignes

- Statut : ouvert
- Trouvé par `nadia-prof`, 2027-01-01, sprint 5
- Propriétaire : `lea-dev`, en S5-1

## Symptôme

Avec les grilles de `design-s05-proposition.md`, le mot recouvre la tuile voisine et sort de la page. À 744 px, neuf titres
de jeux prennent trois lignes.

## Preuve

Page jetable sous Chromium, avec `recreo.css` et Andika. L'écran n'est pas codé.

| Fenêtre | Largeur du mot | Tuile à 4 colonnes |
|---|---|---|
| 744 x 1133 | 234 px | 170 px |
| 1024 x 640 | 234 px | 224 px |

À 744 px, au CM1, la page fait 764 px de large. Cartes de jeu à 3 colonnes : 231 px.

## Cause

Les colonnes ont été calculées à la main, et le libellé ne se coupe pas.

## Correction

W1 et W2 de `conformite/design-s05.md` : 2 colonnes sous 900 px, 3 au-delà. À coder en S5-1, avec le cas au contrôle
d'écran (A-7).

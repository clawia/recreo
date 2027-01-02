# P1834 - Un titre de catégorie sur deux lignes touche son cadre à 640 px
- Statut : ouvert
- Trouvé par `nadia-prof`, le 2027-01-02, sprint 10
- Propriétaire : `ines-design`
## Symptôme
Plateau à classer, 640 x 1024 : la deuxième ligne du titre touche le bord bas du cadre. Le titre reste lisible.
## Preuve
Jeux `associer-biens-communs-cp` (« les autres ne peuvent plus ») et `associer-civisme-cm1` (« agit pour soi, sans
gêner »), vus en jouant. `ControleDesItemsTest` passe.
## Cause
Non recherchée.
## Correction
À faire dans le style, pas dans le contenu. Ne bloque aucun verdict.

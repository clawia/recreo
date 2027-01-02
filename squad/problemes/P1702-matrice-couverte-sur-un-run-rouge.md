# P1702 - La matrice déclare 28 lignes couvertes sur un run rouge

- Statut : ouvert
- Trouvé par `sofia-sm`, le 2027-01-02, au sprint 8
- Propriétaire : `camille-po`

## Symptôme

`matrice.md` cite pour les 28 lignes du sprint 8 un run rouge, avec « Résultat à porter ici avant la fusion ». Les tests
d'acceptation sont passés avant la matrice : le critère S8-7 n'est pas vérifié.

## Preuve

Run 53287652258, rouge sur `70d46684`. `e536a460` fusionnée dans `s08-cloture` par `eac6b2c3`, contenu inchangé.
`s08.md`, « Tests d'acceptation », ligne S8-7.

## Cause

La matrice a été écrite pendant le run, et fusionnée à la clôture avant un run vert.

## Correction

Avant le push : porter le lien d'un run vert dans `matrice.md`, ou retirer « couverte ». Puis vérifier S8-7.

`matrice.md` écrit « run à porter » pour les sprints 8 et 9 et ne cite plus le run rouge. Les statuts « couverte »
de ces deux sprints restent sans run vert : porter les liens avant le push, ou retirer « couverte ».

# P1702 - La matrice déclare 28 lignes couvertes sur un run rouge

- Statut : résolu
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

`matrice.md` cite le run [53294094215](https://github.com/clawia/recreo/actions/runs/53294094215), vert sur `0e0b83b9`,
pour le sprint 8, et le run [53298593138](https://github.com/clawia/recreo/actions/runs/53298593138), vert sur
`3430490e`, pour le sprint 9.

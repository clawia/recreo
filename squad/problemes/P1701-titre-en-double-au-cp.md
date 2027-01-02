# P1701 - Deux jeux du CP portent le même titre
- Statut : résolu
- Trouvé par la CI, le 2027-01-02, au sprint 8
- Propriétaire : `sofia-sm`

## Symptôme

Le run [53287652258](https://github.com/clawia/recreo/actions/runs/53287652258) est rouge sur `70d46684`.

## Preuve

`RayonsTest.lesTitresDUneClasseSontDistincts` : « La bonne lettre » (`puzzle-valeur-lettres-cp` et
`bandit-manchot-lettre-du-son-cp`). Les 1847 autres tests de `bootstrap` sont verts.

## Cause

`RayonsTest` ne figurait pas dans les tests ciblés relancés après la réunion des paquets.

## Correction

Titre « Les lettres qui changent de son », choisi par `nadia-prof`. Avant un push qui réunit des paquets, lancer `bootstrap` sans `ControleDesItemsTest`.

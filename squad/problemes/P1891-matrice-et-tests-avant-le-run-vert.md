# P1891 - Matrice et tests d'acceptation du sprint 10 faits avant le run vert

- Statut : résolu
- Trouvé par `sofia-sm`, le 2027-01-02, à la préparation de la clôture du sprint 10
- Propriétaire : `sofia-sm`

## Symptôme

`matrice.md` marque 27 lignes « couverte » avec « run à porter », et les tests d'acceptation laissent K-6 et le Done
technique non vérifiés. Action A3 du sprint 9 manquée, et S10-5 était « à faire après le run vert ».

## Preuve

`90945908` (`[CAM]`, 15 h 13), `42a3866b` et `d82f6941` (`[YAN]`) ; le run 53308362134 sur `20bbf14b` est en cours à
14 h 22 UTC.

## Cause

Les deux lancements sont partis sans attendre le run.

## Correction

À faire : porter le run vert dans `matrice.md` ; s'il est rouge, reprendre les lignes touchées. Action A2 de
`sprints/s10.md`.

Le [run 53308362134](https://github.com/clawia/recreo/actions/runs/53308362134) est vert sur `20bbf14b` et porté dans `matrice.md` et `s10.md` avant le push.

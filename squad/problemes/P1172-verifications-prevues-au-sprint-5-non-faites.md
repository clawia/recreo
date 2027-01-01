# P1172 - Des vérifications prévues au sprint 5 n'ont pas été faites

- Statut : ouvert
- Trouvé par `sofia-sm`, 2027-01-01, à la clôture du sprint 5
- Propriétaire : `sofia-sm`

## Symptôme

Le sprint se clôt avec trois vérifications de son plan ou du backlog sans trace.

## Preuve

| Code | Vérification | Prévue par | Constat |
|---|---|---|---|
| F1 | Relecture des textes des écrans d'accueil, tests d'acceptation de l'accueil par `yanis-qa` | `s05.md`, étape 8 | `relecteur-pedagogique` n'a relu que les titres (`P1163`, `P1170`) ; `yanis-qa` n'a été lancé que sur `P0905` |
| F2 | `camille-po` relève chaque critère qui nomme le CM1 et trouve sa valeur CM2 | `backlog.md`, S5-3 | aucun relevé ; ses deux lancements ne le demandaient pas |
| F3 | `camille-po` ouvre chaque adresse officielle du référentiel CM2 | `backlog.md`, R-1 | aucune trace ; la page du Bulletin officiel répond 403 aux requêtes automatiques |

Les lancements sont lus dans le journal de la session `f36a166e-f8bf-4e06-bb0b-15d524c4e647`.

## Cause

`sofia-sm` n'a pas confronté les lancements aux étapes du plan et aux lignes « Vérification » du backlog.

## Correction

F1 : `relecteur-pedagogique` et `yanis-qa`, au sprint 6. F2 : `camille-po`, avant le premier jeu CM2. F3 :
l'utilisatrice, dans un navigateur.

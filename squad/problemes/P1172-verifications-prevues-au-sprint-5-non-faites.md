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

- F1 : fait. Tests d'acceptation ci-dessous ; relecture des textes dans `conformite/ecran-accueil.md`, section 6.
- F2 : fait. Relevé sous S5-3 dans `programme/backlog.md` ; il a ouvert `P1173`.
- F3 : l'utilisatrice a ouvert les adresses dans son navigateur le 2027-01-01. Elle a relevé l'article 3 de l'arrêté MENE2504620A (JORFTEXT000051468918) :
  CM1 à la rentrée 2025, CM2 à la rentrée 2026. Reste à noter le résultat des autres adresses (R-1).

## F1, tests d'acceptation de l'accueil

Joués par `yanis-qa` le 2027-01-01 sur `b53f0f76` (branche `s05-qa`, run
[53145265616](https://github.com/clawia/recreo/actions/runs/53145265616)). En local : `AccueilTest` 25 tests, `AccueilFictifTest` 3, `RayonsTest` 5, `EcranTest#leControleDetecteUneFaute`
49, 0 échec.

| Critère | Résultat | Test | Vu échouer en retirant le comportement |
|---|---|---|---|
| A-1 | tenu | `AccueilTest.leParcoursPar*` | oui : chaque entrée de l'accueil retirée à son tour, le test du parcours échoue |
| A-2 | tenu | `AccueilTest.chaqueListeServieMontreSesJeuxEtEuxSeuls` (neuf), `RayonsTest` | oui : liste d'une classe élargie aux autres classes. Les tests précédents ne contrôlaient pas le contenu de chaque écran filtré |
| A-3 | tenu | `AccueilTest.toutJeuEstAtteignableParLesDeuxParcours` | non essayé |
| A-4 | tenu | `AccueilFictifTest`, `RayonsTest` | oui : matière vide dans une classe affichée (5 méthodes en échec), classe sans jeu affichée (`uneClasseSansJeuNEstPasAffichee`) |
| A-5 | tenu | `AccueilTest.chaqueEcranDeChoixRamene` | non essayé |
| A-6 | tenu | `RayonsTest.uneMatiereSansBandeauEstRefusee` | non essayé |
| A-7 | tenu | `AccueilTest.aucunEcranDeChoixNEstCoupeNiSuperpose` ; cas fautifs dans `EcranTest` | cas fautifs verts |
| A-8 | verdict présent : `conformite/ecran-accueil.md`, sous réserve, à `be0bd833` | | sans objet |
| A-9 | tenu | `RayonsTest.lesTitresDUneClasseSontDistincts` | non essayé |
| A-10 | tenu | `PartieTest`, `PartieParMecaniqueTest`, `MemoryTest`, `AssocierTest` | oui : les sorties renvoyées vers `/jeux`, 8 méthodes en échec |

Rejeu sur le jar construit depuis `b53f0f76`, Chromium au doigt simulé, serveur arrêté par son PID (34240), aux fenêtres
640x1024 (par classe, CP français), 744x1133 (par matière, maths) et 1024x640 (tous les jeux) : un jeu à choix de 10
questions jusqu'à l'écran de fin puis « Les jeux », une partie arrêtée, et `/partie` sans partie puis « Les jeux ». Les
9 sorties mènent à `/`.

# P0501 - ADR-0006 : hauteur en paysage, clavier à 360 px, états des plateaux

- Statut : résolu
- Trouvé par `ines-design`, le 2026-12-29, sprint s02
- Propriétaire : `theo-archi`

## Symptôme

1. La fenêtre paysage de 640 px de haut est la hauteur d'un écran sans barres. La CI peut être verte avec
   "Valider" hors de la fenêtre sur l'appareil.
2. L'ADR garde la fenêtre clavier de M9l (360 x 360), alors que S2-0 demande "Plus aucun contrôle ne mesure à
   360 px".
3. "Un item a trois états, ou deux" ne décrit ni un plateau ni le memory.
4. Le tableau des règles exécutables cite 4 classes de test. 9 classes portent des tailles 360, 551 ou 744.

## Preuve

1. `ADR-0006`, "Les barres du navigateur" : 1024 x 640 n'en laisse aucune au Galaxy Tab S9. La hauteur réelle
   n'est mesurée sur aucun appareil.
2. `ADR-0006`, "Le clavier de l'appareil" ; `backlog.md`, S2-0 ; `SaisieTest` et `PartieParMecaniqueTest`
   ouvrent 360 x 360.
3. `ADR-0006`, "Décision" ; `criteres-prealables.md`, E8 et M3.
4. `git grep -lE "360|744|551" 3facd388 -- bootstrap/src/test/java` : `AccueilTest`, `ChoixTest`,
   `ControleDesItemsTest`, `DesignationTest`, `EcranTest`, `GestesTest`, `PartieParMecaniqueTest`, `PartieTest`,
   `SaisieTest`.

## Cause

L'ADR a été écrit avant les plateaux, à partir de tailles d'écran.

## Correction

`ADR-0007` remplace `ADR-0006`, avec les réponses de `nadia-prof` :

1. La fenêtre reste 1024 x 640, et ce qui doit être visible sans défiler finit à 551 px au plus (F1, B1).
2. La fenêtre du clavier est 1024 x 360 (F2).
3. Les états sont ceux de R13.
4. S2-0 change les 9 classes.

551 et 360 px ne sont mesurés sur aucun appareil : `nadia-prof` garde cette réserve ouverte dans
`criteres-prealables.md`. Le code reste à écrire dans S2-0.

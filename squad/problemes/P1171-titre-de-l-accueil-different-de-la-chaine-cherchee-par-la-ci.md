# P1171 - Le titre de l'accueil n'est pas la chaîne que la CI cherche

- Statut : résolu
- Trouvé par la CI, 2027-01-01, sprint 5 (run 53128730380, `e05f6f21`, branche `s05-accueil-ecrans`)
- Propriétaire : `lea-dev`

## Symptôme

L'étape « Demarrer le fat jar » sort au code 1.

## Preuve

La commande du run est `curl ... http://localhost:8080/ | grep '<h1>recreo</h1>'`. L'application a démarré.

## Cause

Le `<h1>` de `accueil.html` portait un attribut `class`. La contrainte était écrite dans `sprints/s05.md`
(« Contraintes de l'accueil »), et aucun test local ne la vérifiait.

## Correction

`caf29b2d` : l'attribut est retiré, le centrage passe par la CSS, `AccueilTest` vérifie la chaîne exacte. Run
53133155151 (`d66adcd6`) vert, avant la fusion.

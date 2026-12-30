# P0770 - Le plateau à associer remonte à la dernière pose, en paysage

- Statut : ouvert
- Trouvé par `lea-dev`, le 2026-12-30, au sprint 3 (S3-1)
- Propriétaire : à désigner par `sofia-sm`

## Symptôme

En 1024 x 640, quand le dernier élément est posé, les cibles des jeux à associer remontent. Cela va contre
« Choisir ou poser un élément ne déplace rien d'autre » (G8, écrit pour M4 et M5).

## Preuve

Sur le premier plateau de 15 jeux à associer servis, le haut de `.cibles` passe de 146 px à une valeur entre 124
et 134 px quand le texte de `.restants` est vidé, ce que fait `compter` à la dernière pose. Mesure par un test
Playwright jetable, sur `/controle/<jeu>/0/AVANT` à 1024 x 640.

## Cause

`.restants` n'a pas de hauteur minimale. Vide, elle rétrécit la première ligne de la grille, partagée par la
consigne et « Valider ».

## Correction

Aucune : hors de S3-1. Le glisser-déposer a `.suite .restants { min-height: 1.1em; }` dans `recreo.css`, et le
contrôle `lesPlacesDUneSuiteOntLaMemeTailleEtLePlateauVideTient` refuse ce déplacement pour une suite.

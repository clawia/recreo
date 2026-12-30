# P0415 - "La femme au luth" est trop sombre pour reconnaître une femme

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : `camille-po`

## Symptôme

Item 8 de `cp-decrire-une-oeuvre` : l'enfant choisit entre "une femme", "un homme" et "un enfant". À 360 px, la figure
est petite dans une image très sombre, et rien de net ne départage les trois.

## Preuve

Partie jouée à 360 px, image de 174 x 200 px. Fichier servi : 307 x 352 px.

## Cause

Le tableau est sombre et la figure y est petite. L'écran n'y ajoute rien.

## Correction

À décider : une question sur un élément visible, par exemple l'instrument, ou une autre œuvre. Un texte neuf revient à
la relecture (R2). Réserve sur cet item seul. Dans `cp-rapprocher-deux-oeuvres`, la même image convient : la question
porte sur la lumière.

Réserve non bloquante : pas de correction au sprint 1.

Sprint 3 : aucun texte changé, `nadia-prof` n'en a pas donné. Proposition de `marc-dev`, à juger : énoncé "Que tient la
personne ?", réponse "un instrument", distracteurs "un balai" et "un parapluie", indice "Regarde le long manche, devant le
mur clair." Le manche se détache sur le mur dans le fichier servi (307 x 352 px).

# P1211 - L'exemplaire du programme de mathématiques du cycle 2 n'est pas authentifié

- Statut : ouvert
- Trouvé par `nadia-prof`, 2027-01-01, sprint 6 (S6-2)
- Propriétaire : `camille-po`

## Symptôme

Le référentiel de mathématiques du CP suit un PDF dont rien n'établit qu'il est le texte publié au Bulletin officiel.

## Preuve

- L'adresse et l'empreinte sont dans l'en-tête de `programme/mathematiques/competences-cp.md`. Le fichier est hébergé hors
  d'un site académique et n'imprime pas le NOR.
- Sa date de création est le 2024-10-09 (`/CreationDate` du PDF). L'arrêté est du 22 octobre 2024, sa publication au
  Bulletin officiel du 31 octobre.
- Le programme de français du même arrêté, publié par l'académie de Nantes, porte la même date de création. Cela rend une
  différence peu probable, sans l'exclure.
- education.gouv.fr refuse les requêtes automatiques. Les pages de mathématiques de l'académie de Nantes consultées le
  2027-01-01 ne proposent pas ce texte.

## Cause

Aucune copie officielle n'a pu être téléchargée par un agent.

## Correction

À faire : télécharger à la main l'annexe de mathématiques du cycle 2 depuis le Bulletin officiel n° 41 du 31 octobre 2024,
puis comparer les pages du CP. Lève la réserve RMA-R1 de `conformite/referentiels-s06-maths.md`.

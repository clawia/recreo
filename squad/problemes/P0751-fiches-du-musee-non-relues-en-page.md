# P0751 - Licence des six images vérifiée sur l'API du musée, pas sur la page de la fiche

- Statut : résolu
- Trouvé par `marc-dev`, le 2026-12-30, sprint s03
- Propriétaire : `marc-dev`

## Symptôme

Les pages `https://www.metmuseum.org/art/collection/search/<identifiant>` répondent 429 à une requête sans navigateur.

## Preuve

`curl` sur 251100, 467420 et 544442 : codes 429. L'API Open Access du même musée
(`collectionapi.metmuseum.org/public/collection/v1/objects/<identifiant>`) répond pour les six objets du registre
`oeuvre-01` à `oeuvre-06` : `isPublicDomain: true`, numéro d'inventaire, `objectURL` égal à `urlDeLaSource`.

## Cause

Limitation du site. Je ne l'ai pas contournée.

## Correction

Ouvrir les six adresses du registre dans un navigateur et constater la mention "Public Domain".

Fait par l'utilisatrice le 2027-01-01 : la mention figure sur les six fiches.

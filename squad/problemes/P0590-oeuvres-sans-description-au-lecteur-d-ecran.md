# P0590 - Deux jeux d'œuvres servis sans description au lecteur d'écran

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s02
- Propriétaire : `marc-dev`

## Symptôme

Le texte alternatif des œuvres ne dit rien de l'image : un enfant qui utilise un lecteur d'écran ne peut pas répondre.

## Preuve

"Une reproduction d'œuvre à regarder attentivement avant de répondre." est écrit dans `cp-decrire-une-oeuvre.yaml` et
`cp-rapprocher-deux-oeuvres.yaml` (`grep -n "Une reproduction"`, 14 lignes). Les deux paquets sont servis. Le même texte
est refusé pour le paquet neuf `cm1-hda-decrire-associer`.

## Cause

Choix de `round-two`, écrit en tête des deux YAML : une image qui nomme son sujet dans le texte alternatif donne la réponse. Ce
choix écarte la réponse, mais aussi toute description.

## Correction

Les textes de `nadia-prof` du 2026-12-30 sont appliqués aux items 1 à 7 de `cp-decrire-une-oeuvre` et inscrits dans
« Textes corrigés avant de servir » de `criteres-prealables.md`. L'item 8 reste (`P0415`).

`cp-rapprocher-deux-oeuvres` est inchangé, limite acceptée par `nadia-prof` : l'enfant compare la trace du pinceau, le
dessin de l'eau ou la lumière. Dire ces traits donne la réponse, ce jeu ne se joue pas sans voir les images.

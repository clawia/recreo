# P0590 - Deux jeux d'œuvres servis sans description au lecteur d'écran

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s02
- Propriétaire : à désigner par `sofia-sm`

## Symptôme

Le texte alternatif des œuvres ne dit rien de l'image : un enfant qui utilise un lecteur d'écran ne peut pas répondre.

## Preuve

"Une reproduction d'œuvre à regarder attentivement avant de répondre." est écrit dans `cp-decrire-une-oeuvre.yaml` et
`cp-rapprocher-deux-oeuvres.yaml` (`grep -n "Une reproduction"`, 14 lignes). Les deux paquets sont servis. Le même texte
est refusé pour le paquet neuf `cm1-hda-decrire-associer`.

## Cause

Inconnue. Les fiches de ces deux paquets sur `round-two` n'ont pas été relues pour ce constat.

## Correction

Aucune pour l'instant. Leur verdict sur le texte est repris (R1) et reste acquis. Une description peut donner la réponse
dans ces deux jeux à choix : la question est à juger item par item, avant toute réécriture.

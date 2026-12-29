# P0590 - Deux jeux d'œuvres servis sans description au lecteur d'écran

- Statut : ouvert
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

**Arbitré par `nadia-prof`, le 2026-12-30, item par item, en regardant les œuvres.** Réserve non bloquante : le verdict sur le
texte reste acquis (R1) et les deux jeux restent servis.

**`cp-decrire-une-oeuvre` : à corriger.** Une description peut aider sans nommer la réponse, comme le fait déjà l'indice.
Textes acceptés d'avance, mot pour mot, pour `illustrationTexteAlternatif` :

| Item | Œuvre | Texte accepté |
|---|---|---|
| 1 | hippopotame | "Un hippopotame debout sur ses quatre pattes. On voit son ombre sous lui." |
| 2 | moissonneurs | "Des gens coupent de hautes tiges. D'autres mangent, assis sous un arbre." |
| 3 | chambre | "Une pièce avec un lit, deux chaises et une petite table." |
| 4 | quatre saisons | "Un visage à l'écorce épaisse, avec des branches coupées. Des fruits sont posés sur la tête." |
| 5 | grande vague | "De l'eau se dresse très haut au-dessus de barques. Au loin, une montagne." |
| 6 | marché aux chevaux | "De grands animaux à longue crinière avancent ensemble. Des hommes les mènent." |
| 7 | rue sous la pluie | "Des gens marchent sur des pavés, sous des parapluies, entre de hauts immeubles." |
| 8 | femme au luth | inchangé : la question elle-même est à revoir (`P0415`) |

`marc-dev` les applique. `comparer-contenu.py` les refusera tant qu'ils ne sont pas dans le tableau « Textes corrigés avant
de servir » de `criteres-prealables.md` : j'y ajoute les sept lignes dans le même lot que le YAML.

**`cp-rapprocher-deux-oeuvres` : inchangé, limite acceptée.** L'enfant compare la trace du pinceau, le dessin de l'eau ou la
lumière. Dire ces traits dans le texte donne la réponse, dire autre chose n'aide pas. Ce jeu ne se joue pas sans voir les
images.

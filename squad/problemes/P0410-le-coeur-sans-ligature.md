# P0410 - "le coeur" écrit sans ligature dans `cm1-sciences-nutrition`

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : `marc-dev` pour la correction, `relecteur-pedagogique` pour la relecture (R2)

## Symptôme

La question dit "Le cœur sert surtout à..." et les propositions du même jeu disent "le coeur".

## Preuve

Partie jouée à 360 et 744 px. Dans le YAML, "le coeur" est la bonne réponse des items 3 et 6, et un distracteur des
items 1, 2, 4 et 5 (rang à partir de 1). Aucun autre texte servi n'a "oe" pour "œ".

## Cause

Le texte est repris de round-two mot pour mot (R1).

## Correction

**Tranché par `nadia-prof` : C6 l'emporte.** C6 refuse "coeur" en toutes lettres. R1 garde un verdict sur un texte
inchangé, il n'oblige pas à garder une faute, et R2 prévoit la correction d'orthographe.

Texte accepté, mot pour mot : "le cœur", aux six places ci-dessus. Rien d'autre ne change. Le même commit ajoute ces
six lignes au tableau "Textes corrigés avant de servir (R6)" de `criteres-prealables.md`, avec la réserve `P0410` :
`comparer-contenu.py` y lit les écarts admis, donc le tableau et le YAML changent ensemble.

Fait par `marc-dev` : les six places portent "le cœur" et le tableau R6 les admet, en trois lignes (items groupés
par texte). `comparer-contenu.py` : 0 écart. Relecture de `relecteur-pedagogique` (R2) : favorable. Verdict de
`nadia-prof` sur le paquet : VALIDE (`ecran-choix.md`).

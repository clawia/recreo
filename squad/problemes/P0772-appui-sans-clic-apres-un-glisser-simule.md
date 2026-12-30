# P0772 - Un appui sans clic après un glisser simulé au doigt

- Statut : résolu
- Trouvé par `lea-dev`, le 2026-12-30, au sprint 3 (S3-1)
- Propriétaire : `lea-dev`

## Symptôme

`GlisserDeposerTest.auDoigtOnGlisseOuOnAppuieDeuxFois` passe ou échoue d'un run à l'autre : l'appui qui suit le
glisser ne pose rien.

## Preuve

Journal des événements sur 8 répétitions : sur les essais fautifs, `pointerdown` et `pointerup` arrivent sur la
tuile touchée, sans `click`. Avec 200 ms d'arrêt avant le lever du doigt, 8 réussites sur 8.

## Cause

Hypothèse, confirmée seulement par l'effet de la pause : les points envoyés sans délai font un lancer pour
Chromium, et l'appui suivant l'arrête.

## Correction

Le test arrête le doigt avant de le lever. Le comportement après un geste vif sur une vraie tablette n'est pas
vérifié.

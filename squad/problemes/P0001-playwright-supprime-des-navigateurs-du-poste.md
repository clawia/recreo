# P0001 - Playwright supprime des navigateurs du cache du poste

- Statut : résolu
- Trouvé par `theo-archi`, le 2026-12-27, dans le sprint 0
- Propriétaire : `theo-archi`

## Symptôme

Le premier `mvn verify` a supprimé `webkit-2388` du cache de navigateurs `ms-playwright`, partagé par
tous les outils Playwright du poste.

## Preuve

Fichier `.dumpstream` de Surefire : `Removing unused browser at ...webkit-2388`, puis téléchargement de
Chromium 1260, Firefox 1589 et WebKit 2413. Les autres versions déjà présentes sont restées.

## Cause

`Playwright.create()` installe ses navigateurs, puis supprime du cache ceux qu'aucune installation
enregistrée ne réclame. Le pilote Java s'enregistre depuis un dossier temporaire, donc ses propres
navigateurs peuvent aussi être supprimés par un autre outil.

## Correction

`PLAYWRIGHT_SKIP_BROWSER_GC=1` dans la configuration Surefire de `bootstrap/pom.xml`. La variable est
lue par `coreBundle.js` du pilote 1.66.1, juste avant ce nettoyage. `webkit-2388` n'a pas été réinstallé.

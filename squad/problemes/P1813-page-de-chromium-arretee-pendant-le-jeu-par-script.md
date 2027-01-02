# P1813 - Une page de Chromium s'arrête pendant le jeu par script
- Statut : ouvert
- Trouvé par `nadia-prof`, le 2027-01-02, au sprint 10 (S10-1)
- Propriétaire : `yanis-qa`

## Symptôme

« Page crashed » dans Playwright, après une longue suite de parties dans la même page.

## Preuve

Script jetable, même page gardée, `controle-ecran.js` et captures à chaque état. Arrêt entre 695 et 774 écrans sur les trois jeux à
classer, jusqu'à 9 navigateurs en parallèle, et une fois à 306 écrans sur `cm1-ordre-grandeur-choix` à 640 x 1024, avec 3 navigateurs.
Rejoué seul : 254 écrans, aucun arrêt. Plans de 12 parties : 9 passages, aucun arrêt.

## Cause

Inconnue : le script, la machine ou la page. La mémoire de la page n'a pas été mesurée.

## Correction

Aucune. À mesurer si l'arrêt revient dans la CI.

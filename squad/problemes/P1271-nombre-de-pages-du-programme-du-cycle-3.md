# P1271 - Le programme du cycle 3 a 98 pages, les référentiels du CM2 en annoncent 99

- **Statut** : ouvert
- **Trouvé par** : `nadia-prof`, le 2027-01-01, sprint 6 (S6-8)
- **Propriétaire** : `camille-po`

## Symptôme

Six mentions sous `squad/` disent « 99 pages » pour le PDF de SHA-256 `c6d88055...`. Les pages citées par ligne ne sont pas
en cause.

## Preuve

- `grep -rhoE "[0-9]+ pages, SHA-256 .c6d8" squad` : 6 fois « 99 pages ».
- Le PDF, téléchargé de nouveau à l'adresse officielle, a la même empreinte. Il contient 98 objets page et `/Count 98`, et
  `pdftotext` en sort 98 pages.

## Cause

Probable : `pdftotext` finit chaque page par un saut de page, et un découpage sur ce caractère compte un élément vide de plus.

## Correction

À faire hors du sprint 6, dont le périmètre exclut le CM2 : écrire 98. Les référentiels du CM1 du lot arts disent 98.

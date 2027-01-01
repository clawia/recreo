# P1316 - Les en-têtes d'EPS disent l'adresse officielle non ouverte, elle répond

- Statut : ouvert
- Trouvé par `camille-po`, 2027-01-01, sprint 6 (R-1)
- Propriétaire : `nadia-prof`

## Symptôme

`education-physique-et-sportive/competences-cp.md` et `competences-cm1.md` citent la copie d'Amiens comme exemplaire
lu et disent : adresse officielle non ouverte, copie non comparée au fichier du ministère.

## Preuve

Le 2027-01-01, les deux adresses `education.gouv.fr/sites/default/files/document/annexe-...` répondent 200, avec les
empreintes écrites pour les copies (`fca84610...` au cycle 2, `5231ddd3...` au cycle 3).

## Cause

Inconnue.

## Correction

Dans les deux en-têtes : l'exemplaire est le PDF de l'adresse officielle ; retirer la réserve.

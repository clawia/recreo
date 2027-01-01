# P1316 - Les en-têtes d'EPS disent l'adresse officielle non ouverte, elle répond

- Statut : résolu
- Trouvé par `camille-po`, 2027-01-01, sprint 6 (R-1)
- Propriétaire : `nadia-prof`

## Symptôme

`education-physique-et-sportive/competences-cp.md` et `competences-cm1.md` citent la copie d'Amiens comme exemplaire
lu et disent : adresse officielle non ouverte, copie non comparée au fichier du ministère.

## Preuve

Le 2027-01-01, les deux adresses `education.gouv.fr/sites/default/files/document/annexe-...` répondent 200, avec les
empreintes écrites pour les copies (`fca84610...` au cycle 2, `5231ddd3...` au cycle 3).

## Cause

Les annexes ont été lues dans la copie d'Amiens sans ouvrir l'adresse officielle, et l'en-tête le disait.

## Correction

Par `nadia-prof`, 2027-01-01. Nouveau téléchargement des deux adresses officielles : HTTP 200, mêmes empreintes que les
copies. Aucune ligne ni page ne change.

- `competences-cp.md` et `competences-cm1.md` : l'exemplaire est le PDF officiel, la copie est citée pour son empreinte.
- `referentiels-s06-eps.md` : réserve `EPS-S06-R1` levée, verdict VALIDE. Mention retirée de `matrice.md`.
- `ecarts/education-physique-et-sportive.md` : la phrase « aucune seconde copie » est corrigée.

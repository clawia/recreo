# P1820 - Les pages du programme citées par S10-2 n'ont pas été relues

- Statut : ouvert
- Trouvé par, le, dans quel sprint : `lea-dev`, 2027-01-02, sprint 10
- Propriétaire : `nadia-prof`

## Symptôme

Les YAML de S10-2 citent des pages des programmes (K-11). `lea-dev` n'en a lu aucune.

## Preuve

Lecture des PDF : `pdftoppm is not installed`, puis `ModuleNotFoundError: No module named 'pypdf'`. Les PDF de sciences
et d'histoire-géographie ont l'empreinte SHA-256 du référentiel ; le PDF d'EMC n'a pas été téléchargé.

## Cause

Aucun outil de lecture de PDF au poste.

## Correction

Les numéros de page viennent des référentiels et de la section 18 des critères. À vérifier au verdict, en premier pour
`cp-qlm-proteger-nature-classer`, `cp-qlm-lieux-relier`, `cp-qlm-rythme-journee-classer` et
`cp-emc-droits-devoirs-classer`, qui n'ont pas d'autre source. Les articles de Wikipédia cités ailleurs ont été lus par
extraits d'une phrase : ils ne prouvent pas chaque explication.

# P1820 - Les pages du programme citées par S10-2 n'ont pas été relues

- Statut : résolu
- Trouvé par, le, dans quel sprint : `lea-dev`, 2027-01-02, sprint 10
- Propriétaire : `nadia-prof`

## Symptôme

Les YAML de S10-2 citent des pages des programmes (K-11). `lea-dev` n'en a lu aucune.

## Preuve

Lecture des PDF : `pdftoppm is not installed`, puis `ModuleNotFoundError: No module named 'pypdf'`. Les PDF de sciences
et d'histoire-géographie ont l'empreinte SHA-256 du référentiel ; le PDF d'EMC n'a pas été téléchargé.

## Cause

L'outil de lecture de Claude demande `pdftoppm`, absent. `pdftotext` est au poste, dans Git Bash (`/ucrt64/bin/pdftotext`).

## Correction

Pages lues par `nadia-prof` avec `pdftotext`, le 2027-01-02 : sciences du cycle 2, p. 5, 6, 8 et 9 (copie de Vive les SVT, même
pagination, l'officiel étant en images), histoire-géographie, p. 3 et 6, EMC, p. 7. Empreintes SHA-256 identiques à celles des
référentiels. Les sept pages citées sont exactes. Un commentaire de `cp-qlm-proteger-nature-classer` citait les êtres vivants, la page
dit l'énergie : corrigé.

Les paquets qui n'avaient pas d'autre source étaient
`cp-qlm-proteger-nature-classer`, `cp-qlm-lieux-relier`, `cp-qlm-rythme-journee-classer` et
`cp-emc-droits-devoirs-classer`. Les articles de Wikipédia cités ailleurs ont été lus par `lea-dev` par extraits d'une phrase.
`nadia-prof` n'a relu que ceux des êtres vivants ajoutés et de la carpe.

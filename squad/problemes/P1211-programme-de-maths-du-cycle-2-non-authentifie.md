# P1211 - L'exemplaire du programme de mathématiques du cycle 2 n'est pas authentifié

- Statut : résolu
- Trouvé par `nadia-prof`, 2027-01-01, sprint 6 (S6-2)
- Propriétaire : `camille-po`

## Symptôme

Le référentiel de mathématiques du CP suit un PDF dont rien n'établit qu'il est le texte publié au Bulletin officiel.

## Preuve

- Exemplaire lu : [copie de l'espace Mathématiques 79](https://digipad.s3.sbg.io.cloud.ovh.net/1233648/programme-c2-2025_pb2542cyln.pdf).
  Il est hébergé hors d'un site académique et n'imprime pas le NOR.
- Sa date de création est le 2024-10-09 (`/CreationDate` du PDF). L'arrêté est du 22 octobre 2024, sa publication au
  Bulletin officiel du 31 octobre.
- Le programme de français du même arrêté, publié par l'académie de Nantes, porte la même date de création. Cela rend une
  différence peu probable, sans l'exclure.
- education.gouv.fr refuse les requêtes automatiques. Les pages de mathématiques de l'académie de Nantes consultées le
  2027-01-01 ne proposent pas ce texte.

## Cause

Aucune copie officielle n'a pu être téléchargée par un agent.

## Correction

L'utilisatrice a téléchargé les deux PDF depuis education.gouv.fr. Comparés par `nadia-prof`, 2027-01-01. Adresses et
empreintes dans l'en-tête de `programme/mathematiques/competences-cp.md`.

- **Provenance** : l'adresse d'origine enregistrée par Windows avec chaque fichier (`Zone.Identifier`) est sur
  `www.education.gouv.fr`.
- **Annexe 4** : même empreinte SHA-256 que l'exemplaire qui a servi au référentiel.
- **Bulletin officiel n° 41** : l'arrêté et le NOR MENE2415135A sont p. 44, l'annexe 4 est p. 95 à 132. Le texte extrait
  par `pdftotext` de ses 38 pages est identique à celui de l'annexe, dans trois modes d'extraction. Les images n'ont pas
  été comparées.
- **Objectifs du CP** : les 68 de la fiche sont retrouvés dans les deux PDF, aux pages citées. Le n° 36 est coupé entre
  les p. 25 et 26 : il a été vérifié à la lecture.

Aucune ligne, aucune page et aucun intitulé ne change. La réserve RMA-R1 de `conformite/referentiels-s06-maths.md` est
levée.

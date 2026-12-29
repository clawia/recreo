# P0423 - Saisie : le trait qui barre une réponse refusée gêne sa lecture

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : `marc-dev`

## Symptôme

Le trait passe au milieu des lettres minuscules, sur la barre du "e". L'enfant relit ces réponses pour corriger
la suivante.

## Preuve

Dictée jouée à 360 px avec "lene" et "vélau" : je lis les deux mots. Je n'ai pas d'essai avec un enfant de CP.

## Cause

`saisie.html` écrit la réponse refusée dans un élément `<s>`, en plus de la croix.

## Correction

La réponse refusée est écrite dans un `<span>` : plus de trait, la croix reste. Test : `SaisieTest`, aucune
décoration de texte sur la réponse refusée. Les deux couples de saisie sont rejoués et acceptés : `ecran-saisie.md`.

La page d'essai `essai/ecran.html` recopie la liste des refus : restée en `<s>`, sans style, elle a fait échouer
`EcranTest.rienNEstCoupeNiSuperpose` au premier `mvn verify`. Elle porte aussi le `<span>`.

# P0423 - Saisie : le trait qui barre une réponse refusée gêne sa lecture

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : `ines-design`

## Symptôme

Le trait passe au milieu des lettres minuscules, sur la barre du "e". L'enfant relit ces réponses pour corriger
la suivante.

## Preuve

Dictée jouée à 360 px avec "lene" et "vélau" : je lis les deux mots. Je n'ai pas d'essai avec un enfant de CP.

## Cause

`saisie.html` écrit la réponse refusée dans un élément `<s>`, en plus de la croix.

## Correction

À faire : retirer le trait. La croix suffit comme marque de forme (M9e, D7).

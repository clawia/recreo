# P0305 - Le contrôle d'écran refuse le champ de saisie qui porte une réponse

- Statut : ouvert
- Trouvé par `lea-dev`, le 2026-12-28, sprint s01
- Propriétaire : `theo-archi`

## Symptôme

`contenu masque : input.champ` sur les 23 items de saisie, dans l'état avec indice, aux deux fenêtres.

## Preuve

`mvn -B verify` de S1-6 : 46 défauts dans `ControleDesItemsTest`, avec une réponse refusée de 20 lettres
larges restée dans le champ (M9e, M9k).

## Cause

Deux causes. La zone des glyphes d'Andika dépasse l'interligne de 1,35 (comme P0301). Un champ d'une ligne
fait défiler un texte plus large que lui.

## Correction

`.champ` passe à `line-height: normal`. `controle-ecran.js` admet le seul défilement horizontal de
`input[data-saisie]` ; la réponse se lit en entier dans la liste des refus. Un autre champ trop étroit reste
signalé (`EcranTest`). Cette exception n'est pas écrite dans `ADR-0002` : à `theo-archi` de l'y porter ou de
la refuser.

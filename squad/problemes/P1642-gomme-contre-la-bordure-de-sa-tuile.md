# P1642 - « gomme » touche la bordure de sa tuile au rangement

- Statut : résolu
- Trouvé par, le, dans quel sprint : `nadia-prof`, 2027-01-02, sprint 8
- Propriétaire : `lea-dev`

## Symptôme

Dans `cp-alphabet-ranger`, plateau 4, « gomme » va d'une bordure à l'autre de sa tuile, aux trois fenêtres d'`ADR-0009`.

## Preuve

Joué à `6a96fb05`. Tuile de 96 px, bordures de 3 px, donc 90 px à l'intérieur ; texte de 92 px à 28 px.
Les autres mots du paquet laissent 10 px au moins.

## Cause

Le mot est plus large que l'intérieur de la tuile. `controle-ecran.js` exige 2 px d'écart au puzzle seulement (`.suite--mot`, `P0893`).

## Correction

Faite : « gant » à la place de « gomme » (ALP-R1, `cp-alphabet-ranger.md`), rejouée à `ee1589cc`. Étendre le contrôle au rangement n'est pas exigé pour lever la
réserve : à router par `sofia-sm`.

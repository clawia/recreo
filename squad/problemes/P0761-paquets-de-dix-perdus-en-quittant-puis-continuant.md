# P0761 - « Quitter » puis « Continuer à jouer » efface les paquets de dix

- Statut : ouvert
- Trouvé par `theo-archi` (point ouvert d'`ADR-0012`), le 2026-12-30, sprint s03 ; écrit par `nadia-prof`
- Propriétaire : `theo-archi` pour la décision, puis `lea-dev` ; routage par `sofia-sm`, avant S3-6

## Symptôme

L'enfant qui appuie sur « Quitter » par erreur, puis sur « Continuer à jouer », perd jusqu'à 79 marques.

## Preuve

`ADR-0012`, « Point ouvert ». Dans `jeu/page.html`, « Continuer à jouer » est un lien vers `/partie` : la page est rendue
de nouveau. Lecture seulement : l'écran du dénombrement n'est pas codé.

## Cause

Les paquets faits depuis la dernière réponse ne vivent que dans la page. `ADR-0012` reprend la règle d'`ADR-0008`, où un
plateau a peu de placements à refaire.

## Correction

Tranché par `nadia-prof` (M11m de `criteres-prealables.md`) : recharger la page peut tout effacer ; « Continuer à jouer »
rend les paquets déjà formés, les marques d'objets seuls peuvent être perdues. Reste à faire : `theo-archi` choisit le
moyen dans une nouvelle décision, car `ADR-0012` accepte la perte par défaut ; `DenombrerTest` vérifie M11m.

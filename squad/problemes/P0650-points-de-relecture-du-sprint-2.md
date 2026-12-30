# P0650 - Relecture du sprint 2 : points qui ne relèvent pas du relecteur

- Statut : ouvert
- Trouvé par `relecteur-pedagogique`, le 2026-12-30, sprint s02
- Propriétaire : `sofia-sm`, pour le routage

## Symptôme

1. `ecran-choix.md`, « Rejeu du sprint 2 », D6 : « 501 px sur 1024, 172 sur 1133 et 172 sur 551 ». Un bas de propositions
   à 172 px est douteux sous un en-tête, une consigne et une question (`nadia-prof`).
2. Les réserves exigées avant de servir sont appliquées dans les paquets à associer relus, mais leurs fiches de
   `conformite/` et `paquets.md` ne disent pas qu'elles sont levées (`nadia-prof`).
3. `s02.md`, « Problèmes en cours » et « État à l'étape 6 » : des statuts contredisent les fichiers (`P0560`, `P0580`,
   `P0581`, `P0590`, `P0592`), et `P0622` et `P0642` à `P0644` manquent (`sofia-sm`).
4. Texte lu par l'enfant, non modifié (`nadia-prof`) :
   - `cp-nature-mot-associer`, plateau 4 : « Il « dort » bien fort. » est une tournure peu courante.
   - `cm1-mesures-associer` : « 5000 m », « 30000 g » et « 30000 kg » sont écrits sans espace entre les milliers.
   - `memory-pluriel-cp` : espace ordinaire avant « : » (`P0644`).

## Preuve

Lecture de `git diff fc1ee7d3..HEAD` et des YAML à `a1d4ea83`.

## Cause

Je ne sais pas.

## Correction

À faire par les propriétaires cités.

# P0650 - Relecture du sprint 2 : points qui ne relèvent pas du relecteur

- Statut : résolu
- Trouvé par `relecteur-pedagogique`, le 2026-12-30, sprint s02
- Propriétaire : `marc-dev`, routage par `sofia-sm`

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

1. Fait par `nadia-prof` le 2026-12-30 : D6 est tenu. 172 px est une mesure exacte, donnée à tort comme la plus basse.
   Mesures corrigées dans `ecran-choix.md`.
2. Fait par `nadia-prof` le 2026-12-30 : `NMA-R1`, `MOA-R1`, `VIA-R1`, `VIA-R2`, `ETA-R1`, `MEA-R1` et `MEA-R2` relues (R8) et
   levées, les cinq paquets passent à VALIDE dans leurs fiches et dans `paquets.md`. De même pour `FOA-R1`, `FRX-R1`,
   `SYN-A1` et `SYA-R1`, non exigées, et leurs quatre paquets. Retirées de `backlog.md` par `camille-po`.
3. Fait par `sofia-sm` le 2026-12-30 : les deux tableaux de statuts de `s02.md` sont remplacés par la review.
4. Routé au sprint 3 : `marc-dev` corrige les milliers de `cm1-mesures-associer`, `nadia-prof` dit si la phrase de
   `cp-nature-mot-associer` change et juge le texte corrigé (R8). L'espace de `memory-pluriel-cp` suit `P0644`.
   Milliers écrits avec une espace insécable par `marc-dev` le 2026-12-30. Jugé par `nadia-prof`
   le même jour : milliers acceptés (R8). La phrase devient "Le bébé « dort » dans son lit.", à appliquer par
   `marc-dev` (`conformite/cp-nature-mot-associer.md`). Appliqué le même jour.

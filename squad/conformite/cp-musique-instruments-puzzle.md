# Texte : cp-musique-instruments-puzzle

- **Juge** : `nadia-prof`, 2026-12-30, sprint s03
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-musique-instruments-puzzle.yaml`, `1345b5e8`
- **Source** : `cp-musique-instruments`. Contenu neuf (R9), relu plateau par plateau. Écran non jugé (R12)
- **Critères** : `criteres-prealables.md` (sections 3, 5 (M4) et 9)
- **Verdict** : **VALIDE SOUS RESERVE**, à lever avant de servir le paquet
- **Couverture** : `MUS-CP-05`, déjà couverte. Exercice de plus sur le nom et la famille. La
  reconnaissance à l'oreille reste non couverte.

## Refus corrigé

Relu sur `1345b5e8`, comparé à `d3c8db7b` : textes identiques aux textes acceptés d'avance, aux espaces insécables près.

- **C2** : une devinette précède chaque mot et donne la famille. L'enfant nomme l'instrument, puis l'écrit.
- **C1, M4g**, plateau 3 : la tuile en trop est "ou". Elle ne forme aucun mot juste.
- **M4a**, plateaux 4 et 5 : "our" et "tr" ne sont plus des tuiles.

Titre, consigne et consigne de l'adulte proposés : acceptés. Explications : acceptées.

## Réserve

- **MUP-R1** (C5, ton), plateau 5 : la tuile "pet" se lit seule à l'écran, comme "cul" dans `cm1-geographie-puzzle`. Elle
  vient de mon texte accepté d'avance, pas de la copie. Texte accepté, à recopier mot pour mot :
  tuiles `["trom", "p", "e", "tte"]`, en trop `["tron"]`. Énoncé, indice et explication inchangés.

## `P0840` : la voix de l'adulte est acceptée

`MUS-2` interdit à l'adulte de chanter, de fredonner ou de frapper un rythme, et admet la lecture d'un texte. Dire le nom
d'un instrument est permis, sans image au registre. La clause plus stricte de l'en-tête de `cp-musique-instruments` ne
vaut que pour ce paquet. La voix ne suffit pas à C2 : une devinette la précède.

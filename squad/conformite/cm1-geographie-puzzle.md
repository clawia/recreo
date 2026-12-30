# Texte : cm1-geographie-puzzle

- **Juge** : `nadia-prof`, 2026-12-30, sprint s03
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-geographie-puzzle.yaml`, `d3c8db7b`
- **Source** : `cm1-histoire-geographie-nommer-en-geographie`. Contenu neuf (R9), relu plateau par plateau. Écran non jugé
  (R12)
- **Critères** : `criteres-prealables.md` (sections 3, 5 (M4) et 9)
- **Verdict** : **REFUSE** (C1, C2, C5)
- **Couverture** : `HG-CM1-11` à `HG-CM1-13`, déjà couvertes. Une fois corrigé : exercice de plus sur le vocabulaire.

## Motifs

- **C1**, plateau 2 : "l'activité qui fait travailler le plus de monde depuis longtemps" dit que c'est encore vrai.
  En France, l'agriculture comptait 7,1 % de l'emploi en 1982 (Wikipédia, "Agriculture en France", lu le 2026-12-30). Sa
  part dans le seul espace rural n'a pas été trouvée. La source disait "traditionnellement". Le mot a été retiré pour
  `P0841`, et le sens a changé.
- **C1**, plateau 3 : une éolienne à axe horizontal est une seule hélice, avec plusieurs pales (Wikipédia, "Éolienne", lu
  le 2026-12-30). "Ses grandes hélices" est faux.
- **C5** (ton), plateau 2 : la tuile "cul" se lit seule à l'écran.
- **C2** : le paquet déclare `HG-CM1-11` seule. Dans la source, le télésiège sert `HG-CM1-12`, l'éolienne et l'énergie
  fossile servent `HG-CM1-13`.

## Correction demandée

Textes acceptés d'avance, à recopier mot pour mot.

- Plateau 2, énoncé : "Dans les espaces ruraux, cette activité produit des céréales, des légumes, du lait et de la viande."
  Tuiles : `["a", "gri", "c", "ul", "ture"]`, en trop `["k"]`. Indice et explication inchangés.
- Plateau 3, énoncé : "Cette installation produit de l'électricité quand le vent fait tourner ses grandes pales."
  Le reste est inchangé.
- `lignesDeReferentiel: ["HG-CM1-11", "HG-CM1-12", "HG-CM1-13"]`, et le commentaire d'en-tête accordé.

Plateaux 1, 4 et 5, titre et consigne proposés : acceptés.

# P1441 - Écarts de relecture sur les neuf paquets de calcul CM2 (S7-6)
- Statut : résolu
- Trouvé par `relecteur-pedagogique`, le 2027-01-02, au sprint 7
- Propriétaire : `lea-dev`

## Symptôme

29 écarts de langue, de clarté, de cohérence, d'espaces ou de distracteurs dans les YAML `cm2-*` de S7-6.

## Preuve

Relecture de `3362529d`, les neuf YAML seuls. « Item » compte les plateaux et les questions à partir de 1. Dans les
textes proposés, les espaces avant `? : ; !` et celles des milliers sont des U+00A0. `cm2-parentheses-choix` : aucun écart.

| N° | Fichier (`cm2-...yaml`) | Item | Champ | Écart | Texte proposé |
|---|---|---|---|---|---|
| F1 | `calcul-mental-associer` | plateau 1 | `indice` | Cohérence : « 9, 19 ou 99 » et « corrige de 1 » ne valent pas pour 48, 59 et 98. | "Passe par le nombre rond juste après : 10 pour 9, 50 pour 48, 100 pour 98. Puis corrige ce que tu as ajouté ou enlevé en trop." |
| F2 | `calcul-reflechi-associer` | descripteur | `competence` | Exactitude : les milliers manquent, « distribuer » seul est obscur. | "Multiplier des dizaines, des centaines et des milliers, utiliser la distributivité, diviser par 4 ou par 8" |
| F3 | `calcul-reflechi-associer` | plateau 1 | `indice` | Exactitude : l'unité peut être la dizaine de milliers (400 × 600). | "Multiplie d'abord les chiffres qui ne sont pas des zéros, puis cherche l'unité du résultat : centaines, milliers ou dizaines de milliers." |
| F4 | `decimaux-10-100-1000-associer` | descripteur | `competence` | Espace des milliers sécable dans « 1 000 » (U+0020). | "Multiplier et diviser un nombre décimal par 10, 100 ou 1 000" (U+00A0 entre 1 et 000) |
| F5 | `division-decimale-choix` | 1 (17 ÷ 4) | `distracteurs` | « 4,5 » ne correspond à aucune erreur identifiée. « 4,1 » est le reste écrit après la virgule. | `["42,5", "4,1"]` |
| F6 | `double-moitie-associer` | descripteur | `competence` | Clarté : « le » n'a pas de nom clair à reprendre. | "Doubler un décimal, en prendre la moitié, le multiplier par 5 ou par 50" |
| F7 | `double-moitie-associer` | plateau 1 | `explication` | Clarté : « 6 et 12 dixièmes » sans dire d'où ils viennent. | "Le double de 3 est 6, le double de 6 dixièmes est 12 dixièmes. 6 et 12 dixièmes font 7,2." |
| F8 | `double-moitie-associer` | plateau 2 | `indice` | Clarté : « le reste » désigne ici la partie après la virgule. | "Prends la moitié de la partie entière, puis la moitié de la partie après la virgule, et additionne." |
| F9 | `double-moitie-associer` | plateau 2 | `cibleEnTrop` | « 3,04 » ne correspond à aucune erreur sur ce plateau. « 2,5 » : moitié de 4 prise, 0,5 recopié (moitié de 4,5). | `"2,5"` |
| F10 | `estimer-choix` | 1 (198 + 403) | `distracteurs` | « 800 » et « 900 » sans erreur identifiable. Proposé : centaines tronquées, soustraction. | `["500", "200"]` |
| F11 | `estimer-choix` | 2 (48,7 + 51,6) | `distracteurs` | « 70 » et « 80 » sans erreur identifiable. Proposé : nombres tronqués aux dizaines, rang de trop. | `["90", "1 000"]` |
| F12 | `estimer-choix` | 3 (902 - 397) | `distracteurs` | « 300 » et « 700 » sans erreur identifiable. Proposé : 397 tronqué à 300, addition. | `["600", "1 300"]` |
| F13 | `estimer-choix` | 4 (19,8 - 9,9) | `distracteurs` | « 20 » sans erreur identifiable (« 30 » est l'addition). Proposé : rang de moins. | `["1", "30"]` |
| F14 | `estimer-choix` | 5 (49 × 21) | `distracteurs` | « 700 » sans erreur identifiable. Proposé : 49 tronqué à 40. | `["800", "100"]` |
| F15 | `estimer-choix` | 6 (3,9 × 52) | `distracteurs` | « 500 » sans erreur identifiable. Proposé : 3,9 tronqué à 3. | `["20", "150"]` |
| F16 | `estimer-choix` | 8 (6,1 × 98) | `distracteurs` | « 900 » sans erreur identifiable. Proposé : 98 tronqué à 90. | `["540", "6 000"]` |
| F17 | `estimer-choix` | 9 (397 ÷ 4) | `distracteurs` | « 200 » et « 300 » sans erreur identifiable. Proposé : rang de moins, rang de trop. | `["10", "1 000"]` |
| F18 | `estimer-choix` | 10 (63,5 ÷ 8) | `distracteurs` | « 5 » sans erreur identifiable. Proposé : quotient entier de 63 par 8. | `["7", "80"]` |
| F19 | `estimer-choix` | 11 (1 198 ÷ 6) | `distracteurs` | « 600 » et « 800 » sans erreur identifiable. Proposé : rang de moins, rang de trop. | `["20", "2 000"]` |
| F20 | `estimer-choix` | 12 (35,7 ÷ 4) | `distracteurs` | « 6 » sans erreur identifiable. Proposé : quotient entier de 35 par 4. | `["8", "90"]` |
| F21 | `estimer-choix` | 9 à 12 (divisions) | `indice` | Exactitude : le diviseur ne se remplace pas, et 64 ou 36 ne sont pas des « nombres ronds ». | "Remplace le premier nombre par un nombre tout proche qui se divise facilement, puis calcule de tête." |
| F22 | `faits-numeriques-associer` | descripteur | `competence` | Espace sécable avant le deux-points (U+0020). | "Retrouver de mémoire des faits numériques : tables, moitiés, fractions et écritures décimales usuelles" |
| F23 | `faits-numeriques-associer` | plateau 1 | `explication` | Langue : « plus encore un 7 » est lourd. | "8 × 7, c'est 7 × 7 et encore une fois 7 : 49 + 7 = 56." |
| F24 | `faits-numeriques-associer` | plateau 2 | `cibleEnTrop` | « 2,5 » ne correspond à aucune erreur sur ce plateau. « 6 » : le 0,5 oublié (moitié de 13). | `"6"` |
| F25 | `faits-numeriques-associer` | plateau 4 | `indice` | Langue : « quelle part en prend chaque fraction » est incorrect et obscur. | "Pense à 1 euro, c'est-à-dire 100 centimes : combien de centimes représente chaque fraction ?" |
| F26 | `multiplication-decimale-choix` | 1 à 4 | `indice` | Clarté : « autant de chiffres après qu'au départ » est elliptique. | "Multiplie comme avec des entiers, retenues comprises, puis replace la virgule : après elle, il faut autant de chiffres que dans le nombre de départ." |
| F27 | `multiplication-decimale-choix` | 5 à 12 | `indice` | Clarté : « ajoute » sans complément. | "Multiplie par les unités, puis par les dizaines en décalant d'un rang. Additionne les deux résultats, puis replace la virgule." |
| F28 | `multiplication-decimale-choix` | 6 (3,5 × 24) | `explication` | Cohérence : un chiffre après la virgule annoncé, « 84 » n'en a pas. | "35 × 24 = 840. 3,5 a un chiffre après la virgule : 3,5 × 24 = 84,0, qu'on écrit 84." |
| F29 | `multiplication-decimale-choix` | 10 (0,75 × 48) | `explication` | Cohérence : deux chiffres après la virgule annoncés, « 36 » n'en a pas. | "75 × 48 = 3 600. 0,75 a deux chiffres après la virgule : 0,75 × 48 = 36,00, qu'on écrit 36." |

## Cause

Non recherchée.

## Correction

`lea-dev`, le 2027-01-02 : les 29 textes proposés sont appliqués aux huit YAML concernés. Contrôle d'écran de ces huit
paquets et tests ciblés verts en local.

F10 à F20 changent le rang de la bonne réponse parmi les trois propositions de `cm2-estimer-choix`. Sur 12 items, elle
est la plus petite 1 fois, au milieu 7 fois, la plus grande 4 fois (avant : 5, 4 et 3). À juger par `nadia-prof`.

# Audit d'écran : associer

- **Juge** : `nadia-prof`, 2026-12-30, sprint s02. Second passage : le premier, à `d0840079`, refusait trois couples
- **Objet** : jar construit depuis `round-three` à `8bab0018`
- **Critères** : `criteres-prealables.md` (R11 à R14, M2, sections 1, 2 et 4), `design-s02.md` (B4 à B8), fenêtres
  d'`ADR-0009`
- **Couples** : `python squad/outils/marc-dev/couples-r11.py`

| Couple | Jeux joués (paquet) | Verdict | Réserves |
|---|---|---|---|
| paires | `cm1-fractions`, `cm1-mesures`, `cm1-synonymes`, `cp-complements-10` | **VALIDE SOUS RESERVE**, refus levé | `P0642` |
| catégories + image + texte support | `cm1-hda-decrire` | **VALIDE SOUS RESERVE**, refus levé | `P0642` |
| catégories + texte support + lecture par l'adulte | `cp-qlm-modes-de-vie` | **VALIDE SOUS RESERVE**, refus levé | `P0642` |
| catégories | `cm1-emc-fait-opinion`, `cm1-histoire-traces`, `cm1-sciences-etats`, `cm1-sciences-melanges`, `cm1-sciences-regimes`, `cp-nature-mot`, `cp-pluriel`, `cp-qlm-matiere`, `cp-qlm-vivant`, `cp-syllabes` | **VALIDE SOUS RESERVE** | `P0642` |
| paires + image | `cp-nombres-collections` | **VALIDE** | |

Les noms de paquets sont écrits sans leur fin `-associer`.

## Corrections rejouées

- **`P0610`, levé** : la croix est au-dessus du titre. Croix posée sur toutes les cibles et dans tous leurs ordres, elle ne
  couvre aucun nom, dans aucun des 17 jeux ni aucune fenêtre.
- **`P0611`, levé** : le troisième plateau des fractions finit à 536 px dans ses 720 ordres. Le plateau le plus haut sans
  exception, celui des synonymes, finit à 550,6 px pour 551.
- **`P0612`, levé** : "À replacer" et "Réponse" ne touchent plus la bordure, ni "Range" le bloc « Adulte ». La correction
  rapproche la marque du mot : `P0642`.
- **`P0613`, levé** : plus d'espace ordinaire avant ":", "?" ou "»" dans les paquets et les consignes à associer.
- **`P0614`, levé** : à la fin, 72 est dessiné sur 392 px de large au lieu de 160. Ses jetons se comptent.
- **`P0620`** : choisir un élément ne déplace rien.

## Réserve

`P0642` : l'accent de "À replacer" touche une lettre du mot dans 32 cas sur 494. Aucune lettre n'est cachée et les mots restent
lisibles. Je rejoue après la correction (R14).

## Arbitrages gardés du premier passage

- `P0592`, ligne du haut en paysage : **acceptée**, consigne à interligne 1,2 et « Valider » à 48 px de haut.
- `P0560`, œuvres larges en paysage : **accepté**, tout ce que les plateaux demandent se voit à 300 px de large.

## Tenu

- M2d à M2g : les justes restent, le nombre à replacer est exact, un appui sur une cible refusée est sans effet.
  Révélation à la troisième erreur, jamais avec 2 ou 3 cibles.
- M2m : les plateaux sans exception finissent au plus bas à 878 px sur 1024, 818 sur 1133 et 551 sur 551, dans tous les
  ordres des cibles.
- E7 : le verdict finit au plus bas à 269, 242 et 215 px.
- E10, M2n : l'écran de fin compte des plateaux et relit ceux qui sont révélés, rangés.
- Vies : au CP, partie menée au bout à 0 cœur. Au CM1, fin après la troisième révélation.

## Joué

Chromium sans fenêtre, piloté par script : chaque pose est un clic sur l'écran servi. 640 x 1024, 744 x 1133, 1024 x 640.

- Les 17 jeux aux trois fenêtres, trois parties chacun : que des réponses fausses, une erreur corrigée par plateau, sans
  faute. 153 combinaisons, toutes menées à la fin.
- `controle-ecran.js` à chaque état d'`ADR-0009`, sans défaut.
- Encre du mot et de la marque comparées dans les 16 jeux en mots, à 1024 x 640 seulement.
- Une partie des captures relue, dont celles des trois couples refusés.

## Non rejoué

- Le clavier, le glissement, l'annulation d'un choix, le rechargement et la session perdue : tenus à `d0840079`. Le script des
  plateaux n'a pas changé depuis ; la reprise du focus et l'envoi, communs, ont changé pour le memory.
- Vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant. La réserve F1 des critères reste ouverte.

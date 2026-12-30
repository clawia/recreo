# Audit d'écran : associer

- **Juge** : `nadia-prof`, 2026-12-30. Sprint s02 à `8bab0018`, rejoué au sprint s03 à `f50f3ff9`
- **Objet** : jar construit depuis `round-three` à `f50f3ff9`
- **Critères** : `criteres-prealables.md` (R11 à R14, M2, sections 1, 2 et 4), `design-s02.md` (B4 à B8), fenêtres
  d'`ADR-0009`
- **Couples** : `python squad/outils/marc-dev/couples-r11.py`

| Couple | Jeux joués (paquet) | Verdict | Réserves |
|---|---|---|---|
| paires | `cm1-fractions`, `cm1-mesures`, `cm1-synonymes`, `cp-complements-10` | **VALIDE** | |
| catégories + image + texte support | `cm1-hda-decrire` | **VALIDE** | |
| catégories + texte support + lecture par l'adulte | `cp-qlm-modes-de-vie` | **VALIDE** | |
| catégories | `cm1-emc-fait-opinion`, `cm1-histoire-traces`, `cm1-sciences-etats`, `cm1-sciences-melanges`, `cm1-sciences-regimes`, `cp-nature-mot`, `cp-pluriel`, `cp-qlm-matiere`, `cp-qlm-vivant`, `cp-syllabes` | **VALIDE** | |
| paires + image | `cp-nombres-collections` | **VALIDE** | |
| catégories + image | `cm1-hda-epoques-civilisations` | **REFUSE** | `P0882` (M2l). Réserve : `P0883` point 2 |

Les noms de paquets sont écrits sans leur fin `-associer`.

## Sprint 3

**Refus de catégories + image.** M2l demande une œuvre de 148 px de large au moins. Six des douze images sont dessinées sur
102 à 132 px : `P0882`. Le reste du couple est tenu :

- six images par plateau, triées en 3 ou 4 catégories, avec erreur, indice, révélation et fin. Le verdict finit au plus bas à
  323 px sur 1024, 269 sur 1133 et 269 sur 551 ;
- à 640 x 1024, le plateau vide se voit en entier : il finit à 1015 px. En paysage, il faut défiler : admis (M2m) ;
- ni titre, ni auteur, ni date, ni pays avant la révélation (H5) ;
- les 3 plateaux se jouent dans chaque partie.

`HDA-CM1-04` ne passe pas à couverte tant que ce couple est refusé (R15).

**Rejeu des autres couples (R14)**, les 17 jeux aux trois fenêtres, trois parties chacun :

- **`P0642`, levé** : 2 cas d'encre commune sur 494 au lieu de 32, "grand" et "gentil", à 640 et 1024 px de large. L'accent
  effleure la jambe du "g", le mot se lit : accepté.
- **`P0770`, levé** : en paysage, les cibles ne remontent plus à la dernière pose.

## Corrections rejouées au sprint 2

- **`P0610`, levé** : la croix est au-dessus du titre. Croix posée sur toutes les cibles et dans tous leurs ordres, elle ne
  couvre aucun nom, dans aucun des 17 jeux ni aucune fenêtre.
- **`P0611`, levé** : le troisième plateau des fractions finit à 536 px dans ses 720 ordres. Le plateau le plus haut sans
  exception, celui des synonymes, finit à 550,6 px pour 551.
- **`P0612`, levé** : "À replacer" et "Réponse" ne touchent plus la bordure, ni "Range" le bloc « Adulte ». La correction
  rapprochait la marque du mot : `P0642`.
- **`P0613`, levé** : plus d'espace ordinaire avant ":", "?" ou "»" dans les paquets et les consignes à associer.
- **`P0614`, levé** : à la fin, 72 est dessiné sur 392 px de large au lieu de 160. Ses jetons se comptent.
- **`P0620`** : choisir un élément ne déplace rien.

## Arbitrages gardés du premier passage

- `P0592`, ligne du haut en paysage : **acceptée**, consigne à interligne 1,2 et « Valider » à 48 px de haut.
- `P0560`, œuvres larges en paysage : **accepté**, tout ce que les plateaux demandent se voit à 300 px de large.

## Tenu au sprint 2

- M2d à M2g : les justes restent, le nombre à replacer est exact, un appui sur une cible refusée est sans effet.
  Révélation à la troisième erreur, jamais avec 2 ou 3 cibles.
- M2m : les plateaux sans exception finissent au plus bas à 878 px sur 1024, 818 sur 1133 et 551 sur 551, dans tous les
  ordres des cibles.
- E7 : le verdict finit au plus bas à 269, 242 et 215 px.
- E10, M2n : l'écran de fin compte des plateaux et relit ceux qui sont révélés, rangés.
- Vies : au CP, partie menée au bout à 0 cœur. Au CM1, fin après la troisième révélation.

## Joué au sprint 2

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

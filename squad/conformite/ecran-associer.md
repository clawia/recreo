# Audit d'écran : associer

- **Juge** : `nadia-prof`, 2026-12-30, sprint s02
- **Objet** : `bootstrap/target/recreo.jar`, construit le 2026-12-29 à 23 h 52 depuis `round-three` à `d0840079`
- **Critères** : `criteres-prealables.md` (R11 à R14, M2, sections 1, 2 et 4), `design-s02.md` (B4 à B8), fenêtres
  d'`ADR-0007`
- **Couples** : `python squad/outils/marc-dev/couples-r11.py`

| Couple | Jeux joués (paquet) | Verdict | Motifs et réserves |
|---|---|---|---|
| paires | `cm1-fractions`, `cm1-mesures`, `cm1-synonymes`, `cp-complements-10` | **REFUSE** | M2m : `P0611`. D5 : `P0610`. Réserve `P0612` |
| catégories + image + texte support | `cm1-hda-decrire` | **REFUSE** | D5 : `P0610`. Réserve `P0612` |
| catégories + texte support + lecture par l'adulte | `cp-qlm-modes-de-vie` | **REFUSE** | D5 : `P0610`. Réserve `P0612` |
| catégories | `cm1-emc-fait-opinion`, `cm1-histoire-traces`, `cm1-sciences-etats`, `cm1-sciences-melanges`, `cm1-sciences-regimes`, `cp-nature-mot`, `cp-pluriel`, `cp-qlm-matiere`, `cp-qlm-vivant`, `cp-syllabes` | **VALIDE SOUS RESERVE** | `P0610` (1 px, aucune lettre couverte), `P0612`, `P0613` |
| paires + image | `cp-nombres-collections` | **VALIDE SOUS RESERVE** | `P0612`, `P0614` |

Les noms de paquets sont écrits sans leur fin `-associer`.

## À corriger pour lever le refus

1. `P0610` : la croix d'une cible refusée ne couvre plus le nom de la cible, dans aucun jeu ni aucune fenêtre.
2. `P0611` : le troisième plateau des fractions finit à 551 px au plus en paysage, quel que soit l'ordre des cibles.

Les réserves peuvent être corrigées en même temps. Je rejoue ensuite les couples touchés (R14).

## Ligne du haut en paysage (`P0592`)

**Acceptée** : consigne à interligne 1,2 et « Valider » à 48 px de haut. Consigne, « Il restera une case vide », bouton
et compte des éléments restants se lisent sans se toucher, et « Valider » ne bouge pas pendant le placement. Le plateau des
synonymes finit à 536,6 px dans ses 37 tirages mesurés. Deux restes : `P0611`, et le bloc « Adulte » collé à la consigne
(`P0612`).

## Œuvres larges en paysage (`P0560`)

**Accepté** : la vague est dessinée sur 300 x 202 px et les moissonneurs sur 300 x 221 px. Tout ce que ces deux plateaux
demandent s'y voit : barques, montagne, gerbes, gens qui mangent, format.

## Tenu

- M2d à M2g : une erreur par « Valider », les justes restent, le nombre à replacer est exact, les cibles refusées sont
  inactives. Révélation à la troisième erreur, jamais avec 2 ou 3 cibles.
- M2i, M2j, M2n, E4, E5, E10 : chaque élément révélé est à sa place avec « Réponse », la case vide est annoncée puis
  marquée « En trop », l'écran de fin compte des plateaux et les relit rangés.
- M2m : tous les autres plateaux sans exception finissent au plus bas à 857 px sur 1024, 797 sur 1133 et 537 sur 551.
- E7 : le verdict finit au plus bas à 269, 242 et 215 px. La page revient en haut après chaque réponse.
- Vies : au CP, un cœur perdu par révélation, un rendu par un plateau trouvé du premier coup, partie menée au bout à 0
  cœur (`cp-nombres-collections`, 4 plateaux révélés). Au CM1, aucun cœur rendu, fin après la troisième révélation.
- G1, B8, D8 : au doigt simulé, poser, reprendre, annuler, remplacer. Un glissement ne déplace rien et ne coûte rien. Un
  plateau est fini au clavier seul, le focus va à « Valider » puis au verdict.
- V7, E11 : un double clic sur « Valider » compte une erreur. Recharger vide les éléments non validés sans rien coûter.
  Quitter puis reprendre garde l'erreur et l'indice. Une session perdue mène aux jeux.
- Q1, H1 : portraits, œuvre et fiche du musée restent entiers à tous les essais.

## Joué

Chromium sans fenêtre, piloté par script : chaque pose est un clic sur l'écran servi. 640 x 1024, 744 x 1133, 1024 x 640.

- Les 17 jeux aux trois fenêtres, 171 parties menées à la fin : avec des erreurs répétées, avec une erreur corrigée, sans
  faute, et pour les 6 jeux à 4 cibles ou plus, avec toutes les réponses fausses jusqu'à la révélation.
- `controle-ecran.js` à chaque état, et aussi avec un élément choisi après une erreur, état que `ADR-0007` ne liste pas.
- Les 54 plateaux aux trois fenêtres pour la croix et la ponctuation. 420 tirages en paysage pour l'effet de l'ordre des
  cibles sur la hauteur.
- Une partie des captures relue, au moins un jeu par couple.

## Non joué

- Vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant. Les noms accessibles sont lus dans la page.
- Les animations : le script demande moins de mouvement. Le plateau n'en a pas.

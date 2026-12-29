# Audit d'écran : choix

- **Juge** : `nadia-prof`, 2026-12-29, sprint s01
- **Objet** : `bootstrap/target/recreo.jar`, construit le 2026-12-29 à 16 h 08, `round-three` à `c36673c9`
- **Critères** : `criteres-prealables.md` (R11, R12, sections 1 à 5), `design-s01.md`
- **Couples** : `python squad/outils/marc-dev/couples-r11.py`

| Couple | Jeux joués (paquet) | Verdict | Réserves |
|---|---|---|---|
| élément court | `cp-comparer-nombres`, `cp-additions-jusqu-a-10`, `cp-le-bon-son`, `cm1-problemes-etapes`, `cp-nature-mot`, `cm1-conjugaison-present`, `cm1-mots-de-liaison`, `cm1-eps-roles`, `cm1-fractions`, `cp-nombres-jusqu-a-100`, `cm1-grands-nombres` | **VALIDE SOUS RESERVE** | `P0413`, `P0414` |
| phrase | `cm1-sciences-mouvement`, `cp-eps-corps-effort`, `cm1-sciences-nutrition` | **VALIDE SOUS RESERVE** | `P0414` |
| élément court + image | `cp-decrire-une-oeuvre`, `cp-figures-planes`, `cp-monnaie` | **VALIDE SOUS RESERVE** | `P0414`, `P0415` |
| phrase + image | `cp-monnaie`, `cp-decrire-une-oeuvre` | **VALIDE SOUS RESERVE** | `P0414` |
| élément court + tableau | `cm1-sciences-extraire-information` | **VALIDE SOUS RESERVE** | `P0414` |
| élément court + texte support | `cm1-sciences-extraire-information`, `cp-texte-narratif` | **VALIDE SOUS RESERVE** | `P0414` |
| phrase + texte support | `cm1-histoire-geographie-lire-un-document`, `cp-texte-narratif` | **VALIDE SOUS RESERVE** | `P0414` |
| œuvres au choix + image | `cp-rapprocher-deux-oeuvres` | **VALIDE SOUS RESERVE** | `P0414` |
| élément court + lecture par l'adulte | `cp-position-syllabe`, `cp-son-dans-mot`, `cp-lettre-du-son`, `cp-digraphe-du-son`, `cp-voyelle-du-son` | **REFUSE** | voir ci-dessous |

## Motif du refus : lecture par l'adulte

Un seul motif, `P0405`, au titre de C2 : le mot que l'enfant doit écouter est écrit sur son écran. Avec "Le mot est
moto." et les propositions t, r, m, il recopie la première lettre. À corriger : les quatre points de la section
Correction de `P0405`. Je rejouerai ensuite ce couple seul, aux deux fenêtres.

Le reste de cet écran convient. `cp-position-syllabe` après `P0401` : rouleaux côte à côte, 581 px à l'arrivée sur
640, chaque mot sur une ligne.

## Paquets jugés à part

| Paquet | Verdict | Motif |
|---|---|---|
| `cm1-sciences-nutrition` | **REFUSE** jusqu'à la correction | "le coeur" sur six items. C6 l'emporte sur R1 : `P0410`, texte accepté d'avance |
| `cp-nombres-jusqu-a-100` | **VALIDE SOUS RESERVE** | La consigne demande d'écrire : `P0411`, consigne acceptée d'avance |
| `cm1-grands-nombres` | **VALIDE SOUS RESERVE** | Idem, en plus de ses réserves ouvertes |

## Lecture de "élément court" par le script

Le seuil de 12 caractères est accepté, c'est celui de M1a. Mais un même couple a trois dispositions, que le script ne
montre pas (`P0412`). J'ai joué les trois : côte à côte (les quatre premiers paquets de la ligne "élément court"), en
colonne (les trois suivants), en carte (les quatre derniers). Pour les images, `cp-figures-planes` est en colonne et
les deux autres en carte.

## Joué

Chromium sans fenêtre, piloté par script : chaque réponse est un clic sur l'écran servi. 360 x 640 et 744 x 551.

- **26 paquets, 52 parties complètes**, 1 172 écrans capturés. J'en ai relu une partie, au moins un paquet par couple.
  Le contrôle d'écran de R13, lancé sur tous, ne trouve aucun défaut.
- Dans chaque couple, au moins une partie avec bonne réponse, erreur puis bonne réponse, indice, révélations et fin.
  Pour `cp-lettre-du-son`, `cp-digraphe-du-son` et `cp-voyelle-du-son` : une erreur et une révélation.
- L'item le plus long de chacun des neuf couples, jusqu'à la révélation et la fin, aux deux fenêtres.
- **Vies au CP** : un cœur perdu par révélation, un rendu par une réponse du premier coup, partie menée au bout après
  0 cœur. **Au CM1** : aucun cœur rendu, fin après la troisième révélation et "Continuer".
- E7 : le verdict et "Continuer" finissent au plus bas à 354 px sur 640 et à 300 px sur 551.
- M1b : les rouleaux tournent à l'arrivée, jamais après une réponse. Aucune animation si l'appareil demande moins de
  mouvement.
- V7 : double appui et appui pendant la rotation, aucune erreur en trop.
- Clavier : une question avec erreur, bonne réponse et suite. Le focus va au verdict puis à l'énoncé.
- Quitter puis reprendre, recharger, arrêter, session perdue.
- `P0303` : résolu, les trois signes sans trait dessous aux deux fenêtres.
- P2 du design : à 360 px, les images proposées font 148 px au moins et les traits de pinceau se voient.

## Non joué

- Les 87 autres paquets à choix. Leur écran est couvert par leur couple (R14, R15), leur texte par R1.
- Les items des paquets joués qui n'ont pas été tirés.
- Vrai téléphone ou tablette, autre navigateur que Chromium, lecteur d'écran, enfant.
- Le bloc "Adulte" replié : mesuré en modifiant la page, pas sur un écran livré.

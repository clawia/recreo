# Audit d'écran : saisie

- **Juge** : `nadia-prof`, 2026-12-29, sprint s01
- **Objet** : `bootstrap/target/recreo.jar`, construit le 2026-12-29 à 17 h 46, `round-three` à `9b73c921`. Ce qui
  n'est pas rejoué l'a été sur le jar du même jour à 16 h 08 (`c36673c9`)
- **Critères** : `criteres-prealables.md` (R11, R12, M9), `design-s01.md` (A1, A2, A7, A8)

| Couple | Jeu | Verdict |
|---|---|---|
| saisie, élément court | `saisie-complements-10-cp` | **VALIDE** |
| saisie, lecture par l'adulte | `saisie-mot-dicte-cp` | **VALIDE SOUS RESERVE** |

## Points rejugés

- `P0420` : l'égalité est complétée à la confirmation, à la révélation et sur l'écran de fin, sur les 11 calculs aux deux
  fenêtres. M9f, M9n et E4 sont tenus.
- `P0422` : **les deux écarts réduits sont acceptés.** À 360 x 360, avec deux refus de 20 caractères, le champ finit à
  353 px en calcul et à 331 px en dictée. L'énoncé garde ses tailles et ne touche pas le bord de sa carte. Entre deux
  refus l'un sous l'autre, la croix et le retrait montrent où commence chacun. Les refus courts restent côte à côte.
- `P0423` : aucun trait sur les réponses refusées. La croix suffit à les marquer (E2, D7).

## Réserve

Lecture par l'adulte : mots proposés par le clavier d'une tablette (réserve du 2026-10-21), non vérifiable ici.

## Joué

Chromium sans fenêtre, piloté par script, une partie des captures relue. 360 x 640 au doigt simulé, 744 x 551 à
la souris.

- Rejeu : 35 parties. Les 11 calculs et les 12 mots, chacun trouvé, corrigé après une erreur et révélé, aux deux
  fenêtres. Les items les plus longs de R12 en font partie.
- Pour chaque jeu et chaque fenêtre : une partie avec erreurs, indice, révélations et fin, et une sans faute, puis
  "Rejouer".
- Vies au CP : un cœur perdu par révélation, un rendu par une réponse du premier coup, partie menée au bout à 0.
- M9a, M9c à M9e, M9g, M9h, M9k et M9m : tenus sur les cas joués. Attributs de M9i et M9j lus dans la page servie.
- M9b : les 11 nombres écrits en lettres sont acceptés, sept opérations comme "10-2" sont refusées. La forme à
  zéro initial n'est jouée que pour 7 et 10.
- M9l à 360 x 360 : tenu dans les deux jeux avec deux refus de 20 caractères, au rejeu.
- M9g au rejeu : `<b>u</b>` s'affiche tel quel dans la liste des refus.
- Double clic sur "Valider", touche Entrée maintenue, "Continuer" au clavier, quitter puis reprendre, session
  perdue : aucun essai compté en trop, aucun écran sauté.

## Non joué

- Au rejeu : M9a à M9d, le double clic, Entrée maintenue, quitter et la session perdue. Leur code n'a pas changé.
- Règle des vies du CM1 : aucun jeu de saisie de CM1 n'est servi.
- Vrai téléphone ou tablette, clavier de l'appareil, autre navigateur que Chromium, lecteur d'écran, réglage
  "moins d'animations", enfant de CP.

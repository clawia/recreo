# P0405 - Le bloc "Adulte" affiche en clair le texte que l'adulte ne doit pas montrer

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : `lea-dev`

## Symptôme

La consigne à l'adulte dit "Ne montrez pas cette ligne à l'enfant.", et le mot et le son s'affichent juste
dessous, sur l'écran que l'enfant regarde.

## Preuve

`catalogue.yaml` : cette phrase est la consigne de cinq jeux à choix (position, son dans le mot, lettre du son,
digraphe, voyelle). `jeu/choix.html` appelle le bloc "Adulte" avec `replie=false`. Seul `jeu/saisie.html` le
replie derrière "Voir le mot".

## Cause

Le repli n'est exigé que pour la dictée (M9h).

## Correction

**Décidé par `nadia-prof`, le 2026-12-29, après avoir joué les cinq jeux** : le texte à voix haute est replié derrière
"Voir le mot", comme en dictée.

Motif : C2. Avec "Le mot est moto." à l'écran et les propositions t, r, m, l'enfant trouve la première lettre en la
recopiant, sans écouter. Même chose pour "sapin" et "pin". La compétence (FRA-CP-02, 03, 04) n'est plus travaillée.

À obtenir :

1. Dans ces cinq jeux, le bloc "Adulte" est replié à chaque affichage : arrivée, erreur, confirmation, révélation.
   L'adulte l'ouvre et le referme d'un appui. La consigne à l'adulte reste visible.
2. L'écran de fin ne change pas : le mot y est montré (A6), la question est finie.
3. D6 reste tenu à l'arrivée, bloc replié. Mesuré à 360 x 640 en repliant le bloc dans la page : les propositions
   finissent à 583 px au plus. Bloc ouvert, 659 px au plus : accepté, l'adulte le referme.
4. Un test vérifie qu'avant la fin de la question, le texte à voix haute n'est que dans l'élément replié.

Aucun texte ne change.

**Réalisé par `lea-dev`, le 2026-12-29** (branche `s01-voir`). `jeu/choix.html` replie le bloc "Adulte". Un item
sans texte à voix haute n'a pas de bouton "Voir le mot" (`commun/blocs.html`). L'écran de fin ne change pas. Tests :
`ChoixTest`, `leTexteAVoixHauteEstRepliePendantLaQuestion` et `leTexteAVoixHauteResteRepliALaConfirmation`.
`mvn -B verify` : 903 tests, aucun échec.

Mesuré sur le jar, Chromium sans fenêtre à 360 x 640, tous les items des cinq jeux, bas des propositions à l'arrivée :

| Jeu | Items | Bloc replié, au plus | Bloc ouvert, au plus |
|---|---|---|---|
| `cp-position-syllabe` | 18 | 583 px | 659 px |
| `cp-son-dans-mot` | 12 | 578 px | 653 px |
| `cp-lettre-du-son` | 18 | 583 px | 621 px |
| `cp-digraphe-du-son` | 15 | 583 px | 621 px |
| `cp-voyelle-du-son` | 16 | 583 px | 621 px |

Bloc replié et consigne visible à chaque arrivée, erreur, confirmation et révélation jouées.

Reste : `nadia-prof` rejoue le couple "élément court + lecture par l'adulte".

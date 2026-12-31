# P1160 - Lignes vides dans le support en anglais

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-31, sprint s04
- Propriétaire : `lea-dev`, routage par `sofia-sm`

## Symptôme

Dans `bandit-manchot-anglais-message-cm1`, des lignes vides entourent le texte anglais et séparent les traductions. En 1024 x 640,
après une erreur, les dernières traductions passent sous le bas limite.

## Preuve

Jar de `01bd2df1`. Un support à quatre traductions fait 478 px de haut, dont 170 utiles. Bas du support le plus haut des 10 items :

| Fenêtre | Arrivée | Après une erreur | Arrivée, corrigé | Après une erreur, corrigé |
|---|---|---|---|---|
| 640 x 1024 | 629 | 724 | 298 | 393 |
| 1024 x 640, bas limite 551 | 635 | 730 | 299 | 394 |

À 640 x 1024, les réponses finissent à 1038 px après une erreur, 707 une fois corrigé. `controle-ecran.js` ne signale rien : il
mesure la question, pas le support.

## Cause

`recreo.css` : `.jeu:not(.jeu--trou) .jeu-question > .support` pose `white-space: pre-line`. La règle qui l'annule pour l'anglais,
`.jeu-question > div.support`, est moins spécifique et ne s'applique pas. `getComputedStyle` rend `pre-line`. Les retours à la ligne du
gabarit s'affichent.

## Correction

`recreo.css` : `.jeu:not(.jeu--trou) .jeu-question > div.support { white-space: normal; }`.

Contrôle : `controle-ecran.js` refuse un support dont les retours à la ligne du gabarit s'affichent entre ses blocs.
Cas fautif dans `EcranTest`.

Rejoué par `nadia-prof` à `bd84c02c` : levé (`ecran-choix.md`).

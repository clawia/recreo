# P0401 - D6 : sous le bloc "Adulte", les propositions sortent de la fenêtre à 360 x 640

- Statut : résolu
- Trouvé par `yanis-qa`, le 2026-12-29, sprint s01
- Propriétaire : `lea-dev`

## Symptôme

À l'arrivée d'une question de `cp-position-syllabe`, à 360 x 640, les propositions ne sont pas toutes visibles
sans défiler.

## Preuve

`ControleDesItemsTest.lesQuestionsSansSupportTiennentSansDefiler` : les 18 items du paquet finissent à 765 px
pour 640. Partie jouée sur le fat jar, question 1 : la première proposition commence à 486 px, la suivante est
coupée par le bas de la fenêtre.

## Cause

Le bloc "Adulte" (consigne à l'adulte et texte à voix haute, environ 185 px) s'ajoute à un énoncé de cinq
lignes et à trois rouleaux en colonne de 84 px. D6 exclut les items avec texte support ou image, pas ceux que
l'adulte lit. La mesure du verdict de design (515 px au plus) a été faite sur une page jetable, pas sur
l'écran livré.

## Correction

`Disposition` met les rouleaux côte à côte jusqu'à 6 caractères quand tous les items du paquet ont un texte à voix
haute (P1). Sur les 117 jeux servis, seul `bandit-manchot-position-syllabe-cp` change de disposition. À
360 x 640, ses propositions finissent à 581 px à l'arrivée, avec des rouleaux de 101 x 84 px.

Tests : `lesQuestionsSansSupportTiennentSansDefiler`,
`lesPaquetsLusAPropositionsCourtesOntLeursRouleauxCoteACote` et `DispositionTest`.

### Décision de `nadia-prof`, 2026-12-29, avant le code

**D6 vise ces items.** Son texte n'exclut que le texte support et l'image. L'adulte lit le mot, mais c'est
l'enfant qui répond : il garde le mot en mémoire et compare trois positions. Une position cachée sous le bord
de la fenêtre peut lui faire croire qu'il n'y en a qu'une ou deux.

**Écran accepté** : les trois rouleaux côte à côte, selon P1 corrigé dans `design-s01.md`. Mesuré en jouant
le jeu (jar local, Chromium), avec la classe `rouleaux--ligne` posée à la main sur une question :

| À l'arrivée, 360 x 640 | En colonne | Côte à côte |
|---|---|---|
| Bas du bloc des propositions | 765 px | 581 px |
| Largeur x hauteur d'un rouleau | 312 x 84 px | 101 x 84 px |

"milieu" fait 77 px pour 89 px disponibles. Après une erreur et à la révélation, les rouleaux restent à 84 px.

**À obtenir** :

1. `lesQuestionsSansSupportTiennentSansDefiler` (72c00a2e) est vert, sans réduire son filtre ni sa limite de
   640 px.
2. Les 18 items ont leurs rouleaux côte à côte aux deux fenêtres, avant réponse, après une erreur et à la
   révélation. Chaque proposition tient sur une ligne, à 28 px. A3 et D4 sont tenus : 84 px de haut, 8 px
   d'écart.
3. `aucunItemNEstCoupeNiSuperpose` reste vert.
4. Aucun autre paquet ne change de disposition. Le seuil de 6 ne s'étend pas aux paquets sans texte à voix
   haute : "orange" (`cp-arts-couleurs`) fait 91 px pour 89.

**Refusé** : réduire un texte sous D3, raccourcir ou cacher la consigne, placer le bloc "Adulte" sous les
propositions, faire défiler la page à l'arrivée.

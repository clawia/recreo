# Texte et écran : cp-emc-intimite-choix

- **Juge** : `nadia-prof`, 2027-01-02, sprint s10
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-emc-intimite-choix.yaml`, `b5296409`. Jeu `bandit-manchot-intimite-cp`
- **Critères** : `criteres-prealables.md` (section 18, ligne `EMC-CP-21`, CU1 à CU7)
- **Verdict** : **VALIDE**
- **Couverture** : `EMC-CP-21`

## Accepté

- 12 items, 4 par part. Aucun contact décrit, aucun secret imposé par un adulte, aucun auteur désigné. Trois adultes différents : maîtresse, directeur, infirmière.
- Dire non est un droit, jamais un devoir. L'item 12 dit que l'on peut parler même longtemps après.

## Corrigé par moi avant le verdict (`P1833`)

- Items 5, 6 et 7 : « Que peut-elle faire ? » et « Que peut-il dire ? » admettaient les trois réponses (même motif que `EMD-6`). La question demande maintenant comment refuser, ou comment demander à être seul. Indices 5 et 6 réécrits : le 5 donnait la réponse.
- Item 10 : trois phrases ramenées à deux (CT2), propositions accordées à la question.
- Explications 1, 11 et 12 : 8 mots au plus par phrase (CS7).

## Écran

Joué à 640 x 1024, 744 x 1133 et 1024 x 640, sur le contenu de `b5296409` : 10 questions par partie, avec une erreur, deux erreurs et révélation, jusqu'à la fin.
Aucun débordement en largeur, aucune erreur de script. `ControleDesItemsTest` passe sur le paquet.

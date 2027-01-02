# Texte et écran : cp-emc-besoins-choix

- **Juge** : `nadia-prof`, 2027-01-02, sprint s10
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-emc-besoins-choix.yaml`, `b5296409`. Jeu `bandit-manchot-besoins-cp`
- **Critères** : `criteres-prealables.md` (section 18, ligne `EMC-CP-16`, CU1 à CU7)
- **Verdict** : **VALIDE**
- **Couverture** : `EMC-CP-16`

## Accepté

- 12 items, 3 par part. Deux demandes d'être seul (items 8 et 9). Un distracteur gentil mais à côté du besoin, plus de 4 fois.
- Une seule réponse utile par item. La bonne réponse est la plus courte 4 fois sur 12, la plus longue 5 fois.

## Corrigé par moi avant le verdict (`P1833`)

- Item 8 : « il appelle la bande » devient « il appelle les autres ».

## Écran

Joué à 640 x 1024, 744 x 1133 et 1024 x 640, sur le contenu de `b5296409` : 10 questions par partie, avec une erreur, deux erreurs et révélation, jusqu'à la fin.
Aucun débordement en largeur, aucune erreur de script. `ControleDesItemsTest` passe sur le paquet.

# Texte et écran : cm1-emc-dignite-choix

- **Juge** : `nadia-prof`, 2027-01-02, sprint s10
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-emc-dignite-choix.yaml`, `b5296409`. Jeu `bandit-manchot-dignite-cm1`
- **Critères** : `criteres-prealables.md` (section 18, ligne `EMC-CM1-14`, CU1 à CU7)
- **Verdict** : **VALIDE**
- **Couverture** : `EMC-CM1-14`

## Accepté

- 13 items : principe 5, situation 5, contraire 3. Article 1 de la Déclaration de 1948 cité. Deux personnes qui ont mal agi gardent leur dignité (items 5 et 13).
- Ni pitié, ni charité, ni trait attribué à un groupe. La bonne réponse est la plus courte 6 fois sur 13.

## Corrigé par moi avant le verdict (`P1833`)

- Item 12 : le distracteur « certaines personnes préfèrent rester chez elles » n'était pas une réponse qu'un enfant croirait (CU7). Il devient « il faudrait partager l'argent avec elles ».

## Écran

Joué à 640 x 1024, 744 x 1133 et 1024 x 640, sur le contenu de `b5296409` : 10 questions par partie, avec une erreur, deux erreurs et révélation, jusqu'à la fin.
Aucun débordement en largeur, aucune erreur de script. `ControleDesItemsTest` passe sur le paquet.

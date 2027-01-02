# Texte et écran : cp-emc-biens-communs-classer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s10
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-emc-biens-communs-classer.yaml`, `b5296409`. Jeu `associer-biens-communs-cp`
- **Critères** : `criteres-prealables.md` (section 18, ligne `EMC-CP-20`, CU1 à CU7)
- **Verdict** : **VALIDE**
- **Couverture** : `EMC-CP-20`

## Accepté

- 4 plateaux de 6. Deux paires du même objet, le livre et le ballon. École et commune : 4 objets au moins chacune. Ni coût, ni punition.

## Corrigé par moi avant le verdict (`P1833`)

- Plateau 3 : les feutres laissés ouverts, un oubli, étaient rangés avec une corde cachée exprès, ce que la ligne refuse. Noé emporte maintenant les feutres.
- Plateau 4 : « Aya jette son papier » ne disait pas de quoi les autres se servent, « Lina descend vite du toboggan » louait la vitesse, « le seau du square » n'a pas de propriétaire clair. Remplacés par le robinet de la fontaine, le toboggan laissé après son tour et le ballon du gymnase.
- Indices 3 et 4, explications 1, 3 et 4 : 8 mots au plus par phrase (CS7).
- Consigne : « phrase » devient « étiquette ».

## Écran

Joué à 640 x 1024, 744 x 1133 et 1024 x 640, sur le contenu de `b5296409` : tous les plateaux, avec erreur, élément choisi après l'erreur et correction ; pas de révélation avec 2 ou 3 catégories (M2f), jusqu'à la fin.
Aucun débordement en largeur, aucune erreur de script. `ControleDesItemsTest` passe sur le paquet.
À 640 px, un titre de catégorie sur deux lignes touche son cadre et reste lisible (`P1834`).

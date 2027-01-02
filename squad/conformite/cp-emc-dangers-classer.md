# Texte et écran : cp-emc-dangers-classer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s10
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-emc-dangers-classer.yaml`, `b5296409`. Jeu `associer-dangers-cp`
- **Critères** : `criteres-prealables.md` (section 18, ligne `EMC-CP-19`, CU1 à CU7)
- **Verdict** : **VALIDE**
- **Couverture** : `EMC-CP-19`

## Accepté

- 5 plateaux de 4 ou 5. Chaque sorte de danger a ses deux éléments. Quatre éléments sur le trajet à pied. Aucune conséquence racontée, aucun adulte imprudent.

## Corrigé par moi avant le verdict (`P1833`)

- Plateau 3 : « Nina prévient un adulte avant de nager » laissait croire que prévenir suffit. Elle nage maintenant avec un adulte à côté d'elle, et l'explication le dit.
- Plateau 4 : « Max demande avant de prendre un sirop » ne disait pas à qui. Un adulte lui donne maintenant le sirop.
- Explications 2, 3 et 4 : 8 mots au plus par phrase (CS7).
- Consigne : « phrase » devient « étiquette », car « un coussin sur le lit » n'est pas une phrase.

## Écran

Joué à 640 x 1024, 744 x 1133 et 1024 x 640, sur le contenu de `b5296409` : tous les plateaux, avec erreur, élément choisi après l'erreur et correction ; pas de révélation avec 2 ou 3 catégories (M2f), jusqu'à la fin.
Aucun débordement en largeur, aucune erreur de script. `ControleDesItemsTest` passe sur le paquet.

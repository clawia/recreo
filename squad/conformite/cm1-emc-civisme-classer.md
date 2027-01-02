# Texte et écran : cm1-emc-civisme-classer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s10
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-emc-civisme-classer.yaml`, `b5296409`. Jeu `associer-civisme-cm1`
- **Critères** : `criteres-prealables.md` (section 18, ligne `EMC-CM1-13`, CU1 à CU7)
- **Verdict** : **VALIDE**
- **Couverture** : `EMC-CM1-13`

## Accepté

- 5 plateaux de 6. Quatre éléments permis mais sans rapport avec le bien public. L'explication reprend la définition du programme. Aucune opinion, aucun acte civique qui enfreint une règle.

## Corrigé par moi avant le verdict (`P1833`)

- Plateau 5 : « une vidéo sur les baleines au casque » prêtait le casque aux baleines.
- Explications 4 et 5 : elles répétaient les catégories. Elles donnent la raison (CC5).

## Écran

Joué à 640 x 1024, 744 x 1133 et 1024 x 640, sur le contenu de `b5296409` : tous les plateaux, avec erreur, élément choisi après l'erreur et correction ; pas de révélation avec 2 ou 3 catégories (M2f), jusqu'à la fin.
Aucun débordement en largeur, aucune erreur de script. `ControleDesItemsTest` passe sur le paquet.
À 640 px, un titre de catégorie sur deux lignes touche son cadre et reste lisible (`P1834`).

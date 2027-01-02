# Texte : cm2-calcul-mental-associer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-6)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-calcul-mental-associer.yaml`, `07441886`. Contenu neuf (R9), relu en entier
- **Critères** : `criteres-prealables.md` (sections 2, 3, 12 et 15). Écran : `ecran-associer.md`
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CM2-13`, les trois parts : entier et décimal (ajouter, soustraire), deux décimaux à additionner,
  nombres de 8 à 99. La soustraction de deux décimaux, que l'intitulé demande, n'est pas servie : le programme ne la demande
  pas (`P1402`)

## Relu

- Les 18 paires sont justes, recalculées par script.
- Aucune soustraction de deux décimaux. 8,4 - 5 et 25,7 - 4 sont sans retenue, comme le programme le demande.
- CC1 : 13 éléments sur 18, soit les 6 du plateau 3, trois additions avec retenue au plateau 2, et 48, 99, 98 et 59 au plateau 1.
- Cibles en trop : 225 (100 ajouté pour 99, sans corriger), 4,4 (le 8 de 3,6 + 8 pris pour des dixièmes), 5,2 (retenue oubliée
  dans 2,5 + 3,7).
- Indices, explications, titre et consigne : acceptés.

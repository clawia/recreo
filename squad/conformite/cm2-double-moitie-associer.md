# Texte : cm2-double-moitie-associer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-6)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-double-moitie-associer.yaml`, relu en entier à `07441886` (R9),
  puis le diff de `6f1ee87e`
- **Critères** : `criteres-prealables.md` (sections 2, 3, 12 et 15). Écran : `ecran-associer.md`
- **Verdict** : **VALIDE**, réserve levée le 2027-01-02
- **Couverture** : `MAT-CM2-15`, les quatre parts : double, moitié, × 5, × 50. Aucune part non servie

## Réserve levée (R8)

- **DOU-R1** (CC5), plateau 1, `indice` : « double la partie après la virgule » ramenait à 6,12 l'élève qui avait doublé 3 puis 6.
  `6f1ee87e` écrit le texte accepté d'avance, qui rappelle que dix dixièmes font une unité.

## Relu

- Les 20 paires sont justes, recalculées par script. Aucun nombre n'a plus de deux chiffres après la virgule.
- Cibles en trop : 6,12 (3,6 doublé de part et d'autre de la virgule), 2,5 (le 0,5 de 4,5 recopié), 10,2 (2 × 5 et 4 × 5
  accolés), 40 (0,4 × 100, moitié oubliée).
- Les autres indices, les explications, le titre et la consigne : acceptés.

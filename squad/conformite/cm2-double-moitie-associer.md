# Texte : cm2-double-moitie-associer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-6)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-double-moitie-associer.yaml`, `07441886`. Contenu neuf (R9), relu en entier
- **Critères** : `criteres-prealables.md` (sections 2, 3, 12 et 15). Écran : `ecran-associer.md`
- **Verdict** : **VALIDE SOUS RESERVE**
- **Couverture** : `MAT-CM2-15`, les quatre parts : double, moitié, × 5, × 50. Aucune part non servie

## Réserve

- **DOU-R1**, 2027-01-02 (CC5), plateau 1, `indice` : « double la partie après la virgule » est juste, mais l'élève qui a
  répondu 6,12 a doublé 3 puis 6 et croit l'avoir fait. Seule l'explication lui montre son erreur. Texte accepté d'avance :
  "Double la partie entière, puis les dixièmes ou les centièmes. Dix dixièmes font une unité."

## Relu

- Les 20 paires sont justes, recalculées par script. Aucun nombre n'a plus de deux chiffres après la virgule.
- Cibles en trop : 6,12 (3,6 doublé de part et d'autre de la virgule), 2,5 (le 0,5 de 4,5 recopié), 10,2 (2 × 5 et 4 × 5
  accolés), 40 (0,4 × 100, moitié oubliée).
- Les autres indices, les explications, le titre et la consigne : acceptés.

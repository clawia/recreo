# Texte : cm2-droite-decimaux

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07, story S7-5
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-droite-decimaux.yaml` et sa ligne de `catalogue.yaml`, `55a93e5e`
- **Source** : contenu neuf (R9), relu nombre par nombre, avant fusion. Relecture : `P1431`. Écran : `ecran-droite-graduee.md`
- **Critères** : `criteres-prealables.md` (sections 3 et 12 ; section 15, DC7, DC8, DL4 à DL7, CC1, CC6, CC7)
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CM2-10`, la part « placer », décimaux et fractions décimales

## Parts de la ligne non servies

- « Repérer » : donner le nombre d'une graduation montrée (`P1401`).
- Comparer, encadrer et ordonner ne sont pas demandés ici. Ils relèvent des paquets de S7-4.
- Aucune fraction sur 1 000 : elle ne peut pas s'écrire avec son espace (`P1430`). DL5 ne l'exige pas.

## Relu

- DL4 : 4 questions en centièmes, 6 en millièmes, 2 en dixièmes. 8 nombres sur 12 dépassent 1. Aucun pas en fraction.
- DL5 : trois fractions décimales (37/100, 238/100, 32/10), dont deux sur une droite en centièmes. Aucun zéro final inutile.
- DL6, CC6, CC7 : rangs, écritures à virgule et sauts des 12 explications recalculés par script : exacts. « un dixième »,
  « un centième », « un millième ». Aucune ne parle de virgule déplacée.
- 8,003 est compté depuis 8, écrit sur la droite, et non depuis 8,005, plus proche. DL6 le permet.
- CC1 : aucun item des droites du CM1. 12 valeurs différentes.
- Titre et consigne : acceptés.

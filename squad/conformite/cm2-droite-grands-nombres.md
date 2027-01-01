# Texte : cm2-droite-grands-nombres

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07, story S7-5
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-droite-grands-nombres.yaml` et sa ligne de `catalogue.yaml`, `55a93e5e`
- **Source** : contenu neuf (R9), relu nombre par nombre, avant fusion. Relecture : `P1431`. Écran : `ecran-droite-graduee.md`
- **Critères** : `criteres-prealables.md` (sections 3 et 12 ; section 15, DC1, DL1, DL6, DL7, CC1, CC7)
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CM2-02`, la part « placer » et, entre deux repères, « intercaler »

## Parts de la ligne non servies

- « Repérer » : donner le nombre d'une graduation montrée (`P1401`).
- Comparer, encadrer et ordonner ne sont pas demandés ici. Ils relèvent des paquets de S7-4.

## Relu

- DC1, T-2 : pas entiers, 10 graduations quand un repère a plus de 9 caractères, 11 sur la droite de 6 à 7 millions.
- DL1 : cinq pas (100 000 000, 10 000 000, 100 000, 10 000, 1). Une droite sur six part de 0. Les 11 nombres placés dépassent
  999 999. Le plus grand nombre écrit est 999 999 999.
- DL6, CC7 : départ, sens, pas et nombre de sauts des 11 explications recalculés par script : exacts. Le saut est nommé en mots.
- CC1 : aucun item des droites du CM1. 11 valeurs différentes. Milliers en U+00A0.
- Titre et consigne : acceptés.

## Remarque, sans effet sur le verdict

Six réponses sur 11 sont à la 3e ou à la 8e graduation, quatre à la 4e ou à la 9e. Aucun critère écrit ne borne ces places.

# Texte : cm1-formation-mots-associer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s08 (S8-6)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-formation-mots-associer.yaml` et sa ligne de `catalogue.yaml`, `7cca7597`.
  Contenu neuf (R9), relu en entier
- **Critères** : `criteres-prealables.md` (sections 2, 3 et 16, CS1 à CS8, ligne `-27`). Écran : `ecran-associer.md`
- **Verdict** : **REFUSE**
- **Couverture, une fois corrigé** : `FRA-CM1-27`, en entier

## Motif et correction attendue (`P1652`)

**Définition fausse (C1)**, plateau 2 : « décoller » est relié à « ne plus coller ». Décoller, c'est « détacher de son support ce
qui était collé » (Larousse). Un ruban usé ne colle plus, et personne ne l'a décollé.

Écrire l'élément « découdre » et la cible « défaire la couture ». Larousse : « défaire un vêtement, quelque chose qui était cousu ».
L'indice et l'explication (« dé- défait ») restent justes.

Rien d'autre n'est à changer. Au rejeu, je relis et je joue le plateau 2.

Proposition, sans effet sur le verdict : ajouter à l'explication du plateau 1 « Terrible est de la famille de terreur. », pour
que la cible en trop apprenne quelque chose.

## Relu

- Cinq plateaux de 5 paires : familles deux fois, préfixes, suffixes, du mot précis au mot général. Le `support` dit le lien (CS5).
- Les autres paires n'ont qu'un placement complet possible. « Terrible » et « merci » sont de fausses familles, en trop seulement.
- « re- » et « -ier » sont expliqués pour ces mots-là (« Ici », « ici »). Aucun faux préfixe.

# Texte : cm2-accords-nom-choix

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-7)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-accords-nom-choix.yaml` et sa ligne de `catalogue.yaml`, `73b17394`, puis `df42f303`.
  Contenu neuf (R9), relu en entier
- **Critères** : `criteres-prealables.md` (sections 2, 3, 12 et 15, CC1 à CC5, ligne `-31`). Écran : `ecran-choix.md`
- **Verdict** : **VALIDE** le 2027-01-02, après un refus le même jour (`e8e19559`, qui garde les motifs complets)
- **Couverture** : `FRA-CM2-31`. Classes qui varient (items 11 et 12), accord en genre, accord en nombre.

## Motifs levés

Textes de `df42f303` identiques aux textes acceptés d'avance, comparés par script, espaces comprises. Rien d'autre n'a changé dans le
paquet. Rejoué en entier aux trois fenêtres le 2027-01-02, jar construit depuis `63dc62a9`, sans défaut.

- **ACC-1** (E1, CC5) : au singulier, « souvent » et « beaucoup » sont les seules propositions qui ne bougent pas.
- **ACC-2** (C1) : l'explication donne deux exemples, plus de règle fausse pour « vieux ».
- **ACC-3** (C2) : « Des joueuses heureuses lèvent la coupe » est un accord dans le groupe nominal.

## Accepté

- Les 12 réponses sont justes, et aucun adjectif ne peut s'accorder avec deux noms.
- CC1 : 10 items sur 12 portent sur un mot en -al, -eau, -au ou -eux, pour un quart demandé.
- « bals » empêche d'appliquer « -aux » partout.
- Distracteurs : des formes qui existent ou des erreurs d'enfant (« chevals », « tuyaus », « joyeuxs »).
- Autres textes, titre et consigne : acceptés.

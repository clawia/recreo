# Texte : cm2-groupes-phrase-choix

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-7)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-groupes-phrase-choix.yaml` et sa ligne de `catalogue.yaml`, `73b17394`, puis `df42f303`.
  Contenu neuf (R9), relu en entier
- **Critères** : `criteres-prealables.md` (sections 2, 3, 12 et 15, CC1 à CC5, ligne `-23`). Écran : `ecran-choix.md`
- **Verdict** : **VALIDE** le 2027-01-02, après un refus le même jour (`e8e19559`, qui garde les motifs complets)
- **Couverture** : `FRA-CM2-23`. Sujet inversé (5 items), sujet avant le verbe (1), groupe verbal (3), groupe circonstanciel (3).

## Motif levé

Textes de `df42f303` identiques aux textes acceptés d'avance, comparés par script, espaces comprises. Rien d'autre n'a changé dans le
paquet. Rejoué en entier aux trois fenêtres le 2027-01-02, jar construit depuis `63dc62a9`, sans défaut.

- **GRP-1** (C5) : c'est « mon petit frère » qui prépare le repas.

## Accepté

- Les 12 réponses sont justes et chaque groupe est donné en entier.
- CC1 : 5 items sur 12 ont un sujet inversé, pour un quart demandé. « Ce qui est avant le verbe » ne suffit pas.
- Chaque groupe circonstanciel se supprime ou se déplace, comme le dit l'indice.
- Autres textes, titre et consigne : acceptés.

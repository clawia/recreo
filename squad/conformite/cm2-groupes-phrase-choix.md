# Texte : cm2-groupes-phrase-choix

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-7)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-groupes-phrase-choix.yaml` et sa ligne de `catalogue.yaml`, `73b17394`.
  Contenu neuf (R9), relu en entier
- **Critères** : `criteres-prealables.md` (sections 2, 3, 12 et 15, CC1 à CC5, ligne `-23`). Écran : `ecran-choix.md`
- **Verdict** : **REFUSE, premier refus**
- **Couverture** : `FRA-CM2-23`. Sujet inversé (5 items), sujet avant le verbe (1), groupe verbal (3), groupe circonstanciel (3).
  Rien n'est couvert avant la levée du refus.

## Motif du refus

- **GRP-1** (C5), item 6 : « ma petite sœur a préparé le repas ». Dans le même paquet, « Mon voisin répare son vélo » (item 7) et
  « Le jardinier taille les rosiers » (item 12). Le seul personnage qui cuisine est une fille, celui qui répare est un homme.

## Textes acceptés d'avance

Un champ absent ne change pas.

| Item | Champ | Texte |
|---|---|---|
| 6 | `enonce` | "« Ce matin, mon petit frère a préparé le repas. » Quel est le sujet ?" |
| 6 | `bonneReponse` | "mon petit frère" |
| 6 | `explication` | "C'est mon petit frère qui a préparé le repas." |

## Accepté

- Les 12 réponses sont justes et chaque groupe est donné en entier.
- CC1 : 5 items sur 12 ont un sujet inversé, pour un quart demandé. « Ce qui est avant le verbe » ne suffit pas.
- Chaque groupe circonstanciel se supprime ou se déplace, comme le dit l'indice.
- Autres textes, titre et consigne : acceptés.

# Texte : cm2-accords-nom-choix

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-7)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-accords-nom-choix.yaml` et sa ligne de `catalogue.yaml`, `73b17394`.
  Contenu neuf (R9), relu en entier
- **Critères** : `criteres-prealables.md` (sections 2, 3, 12 et 15, CC1 à CC5, ligne `-31`). Écran : `ecran-choix.md`
- **Verdict** : **REFUSE, premier refus**
- **Couverture** : `FRA-CM2-31`. Classes qui varient (items 11 et 12), accord en genre, accord en nombre. Rien n'est couvert avant la
  levée du refus.

## Motifs du refus

- **ACC-1** (E1, CC5), items 11 et 12, `indice` : « Mets toute la phrase au singulier ou au féminin : un mot ne bouge pas. » À l'item 11,
  au féminin, « Ces chiennes aboient souvent » : aucune des trois propositions ne bouge. L'item 12 est déjà au féminin. L'enfant
  qui choisit le féminin ne peut pas trouver.
- **ACC-2** (C1), item 8, `explication` : « Au féminin, les adjectifs en -eux font -euse. » C'est faux pour « vieux », qui fait « vieille ».
- **ACC-3** (C2), item 9 : « Les joueuses semblent heureuses » est un accord de l'attribut. C'est la ligne `-32`, pas l'accord dans
  le groupe nominal. L'indice, « Cherche le nom accompagné », ne s'y applique pas.

## Textes acceptés d'avance

Un champ absent ne change pas.

| Item | Champ | Texte |
|---|---|---|
| 8 | `explication` | "Courageux devient courageuse au féminin, comme joyeux devient joyeuse." |
| 9 | `enonce` | "« Des joueuses ___ lèvent la coupe. » (heureux)" |
| 11 et 12 | `indice` | "Mets toute la phrase au singulier : un mot ne bouge pas." |

## Accepté

- Les 12 réponses sont justes, et aucun adjectif ne peut s'accorder avec deux noms.
- CC1 : 10 items sur 12 portent sur un mot en -al, -eau, -au ou -eux, pour un quart demandé.
- « bals » empêche d'appliquer « -aux » partout.
- Distracteurs : des formes qui existent ou des erreurs d'enfant (« chevals », « tuyaus », « joyeuxs »).
- Autres textes, titre et consigne : acceptés.

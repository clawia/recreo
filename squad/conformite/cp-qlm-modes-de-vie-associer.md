# Texte : cp-qlm-modes-de-vie-associer

- **Juge** : `nadia-prof`, 2026-12-29, sprint s02
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-qlm-modes-de-vie-associer.yaml`, `4d1f361c`
- **Source** : `cp-qlm-modes-de-vie`. Contenu neuf (R9), relu plateau par plateau. Écran non jugé (R12)
- **Critères** : `criteres-prealables.md` (sections 3 et 8, M2)
- **Verdict** : **REFUSE**
- **Couverture** : `QLM-CP-16` reste non couverte.

## Motifs

1. **Q1, faits non vérifiables.** "Seulement" affirme que l'autre enfant ne fait pas la même chose, et son portrait n'en
   dit rien : le riz (Sanne), le vélo (Dara), les chaussons (Léa). Pour le riz, l'enfant doit deviner à partir du pays :
   c'est le stéréotype que cette forme devait éviter.
2. **Q2, lieu imprécis.** Temuulen vit "à la campagne, en Mongolie", Sofia "dans un village, au Portugal".
3. **C3, la grammaire donne la réponse.** "dort chez elle chaque soir" ne peut désigner que Sofia.

## Points signalés

- **Wikipédia en anglais : accepté** (Q5). Les sources sont un commentaire pour les adultes, et Q5 ne demande ni langue ni
  type de source. J'ai relu les pages citées le 2026-12-29 : elles portent les faits listés.
- **Traits inventés : acceptés** (Q2). Ils décrivent un enfant, pas un pays. Le commentaire du YAML qui le dit reste.

## Correction

Remplacer les supports et les catégories par les textes ci-dessous. Indices, explications, titre, consigne et
`consigneAdulte` : acceptés sans changement.

```yaml
plateaux:
  - support:
      - "Léa vit à Lyon, en France, dans un immeuble. Elle porte un cartable sur le dos. Elle va à l'école en métro. En classe, elle garde ses chaussures. À midi, elle mange à la cantine de l'école."
      - "Haruto vit à Osaka, au Japon, dans une maison. Il porte un cartable sur le dos. Il va à l'école à pied. En classe, il met des chaussons. À midi, il mange à l'école."
    categories:
      - nom: "Les deux"
        elements: ["mange à midi à l'école", "porte un cartable"]
      - nom: "Seulement Léa"
        elements: ["va à l'école en métro", "vit dans un immeuble"]
      - nom: "Seulement Haruto"
        elements: ["met des chaussons à l'école", "va à l'école à pied"]
  - support:
      - "Sanne vit à Amsterdam, aux Pays-Bas. Sa maison est un bateau sur un canal. Elle va à l'école à vélo. À midi, elle mange du pain. Elle aime lire."
      - "Dara vit à Kampong Phluk, au Cambodge, au bord d'une rivière. Sa maison est haute, sur des pilotis. Il va à l'école en barque. À midi, il mange du riz. Il aime lire."
    categories:
      - nom: "Les deux"
        elements: ["vit près de l'eau", "aime lire"]
      - nom: "Seulement Sanne"
        elements: ["vit sur un bateau", "va à l'école à vélo"]
      - nom: "Seulement Dara"
        elements: ["vit sur des pilotis", "mange du riz à midi"]
  - support:
      - "Temuulen vit près de Kharkhorin, en Mongolie. Sa famille a une yourte, une maison ronde. La semaine, il dort à l'internat de l'école. Il boit du lait."
      - "Sofia vit à Monsanto, un village du Portugal. Sa maison est en pierre. La semaine, elle dort à la maison. Elle boit du lait."
    categories:
      - nom: "Les deux"
        elements: ["boit du lait"]
      - nom: "Seulement Temuulen"
        elements: ["a une maison ronde", "dort à l'internat"]
      - nom: "Seulement Sofia"
        elements: ["a une maison en pierre", "dort à la maison la semaine"]
```

Sources à ajouter en commentaire : `https://en.wikipedia.org/wiki/Kharkhorin` (district de Mongolie) et
`https://en.wikipedia.org/wiki/Monsanto_(Idanha-a-Nova)` (village aux maisons de granit).

Ces textes sont acceptés d'avance, mot pour mot. Je relis le seul diff, puis je prononce la couverture.

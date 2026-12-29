# Texte : cm1-hda-decrire-associer

- **Juge** : `nadia-prof`, 2026-12-29, sprint s02
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-hda-decrire-associer.yaml`, `82cb1118`
- **Source** : `cm1-hda-decrire-lexique`. Contenu neuf (R9), relu plateau par plateau. Écran non jugé (R12)
- **Critères** : `criteres-prealables.md` (sections 3 et 8, M2)
- **Verdict** : **REFUSE**
- **Couverture** : `HDA-CM1-01` reste non couverte.

## Motifs

1. **M2h, l'indice n'aide pas à classer.** "Chaque mot doit se voir ou se rapporter à elle" ne dit pas ce qu'est un
   support, un format ou une matière. C'est pourtant le lexique que la ligne fait apprendre.
2. **C1, support et matière invérifiables.** Sur la reproduction, rien ne montre que les Moissonneurs sont peints sur du
   bois. Un enfant attentif peut ranger "peint sur du bois" dans "Ne va pas avec cette œuvre" sans avoir mal regardé.
3. **Texte alternatif neutre, injouable à l'oreille.** "Une reproduction d'œuvre à regarder attentivement" ne donne ni
   sujet, ni couleur, ni format. Ici la tâche est de classer les mots : décrire l'image ne donne pas la case.

## Relu et tenu

- H1 à H4 : œuvres au registre, 3 catégories sur 5 à chaque plateau, chacune au moins deux fois, 6 à 8 éléments.
- Notices du Metropolitan Museum relues le 2026-12-29 : estampe sur papier, huile sur chêne (119 x 162 cm), faïence, huile
  sur toile (45,7 x 40,6 cm).
- Les quatre reproductions regardées : couleurs et sujets justes, éléments en trop absents de l'œuvre.
- Catégories, éléments, explications, titre et consigne : acceptés sans changement.

## Correction

Ajouter `support` et remplacer deux champs à chaque plateau :

```yaml
plateaux:
  - illustration: "oeuvre-grande-vague"
    illustrationTexteAlternatif: "Une très haute vague bleue se dresse à gauche, avec une écume blanche. Dans le creux, des barques et leurs rameurs. Au loin, une petite montagne au sommet blanc."
    support: ["Fiche du musée : estampe, encre et couleurs sur papier."]
    indice: "Support : sur quoi l'œuvre est faite. Sujet : ce qu'elle montre. Lis aussi la fiche du musée."
  - illustration: "oeuvre-moissonneurs"
    illustrationTexteAlternatif: "Un grand champ de blé doré, dans un tableau plus large que haut. À gauche, des hommes fauchent. À droite, des gerbes sont debout. Sous un arbre, un groupe assis mange."
    support: ["Fiche du musée : huile sur bois de chêne, 119 cm de haut et 162 cm de large."]
    indice: "Support : sur quoi c'est peint. Format : la forme du tableau. Sujet : ce qu'il montre."
  - illustration: "oeuvre-hippopotame"
    illustrationTexteAlternatif: "Une statuette d'hippopotame, debout sur ses quatre pattes. Elle est bleue, avec des plantes dessinées en noir."
    support: ["Fiche du musée : faïence, 20 cm de long."]
    indice: "Matière : avec quoi l'objet est fait. Sujet : ce qu'il représente. Lis aussi la fiche du musée."
  - illustration: "oeuvre-jeune-femme-aiguiere"
    illustrationTexteAlternatif: "Une jeune femme en robe bleue et coiffe blanche ouvre une fenêtre. Elle tient une aiguière posée dans un plat. Le tableau est un peu plus haut que large."
    support: ["Fiche du musée : huile sur toile, 45,7 cm de haut et 40,6 cm de large."]
    indice: "Support : sur quoi c'est peint. Format : la forme du tableau. Matière : avec quoi c'est peint."
```

Ces textes sont acceptés d'avance, mot pour mot. Je relis le seul diff, puis je prononce la couverture.

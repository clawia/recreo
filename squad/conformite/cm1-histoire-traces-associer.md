# Texte : cm1-histoire-traces-associer

- **Juge** : `nadia-prof`, 2026-12-29, sprint s02
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-histoire-traces-associer.yaml`, `82cb1118`
- **Source** : `cm1-histoire-geographie-nommer-en-histoire`. Contenu neuf (R9), relu plateau par plateau. Écran non jugé (R12)
- **Critères** : `criteres-prealables.md` (sections 3 et 8, M2)
- **Verdict** : **REFUSE**
- **Couverture** : `HG-CM1-03`, déjà couverte par sa source.

## Motifs

1. **C3, la forme donne la réponse.** Aux trois plateaux, tous les éléments grecs commencent par "la fondation", tous les
   gaulois par "le mot" ou "la ville haute", tous les romains sont des constructions. L'enfant range des formules, sans
   histoire.
2. **C2, lignes fausses.** Le paquet déclare `HG-CM1-03` à `HG-CM1-08`. Aucun plateau ne parle des migrations, des rois, de
   la Révolution ou de l'Empire. `backlog.md` prévoit `HG-CM1-03` seule.
3. **M2h, l'indice n'aide pas.** Ses trois questions attendent en réponse les noms des trois cases. Pour Agde ou Antibes,
   rien ne permet à un élève de CM1 de décider.
4. **Vocabulaire.** Une fondation n'est pas une trace laissée, et "ville haute" désigne un quartier, pas une ville en
   hauteur.

Aucune erreur de fait trouvée. Revus en ligne le 2026-12-29 : Massalia, Agde, Antibes, Nice, Bibracte, Gergovie, la vigne,
la voie Domitienne, chêne, charrue et mouton. Les autres monuments romains et les épées sont acceptés sur mes
connaissances, sans source consultée.

## Correction

`lignesDeReferentiel: ["HG-CM1-03"]`, et `competence` : "Identifier les traces d'une occupation ancienne du territoire et ce
que les Gaulois, les Grecs et les Romains y ont laissé." Titre et consigne proposés : acceptés. Les plateaux deviennent :

```yaml
plateaux:
  - indice: "Les Gaulois vivaient là avant la conquête. Les Grecs sont venus par la mer. Les Romains ont conquis la Gaule."
    explication: "Chêne est un mot gaulois. Bibracte était une ville gauloise. Massalia, c'est Marseille."
    categories:
      - nom: "Les Gaulois"
        elements: ["le mot « chêne »", "Bibracte, ville sur un mont"]
      - nom: "Les Grecs"
        elements: ["Massalia, ville au bord de la mer", "Nice, ville au bord de la mer"]
      - nom: "Les Romains"
        elements: ["le pont du Gard", "les arènes de Nîmes"]
  - indice: "Les Gaulois vivaient là avant la conquête. Les Grecs sont venus par la mer. Les Romains ont conquis la Gaule."
    explication: "Charrue vient du gaulois. Les Grecs ont fondé Antibes et apporté la vigne."
    categories:
      - nom: "Les Gaulois"
        elements: ["le mot « charrue »", "Gergovie, ville sur un plateau"]
      - nom: "Les Grecs"
        elements: ["Antibes, ville au bord de la mer", "les premières vignes, venues par la mer"]
      - nom: "Les Romains"
        elements: ["la Maison Carrée de Nîmes", "le théâtre d'Orange"]
  - indice: "Les Gaulois vivaient là avant la conquête. Les Grecs sont venus par la mer. Les Romains ont conquis la Gaule."
    explication: "Mouton vient du gaulois. Le français vient du latin, la langue des Romains."
    categories:
      - nom: "Les Gaulois"
        elements: ["le mot « mouton »", "des épées en fer d'avant la conquête"]
      - nom: "Les Grecs"
        elements: ["Agde, ville au bord de la mer"]
      - nom: "Les Romains"
        elements: ["la voie Domitienne", "les arènes d'Arles", "le latin, d'où vient le français"]
```

Ces textes sont acceptés d'avance, mot pour mot. Je relis le seul diff.

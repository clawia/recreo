# Texte : cm2-multiples-diviseurs

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-4)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-multiples-diviseurs.yaml` et sa ligne de `catalogue.yaml`, `0e1fed06`
- **Source** : contenu neuf (R9), relu en entier. Écran : `ecran-choix.md`
- **Critères** : `criteres-prealables.md` (sections 3, 12 et 15, CC1 à CC7, ligne `-03`)
- **Verdict** : **VALIDE SOUS RESERVE**
- **Couverture** : `MAT-CM2-03`. Toutes les parts : diviseurs (items 1 à 5), diviseurs communs (6 à 8), multiples
  communs (9 à 12), multiples (13). Les critères de divisibilité par 2, 5 et 10 sont dans `cm2-multiples-diviseurs-classer`.

## Réserve

- **MDI-R1** (C2, niveau) : les items 4 et 5 demandent **tous** les diviseurs de 45 et de 36. Le programme (p. 9) s'arrête à 30 :
  « Déterminer tous les diviseurs d'un nombre entier inférieur ou égal à 30 ». Jusqu'à 100, il demande seulement « des
  diviseurs ». Ma section 15 et l'intitulé de la ligne ne le disaient pas (`P1423`) : réserve, pas refus. À remplacer par :

```yaml
  # produit 4 × 5 oublié / 1 et le nombre oubliés
  - enonce: "Quelle liste donne tous les diviseurs de 20 ?"
    bonneReponse: "1, 2, 4, 5, 10, 20"
    distracteurs: ["1, 2, 10, 20", "2, 4, 5, 10"]
    indice: "Cherche les produits qui donnent ce nombre, en partant de 1 fois le nombre."
    explication: "20 = 1 × 20 = 2 × 10 = 4 × 5."
  # 4 compté deux fois / 1 et 16 oubliés
  - enonce: "Combien de diviseurs le nombre 16 a-t-il ?"
    bonneReponse: "5"
    distracteurs: ["6", "3"]
    indice: "Cherche les produits qui donnent ce nombre, en partant de 1 fois le nombre."
    explication: "Les diviseurs sont 1, 2, 4, 8 et 16."
```

Ces textes sont acceptés d'avance, mot pour mot, espaces U+00A0 comprises. Ils sont recalculés par script et joués aux trois
fenêtres, sans défaut. Je relis le seul diff.

## Relu

- Les 13 réponses sont recalculées, et une seule proposition convient à chaque item.
- Distracteurs : multiple pris pour diviseur, reste oublié, 1 ou le nombre oublié, diviseur d'un seul des deux nombres.
- Diviseurs communs de nombres jusqu'à 30, multiples communs de nombres inférieurs à 15 : tenu.
- Indices, autres explications, titre et consigne : acceptés.

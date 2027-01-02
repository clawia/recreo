# Texte : cm2-faits-numeriques-associer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-6)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-faits-numeriques-associer.yaml`, relu en entier à `07441886` (R9),
  puis le diff de `6f1ee87e`
- **Critères** : `criteres-prealables.md` (sections 2, 3, 12 et 15). Écran : `ecran-associer.md`
- **Verdict** : **VALIDE**, après un premier refus sur `07441886` (`P1442`)
- **Couverture** : `MAT-CM2-11`, les quatre parts : tables, moitiés, relations entre fractions, écritures décimales. Aucune part
  non servie

## Motifs du premier refus, levés

- **FAI-1** (M2h), plateau 3, `indice` : « un demi vaut deux quarts » place l'élément « 2 fois 1/4 » sur 1/2. Un indice de
  plateau ne place aucun élément.
- **FAI-2** (C1), consigne du jeu dans `catalogue.yaml` : au plateau 4, « 1/2 » et 0,5 ne sont pas un calcul et son résultat,
  mais deux écritures du même nombre. « Relie chaque calcul à son résultat. » y est faux.

## Textes acceptés d'avance

Recopiés mot pour mot dans `6f1ee87e`, aucun autre champ ne change.

| Fichier | Champ | Texte |
|---|---|---|
| `cm2-faits-numeriques-associer.yaml` | plateau 3, `indice` | "Dessine une barre. Partage-la en deux parts égales, puis partage encore chaque part en deux." |
| `catalogue.yaml` | jeu `associer-faits-numeriques-cm2`, `consigne` | "Relie ce qui est égal." |

## Accepté

- Les 23 paires sont justes, recalculées par script, et les cibles d'un plateau sont toutes différentes (CC3).
- CC1 : 6 éléments sur 23 sont des moitiés de nombres impairs, pour un quart demandé.
- Cibles en trop : 63 (9 × 7 au lieu de 9 + 7), 6 (le 0,5 oublié), 1/3 (1/2 + 1/4 compté 2/6), 0,4 (1/4 lu 0,4).
- Les indices des plateaux 1, 2 et 4, les quatre explications et le titre.

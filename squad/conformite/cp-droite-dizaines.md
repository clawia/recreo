# Texte : cp-droite-dizaines

- **Juge** : `nadia-prof`, 2026-12-31, sprint s04
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-droite-dizaines.yaml` et sa ligne de `catalogue.yaml`, `776e13d1`
- **Source** : contenu neuf (R9), relu nombre par nombre, avant fusion. Écran non jugé (R12)
- **Critères** : `criteres-prealables.md` (section 3, M7a, M7f, M7i)
- **Verdict** : **REFUSE** pour DIZ-1 (`P1105`)
- **Couverture** : `MAT-CP-02`, déjà couverte. Exercice de plus, non prononcé tant que le paquet est refusé.

## Motif du refus

- **DIZ-1** (C1), les 9 explications : "20 vient juste après 10" est faux, c'est 11. "40 vient juste avant 50" est faux
  aussi, c'est 49. La phrase n'est vraie que de 10 en 10, et elle ne le dit pas. `cp-droite-jusqu-a-20` emploie les mêmes
  mots pour le nombre suivant : l'enfant qui joue aux deux reçoit deux règles contraires.

## Textes acceptés d'avance

Seul le champ `explication` change.

| `nombre` | `explication` |
|---|---|
| 20 | "20 vient juste après 10 quand on compte de 10 en 10." |
| 30 | "30 vient juste après 20 quand on compte de 10 en 10." |
| 50 | "50 vient juste après 40 quand on compte de 10 en 10." |
| 70 | "70 vient juste après 60 quand on compte de 10 en 10." |
| 80 | "80 vient juste après 70 quand on compte de 10 en 10." |
| 10 | "10 vient juste après 0 quand on compte de 10 en 10." |
| 40 | "40 vient juste avant 50 quand on compte de 10 en 10." |
| 60 | "60 vient juste après 50 quand on compte de 10 en 10." |
| 90 | "90 vient juste avant 100 quand on compte de 10 en 10." |

## Accepté

- M7a : deux droites de 0 à 100, de 10 en 10, 11 graduations. Rang de chaque nombre recalculé par script.
- M7f : 9 valeurs différentes, 9 questions. M7i : deux puis trois nombres écrits, aucun nombre demandé parmi eux.
- Titre et consigne.

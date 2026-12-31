# Texte : cm1-droite-entiers

- **Juge** : `nadia-prof`, 2026-12-31, sprint s04
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-droite-entiers.yaml` et sa ligne de `catalogue.yaml`, `776e13d1`
- **Source** : contenu neuf (R9), relu nombre par nombre, avant fusion. Écran non jugé (R12)
- **Critères** : `criteres-prealables.md` (section 3, M7b, M7f, M7i, M7p)
- **Verdict** : **REFUSE** pour DRE-1 (`P1106`)
- **Couverture** : `MAT-CM1-01`, déjà couverte. Exercice de plus, non prononcé tant que le paquet est refusé.

## Motif du refus

- **DRE-1** (M7p), les 8 explications des nombres à partir de 6 300 : les milliers y ont une espace simple, "700 000" peut
  donc être coupé en fin de ligne. `LectureDroites` rend insécable l'espace des repères et des nombres, pas celle de
  l'explication : `TypeDePaquet.insecable` ne traite que la ponctuation double et les guillemets.

Mettre U+00A0 dans les nombres des 8 explications suffit à lever le refus.

## Textes acceptés d'avance

Conseillés, sans être un motif de refus : le texte actuel donne le pas, mais pas comment trouver le trait depuis un nombre
écrit. Seul le champ `explication` change. L'espace des milliers est ici U+00A0, à copier telle quelle.

| `nombre` | `explication` |
|---|---|
| 200 000 | "200 000 est à 2 sauts de 100 000 après 0." |
| 700 000 | "700 000 est à 2 sauts de 100 000 après 500 000." |
| 900 000 | "900 000 est à 1 saut de 100 000 avant 1 000 000." |
| 32 000 | "32 000 est à 2 sauts de 1 000 après 30 000." |
| 37 000 | "37 000 est à 3 sauts de 1 000 avant 40 000." |
| 39 000 | "39 000 est à 1 saut de 1 000 avant 40 000." |
| 420 | "420 est à 2 sauts de 10 après 400." |
| 480 | "480 est à 2 sauts de 10 avant 500." |
| 6 300 | "6 300 est à 3 sauts de 100 après 6 000." |
| 6 800 | "6 800 est à 2 sauts de 100 avant 7 000." |

## Accepté

- M7p, le reste : quatre pas (100 000, 1 000, 100, 10), et trois droites sur quatre ne partent pas de 0.
- M7b et M7i : 11 graduations, deux ou trois nombres écrits, aucun nombre demandé parmi eux. Rangs recalculés par script.
- M7f : 10 valeurs différentes, 10 questions.
- Titre et consigne.

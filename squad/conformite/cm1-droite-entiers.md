# Texte : cm1-droite-entiers

- **Juge** : `nadia-prof`, 2026-12-31, sprint s04
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-droite-entiers.yaml` et sa ligne de `catalogue.yaml`, `c860ba79`
- **Source** : contenu neuf (R9), relu nombre par nombre, avant fusion. Écran : `ecran-droite-graduee.md`
- **Critères** : `criteres-prealables.md` (section 3, M7b, M7f, M7i, M7p)
- **Verdict** : **VALIDE SOUS RESERVE** de DRE-R1. DRE-1 (`P1106`), motif du refus rendu sur `776e13d1`, est levé
- **Couverture** : `MAT-CM1-01`, déjà couverte. Exercice de plus.

## Réserve

- **DRE-R1** (C1), doute F3 du relecteur, retenu : "Les grands nombres sur la droite" annonce de grands nombres, et deux questions sur
  dix placent 420 et 480. Le paquet en a besoin (M7p), c'est le titre qui change. Texte accepté d'avance, dans `catalogue.yaml` :
  "Les nombres entiers sur la droite". Il distingue aussi ce jeu de celui des fractions.

## Relu

- DRE-1 (M7p) : tous les milliers des explications ont une espace U+00A0, aucune espace simple entre deux chiffres.
- Explications : les 10 comptent les sauts depuis un nombre écrit sur la droite. Départ, pas, sens et nombre de sauts
  recalculés par script : exacts.
- M7p, le reste : quatre pas (100 000, 1 000, 100, 10), et trois droites sur quatre ne partent pas de 0.
- M7b et M7i : 11 graduations, deux ou trois nombres écrits, aucun nombre demandé parmi eux. Rangs recalculés par script.
- M7f : 10 valeurs différentes, 10 questions.
- Consigne : acceptée. Titre : DRE-R1.

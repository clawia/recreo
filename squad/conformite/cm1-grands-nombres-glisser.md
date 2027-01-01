# Texte : cm1-grands-nombres-glisser

- **Juge** : `nadia-prof`, 2026-12-30, sprint s03, puis 2027-01-02, story S7-8
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-grands-nombres-glisser.yaml`, `d1532068`, puis plateau 4 et `competence` à `c06df2dc`
- **Source** : `cm1-grands-nombres`. Contenu neuf (R9), relu plateau par plateau. Écran : `ecran-glisser-deposer.md`
- **Critères** : `criteres-prealables.md` (sections 3, 5 (M5), 9 et 15)
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CM1-01`, déjà couverte. Exercice de plus.

## Relu

- Ordre des 5 plateaux recalculé par script : strictement croissant partout (M5e).
- Espace insécable entre les classes : vérifiée dans les éléments par script.
- Explications exactes. « Le nombre qui a le plus de chiffres est le plus grand » est vrai pour des entiers, seuls nombres
  du paquet.
- Titre et consigne proposés : acceptés.

## S7-8 : plateau 4

- MI1, MI2 : le diff avec `de1d4f87` ne touche que `competence`, le cinquième élément et l'explication, aux valeurs acceptées. Ni
  « million » ni 1 000 000.
- MI4 : `ControleDesItemsTest#aucunItemNEstCoupeNiSuperpose` sur les quatre paquets de la story, 1 test passé.
- 99 999 < 999 000 < 999 090 < 999 900 < 999 999. L'explication est juste : 99 999 a cinq chiffres, les quatre autres en ont six.
- MI5 : jar construit depuis `c06df2dc`, 8, 6 et 12 parties aux trois fenêtres d'`ADR-0009`. À chacune, le plateau 4 est trouvé du
  premier coup, trouvé après trois erreurs différentes (99 999 en dernier, 99 999 après 999 000, 999 090 et 999 900 inversés) et
  révélé par deux suites de trois erreurs. L'indice s'affiche après chaque erreur, l'explication à la fin du plateau. Partie
  finie au troisième plateau, plateaux révélés relus dans l'ordre.

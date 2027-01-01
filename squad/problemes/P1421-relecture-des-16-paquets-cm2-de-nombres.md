# P1421 - Relecture des 16 paquets CM2 de nombres : écarts de langue et de clarté
- Statut : résolu
- Trouvé par `relecteur-pedagogique`, le 2027-01-02, au sprint 7
- Propriétaire : `marc-dev`

## Symptôme

Relecture des 16 `cm2-*.yaml`. Les résultats et les écritures en lettres, relus à la main, sont exacts (CC7). Restent les
écarts ci-dessous. Les textes proposés gardent des espaces insécables dans les milliers et avant `?`, `:` et `;`.
Les items et les plateaux sont numérotés à partir de 1 dans chaque fichier.

### Typographie

| N° | Fichier | Item, champ | Texte proposé |
|---|---|---|---|
| E1 | les 16 `cm2-*` | tous les textes avec `?`, `:` ou `;` | U+00A0 avant le signe, à la place de l'espace simple |

### Langue

| N° | Fichier | Item, champ | Actuel | Texte proposé |
|---|---|---|---|---|
| E2 | `cm2-decimaux-unites` | 10, `explication` | "dépasse la moitié entre 12 et 13" | "12,503 dépasse 12,5, le milieu entre 12 et 13." |
| E3 | `cm2-decimaux-unites` | 12, `explication` | "n'atteint pas la moitié entre 23 et 24" | "23,499 n'atteint pas 23,5, le milieu entre 23 et 24." |
| E4 | `cm2-decimaux-comparer` | 4, `explication` | "4 dixièmes sont moins que 5" | "45/100 s'écrit 0,45 : 4 dixièmes, c'est moins que 5 dixièmes." |
| E5 | `cm2-decimaux-comparer` | 5, `explication` | "3 dixièmes sont plus que 0" | "308/1 000 s'écrit 0,308 : il a 3 dixièmes et 0,038 en a 0." |
| E6 | `cm2-decimaux-comparer` | 7, `explication` | "a dépassé 5,2" | "5,284 dépasse 5,2 et n'atteint pas 5,3." |

### Clarté

| N° | Fichier | Item, champ | Motif | Texte proposé |
|---|---|---|---|---|
| E7 | `cm2-decimaux-comparer` | 4, 5, 6, 12, 13, `indice` | une fraction ne s'écrit pas "avec une virgule" | "Écris la fraction décimale sous forme de nombre à virgule." |
| E8 | `cm2-decimaux-glisser` | plateau 4, `indice` | même motif | "Écris chaque fraction sous forme de nombre à virgule." |
| E9 | `cm2-decimaux-glisser` | plateau 4, `explication` | virgules de liste et virgules décimales se confondent | "Les nombres valent 0,009 ; 0,02 ; 0,3 ; 0,305 et 0,31." |
| E10 | `cm2-comparer-entiers` | 4 à 7, `indice` | les zéros manquent, la méthode ne se suit pas | "Garde les chiffres jusqu'au rang demandé et mets des 0 après. Pour l'autre borne, ajoute 1 à ce rang." |
| E11 | `cm2-comparer-entiers` | 1, `explication` | "et 9 centaines de mille contre 0" est elliptique | "45 900 000 et 45 090 000 ont huit chiffres : aux centaines de mille, 9 est plus grand que 0." |
| E12 | `cm2-comparer-entiers` | 12, `explication` | "40 millions" désigne 40 500 000 | "4 500 000 a sept chiffres. Ensuite, 40 500 000 est plus petit que 45 000 000." |
| E13 | `cm2-grands-nombres` | 8, `explication` | la règle d'accord n'est pas dite | "Million est un nom, donc « cent » prend un s : deux cents millions. Devant mille, il n'en prend pas : deux cent mille." |
| E14 | `cm2-grands-nombres` | 10 à 14, `indice` | aucun tableau n'est affiché | "Place chaque chiffre dans un tableau de numération : millions, mille, unités." |
| E15 | `cm2-grands-nombres-associer` | plateaux 1 à 3, `explication` | "première classe" se lit aussi comme la classe des unités | "Le mot millions suit la classe des millions, le mot mille suit la classe des mille." |
| E16 | `cm2-fractions-ecrire` | 6, `enonce` | "d'une autre" ne dit pas que la bande est identique | "L'unité est une bande de 32 parts égales. Une bande entière et 5 parts d'une autre bande identique sont coloriées. Quelle fraction est coloriée ?" |
| E17 | `cm2-fractions-ecrire` | 7, `explication` | "58/27, c'est 54/27" se lit comme une égalité fausse | "58/27, c'est 54/27 et encore 4/27, soit 2 unités et 4/27." |
| E18 | `cm2-fractions-ecrire` | 11, `enonce` | "parts d'unités identiques" ne se comprend pas | "Des unités identiques sont partagées en 36 parts égales. On prend 43 parts. Quelle somme est égale à la fraction obtenue ?" |
| E19 | `cm2-fractions-entier-associer` | plateau 1, `explication` | comme E17 | "53/25, c'est 50/25 et encore 3/25, soit 2 unités et 3/25." |
| E20 | `cm2-fractions-entier-associer` | plateau 3, `explication` | comme E17 | "71/35, c'est 70/35 et encore 1/35, soit 2 unités et 1/35." |
| E21 | `cm2-fractions-comparer` | 1 et 2, `indice` | énumération bancale | "Regarde les dénominateurs et les numérateurs, puis compare à 1/2 ou à 1." |
| E22 | `cm2-fractions-comparer` | 1, `explication` | "17 parts, c'est le plus" est incomplet | "Les parts ont la même taille : 17 parts, c'est le plus grand nombre de parts." |
| E23 | `cm2-multiples-diviseurs-classer` | plateau 3, noms des catégories | "De 5, pas de 10" ne dit pas "multiple" | "Multiple de 5, pas de 10" et "Multiple de 2, pas de 10", avec contrôle d'écran |
| E24 | `cm2-multiples-diviseurs` | 13, `indice` | la table ne s'arrête pas à 39 | "Récite la table de 13 : 13, 26, 39..." |

### Doute de fond, hors texte lu par l'enfant

| N° | Fichier | Item | Doute |
|---|---|---|---|
| D1 | `cm2-fractions-calculer` | 1, commentaire | "dénominateurs multipliés, numérateurs non changés" donne 2/6, pas le distracteur 1/6 : l'erreur visée (CC4) n'est pas nommée |

## Preuve

Lecture des fichiers à `e4888bfa`. Pour E1, comptage dans `contenu/` : les `cm2-*` n'ont aucune espace insécable avant
`?`, `:` ou `;` ; les `cm1-*` en ont 699 avant `?` et 186 avant `:`.

## Cause

Contenu neuf, non relu avant ce passage.

## Correction

E1 à E24 appliqués par `marc-dev`. D1 : le distracteur `1/6` devient `2/6`, erreur nommée « dénominateur commun trouvé,
numérateurs non changés ».

Vérification locale : `JeuxJouablesTest` (1 032 tests), `CatalogueYamlTest` (225) et `ControleDesItemsTest` sur les
16 paquets, verts. Pas encore de run CI.

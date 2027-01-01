# ADR-0018 - Règles de la droite graduée au CM2

- **Date** : 2027-01-01
- **Auteur** : `theo-archi`
- **Statut** : Acceptée
- **Remplace** : au CM2 seulement, les lignes M7b et M7q du tableau des refus d'`ADR-0016`. Le reste d'`ADR-0016` reste en
  vigueur, au CM2 compris

## Contexte

Le code applique M7b et M7q au CM2 : une droite en fractions va de 0 à 1, et un pas à virgule vaut 0,1. `MAT-CM2-05` et
`MAT-CM2-10` demandent des fractions supérieures à 1, des centièmes et des millièmes (`P1173`). Au-delà de 1, le nombre de
parts de la droite n'est plus celui de l'unité, et le tiers de M7q ne contrôle plus rien (`P1491`).

`nadia-prof` a fixé les règles DC1 à DC8, avec une droite acceptée et une refusée pour chacune : section 15 de
`squad/conformite/criteres-prealables.md`. Cet ADR ne les recopie pas. Il fixe ce que le code doit en lire.

## Décision

1. **Les règles sont dans `Paquet`**, comme M7b et M7q. `QuestionASituer` ignore le niveau et ne change pas. Le schéma des
   paquets et les règles du CP et du CM1 ne changent pas.
2. **La forme d'une droite se lit sur l'écriture de son pas**, jamais sur sa valeur ni sur ses nombres : `/` donne une
   fraction, une virgule donne un pas à virgule, le reste est entier. `1/10` et `0,1` ont la même valeur et deux formes.
   Un pas `12/4` est une fraction, que DC2 refuse.
3. **Ce qui se compare par l'écriture, et par la valeur :**

   | Par l'écriture | Par la valeur |
   |---|---|
   | « s'écrit en entier », « s'écrit en fraction », « s'écrit à virgule » (DC1, DC3, DC4, DC8) | le pas à virgule : `0,10` vaut `0,1` (DC7) |
   | `1/b` : `2/10` est refusé (DC2) | le départ à 0 (DC3) |
   | les dénominateurs (DC6, DC8) | le nombre strictement supérieur à 1 (DC5) |

4. **DC4 à DC6 ne visent que les droites à pas en fraction.** Une fraction décimale placée sur un pas à virgule ne les
   déclenche pas (DC8). Au CM1, une fraction placée suffit toujours à déclencher M7q.
5. **Le nombre de parts est celui de l'unité** (DC6) : 1 divisé par le pas. Ce calcul sert aussi au CM1, où il ne change
   rien : de 0 à 1, les deux nombres sont égaux.
6. **La borne b <= 10 de DC2 n'est pas codée.** Une droite de 0 à un entier, 1 au moins, par 1/b a b + 1 graduations au moins :
   au-delà de 10, la règle des 11 graduations ou DC3 la refuse déjà. Aucun test ne pourrait isoler cette borne.
   `b >= 2` est codée : de 0 à 10 par `1/1`, rien d'autre ne refuse.
7. **Ordre des refus** : DC1 à DC4, DC7 et DC8 par question, puis les règles communes (7 valeurs, pas deux nombres égaux), puis
   DC6, puis DC5. DC6 passe avant DC5 : un paquet qui enfreint les deux garde le message que les tests attendent déjà. Chaque refus
   nomme le CM2 (NV4).

## Règles exécutables

Dans le commit du code. Les paquets à recopier sont ceux de la section 15.

| Règle | Où |
|---|---|
| DC1 à DC8 : la droite limite acceptée, la première refusée, et le refus nomme le CM2 | `CatalogueYamlTest` |
| `P1491` : de 0 à 2, en quarts, tiers et cinquièmes qui ne placent que leur dénominateur, refusé | `CatalogueYamlTest` |
| `0,10` accepté comme `0,1` ; `1/1` et `2/10` refusés | `CatalogueYamlTest` |
| Une fraction décimale sur un pas à virgule n'entre ni dans DC5 ni dans DC6 | `CatalogueYamlTest` |
| Les cas du CP et du CM1 ne sont pas modifiés | `CatalogueYamlTest` |
| Une droite limite de chaque forme neuve tient aux fenêtres d'`ADR-0009` | `ControleDesItemsTest`, paquet fictif |

## Conséquences

- Le paquet CM2 de 0 à 1 accepté jusqu'ici est refusé par DC5. La section 15 donne les tests à changer.
- Avec 11 graduations au plus, une droite couvre un dixième en centièmes et un centième en millièmes. Les quarts de 0 à 3
  restent refusés.
- La largeur des repères n'est pas une règle du chargement : 11 graduations avec un repère de 10 caractères passent
  `Paquet` et sont refusées par `ControleDesItemsTest` (T-2).
- DL1 à DL7 se jugent à la lecture.

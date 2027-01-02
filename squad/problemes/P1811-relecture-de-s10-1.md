# P1811 - Relecture des textes de S10-1
- Statut : résolu
- Trouvé par `relecteur-pedagogique`, le 2027-01-02, au sprint 10 (S10-1)
- Propriétaire : `marc-dev`, verdict `nadia-prof`

## Symptôme

Relecture des sept paquets et de leurs entrées de catalogue à `1ea1c6d1`. Catalogue : aucun écart. Restent ouverts :

| N° | Paquet | Écart | Texte proposé |
|---|---|---|---|
| R1 | `cm1-hasard-classer`, plateau 1 | « Le feutre que Léa choisit » : on ne peut pas le connaître avant, alors que l'indice demande « Peut-on connaître le résultat avant de commencer ? » (CU2). L'explication oublie aussi le jour | Élément : « Le nombre de jours d'une semaine ». Explication : « Au dé, à la pièce et à la carte cachée, on ne peut pas savoir à l'avance. Un calcul ou le calendrier, si. » |
| R2 | `cm1-probabilites-comparer-classer`, plateau 3 | Catégories elliptiques | « Moins d'une chance sur deux », « Plus d'une chance sur deux », à contrôler à l'écran |
| R3 | `cm1-longueurs-masses-relier`, plateau 4 | Le ballon de football est donné à 400 g, sous la plage de la loi 2 (410 à 450 g) | Cible et explication : « 450 g » |
| R4 | `cm1-longueurs-masses-relier`, sources | Porte de 204 cm sans source consultée | Aucun |

## Preuve

- Sources de `FRA-CM1-26` : les douze sens concordent avec l'Académie, 9e édition, consultée ce jour.
- Sources de `MAT-CM1-34` : état de chacune dans le commentaire du YAML. La plupart sont des articles de Wikipédia et non
  les organismes cités de mémoire (ITF, ITTF, FIBA, World Athletics, World Aquatics, FIPJP, IGN, Ville de Paris).
- Après correction : `CatalogueYamlTest`, `PaquetTest`, `RayonsTest` verts ; contrôle d'écran vert sur les six paquets
  autres que `cm1-variables-invariables-classer`, non modifié.

## Cause

Contenu neuf.

## Correction

Corrigé dans le commit de cette fiche :

- `cm1-mots-composer-puzzle` : « Qui a beaucoup de chagrin » admettait « malheureux » et « malheureuse » avec les tuiles ;
  énoncé « Se dit d'un garçon qui a beaucoup de chagrin ». Explications d'« embarquement » et de « plongeon ».
- `cm1-ordre-grandeur-choix` : « quel résultat » au lieu de « quel nombre » (2 items), indice de 902 - 397.
- `cm1-probabilites-comparer-classer` : accord dans l'indice du plateau 5.
- `cm1-hasard-classer` : « Le 7 et le 0 ne sont pas sur le dé ».
- `cm1-mot-inconnu-choix` : phrase commençant par « chevrier » ; source consultée.
- `cm1-longueurs-masses-relier` : commentaire des sources.

Tranché par `nadia-prof`, appliqué dans `897dd751` :

- R1, R2, R3 : textes proposés retenus. R2 tient sur trois lignes à 640 px et deux en paysage, sans coupure de mot.
- R4 : porte à 2 m gardée sans source, ordre de grandeur.

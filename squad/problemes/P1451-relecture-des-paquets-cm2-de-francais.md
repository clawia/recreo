# P1451 - Relecture des douze paquets de français du CM2 : neuf écarts
- Statut : résolu
- Trouvé par `relecteur-pedagogique`, le 2027-01-02, au sprint 7 (S7-7)
- Propriétaire : `lea-dev`

## Symptôme

Textes à `8e63c0dc`. Les textes proposés gardent les espaces U+00A0 dans les guillemets et avant la ponctuation double.

| N° | Fichier, champ | Texte actuel | Texte proposé | Motif |
|---|---|---|---|---|
| E1 | `cm2-mots-sens-associer`, les 18 `element` | le mot étudié n'est pas désigné : « Le lion dévore sa proie. » | le mot entre guillemets dans chaque phrase : « dévore », « dévore », « racines », « racine », « clé », « clé », « sommet », « sommet », « froide », « froid », « poids », « poids », « fruit », « fruit », « brille », « brille », « cœur », « cœur ». Exemple : « Le lion « dévore » sa proie. » | Critères de S7-7 : le mot à analyser est nommé ou recopié |
| E2 | `cm2-relations-mots-choix`, trois `enonce` | « de « avare » », « de « accepter » », « de « impossible » » | « d'« avare » », « d'« accepter » », « d'« impossible » » | Élision devant une voyelle |
| E3 | `cm2-relations-mots-choix`, « ver », `explication` | « Le verre sert à boire, vert est une couleur. » | « Le verre sert à boire et le vert est une couleur. » | Deux phrases jointes par une virgule, « vert » sans article |
| E4 | `cm2-attribut-objet-classer`, les trois `indice` | « Regarde le verbe : le groupe dit-il comment est le sujet, ou sur qui porte l'action, avec ou sans préposition ? » | « Regarde le verbe : le groupe dit-il ce qu'est ou comment est le sujet, ou bien sur quoi porte l'action, avec ou sans préposition ? » | « le maire » et « ma voisine » ne disent pas comment est le sujet ; « la cour » ou « la mer » ne sont pas « qui » |
| E5 | `cm2-attribut-objet-classer`, plateau 1, `explication` | « Le COI est relié au verbe par « à » ou « de ». » | « Le complément d'objet indirect est relié au verbe par « à » ou « de ». » | « COI » n'est écrit en entier nulle part à côté du sigle |
| E6 | `cm2-circonstanciels-classer`, plateau 2, `explication` | « Le même petit mot peut changer de sens : « dans une heure » dit quand, « après le pont » dit où. » | « Un même petit mot peut changer de sens : « après le pont » dit où, « après le repas » dit quand. » | Les deux exemples portent deux mots différents |
| E7 | `cm2-pronoms-classer`, plateau 2, `indice` | « La première personne parle, à la deuxième on parle, de la troisième on parle. » | « La 1re personne est celle qui parle, la 2e celle à qui on parle, la 3e celle dont on parle. » | Deux fois « on parle » avec un complément rejeté en tête : la phrase ne se comprend pas à la première lecture |
| E8 | `cm2-pronoms-classer`, plateau 1, `explication` | « Le sujet fait l'action et commande le verbe. Le pronom complément la reçoit, souvent placé avant le verbe. » | « Le pronom sujet commande l'accord du verbe. Le pronom complément complète le verbe et se place souvent avant lui. » | Doute de fond : dans « Mon frère me prête son vélo » et « Le maître leur parle », le pronom ne reçoit pas l'action au sens que l'enfant comprend |
| E9 | `catalogue.yaml`, `choix-relations-mots-cm2`, `titre` | « La famille des mots » | « Les liens entre les mots » | Une « famille de mots » réunit les mots d'un même radical ; le paquet porte aussi sur les synonymes, antonymes et homonymes |

## Preuve

- Lecture des douze YAML et des douze entrées de `catalogue.yaml`.
- U+00A0 : recherche par script dans les chaînes entre guillemets doubles des douze paquets et des douze entrées, aucun
  manque devant `? ! ; :` ni à l'intérieur de « ».
- Sens de `cm2-mots-sens-associer`, le 2027-01-02 : les 18 sens et les 3 cibles en trop ont une définition correspondante
  dans le Wiktionnaire français (dévorer, racine, clé, sommet, froid, poids, fruit, briller, cœur). Le TLFi
  (`cnrtl.fr/definition`) a été interrogé par mots-clés sur la première entrée de chaque mot, sans lecture des articles.
  Larousse, Robert et le dictionnaire de l'Académie n'ont pas été consultés. Aucun des sens retenus ne convient à l'autre
  phrase du même mot (jugement de lecture).

## Cause

Non établie.

## Correction

`lea-dev`, le 2027-01-02 : E1 à E7 et E9 appliqués avec les textes proposés. E8, formulation retenue pour que « lui »
ne puisse pas se lire comme le pronom : « Le pronom sujet commande l'accord du verbe. Le pronom complément complète le
verbe et se place souvent avant ce verbe. » Sa première phrase reprend l'indice du même plateau.

Vérification locale : `CatalogueYamlTest` (255), `JeuxJouablesTest` (1 107), `AccueilTest` (26) et `ControleDesItemsTest`
sur les cinq paquets modifiés, verts. Pas de run CI.

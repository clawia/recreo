# P1500 - S7-1 livrée sans relecture ni test d'acceptation

- Statut : résolu
- Trouvé par `sofia-sm`, le 2027-01-01, au planning du sprint 7
- Propriétaire : `sofia-sm`

## Symptôme

S7-1 est déclarée livrée sans l'étape 4 du process. Sa table de critères, dans `programme/backlog.md`, ne nomme ni
l'agent ni la sortie attendue de chaque vérification.

## Preuve

`git log 297d96c6..HEAD` : les commits de S7-1 sont `[NAD]`, `[MARC]` et `[CAM]`, aucun `[REL]` ni `[YAN]`.

## Cause

S7-1 a été lancée après la clôture du sprint 6, hors d'un ordre de lancement.

## Correction

Relecture des six items et tests d'acceptation en vague 5 de `sprints/s07.md`.

## Relecture

`relecteur-pedagogique`, le 2027-01-01 : items 1, 2, 3, 4, 5 et 9 de `cm1-sciences-chaine-alimentaire` à `5bca34f2`,
langue, clarté, cohérence. Contenu non modifié. Les distracteurs des items 1 à 5 et ceux de l'item 9 ne portent aucune
faute de langue. Items 1, 3 et 5 : aucun écart.

| N° | Item, champ | Écart | Proposition |
|---|---|---|---|
| F1 | 4, `indice` | « Ce même prédateur » renvoie à l'item 2. Les items sont tirés au hasard (`ItemsEcrits.tirer`) : l'enfant peut lire l'item 4 avant l'item 2, ou sans lui | « Ce prédateur chasse le lapin, et aussi l'écureuil. » |
| F2 | 9, `indice` | « ce qui les chasse » désigne un animal | « Sans celui qui les chasse, des animaux peuvent se multiplier davantage. » |
| F3 | 2, `indice` | « aussi bien au sol que près des arbres » : l'opposition n'est pas claire, le pied d'un arbre est au sol | « Ce prédateur chasse au sol, dans la forêt. » |
| F4 | 9, `distracteurs` (doute de fond) | « aussi peu nombreux qu'avant » suppose des lapins peu nombreux, ce que l'énoncé ne dit pas | « ils resteraient aussi nombreux qu'avant » |

Les indices (F1 à F3) ne sont pas modifiés par S7-1. Le texte de F4 est fixé par la section 14 de
`criteres-prealables.md` : le changer revient à `nadia-prof`. Toute correction demande un écart admis de plus dans
`comparer-contenu.py`. F1 à F4 sont retenus en section 15 des critères, à appliquer en S7-8. Appliqués en S7-8.

## Tests d'acceptation

`yanis-qa`, le 2027-01-02 :

- `5bca34f2` change les seuls `distracteurs` des items 1, 2, 3, 4, 5 et 9, égaux à la section 14.
- `comparer-contenu.py` : code 0, 0 écart ; code 1 avec un distracteur de l'item 2 modifié ; son test : 39 verts.
- `ControleDesItemsTest` sur le paquet : vert en local.
- Verdict `VALIDE SOUS RESERVE` dans `conformite/cm1-sciences-chaine-alimentaire.md`.
- CI : run [53199722493](https://github.com/clawia/recreo/actions/runs/53199722493) vert sur `0cff97ed`.

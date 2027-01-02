# P1641 - Relecture des textes de S8-5

- Statut : résolu
- Trouvé par, le, dans quel sprint : `relecteur-pedagogique`, 2027-01-02, sprint 8
- Propriétaire : `lea-dev`

## Symptôme

Des textes des paquets de `2b8a20ff` sont fautifs ou peu clairs pour un enfant de CP.

## Preuve

| Code | Paquet (`cp-...`) | Texte | Doute | Proposition |
|---|---|---|---|---|
| F1 | `genre-classer` | « Essaie après « un sac », « une table ». » | Placer le mot après donne « un sac petit » | « Essaie avec « un sac » ou « une table ». » |
| F2 | `types-phrases-classer` | « Ici, cherche les phrases qui s'écrient. » | Une phrase ne s'écrie pas | « Ici, cherche les phrases qui montrent une émotion. » |
| F3 | `valeur-lettres-puzzle` | « Devant o, qu'ajouter après le g ? » | Tournure difficile | « Devant o, que faut-il après g ? » |
| F4 | `valeur-lettres-puzzle` | « Regarde la lettre suivante : un p ? » | « suivante » sans repère | « Quelle lettre vient après : un p ? » |
| F5 | `synonymes-contraires-associer` | « Change un mot. Le sens reste-t-il pareil ? » | Ne dit pas quel mot changer ni par quoi | « Dis l'un, puis l'autre. Même sens ? » |
| F6 | `accents-classer` | « Où penche-t-il ? » | L'accent circonflexe ne penche pas | « Quelle est sa forme ? » |
| F7 | `etre-avoir-associer` (`catalogue.yaml`) | « Relie chaque pronom à son verbe. » | Le verbe est le même pour tout le plateau | « Relie chaque pronom au bon mot. » |

Puzzles : les assemblages des 11 plateaux ont été énumérés par script. Aucun autre assemblage n'écrit en français le mot
dicté.

## Cause

Rédaction.

## Correction

Corrigé dans le commit de relecture : « m, b ou p » (deux indices), « « un » ou « une » », « On dit : « une petite
table ». ». F1 à F7, tranchés par `lea-dev` : F1, F3, F4 (« un p » et « un b »), F5, F6 et F7 appliqués comme proposés. F2 appliqué sous la forme « Ici, cherche les phrases avec une émotion. » (CS7, 8 mots au plus).

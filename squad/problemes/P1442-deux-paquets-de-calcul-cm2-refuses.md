# P1442 - Deux paquets de calcul CM2 refusés
- Statut : résolu
- Trouvé par `nadia-prof`, le 2027-01-02, au sprint 7
- Propriétaire : `lea-dev`

## Symptôme

`cm2-faits-numeriques-associer` (FAI-1, FAI-2) et `cm2-multiplication-decimale-choix` (MUL-1) sont refusés à `07441886`.

## Preuve

`squad/conformite/cm2-faits-numeriques-associer.md` et `squad/conformite/cm2-multiplication-decimale-choix.md`.

## Cause

Un indice place un élément, une consigne ne vaut pas pour tous les plateaux du jeu, deux distracteurs n'ont pas d'erreur.

## Correction

`lea-dev`, le 2027-01-02 : les textes acceptés d'avance de FAI-1, FAI-2 et MUL-1 sont recopiés. Ceux des réserves EST-R1,
DOU-R1 et DIV-R3 (item 12 seul) aussi. DIV-R2 et RFL-R1 n'ont pas de texte de remplacement : non appliquées.

`nadia-prof`, le 2027-01-02, à `6f1ee87e` : les deux refus sont levés. `cm2-faits-numeriques-associer` est VALIDE,
`cm2-multiplication-decimale-choix` est VALIDE SOUS RESERVE (technique posée non servie). DIV-R2 a maintenant ses textes.

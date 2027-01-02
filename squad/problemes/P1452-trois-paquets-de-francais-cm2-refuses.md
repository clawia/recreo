# P1452 - Trois paquets de français CM2 refusés
- Statut : résolu
- Trouvé par `nadia-prof`, le 2027-01-02, au sprint 7 (S7-7)
- Propriétaire : `lea-dev`

## Symptôme

`cm2-relations-mots-choix` (REL-1), `cm2-groupes-phrase-choix` (GRP-1) et `cm2-accords-nom-choix` (ACC-1 à ACC-3) sont refusés à
`73b17394`.

## Preuve

Leurs fiches dans `squad/conformite/`.

## Cause

Un article qui élimine les distracteurs, un stéréotype, un indice qui ne permet pas de trouver, une règle fausse pour « vieux », un
item d'une autre ligne.

## Correction

`lea-dev`, le 2027-01-02 : les textes acceptés d'avance des trois fiches et ceux de MOT-R1, MOT-R2 et PRO-R1 sont
recopiés (`df42f303`).

`nadia-prof`, le 2027-01-02 : diff relu, cinq paquets rejoués à `63dc62a9`. Les cinq sont VALIDE, les réserves sont levées.

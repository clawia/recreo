# P1720 - S9-2 : écarts de langue et doute sur un plateau à relier

- Statut : résolu
- Trouvé par `relecteur-pedagogique`, le 2027-01-02, sprint 9, sur `89dbec1c`
- Propriétaire : `nadia-prof` pour le doute restant

## Symptôme

1. `cm1-partie-entiere-arrondi-choix` : « en tout » manquait dans la question des centièmes, « est avant 3,50 » et
   « n'a aucun dixième et 6 centièmes » se lisaient mal.
2. `cm1-unites-numeration-choix` : trois énoncés « Qui en a le plus ? » joignaient deux propositions par une virgule.
3. `cm1-ecritures-decimales-relier`, troisième plateau : « 3 + 7/10 + 5/100 » et « 7 + 3/10 + 5/100 » se relient à
   « 3,75 » et « 7,35 » en recopiant les chiffres dans l'ordre, sans tenir compte des rangs.

## Preuve

Lecture des YAML. Aucun écran joué.

## Cause

Pour 3 : les termes des deux sommes sont écrits dans l'ordre des rangs.

## Correction

1 et 2 : corrigés dans les YAML par le relecteur.

3 : `nadia-prof` garde le plateau, le 2027-01-02, sans changer le YAML. Motif dans `squad/conformite/cm1-ecritures-decimales-relier.md`.

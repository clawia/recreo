# P1680 - Trois mécaniques proposées au sprint 8 ne servent pas leur ligne

- Statut : résolu
- Trouvé par `nadia-prof`, le 2027-01-02, sprint 8 (K-1)
- Propriétaire : `camille-po`

## Symptôme

Le tableau « Sprint 8 » de `backlog.md` propose ranger pour `MAT-CP-12` et `FRA-CM1-41`, et classer pour `FRA-CM1-29`. Un
paquet fait ainsi ne couvre pas la ligne (K-3).

## Preuve

- `MAT-CP-12` : 14, 16, 18, 20 se rangent en les comparant, sans compter de 2 en 2. Un rangement n'a pas d'élément en trop
  (`QuestionAOrdonner.rangement`).
- `FRA-CM1-41` : la ligne demande de retrouver l'infinitif. Un plateau à ordonner n'a pas d'énoncé
  (`LecturePlateaux.phrase`).
- `FRA-CM1-29` : la ligne demande de passer d'un type ou d'une forme à l'autre. Classer fait seulement reconnaître.

## Cause

La mécanique a été choisie avant la liste des parts de chaque ligne.

## Correction

Section 16 de `criteres-prealables.md` : saisie pour `MAT-CP-12`, choix pour les deux autres. Au planning du sprint 9,
`camille-po` a corrigé le tableau « Sprint 8 » de `backlog.md` et sa répartition : choisir 9, classer 13, ordonner 1,
composer 2, écrire 3.

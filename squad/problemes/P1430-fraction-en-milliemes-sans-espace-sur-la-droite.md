# P1430 - Sur la droite, une fraction sur 1 000 ne peut pas s'écrire avec son espace
- Statut : ouvert
- Trouvé par `lea-dev`, le 2027-01-02, au sprint 7 (S7-5)
- Propriétaire : `marc-dev`

## Symptôme

DC8 admet le dénominateur `1000` écrit sans espace. Les autres paquets du CM2 écrivent « 1 000 » avec une espace insécable.

## Preuve

Lecture, sans test : `Paquet.DENOMINATEURS_DECIMAUX` contient `"1000"` et compare la chaîne placée après `/`.
`LectureDroites.milliers` remplace toute espace d'un nombre par U+00A0 : « 308/1 000 » serait refusé.

## Cause

DC8 compare l'écriture du dénominateur, pas sa valeur.

## Correction

Aucune. `cm2-droite-decimaux` n'emploie que des fractions sur 10 et sur 100, ce que DL5 permet.

# P1190 - La CI ne vérifie pas la concordance de la matrice

- Statut : résolu
- Trouvé par `camille-po`, 2027-01-01, planning du sprint 6
- Propriétaire : `sofia-sm`

## Symptôme

Une matrice qui contredit les référentiels ou `paquets.md` laisse la CI verte.

## Preuve

`.github/workflows/ci.yml` lance les `*-test.py` de `squad/outils/`, `verifier-depot.py` et `comparer-contenu.py`.
`totaux-couverture-test.py` travaille sur des fichiers temporaires. Aucune étape ne lance `totaux-couverture.py` sur
`squad/programme/`.

## Cause

Non établie.

## Correction

S6-9, critère T5 : le job `depot` de `ci.yml` lance `totaux-couverture.py`. Exécuté et vert dans le run [53190629646](https://github.com/clawia/recreo/actions/runs/53190629646) sur `6b9b4eb9`.

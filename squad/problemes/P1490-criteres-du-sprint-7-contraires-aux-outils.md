# P1490 - Deux critères du sprint 7 que les outils ne permettent pas

- Statut : résolu
- Trouvé par `theo-archi`, le 2027-01-01, au planning du sprint 7
- Propriétaire : `theo-archi`

## Symptôme

- S7-9 inscrivait les paquets CM2 dans `paquets.md` et `matrice.md` à la fin du sprint, après leur entrée au catalogue.
- S7-8 demandait à `comparer-contenu.py` de garantir les écarts de trois paquets, et de ne changer que des items.

## Preuve

- `comparer-contenu.py` refuse un paquet servi sans verdict dans `paquets.md` (`ecarts_paquets`).
- Sur une copie de `squad/programme/`, un paquet `cm2-essai` ajouté au seul `paquets.md` : `totaux-couverture.py` répond
  « MAT-CM2-05 : paquets sources differents de paquets.md ».
- `cm1-grands-nombres-glisser` et `cm1-droite-entiers` sont absents de round-two : l'outil les admet sans comparaison.
- La `competence` des trois paquets dit « jusqu'au million ». `corrections` ne lit que des champs d'items.

## Cause

Critères écrits sans lire ces deux outils.

## Correction

« Sprint 7 » de `programme/backlog.md` : inscription à chaque fusion, statuts en S7-9, critères de S7-8 séparés par paquet.
L'outil reste à modifier en S7-8, par `marc-dev`.

# P1860 - Trois lignes du sprint 10 ne seraient pas servies en entier comme proposé

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2027-01-02, sprint 10 (K-1)
- Propriétaire : `camille-po`

## Symptôme

Le tableau « Sprint 10 » de `backlog.md` propose ranger pour `MAT-CM1-49` et `QLM-CP-26`, et relier pour `QLM-CP-18`.
Des paquets faits ainsi ne couvrent pas ces lignes (K-3).

## Preuve

- `MAT-CM1-49` demande de reconnaître l'équiprobabilité. Un rangement n'a qu'un ordre juste : deux évènements de même
  probabilité n'en ont pas.
- `QLM-CP-26` demande la structure du calendrier et l'usage de ses représentations. `cp-semaine-glisser` et
  `cp-qlm-saisons-glisser` rangent déjà les jours et les mois.
- `QLM-CP-18` cite deux milieux, sol et mare. `QuestionAAssocier` refuse à relier que deux éléments aient la même cible.

## Cause

La même que `P1680` et `P1710` : le tableau est écrit avant la liste des parts de chaque ligne.

## Correction

Section 18 de `criteres-prealables.md` : classer pour `MAT-CM1-49` et `QLM-CP-18`, choix pour `QLM-CP-26`. Reste à
corriger dans `backlog.md` : le tableau et la répartition (choisir 9, classer 18, composer 1 ; « choisir » à 71 sur 121 au
CP, soit 58,7 %, et à 82 sur 137 au CM1, inchangé).

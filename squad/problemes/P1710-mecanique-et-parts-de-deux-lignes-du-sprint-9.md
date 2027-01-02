# P1710 - Deux lignes du sprint 9 ne seraient pas servies en entier comme proposé

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2027-01-02, sprint 9 (K-1)
- Propriétaire : `camille-po`

## Symptôme

Le tableau « Sprint 9 » de `backlog.md` propose relier pour `FRA-CM1-35`, et une seule part pour `MAT-CM1-31`. Des paquets
faits ainsi ne couvrent pas ces lignes (K-3).

## Preuve

- `FRA-CM1-35` demande de distinguer pronoms sujets et compléments. `QuestionAAssocier` refuse à relier que deux éléments
  aient la même cible. `competences-cm1.md` prévoit choix ou classer pour cette ligne.
- `MAT-CM1-31` a trois parts : égalité à trous, nombre inconnu écrit par un symbole ou une lettre, problèmes algébriques. Le
  tableau ne cite que la première.

## Cause

La même que `P1680` : le tableau est écrit avant la liste des parts de chaque ligne.

## Correction

Section 17 de `criteres-prealables.md` : choix pour `FRA-CM1-35`, les trois parts pour `MAT-CM1-31`. Reste à corriger dans
`backlog.md` : le tableau et la répartition (choisir 17, classer 6, écrire 5 ; 76 sur 120 au CM1, soit 63,3 %).

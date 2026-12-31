# P0103 - 19 paquets CP et CM1 de round-two sans validation

- Statut : abandonné
- Trouvé par `camille-po`, le 2026-12-27, sprint s00
- Propriétaire : `camille-po`

## Symptôme

19 des 136 paquets sont hors catalogue et « non validés ». La demande en annonçait au moins 18. Le
cadrage ne reprend que le contenu validé.

## Preuve

`python squad/outils/camille-po/totaux-couverture.py` et les lignes « non validé » de
`squad/programme/paquets.md`. 17 paquets n'ont aucune fiche. `cm1-sciences-activite-humaine` et
`cm1-sciences-terre` sont REFUSE, et d'autres paquets validés servent leurs lignes.

## Cause

Inconnue pour les 17 paquets sans fiche.

## Correction

Les 19 paquets ne sont ni importés ni présentés à `nadia-prof` tels quels. Une ligne qu'ils visaient est couverte par un
paquet neuf (R9), qui peut en reprendre les faits mais pas la forme, comme en S4-4. La [matrice](../programme/matrice.md)
suit les lignes encore non couvertes. Décision de `camille-po`, sprint s04.

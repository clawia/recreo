# P1423 - L'intitulé de MAT-CM2-03 ne dit pas que « tous les diviseurs » s'arrête à 30

- Statut : résolu
- Trouvé par `nadia-prof`, le 2027-01-02, sprint 7 (S7-4)
- Propriétaire : `nadia-prof`

## Symptôme

L'intitulé et la section 15 disent « diviseurs d'un nombre jusqu'à 100 ». Le paquet `cm2-multiples-diviseurs` demande donc tous
les diviseurs de 45 et de 36, au-delà du programme.

## Preuve

PDF cité par `competences-cm2.md`, p. 9 : « Déterminer des diviseurs d'un nombre entier inférieur ou égal à 100 », « Déterminer
tous les diviseurs d'un nombre entier inférieur ou égal à 30 ».

## Cause

Deux objectifs regroupés sous une seule borne, dans le référentiel puis dans mes critères.

## Correction

Textes de remplacement dans `cm2-multiples-diviseurs.md` (MDI-R1), appliqués par `marc-dev` (`P1424`). L'intitulé est corrigé le
2027-01-02 dans `competences-cm2.md` et `matrice.md`, avec `P1402`, et la ligne `-03` de la section 15 des critères.

# P1400 - NV5 n'admet que les centièmes, alors que le CM2 ajoute les millièmes

- Statut : résolu
- Trouvé par `nadia-prof`, le 2027-01-01, sprint 7 (S7-2)
- Propriétaire : `nadia-prof`

## Symptôme

NV5 (section 12) admettait au CM2 le pas de 0,01 et pas celui de 0,001. Un paquet de droite `MAT-CM2-10` conforme aurait été
un paquet du CM1, refusé par NV6. De même, les fractions supérieures à 1 ne distinguent pas le CM2 du CM1.

## Preuve

Programme de mathématiques du cycle 3, PDF cité par `competences-cm2.md` : au CM1, les décimaux « ne vont pas au-delà des
centièmes » (p. 6) et l'étude des fractions s'étend « aux fractions supérieures à 1 » (p. 5). Au CM2, « l'étude des nombres
décimaux s'étend aux millièmes » et les dénominateurs vont jusqu'à 60, pour 20 au CM1 (p. 10 et 6).

## Cause

NV5 a été écrit avant `competences-cm2.md`.

## Correction

Section 15 de `criteres-prealables.md` : DC7 admet 0,001, DL4 exige une droite en millièmes, DL2 des dénominateurs de 21 à 60.

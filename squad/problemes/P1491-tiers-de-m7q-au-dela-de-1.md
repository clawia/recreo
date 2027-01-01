# P1491 - Le tiers de M7q ne contrôle plus rien sur une droite qui dépasse 1

- Statut : ouvert
- Trouvé par `theo-archi`, le 2027-01-01, au planning du sprint 7
- Propriétaire : `marc-dev`, en S7-3

## Symptôme

M7q veut qu'un tiers des questions au moins ait un dénominateur différent du nombre de parts. Si une droite en fractions
peut dépasser 1, des droites en quarts, en tiers et en cinquièmes qui ne placent chacune que leur dénominateur satisfont
ce tiers.

## Preuve

Lecture de `Paquet.verifierLesFractions` : le dénominateur est comparé à `graduations() - 1`, le nombre de parts de toute
la droite. De 0 à 2 par 1/4, il vaut 8 : le dénominateur 4 compte comme différent. Aucun paquet servi n'est concerné, les
droites en fractions vont de 0 à 1.

## Cause

De 0 à 1, les parts de la droite et celles de l'unité sont en même nombre.

## Correction

En S7-3 : comparer au nombre de parts de l'unité, avec le cas fautif.

# P1166 - Le programme de français et de mathématiques du CM1 a changé à la rentrée 2025

- Statut : ouvert
- Trouvé par `nadia-prof`, 2027-01-01, sprint 5 (S5-2, critère R-5)
- Propriétaire : `camille-po`

## Symptôme

Les référentiels CM1 de français et de mathématiques ne suivent pas le programme en vigueur. La couverture du CM1 est
donc comptée sur des lignes qui n'en sont pas tirées.

## Preuve

- Le programme du Bulletin officiel n° 16 du 17 avril 2025 (NOR MENE2504620A) s'applique au CM1 depuis la rentrée
  2025. Sources et exemplaires lus : en-têtes de `programme/mathematiques/competences-cm2.md` et
  `programme/francais/competences-cm2.md`.
- Mathématiques : ces parties du CM1 n'ont aucune ligne dans `competences-cm1.md` : nombres décimaux (p. 6), algèbre
  (p. 8), aires et angles (p. 17), probabilités (p. 24), proportionnalité (p. 26).
- Français : le passé composé est à maîtriser au CM1 (p. 18). `FRA-CM1-09` s'arrête au présent, au futur et à
  l'imparfait.

Ces exemples ne sont pas une comparaison complète. Le programme du CP n'a pas été vérifié : il relève d'un autre texte.

## Cause

Les deux référentiels CM1 se déclarent eux-mêmes « non exhaustif et non officiel » (en-tête de chaque fichier).

## Correction

La couverture annoncée est qualifiée dans `programme/matrice.md`, « Ce que compte la couverture CP et CM1 ». Reste
ouvert : réécrire les référentiels d'après les textes, non planifié. Les référentiels CM1 ne changent pas dans ce sprint (R-5).

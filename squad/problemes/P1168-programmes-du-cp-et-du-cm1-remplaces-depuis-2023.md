# P1168 - Les programmes du CP et du CM1 ont été remplacés entre 2023 et 2026

- Statut : résolu
- Trouvé par `nadia-prof`, 2027-01-01, sprint 5 (S5-2, critère R-5)
- Propriétaire : `camille-po`

## Symptôme

Les référentiels du CP et du CM1 ne disent pas quel texte ils suivent, et le programme officiel a changé dans presque
toutes les matières. La couverture de ces deux niveaux est donc comptée sur des lignes qui peuvent être périmées.

## Preuve

Articles lus dans les données ouvertes du Journal officiel. Le français et les mathématiques du CM1 sont dans `P1166`.

| Matière | Arrêté | Application au CP | Application au CM1 |
|---|---|---|---|
| Enseignement moral et civique | 29 mai 2024, NOR MENE2413934A, article 3 | rentrée 2024 | rentrée 2024 |
| Français, mathématiques | 22 octobre 2024, NOR MENE2415135A, article 3 | rentrée 2025 | sans objet |
| Langues vivantes | 26 février 2026, NOR MENE2602911A, article 3 | rentrée 2026 | rentrée 2026 |
| Éducation physique et sportive | 22 avril 2026, NOR MENE2608631A, article 3 | rentrée 2026 | rentrée 2026 |
| Histoire-géographie (au CP : l'espace et le temps) | 22 avril 2026, NOR MENE2608631A, article 3 | rentrée 2026 | rentrée 2026 |
| Sciences et technologie (au CP : questionner le monde) | 5 juin 2026, NOR MENE2611650A, article 3 | rentrée 2026 | rentrée 2026 |

- Pour les sciences du CM1, l'arrêté du 15 juin 2023 (NOR MENE2314101A) avait déjà remplacé le texte à la rentrée 2023.
  Il place les saisons en sixième (p. 7), alors que `SCI-CM1-15` les demande au CM1.
- Aucun arrêté ne remplace les arts plastiques, l'éducation musicale ou l'histoire des arts, jusqu'au 2026-12-31.
- Les annexes des trois arrêtés de 2026 n'ont pas été lues : leur adresse n'a pas été trouvée. L'écart avec nos lignes
  n'est donc pas mesuré, et rien ne dit qu'un jeu livré est faux.

## Cause

Les référentiels du CP et du CM1 se déclarent « non exhaustif et non officiel » (en-tête de chaque fichier). Ils ne
citent ni arrêté ni date d'application.

## Correction

Les référentiels CP et CM1 de toutes les matières ont été réécrits d'après les textes lus, cités en tête de chaque fichier (S6-1 à S6-8), et la matrice recomptée (S6-10). Réserves restantes sur les exemplaires : `programme/matrice.md`, « Ce que compte la couverture CP et CM1 ».

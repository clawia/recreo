# P1821 - Relecture de S10-2 : écarts de langue corrigés, doutes de fond

- Statut : résolu
- Trouvé par, le, dans quel sprint : `relecteur-pedagogique`, 2027-01-02, sprint 10
- Propriétaire : `nadia-prof`

## Symptôme

Lecture des sept paquets de S10-2 et de leurs entrées de `catalogue.yaml`. K-10 : aucun écart. Catalogue : aucun écart.

## Preuve

Corrigé dans les YAML par le commit qui ajoute cette fiche :

- indices des aliments (le lait « ou donne-t-il de la force » opposait à tort les deux groupes), « Quelle date est
  vendredi ? », « étals », « Le camion [...] y dort », « le pic » ;
- rythme : « Après la course » alors que Zoé saute à la corde, « Puis » dans des éléments mélangés, « cherche un
  problème » ;
- EMC : se taire ne met personne en sécurité, « marcher dans le couloir » ;
- espaces insécables absentes de `cp-qlm-calendrier-choix` et avant « h ».

Doutes soumis à `nadia-prof` :

| Paquet | Écart | Texte proposé |
|---|---|---|
| `cp-emc-droits-devoirs-classer`, plateau 4 | Prêter sa gomme est une gentillesse, pas un devoir (CU2) | Remplacer « prêter sa gomme à son voisin » par « ne pas faire de bruit avec sa chaise » |
| `cp-qlm-calendrier-choix` | Les critères demandent 2 items « jour à partir de l'activité » et 2 « l'activité » : les tableaux donnent des heures, pas des jours | Deux tableaux `["Jour", "Activité"]` à la place de ceux de Léo et de Zoé : « Quel jour Léo a-t-il sport ? », « Que fait Zoé le jeudi ? » |
| `cp-qlm-milieux-classer` | « daphnie », « tanche », « courtilière », « sittelle », « élodée » : mots inconnus d'un enfant de CP | Niveau à juger par `nadia-prof` |

## Cause

Premier jet relu par personne.

## Correction

Textes corrigés par `nadia-prof` dans les sept YAML (`305c7584`, `0637d66e`), puis joués :

1. Gomme : proposition acceptée.
2. Calendrier : deux tableaux en jours, mais pour Léo et Nina. Avec Léo et Zoé, un seul item aurait demandé le jour, le critère en
   veut deux.
3. Milieux : les cinq mots sont retirés.

Autres corrections, dans la fiche de chaque paquet de `squad/conformite/`. Les phrases lues par l'enfant font 8 mots au plus (CS7).

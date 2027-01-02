# P1651 - Écarts de relecture de S8-6
- Statut : résolu
- Trouvé par : `relecteur-pedagogique`, 2027-01-02, sprint 8
- Propriétaire : `lea-dev`
## Symptôme
Deux écarts de `67e314e5` restent à corriger : une question à deux réponses défendables et un indice incomplet.
## Preuve
- `cm1-verbe-sujet-choix` : « Les pommes du verger » contient deux noms, « pommes » et « verger ». Le distracteur
  « plusieurs noms » est défendable.
- `cm1-classes-mots-classer`, plateaux 1 et 2 : l'indice ne dit rien de l'article, une des trois catégories.
## Cause
Non recherchée.
## Correction
Textes proposés, appliqués par `lea-dev`. Tests ciblés et contrôle d'écran des 7 paquets verts après intégration de
`round-three`.

Dernier item de `cm1-verbe-sujet-choix`, distracteurs et indice inchangés :
- énoncé : « Les grosses pommes rouges mûrissent. » Quel est le type du sujet ?
- explication : « Les grosses pommes rouges » est un groupe nominal : « grosses » et « rouges » précisent le nom « pommes ».

Indice des plateaux 1 et 2 de `cm1-classes-mots-classer` :
- Un possessif dit à qui c'est, un démonstratif montre. L'article ne fait ni l'un ni l'autre.

Les autres écarts sont corrigés dans le commit qui ouvre cette fiche.

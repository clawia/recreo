# P1650 - Espaces sécables dans les plateaux neufs de S8-6
- Statut : résolu
- Trouvé par : `lea-dev`, 2027-01-02, sprint 8
- Propriétaire : `lea-dev`
## Symptôme
Le premier passage des tests ciblés de S8-6 échoue : `PonctuationTest` sur `cm1-formation-mots-associer` et
`cm1-classes-mots-classer`. Après leur correction, `ControleDesItemsTest` relève 8 fois un guillemet seul en début de ligne
à 640 px sur `cm1-participe-etre-puzzle`.
## Preuve
`signe seul en debut de ligne : p.explication « Les filles » est au féminin`.
## Cause
Le chargement ne rend les espaces insécables que pour les paquets de type `question`. Dans un plateau, elles sont à écrire
dans le YAML, et je les avais écrites sécables. `PonctuationTest` ne lit pas les jeux de mécanique `puzzle` : seul le
contrôle d'écran les voit.
## Correction
Espaces insécables dans les trois paquets. Tests ciblés verts.

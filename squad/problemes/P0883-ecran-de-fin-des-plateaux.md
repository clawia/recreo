# P0883 - Écran de fin des plateaux : phrase des bouts et œuvres collées

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s03
- Propriétaire : `lea-dev`, routage par `sofia-sm`

## Symptôme

1. `glisser-sciences-chaine-cm1` : l'écran de fin écrit "De « est mangé par le suivant » à « au bout de la chaîne » :".
   Ce n'est pas du français correct (C6).
2. `associer-hda-epoques-civilisations-cm1` : les œuvres d'un plateau révélé sont empilées sans espace entre elles.

## Preuve

Joué à `f50f3ff9`, écran de fin après une révélation. Captures relues à 640 x 1024.

## Cause

1. `glisser-deposer.html`, fragment `revision` : la tournure « De … à … » est la même pour tous les bouts.
2. `.rangement li` n'avait aucun écart entre deux images. Le même défaut touchait l'écran de fin des collections à
   associer (`cp-nombres-collections-associer`).

## Correction

1. Les deux bouts sont écrits comme sur le plateau, avec leur icône, avant et après la liste. Les mots de la tournure
   sont retirés, aucun n'est ajouté.
2. 8 px entre deux images d'une liste à revoir.

Contrôle : `controle-ecran.js` refuse deux images collées (cas fautif dans `EcranTest`). La tournure est tenue par
`GlisserDeposerTest`, pas par le contrôle d'écran : il ne juge pas la langue. 
Rejoué par `nadia-prof` à `9a60ee68` : les deux points sont acceptés.

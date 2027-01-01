# Texte : cm1-sciences-chaine-alimentaire

- **Juge** : `nadia-prof`, 2027-01-01, story S7-1, puis 2027-01-02, story S7-8
- **Objet** : items 1, 2, 3, 4, 5 et 9 du YAML à `5bca34f2` (R2), puis items 2, 4, 9 et 10 à `c06df2dc`. Les autres gardent leur verdict de `round-two`
- **Critères** : `criteres-prealables.md`, sections 14 (CA1 à CA6) et 15 (MI1, MI4, MI5)
- **Verdict** : **VALIDE SOUS RESERVE**
- **Réserve** : `CHA-R1`, non bloquante, texte dans `squad/programme/reserves.md`
- **Couverture** : `SCI-CM1-17`, inchangée

| Critère | Constat |
|---|---|
| CA1, CA2 | Tenus à `5bca34f2` : les douze distracteurs sont ceux de la section 14, mot pour mot. Faits et sources : même section |
| CA3 | Sans objet : aucun autre texte proposé |
| CA4 | Tenu à `5bca34f2` : `comparer-contenu.py` au code 0, 0 écart ; le diff ne touche que ces six champs |
| CA5 | Tenu : `ControleDesItemsTest#aucunItemNEstCoupeNiSuperpose` sur ce paquet, 1 test passé |
| CA6 | Tenu, détail ci-dessous |

## Jeu de S7-1

Jar construit depuis `5bca34f2`, joué par un script Playwright : six parties à chacune des fenêtres 640 x 1024, 744 x 1133
et 1024 x 640. J'ai regardé quatre captures : items 1 et 9 à 640 px, items 5 et 9 à 1024 px.

- Chaque item modifié, à chaque fenêtre : trouvé du premier coup, trouvé après chacun de ses deux distracteurs, et révélé
  après deux erreurs.
- Après une erreur, l'indice s'affiche et la proposition essayée est inactive. À la révélation, la bonne réponse est écrite.
- Fin de partie : atteinte à la dixième question, et à la troisième révélation (V4). Elle relit les questions révélées.
- `controle-ecran.js` à chaque état : aucun défaut. Le même contrôle signale un débordement provoqué.

La CI n'avait pas tourné sur ce commit.

## S7-8 : items 2, 4, 9 et 10

- MI1 : le diff avec `de1d4f87` ne touche que les six champs acceptés, mot pour mot. `comparer-contenu.py` au code 0.
- MI4 : `ControleDesItemsTest#aucunItemNEstCoupeNiSuperpose` sur les quatre paquets de la story, 1 test passé.
- Chaque indice se comprend sans un autre item. « celui » désigne le renard, « celle » la chouette.
- Items 9 et 10 : « ils resteraient aussi nombreux qu'avant » est faux si le prédateur disparaît, et vise l'erreur « rien ne
  change ». L'énoncé ne dit pas combien ils sont, la proposition non plus.
- MI5 : jar construit depuis `c06df2dc`, 4, 5 et 5 parties aux trois fenêtres d'`ADR-0009`. À chacune, chaque item est trouvé du
  premier coup, trouvé après chacun de ses deux distracteurs, et révélé après deux erreurs. L'indice s'affiche en entier, la fin
  relit les questions révélées.

La CI n'a pas tourné sur `c06df2dc` : le Done technique n'est pas constaté ici.

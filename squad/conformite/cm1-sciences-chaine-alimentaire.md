# Texte : cm1-sciences-chaine-alimentaire

- **Juge** : `nadia-prof`, 2027-01-01, story S7-1
- **Objet** : items 1, 2, 3, 4, 5 et 9 du YAML à `5bca34f2` (R2). Les autres gardent leur verdict de `round-two`
- **Critères** : `criteres-prealables.md`, section 14 (CA1 à CA6)
- **Verdict** : **VALIDE SOUS RESERVE**
- **Réserve** : `CHA-R1`, non bloquante, texte dans `squad/programme/reserves.md`
- **Couverture** : `SCI-CM1-17`, inchangée

| Critère | Constat |
|---|---|
| CA1, CA2 | Tenus : les douze distracteurs sont ceux de la section 14, mot pour mot. Faits et sources : même section |
| CA3 | Sans objet : aucun autre texte proposé |
| CA4 | Tenu : `comparer-contenu.py` au code 0, 0 écart ; le diff ne touche que ces six champs |
| CA5 | Tenu : `ControleDesItemsTest#aucunItemNEstCoupeNiSuperpose` sur ce paquet, 1 test passé |
| CA6 | Tenu, détail ci-dessous |

## Jeu

Jar construit depuis `5bca34f2`, joué par un script Playwright : six parties à chacune des fenêtres 640 x 1024, 744 x 1133
et 1024 x 640. J'ai regardé quatre captures : items 1 et 9 à 640 px, items 5 et 9 à 1024 px.

- Chaque item modifié, à chaque fenêtre : trouvé du premier coup, trouvé après chacun de ses deux distracteurs, et révélé
  après deux erreurs.
- Après une erreur, l'indice s'affiche et la proposition essayée est inactive. À la révélation, la bonne réponse est écrite.
- Fin de partie : atteinte à la dixième question, et à la troisième révélation (V4). Elle relit les questions révélées.
- `controle-ecran.js` à chaque état : aucun défaut. Le même contrôle signale un débordement provoqué.

La CI n'a pas tourné sur ce commit : le Done technique n'est pas constaté ici.

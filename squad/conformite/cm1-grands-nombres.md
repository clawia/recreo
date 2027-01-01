# Texte : cm1-grands-nombres

- **Juge** : `nadia-prof`, 2027-01-02, story S7-8
- **Objet** : items 7, 14 et 23 et `competence` du YAML à `c06df2dc`. Les 25 autres items gardent leur verdict de `round-two`
- **Critères** : `criteres-prealables.md`, section 15, MI1 à MI5. Écran : `ecran-choix.md`
- **Verdict** : **VALIDE SOUS RESERVE**
- **Réserves** : B, D, G et H, non bloquantes, texte dans `squad/programme/reserves.md`. F et I levées ci-dessous
- **Couverture** : `MAT-CM1-01`, inchangée

| Critère | Constat |
|---|---|
| MI1 | Tenu : le diff avec `de1d4f87` ne touche que `competence` et les dix champs acceptés, mot pour mot. `comparer-contenu.py` au code 0 |
| MI2 | Tenu : ni « million » ni 1 000 000, quelle que soit l'espace |
| MI4 | Tenu : `ControleDesItemsTest#aucunItemNEstCoupeNiSuperpose` sur les quatre paquets de la story, 1 test passé |
| MI5 | Tenu, détail ci-dessous |

## Relu

- Item 7 : 204 060 est juste. 240 060 place mal le 4, 204 600 lit soixante comme six centaines.
- Item 14 : 605 080 est juste. Les distracteurs sont 650 080 et 605 800, deux erreurs de position. « quatre-vingts » prend un s.
- Item 23 : 99 999 < 100 000. L'indice fait compter les chiffres, cinq contre six, sans donner le signe.
- Milliers et deux-points : espace U+00A0.

## Réserves levées (R8)

- **F** : « un million » n'est plus posé. Les items 7 et 14 portent deux nombres différents.
- **I** : à l'item 14, la bonne réponse est la plus petite des trois. La réserve demandait un ou deux items « lire » ainsi faits.

## Jeu

Jar construit depuis `c06df2dc`, joué par un script Playwright aux fenêtres 640 x 1024, 744 x 1133 et 1024 x 640 : 10, 12 et 20
parties.

- Chaque item modifié, à chaque fenêtre : trouvé du premier coup, trouvé après chacun de ses deux distracteurs, et révélé
  après deux erreurs.
- Après une erreur, l'indice s'affiche et la proposition essayée est inactive. À la révélation, la bonne réponse est écrite.
- Fin de partie : atteinte à la dixième question, et à la troisième révélation (V4). Elle relit les questions révélées.

La CI n'a pas tourné sur ce commit : le Done technique n'est pas constaté ici.

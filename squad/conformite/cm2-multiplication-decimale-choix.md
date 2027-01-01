# Texte : cm2-multiplication-decimale-choix

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-6)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-multiplication-decimale-choix.yaml`, `07441886`. Contenu neuf (R9), relu en entier
- **Critères** : `criteres-prealables.md` (sections 2, 3, 12 et 15). Écran : `ecran-choix.md`
- **Verdict** : **REFUSE, premier refus**
- **Couverture** : `MAT-CM2-18`. Le résultat est vérifié, la technique posée n'est pas servie. Rien n'est couvert avant la levée du refus

## Motif du refus

- **MUL-1** (CC4) : deux distracteurs ne viennent d'aucune erreur trouvée. Essayées sur chaque item, par script : table voisine,
  retenue oubliée, mal posée ou ajoutée trop tôt, produit non décalé ou oublié, retenue de l'addition oubliée, virgule déplacée.
  - Item 2 (12,8 × 7), « 97,6 » : aucune ne donne 976.
  - Item 10 (0,75 × 48), « 35 » : aucune ne donne 3 500.

## Textes acceptés d'avance

Un champ absent du tableau ne change pas.

| Item | Champ | Texte | Erreurs |
|---|---|---|---|
| 2 | `distracteurs` | `["79,6", "74,6"]` | 79,6 : la retenue 1 oubliée. 74,6 : les deux retenues oubliées |
| 10 | `distracteurs` | `["34", "9"]` | 34 : la retenue 2 oubliée dans 75 × 4. 9 : le second produit non décalé |

Après correction, la bonne réponse est la plus petite 5 fois sur 12, au milieu 2 fois et la plus grande 5 fois : accepté.

## Accepté

- Les 12 résultats sont justes, recalculés par script. Aucun distracteur n'a la valeur de la bonne réponse.
- CC1 : 8 items sur 12 ont un multiplicateur de deux chiffres.
- La place de la virgule ne suffit pas : aux items 2, 5, 7, 10 et 12, aucun distracteur n'est une simple erreur de
  virgule.
- Les 22 autres distracteurs se rattachent à une erreur, parfois rare : 34,08 (8 × 3 pris pour 8 × 2), 104,6 (4 retenu au lieu
  de 3).
- Indices, explications, titre et consigne : acceptés.

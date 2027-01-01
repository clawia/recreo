# Texte : cm2-estimer-choix

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-6)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-estimer-choix.yaml`, `07441886`. Contenu neuf (R9), relu en entier
- **Critères** : `criteres-prealables.md` (sections 2, 3, 12 et 15). Écran : `ecran-choix.md`
- **Verdict** : **VALIDE SOUS RESERVE**
- **Couverture** : `MAT-CM2-16`, les quatre opérations. Aucune part non servie

## Réserves

- **EST-R1**, 2027-01-02 (C3) : la bonne réponse est la valeur du milieu 7 fois sur 12, dont les 4 divisions, et la plus petite
  une seule fois. Choisir la valeur du milieu sans calculer réussit 7 fois sur 12 au lieu de 4. Aucun critère écrit avant le code ne
  fixe cette répartition : ce n'est pas un refus. Les propositions sont mélangées, leur place à l'écran ne dit rien.
  Textes acceptés d'avance, qui donnent 2 fois la plus petite, 5 le milieu et 5 la plus grande :

  | Item | `distracteurs` | Erreurs |
  |---|---|---|
  | 9 (397 ÷ 4) | `["400", "1 000"]` | l'arrondi donné sans diviser, un rang de trop |
  | 10 (63,5 ÷ 8) | `["7", "0,8"]` | quotient entier, un rang de moins |

- **EST-R2**, 2027-01-02 (écran) : à 1024 x 640, les items 1 à 4 vont à la ligne après le signe, « 198 + » puis « 403 ? »
  (`P1444`).

## Relu

- Les 12 résultats exacts sont recalculés par script. Aucun n'est proposé. Chaque distracteur est au moins 7,9 fois plus loin du
  résultat exact que la bonne réponse, pour 3 demandé.
- CC1 : 8 items sur 12 ont un décimal ou une division.
- CC4 : nombre tronqué au lieu d'arrondi, rang de trop ou de moins, autre opération, quotient entier. Chaque erreur a un nom.
- Indices, explications, titre et consigne : acceptés.

# Texte : cm2-division-decimale-choix

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-6)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-division-decimale-choix.yaml`, relu en entier à `07441886` (R9),
  puis le diff de `6f1ee87e`
- **Critères** : `criteres-prealables.md` (sections 2, 3, 12 et 15). Écran : `ecran-choix.md`
- **Verdict** : **VALIDE SOUS RESERVE**
- **Couverture** : `MAT-CM2-19`, les deux parts : dividende entier, dividende décimal. Le résultat est vérifié, la technique
  posée n'est pas servie

## Réserves

- **DIV-R1**, 2027-01-02 : la technique posée n'est pas servie, comme la section 15 l'annonce. La ligne n'est pas couverte en entier.
- **DIV-R2**, 2027-01-02 (CC4) : 6,625 (45 ÷ 8), 3,25 (9 ÷ 4) et 13,5 (100 ÷ 8) ont une cause, le rang du multiple compté
  depuis zéro (0, 8, 16, 24, 32, 40 : « 6 fois 8 »), puis un reste juste. Ce n'est pas un refus. Ces réponses dépassent le quotient
  d'une unité, et un élève qui sait que 6 × 8 = 48 les écarte sans poser. Textes acceptés d'avance, à écrire ensemble :

  | Item | `distracteurs` | Erreurs |
  |---|---|---|
  | 3 (45 ÷ 8) | `["56,25", "5,5"]` | virgule au mauvais rang, reste écrit après la virgule |
  | 4 (9 ÷ 4) | `["22,5", "2,1"]` | virgule au mauvais rang, reste écrit après la virgule |
  | 5 (100 ÷ 8) | `["12,4", "1,25"]` | reste écrit après la virgule, virgule au mauvais rang |

## Réserve levée (R8)

- **DIV-R3** (CC5), item 12 (32,4 ÷ 8) : l'indice ne parlait que de la virgule, pour une erreur sur le zéro de 4,05. `6f1ee87e` écrit le
  texte accepté d'avance.

## Relu

- Les 13 résultats sont justes, recalculés par script. Aucun quotient ne dépasse les millièmes, tous les diviseurs ont un chiffre.
- CC1 : les 13 quotients sont décimaux. 6 dividendes sont entiers, 7 décimaux.
- Les autres distracteurs : reste écrit après la virgule (4,1, 4,3, 12,4, 1,2 et 1,13), virgule oubliée ou au mauvais rang, zéro
  ajouté ou oublié, chiffre du quotient oublié (2,4).
- CC5 : l'explication prouve le quotient par le produit. Acceptée.
- Titre et consigne : acceptés.

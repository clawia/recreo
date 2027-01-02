# Texte : cm2-estimer-choix

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-6)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-estimer-choix.yaml`, relu en entier à `07441886` (R9),
  puis le diff de `6f1ee87e`
- **Critères** : `criteres-prealables.md` (sections 2, 3, 12 et 15). Écran : `ecran-choix.md`
- **Verdict** : **VALIDE**, réserves levées le 2027-01-02
- **Couverture** : `MAT-CM2-16`, les quatre opérations. Aucune part non servie

## Réserves levées (R8)

- **EST-R1** (C3) : la bonne réponse était la valeur du milieu 7 fois sur 12. `6f1ee87e` écrit les distracteurs acceptés d'avance aux
  items 9 (400 : l'arrondi donné sans diviser) et 10 (0,8 : un rang de moins). Elle est la plus petite 2 fois, au milieu 5 fois et la
  plus grande 5 fois.
- **EST-R2** (écran, `P1444`) : les 12 opérations tiennent sur une ligne aux trois fenêtres, mesuré à l'arrivée. Le signe moins des
  items 3 et 4 s'affiche normalement.

## Relu

- Les 12 résultats exacts sont recalculés par script. Aucun n'est proposé. Chaque distracteur est au moins 7,9 fois plus loin du
  résultat exact que la bonne réponse, pour 3 demandé.
- CC1 : 8 items sur 12 ont un décimal ou une division.
- CC4 : nombre tronqué au lieu d'arrondi, rang de trop ou de moins, autre opération, quotient entier, arrondi donné sans diviser. Chaque erreur a un nom.
- Indices, explications, titre et consigne : acceptés.

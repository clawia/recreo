# Texte : cp-nombres-collections-denombrer

- **Juge** : `nadia-prof`, 2026-12-30, sprint s03
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-nombres-collections-denombrer.yaml`, `3139b20c`
- **Source** : aucune, contenu neuf (R9), relu collection par collection. Écran non jugé (R12)
- **Critères** : `criteres-prealables.md` (sections 3 et 8, M11a, M11h, M11i, M11j)
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CP-01` peut être couverte en entier (section 9), une fois l'écran du dénombrement validé (R15).
  D'ici là, elle reste en cours.

## Relu

| Collection | Faux nombres | Erreurs visées (N3) |
|---|---|---|
| 26 | 62, 27 | inversion, un objet de plus |
| 40 | 30, 41 | un paquet oublié, un objet de plus |
| 63 | 53, 36 | un paquet oublié, inversion |
| 68 | 86, 67 | inversion, un objet de moins |

- Écarts recalculés : les commentaires du YAML sont justes. Chaque erreur de N3 sert au moins une fois (M11h).
- N2 et M11a : 4 collections de 26 à 68 objets, deux au-delà de 60, 197 objets en tout.
- La bonne réponse n'est pas toujours au même rang : la plus petite pour 26, celle du milieu pour 40 et 68, la plus
  grande pour 63 (C3).
- L'indice suit M11i et ne donne aucun nombre d'objets. À 40, il ne reste pas d'objet seul : l'indice reste vrai, et le
  garder identique ne trahit rien.
- M11j, lu dans `QuestionADenombrer.explication()` : « 2 paquets de dix et 6 : 26 », « 4 paquets de dix : 40 ».
- N1 dépend de la mécanique : l'enfant marque et groupe à l'écran, à vérifier à l'audit.

## Entrée de catalogue

Acceptée telle quelle : titre « Les paquets de dix », consigne « Fais des paquets de dix, puis choisis le nombre. »
(9 mots, C4), consigne pour l'adulte « Laissez l'enfant toucher les objets un par un. Ne comptez pas à sa place. »,
4 manches (M11a). Aucun jeu du catalogue ne porte déjà ce titre.

La durée d'environ 200 appuis reste la réserve ouverte de M11, sur la mécanique et non sur ce texte.

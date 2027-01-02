# P1711 - Un « ? » collé à une parenthèse n'est pas remplacé par la réponse

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2027-01-02, sprint 9 (K-1)
- Propriétaire : `theo-archi`

## Symptôme

Dans « 7 × 12 = (7 × 10) + (7 × ?) », la bonne réponse ne prendrait pas la place du « ? » à la fin de la question : M9f et M9n
ne seraient pas tenus.

## Preuve

Motif `INCONNUE` de `Segment.java` à `bed6de2a`, rejoué hors de l'application avec le module `re` de Python. L'écran n'est pas
joué.

| Énoncé | « ? » reconnu |
|---|---|
| `7 × 12 = (7 × 10) + (7 × ?)` | non |
| `(? + 5) × 2 = 30` | non |
| `7 × 12 = (7 × 10) + ?` | oui |
| `a + 15 = 40. Que vaut a ?`, espace ordinaire | oui, à tort |
| la même, espace insécable | non, comme voulu |

## Cause

Le motif exige une espace ou un bord du texte après le « ? », et une espace, un bord, ou un signe d'opération suivi d'une
espace avant lui.

## Correction

Aucune dans le code. Le contenu du sprint 9 évite ces écritures (CT4, section 17 de `criteres-prealables.md`).

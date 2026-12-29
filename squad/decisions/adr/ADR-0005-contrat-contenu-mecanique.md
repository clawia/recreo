# ADR-0005 - Contrat entre contenu et mécanique, avec saisie et désignation

- **Date** : 2026-12-28
- **Auteur** : `theo-archi`
- **Statut** : Remplacée par `ADR-0008`
- **Remplace** : `ADR-0003`

## Contexte

`ADR-0003` refusait les paquets `saisie` et `designation` et ne disait pas quand l'indice est rendu. S1-6 et S1-7
ont livré les deux mécaniques, et une réponse est restée un texte.

## Décision

**Une mécanique est une valeur de `Mecanique`** : son identifiant de catalogue, sa famille (`DEC-0002`) et le type
de `Question` qu'elle joue. Il y en a trois : `choix`, `designation`, `saisie`. Un type de question et sa
mécanique arrivent dans le même commit.

**Une réponse est un texte** : une proposition, un mot écrit ou l'identifiant d'une zone. `Question` dit si elle
est recevable après les erreurs déjà faites, si elle est juste et combien d'erreurs mènent à la révélation. Un
plateau (sprint 2) demandera peut-être une autre forme : ce sera une nouvelle décision.

**L'état d'une question ne s'obtient qu'en jouant.** `QuestionEnCours` n'a pas de constructeur public et applique
E1 à E3 et V7. Les propositions sont mélangées au tirage, jamais à l'affichage.

**`QuestionEnCours.indice()` décide quand l'indice se montre**, le gabarit ne le décide pas :

| État | Indice rendu |
|---|---|
| Aucune erreur, ou bonne réponse trouvée | non |
| Après une erreur, tant que l'enfant peut répondre | oui |
| Révélation après deux ou trois erreurs | non, il a déjà été montré |
| Révélation dès la première erreur | oui, il n'a pas pu l'être avant |

Un paquet sans indice utilisable n'en rend jamais.

**Un gabarit de question ne reçoit qu'un `Ecran`** : jeu, rang, total, cœurs, question en cours, et la réponse
envoyée quand elle n'a rien coûté (V7).

**Le schéma est lu sans tolérance.** Les types acceptés sont `question`, `additions-bornees`, `designation` et
`saisie`. Une clé, un type ou une `exigenceDeForme` inconnus, ou un texte sans guillemets que YAML lit comme un
nombre, empêchent l'application de démarrer. Les clés de relecture de l'auteur sont acceptées par leur nom et ne
sont pas lues.

**Des propositions qui commencent toutes par `oeuvre-` sont des images.** Le schéma n'a pas de clé pour le dire :
le lecteur le déduit et `QuestionAChoix` le porte.

## Règles exécutables

| Règle | Où |
|---|---|
| Chaque mécanique a une famille | `MecaniqueTest` |
| Chaque type de question est joué par une mécanique | `ArchitectureTest` |
| Tout jeu servi se joue jusqu'à la réponse et jusqu'à la révélation | `JeuxJouablesTest` |
| L'indice est rendu après une erreur, et à la révélation seulement si elle suit la première | `PartieTest` de `domain` |
| Un contenu hors schéma est refusé | `CatalogueYamlTest` |

## Conséquences

- Un niveau autre que CP ou CM1 est refusé. Le CE1 demandera une valeur de `Niveau` et une règle de vies.
- Le refus d'une `exigenceDeForme` inconnue est dans `TypeDePaquet`, sans cas fautif dans les tests.

# ADR-0003 - Contrat entre contenu et mécanique

- **Date** : 2026-12-28
- **Auteur** : `theo-archi`
- **Statut** : Remplacée par `ADR-0005`

## Contexte

Les paquets gardent le schéma YAML de `round-two` (`DEC-0001`). Chaque mécanique déclare sa famille
(`DEC-0002`). Le contrôle d'écran demande un écran calculé depuis l'état seul (`ADR-0002`).

## Décision

**Une mécanique est une valeur de `Mecanique`** : son identifiant de catalogue, sa famille et le type de
`Question` qu'elle joue. Un type de question et sa mécanique arrivent dans le même commit.

**Une réponse est un texte** : une proposition, un mot écrit ou l'identifiant d'une zone. `Question` dit si
elle est recevable après les erreurs déjà faites, si elle est juste et combien d'erreurs mènent à la
révélation. Un plateau (sprint 2) demandera peut-être une autre forme : ce sera une nouvelle décision.

**L'état d'une question ne s'obtient qu'en jouant.** `QuestionEnCours` n'a pas de constructeur public et
applique E1 à E3 et V7. Les propositions sont mélangées au tirage, jamais à l'affichage.

**Un gabarit de question ne reçoit qu'un `Ecran`** : jeu, rang, total, cœurs, question en cours.

**Le schéma est lu sans tolérance.** Une clé inconnue, un texte sans guillemets que YAML lit comme un
nombre, ou un type de paquet inconnu empêchent l'application de démarrer. Les clés de relecture de
l'auteur sont acceptées par leur nom et ne sont pas lues. `round-two` ignorait une clé inconnue.

**Des propositions qui commencent toutes par `oeuvre-` sont des images** (`cp-rapprocher-deux-oeuvres`). Le
schéma n'a pas de clé pour le dire : le lecteur le déduit et `QuestionAChoix` le porte.

**Une valeur du catalogue change** : `mecanique: bandit-manchot` devient `mecanique: choix`. Les clés et les
paquets ne changent pas.

## Règles exécutables

| Règle | Où |
|---|---|
| Chaque mécanique a une famille | `MecaniqueTest` |
| Chaque type de question est joué par une mécanique | `ArchitectureTest` |
| Tout jeu servi se joue jusqu'à la réponse et jusqu'à la révélation | `JeuxJouablesTest` |
| Un contenu hors schéma est refusé | `CatalogueYamlTest` |

Les quatre règles d'`ADR-0001` sans classe à garder en ont maintenant : la liste `SANS_CLASSE_A_GARDER` est
retirée.

## Conséquences

- Les types de paquet `saisie` et `designation` sont refusés jusqu'à S1-6 et S1-7.
- Un niveau autre que CP ou CM1 est refusé. Le CE1 demandera une valeur de `Niveau` et une règle de vies.
- Essai jetable sur `69d13a14` : les 132 paquets CP et CM1 de type `question` et `additions-bornees` se
  chargent sans modification, et leurs 2 094 questions se jouent jusqu'à la réponse et à la révélation.

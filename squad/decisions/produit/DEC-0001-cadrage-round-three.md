# DEC-0001 - Cadrage de `round-three`

- **Type** : décision de produit et de process
- **Date** : 2026-12-27
- **Auteur** : session de cadrage avec l'utilisatrice, qui a tranché ; rédigé par l'agent principal
- **Statut** : **Acceptée**, plafond de 40 % remplacé par `DEC-0003`, largeur de 360 px remplacée par `DEC-0005`, ordre des niveaux remplacé par `DEC-0006`. Round lancé par l'utilisatrice le 2026-12-27.
- **Origine** : `DEC-0126` de `round-two`.

## But

Une application web qui couvre en priorité les programmes de **CP** et de **CM1**. Le CE1 attend la
fin de ces deux niveaux ; ses paquets restent sur `round-two`.

## Ce qui est repris

- **Départ** : branche vide, aucun code copié. `main` et `round-two` restent consultables.
- **De `round-two`** : le contenu CP et CM1 déjà validé par `nadia-prof`, avec le même schéma YAML, les
  référentiels et la matrice.
- **De `main`** : les mécaniques de jeu, le design et les vies. **Tout est soumis à la validation de
  `nadia-prof`.** Les mécaniques sont réécrites, leurs règles testées côté serveur.

## Squad et Done

- Neuf agents : PO, SM, architecte, deux développeurs seniors, QA, relecteur, designer, professeure des
  écoles. Travail en sprints agiles. La Scrum Master ne code plus.
- Opus pour `nadia-prof` et `theo-archi`, Sonnet pour les autres, toujours par alias.
- **Done** : CI verte et Done de `nadia-prof`. L'utilisatrice n'intervient pas dans le Done.
- La squad peut pousser seule sur `round-three` et ses branches. Ni force-push, ni push sur `main` ou
  `round-two`.

## Technique

- Java, Thymeleaf et htmx. **Java 25**, avec repli sur 21 si le JDK ou ArchUnit ne le permettent pas
  (à vérifier au sprint 0).
- JavaScript limité aux gestes, règles du jeu côté serveur.
- Playwright en Java pour les gestes et les débordements à 360 et 744 px.

## Erreurs de `round-two` à ne pas reproduire

L'utilisatrice a demandé de ne pas répéter ces erreurs. Les seuils chiffrés sont proposés par l'agent
principal et n'ont pas été discutés un par un.

| Erreur | Règle |
|---|---|
| Documentation recopiée puis corrigée | Le dépôt reste la source de vérité et **tous les problèmes y sont tracés**. Un problème = un fichier dans `squad/problemes/` (symptôme, preuve, cause, correction, statut). Un fait est écrit à un seul endroit. Une correction modifie le texte, Git garde l'ancienne version. Aucun plafond de taille |
| Environ 25 lignes de test pour une de production | Validateurs génériques, aucune classe de test par paquet |
| 167 jeux sur 173 sur le bandit manchot | Aucune mécanique au-dessus de 40 % des jeux d'un niveau, à partir du sprint 4 |
| Décisions amendées sans fin | Une décision est remplacée, jamais amendée |
| Audits pédagogiques répétés | Critères de `nadia-prof` avant le code. Après deux refus, la story retourne à la PO. Le motif d'un refus reste complet |
| Défauts d'écran trouvés à la clôture | `nadia-prof` joue à 360 et 744 px, après une erreur et à la révélation |
| Sprint s57 hors d'échelle | Un sprint s'arrête et se découpe à 2 millions de tokens générés |
| Porte technique annoncée verte avec un job rouge | Seule la CI GitHub du commit fait foi |

## Outils des agents

Chaque agent a un dossier `squad/outils/<nom-agent>/` avec ses outils réutilisables. S'y ajoutent, sur
proposition de l'agent principal :

- `squad/outils/commun/` pour les outils partagés ;
- un index, `squad/outils/README.md`, à lire avant de créer un outil : nom, usage, commande,
  propriétaire. La CI refuse un outil absent de l'index ;
- un test pour tout outil dont le résultat sert à un Done, et aucun script jetable ailleurs.

## Compte GitHub

`recreo` utilise le compte GitHub **personnel** de l'utilisatrice, propriétaire du dépôt, avec son
adresse `noreply`. Le réglage est limité à ce dépôt : la configuration globale et les dépôts
professionnels ne changent pas. Le token vit dans `.env`, jamais commité. La CI de `round-three` refuse
un commit portant une adresse professionnelle. L'historique existant n'est pas réécrit.

## Ordre proposé des sprints

1. Sprint 0 : socle, CI, critères préalables de `nadia-prof` (vies, design, reprise de ses verdicts).
2. Sprint 1 : design, vies, mécanique à choix, import du contenu validé.
3. Sprint 2 : associer et memory.
4. Sprint 3 : glisser-déposer, puzzle, texte à trou.
5. Sprint 4 : droite graduée et quiz.
6. Ensuite : les lignes CP et CM1 restantes, puis les lignes non couvrables que les nouvelles
   mécaniques débloquent.

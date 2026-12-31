# recreo - round-three

Application web de révision scolaire par mini-jeux. **Priorité : couvrir les programmes de CP et de
CM1.** Le CE1 attend que ces deux niveaux soient terminés.

Le cadrage est dans `squad/decisions/produit/DEC-0001-cadrage-round-three.md`, le process dans
`squad/README.md`. Ce fichier ne les répète pas.

## Origine

Reconstruction à partir d'une branche vide. `main` et `round-two` se consultent avec
`git show <branche>:<chemin>`. Elles sont en lecture seule : aucun commit, aucun push.

- De `round-two` : le contenu CP et CM1 validé par `nadia-prof`, les référentiels, la matrice.
- De `main` : les mécaniques, le design et les vies, comme modèles. Le code est réécrit.

## Produit

- Une **mécanique** ne connaît ni matière ni niveau. Un **contenu** YAML ne contient aucun code.
- Un élève de CP est toujours accompagné par un adulte. Le contenu reste écrit pour un enfant qui lit
  encore peu.
- Aucune persistance : l'état d'une partie vit dans la session HTTP.

## Technique

- Java 25, Spring Boot, Thymeleaf, htmx, Maven multi-module. Un seul fat jar, aucun build Node.
- Dépendances vers l'intérieur : `domain` <- `application` <- `adapters` <- `bootstrap`. Spring
  seulement dans les adapters et `bootstrap`. Toute règle d'architecture est un test ArchUnit.
- Les règles du jeu sont côté serveur. Le JavaScript ne porte que des gestes et de l'affichage.
- Tests dans le même commit que le code. Un contenu est vérifié par des validateurs génériques :
  **aucune classe de test dédiée à un paquet**.
- `mvn -pl <module>` s'emploie toujours avec `-am`, sinon Maven mesure une version installée ancienne.

## Shell sous Windows

Pour toute commande, pas seulement pour les outils (`P0903`, `P0904`).

- Au-delà d'une cinquantaine de lignes, pas de heredoc : écrire le script avec l'outil Write, hors de `/tmp` et du
  dépôt, puis l'exécuter. Le shell refuse les commandes d'environ 6 000 caractères et plus.
- Python : `python -X utf8`, sinon la sortie accentuée échoue en cp1252.
- Pour isoler un script Python du contenu de son dossier : `-P`, pas `-I`. `-I` masque aussi `yaml`, `playwright`
  et `PIL`.
- `find` avec `-path` : écrire `command /usr/bin/find`. À travers RTK, le motif est développé et la commande échoue.
- `unzip` est absent : `python -m zipfile -e <archive> <dossier>`.
- Version de Playwright : `python -m pip show playwright`. Le module n'a pas d'attribut `__version__`.
- Installer un navigateur Playwright : toujours avec `PLAYWRIGHT_SKIP_BROWSER_GC=1` (`P0001`).

## Dépôt

- **Le dépôt est la source de vérité.** Tout problème y est tracé dans `squad/problemes/`.
- Un fait est écrit à un seul endroit, les autres fichiers y renvoient.
- Une erreur se corrige dans le texte. Git garde l'ancienne version, pas d'annotation empilée.
- Une décision est remplacée par une nouvelle décision, jamais amendée.
- Message de commit en ASCII, préfixé : `[CAM] [SOF] [THEO] [MARC] [LEA] [YAN] [INES] [REL] [NAD]`.
- Tirets simples et guillemets droits. Pas d'emoji hors du contenu destiné à l'enfant.
- Le texte lu par l'enfant est en français correct et accentué.
- Dépôt public : aucun secret, aucun chemin de poste de travail, aucune adresse professionnelle.

## GitHub

- L'identité et l'authentification Git sont réglées localement pour ce dépôt. Ne pas les modifier, ne
  pas toucher à la configuration globale, ne jamais lancer `gh auth switch` ou `gh auth login`.
- `gh` se lance par `bash squad/outils/commun/gh-perso.sh <arguments>`.
- Push autorisé sur `round-three` et ses branches de travail. **Jamais de force-push, jamais de push
  sur `main` ou `round-two`.**
- Un processus s'arrête par son PID, jamais par son nom.

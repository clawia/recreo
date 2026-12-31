# Outils de la squad

**À lire avant d'écrire un script.** Si un outil proche existe, demande à son propriétaire de l'étendre.

- Chaque agent a son dossier. `commun/` contient les outils partagés.
- Tout le monde peut lancer un outil, seul son propriétaire le modifie.
- La CI refuse un outil absent de cette table.
- Un outil dont le résultat sert à un Done a un test, `<nom>-test.py` ou `<nom>-test.sh`, lancé par la CI.
- Aucun script jetable dans les autres dossiers de `squad/`.

## Shell sous Windows

Ces règles valent pour toute commande, pas seulement pour les outils (`P0903`).

- Au-delà d'une cinquantaine de lignes, pas de heredoc : écrire le script avec l'outil Write, hors de `/tmp` et du
  dépôt, puis l'exécuter. Le shell refuse les commandes d'environ 6 000 caractères et plus.
- Pour isoler un script Python du contenu de son dossier : `python -P`, pas `-I`. `-I` masque aussi `yaml`,
  `playwright` et `PIL`.
- `find` avec `-path` : écrire `command /usr/bin/find`. À travers RTK, le motif est développé et la commande échoue.
- `unzip` est absent : `python -m zipfile -e <archive> <dossier>`.
- Version de Playwright : `python -m pip show playwright`. Le module n'a pas d'attribut `__version__`.

| Outil | Usage | Commande | Propriétaire |
|---|---|---|---|
| `commun/verifier-depot.py` | Préfixes et adresses des commits, chemins de poste, jetons, décisions amendées, tests dédiés à un paquet, index des outils | `python squad/outils/commun/verifier-depot.py [plage]` | `theo-archi` |
| `commun/gh-perso.sh` | Lancer `gh` avec le compte du dépôt | `bash squad/outils/commun/gh-perso.sh run list` | `sofia-sm` |
| `camille-po/totaux-couverture.py` | Totaux CP et CM1 des lignes et des paquets, cohérence matrice, référentiels, paquets | `python squad/outils/camille-po/totaux-couverture.py` | `camille-po` |
| `marc-dev/comparer-contenu.py` | Contenu servi contre round-two à `69d13a14` (R1) : paquets, catalogue, images, seuls écarts admis en sections 5 et 6 des critères ; paquets neufs validés dans `paquets.md`, avec leurs images ; images du registre des droits ; noms neutres de `P0750` | `python squad/outils/marc-dev/comparer-contenu.py` | `marc-dev` |
| `marc-dev/couples-r11.py` | Couples mecanique et type d'item des jeux servis (R11), la disposition au jeu a choix, avec l'item le plus long de chacun (R12) | `python squad/outils/marc-dev/couples-r11.py` | `marc-dev` |
| `sofia-sm/analyser-sessions.py` | Appels shell en erreur par agent et par cause connue, pour la revue des sessions | `python squad/outils/sofia-sm/analyser-sessions.py <dossier des sessions> <début UTC> [fin UTC]` | `sofia-sm` |
| `sofia-sm/compter-tokens.py` | Tokens d'un sprint par agent et par modèle, échec au-delà du plafond de 2 millions | `python squad/outils/sofia-sm/compter-tokens.py <session.jsonl> <début UTC> [fin UTC]` | `sofia-sm` |

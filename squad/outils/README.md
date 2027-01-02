# Outils de la squad

**À lire avant d'écrire un script.** Si un outil proche existe, demande à son propriétaire de l'étendre.

- Chaque agent a son dossier. `commun/` contient les outils partagés.
- Tout le monde peut lancer un outil, seul son propriétaire le modifie.
- La CI refuse un outil absent de cette table.
- Un outil dont le résultat sert à un Done a un test, `<nom>-test.py` ou `<nom>-test.sh`, lancé par la CI.
- Aucun script jetable dans les autres dossiers de `squad/`.

Les règles de shell sous Windows sont dans `CLAUDE.md`.

| Outil | Usage | Commande | Propriétaire |
|---|---|---|---|
| `commun/verifier-depot.py` | Préfixes et adresses des commits, chemins de poste, jetons, décisions amendées, tests dédiés à un paquet, index des outils | `python squad/outils/commun/verifier-depot.py [plage]` | `theo-archi` |
| `commun/gh-perso.sh` | Lancer `gh` avec le compte du dépôt | `bash squad/outils/commun/gh-perso.sh run list` | `sofia-sm` |
| `camille-po/totaux-couverture.py` | Totaux CP, CM1 et CM2 des lignes, lignes restantes et paquets ; cohérence matrice, référentiels, paquets, codes retirés et jeux à revoir | `python squad/outils/camille-po/totaux-couverture.py` | `camille-po` |
| `camille-po/parts-familles.py` | Part de chaque famille de `DEC-0002` par niveau au catalogue, échec au-delà du plafond de `DEC-0003` ; CM2 sans plafond avant sa couverture (`DEC-0006`) | `python squad/outils/camille-po/parts-familles.py [plafond]` | `camille-po` |
| `marc-dev/comparer-contenu.py` | Contenu servi contre round-two à `69d13a14` (R1) : paquets, catalogue, images, seuls écarts admis en sections 5, 6, 14 et 15 des critères ; paquets neufs validés dans `paquets.md`, avec leurs images ; images du registre des droits ; noms neutres de `P0750` ; dessin de `FRI-R3` et textes de `PCL-R1` | `python squad/outils/marc-dev/comparer-contenu.py` | `marc-dev` |
| `marc-dev/couples-r11.py` | Couples mecanique et type d'item des jeux servis (R11), la disposition au jeu a choix, avec l'item le plus long de chacun (R12) | `python squad/outils/marc-dev/couples-r11.py` | `marc-dev` |
| `sofia-sm/analyser-sessions.py` | Appels d'outil en erreur par outil, agent et cause, pour la revue des sessions | `python squad/outils/sofia-sm/analyser-sessions.py <dossier des sessions> <début UTC> [fin UTC]` | `sofia-sm` |
| `sofia-sm/mesurer-temps.py` | Durée totale et active d'un sprint, `verify` locaux complets et ciblés, durée des runs CI verts. Les runs viennent de `gh-perso.sh run list --workflow CI --limit 150 --json createdAt,updatedAt,conclusion`, écrit hors du dépôt | `python squad/outils/sofia-sm/mesurer-temps.py <dossier des sessions> <début UTC> <fin UTC> [runs.json]` | `sofia-sm` |
| `sofia-sm/compter-tokens.py` | Tokens d'un sprint par agent et par modèle, échec au-delà du plafond de 2 millions | `python squad/outils/sofia-sm/compter-tokens.py <session.jsonl> <début UTC> [fin UTC]` | `sofia-sm` |

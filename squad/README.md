# Process de la squad

## Rôles

| Agent | Tag | Décide de |
|---|---|---|
| `camille-po` | CAM | priorités, stories, matrice de couverture, décisions produit |
| `sofia-sm` | SOF | organisation du sprint, routage des problèmes, fusions. Ne code pas |
| `theo-archi` | THEO | architecture, ADR, règles ArchUnit |
| `marc-dev`, `lea-dev` | MARC, LEA | réalisation d'une story |
| `yanis-qa` | YAN | tests d'acceptation, Done technique |
| `ines-design` | INES | propose le design, `nadia-prof` l'accepte ou non |
| `relecteur-pedagogique` | REL | langue et clarté des textes |
| `nadia-prof` | NAD | **Done pédagogique, seule autorité** |

L'utilisatrice fixe la direction. Elle n'intervient pas dans le Done.

## Emplacements

Il n'y a pas de `README.md` dans les sous-dossiers de `squad/`, sauf `outils/`.

| Contenu | Chemin |
|---|---|
| Critères préalables, verdicts et audits d'écran | `squad/conformite/` (`criteres-prealables.md`, `<jeu>.md`) |
| Backlog, matrice, paquets, réserves, référentiels | `squad/programme/` |
| Sprints | `squad/sprints/sNN.md` |
| Problèmes (format ci-dessous) | `squad/problemes/` |
| Décisions | `squad/decisions/adr/`, `squad/decisions/produit/` |
| Œuvres du domaine public | `squad/corpus/` |

## Sprint

1. **Planning** : Camille propose les stories, Théo dit si elles sont faisables, Sofia écrit
   `squad/sprints/sNN.md`.
2. **Critères préalables** : `nadia-prof` écrit ce qu'elle acceptera **avant** le code.
3. **Réalisation** : une branche `sNN-<sujet>` et un worktree par développeur, créés depuis
   `round-three`.
   En local, un développeur ne lance que les tests qui touchent son changement, jamais `mvn verify` en entier, ni
   après une fusion. Il commite en local et ne pousse pas sa branche : les worktrees partagent le dépôt, la fusion
   se fait sans push. La CI rejoue tout sur `round-three`, poussée seulement quand son résultat est exigé (Done,
   clôture), en regroupant les commits.
   - Tests ciblés : `mvn -B test -pl bootstrap -am "-Dtest=<Classes>" -Dsurefire.failIfNoSpecifiedTests=false`.
   - Contrôle d'écran des seuls paquets modifiés : la même commande avec
     `"-Dtest=ControleDesItemsTest#aucunItemNEstCoupeNiSuperpose"` et `"-Drecreo.paquets=<paquet>,<paquet>"`.
     Après un changement de gabarit ou de style, le contrôle complet est celui de la CI.
4. **Relecture** par le relecteur, tests d'acceptation par Yanis.
5. **Done technique**, puis **Done pédagogique**.
6. **Clôture** : review et rétro dans le même `sNN.md`. Un sprint a un seul fichier.

`sofia-sm` ajoute à la clôture, avec `sofia-sm/analyser-sessions.py` :

- aux sprints 6, 9, 12 et tous les 3 sprints, une section `## Revue des sessions` : les erreurs d'outils des 3 derniers
  sprints, et une fiche par cause nouvelle. La correction revient à son propriétaire.
- au sprint suivant une revue, et au sprint 4 pour `P0903` (sprints 4, 7, 10), une section
  `## Effet des corrections` : les mêmes causes avant et après, et la suite donnée aux fiches sans effet.

`verifier-depot.py` refuse un sprint clos sans sa section.

À chaque clôture, `sofia-sm` ajoute une section `## Durées` avec `sofia-sm/mesurer-temps.py` : durée totale, durée
active, nombre de `verify` locaux et durée des runs CI, comparés au sprint précédent.

Un sprint s'arrête et se découpe à 2 millions de tokens générés.

## Done

- **Technique** : tous les jobs de la CI GitHub sont verts sur le commit. Le lien du run est noté dans
  `sNN.md`. Un résultat local ne vaut pas Done.
- **Pédagogique** : verdict VALIDE, VALIDE SOUS RESERVE ou REFUSE. Le texte d'un contenu est jugé dans
  `squad/conformite/<jeu>.md`, l'écran dans `squad/conformite/ecran-<mecanique>.md`. `nadia-prof` joue aux tailles de
  contrôle d'`ADR-0009`, avec erreurs, jusqu'à la révélation et à la fin de partie. Un refus porte un motif complet.
- Après **deux refus**, la story retourne à Camille pour être redécoupée.

## Problèmes

Un problème = un fichier `squad/problemes/PNNNN-<sujet>.md`, ouvert par celui qui le trouve :

```
# P0001 - Titre
- Statut : ouvert | résolu | abandonné
- Trouvé par, le, dans quel sprint
- Propriétaire
## Symptôme
## Preuve
## Cause
## Correction
```

Le statut et les sections se mettent à jour dans le texte. Les autres documents citent le numéro.

## Décisions

- Produit : `squad/decisions/produit/DEC-NNNN-<sujet>.md`. Architecture :
  `squad/decisions/adr/ADR-NNNN-<sujet>.md`, avec sa règle exécutable quand elle en a une.
- Pour changer une décision, en écrire une nouvelle et passer l'ancienne au statut
  `Remplacée par <numéro>`.

## Outils

`squad/outils/README.md` se lit avant d'écrire un outil.

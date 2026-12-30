# Couples à rejouer au sprint 3 (R14)

- **Auteur** : `nadia-prof`, 2026-12-30
- **Base** : `git diff 8bab0018 f50f3ff9` sur les gabarits, le style et les scripts. `8bab0018` est l'objet du dernier audit
  d'associer et du memory. Couples : `python squad/outils/marc-dev/couples-r11.py`

Les verdicts sont dans les fiches, pas ici.

| Mécanique | Couples | Ce qui a changé | Rejoué | Fiche |
|---|---|---|---|---|
| glisser-déposer | ordre : en Rang, en colonne, en phrase | mécanique neuve | oui | `ecran-glisser-deposer.md` |
| texte à trou | élément court ; phrase | mécanique neuve | oui | `ecran-texte-a-trou.md` |
| associer | catégories + image | couple neuf | oui | `ecran-associer.md` |
| associer | paires ; paires + image ; catégories ; catégories + image + texte support ; catégories + texte support + lecture par l'adulte | `P0642`, `P0770`, script des plateaux | oui | `ecran-associer.md` |
| memory | paires | `P0643` | oui | `ecran-memory.md` |
| choix | les 9 couples de la fiche | `choix.html`, `supports.html` et `fin.html`, partagés avec le texte à trou | oui | `ecran-choix.md` |
| saisie | les 2 couples | `fin.html` | oui | `ecran-saisie.md` |
| désignation | image | `fin.html` | oui | `ecran-designation.md` |
| puzzle | tuiles ; tuiles + lecture par l'adulte ; tuiles + image + lecture par l'adulte | mécanique neuve | oui | `ecran-puzzle.md` |
| dénombrer | collections + lecture par l'adulte | mécanique neuve | oui | `ecran-denombrer.md` |

- `P0502` n'est pas livré : les œuvres au choix restent sur deux colonnes à 640 px. Le couple se rejoue après le code.
- Second passage à `9a60ee68`, `git diff f50f3ff9 9a60ee68` : `P0880`, `P0881` et `P0891` font rejouer l'ordre et le puzzle,
  `P0882` et `P0883` les trois couples d'associer à images et les écrans de fin, `P0884` le choix et le texte à trou.
- Pas rejoués à `9a60ee68` : le memory et les trois couples d'associer sans image. Leur gabarit n'a pas changé, et les règles de
  style modifiées visent les suites et les images.
- Troisième passage à `18c52de4` : tuiles + image + lecture par l'adulte, seul, pour `P0892`.
- Quatrième passage à `4d4cc7e5` : l'ordre, dans ses trois formes, pour `P0894`. Le style modifié ne vise que la colonne.
- Restent à rejouer après correction : les réserves `P0881` et `P0893`.

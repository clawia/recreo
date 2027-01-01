# P1170 - Deux titres du CP se confondent : "Vivant ou pas vivant" et "Vivant ou pas"

- Statut : ouvert
- Trouvé par `nadia-prof`, 2027-01-01, sprint 5 (audit de l'accueil)
- Propriétaire : `camille-po`

## Symptôme

Sur l'écran "Questionner le monde" du CP, deux cartes ne diffèrent que par le dernier mot. Un lecteur débutant peut les
confondre.

## Preuve

`catalogue.yaml` à `be0bd833` :

| Jeu | Titre | Consigne |
|---|---|---|
| `bandit-manchot-vivant-non-vivant-cp` | Vivant ou pas vivant | Lis bien, puis dis si c'est un être vivant, ou lequel des trois l'est. |
| `associer-qlm-vivant-cp` | Vivant ou pas | Range : être vivant, objet ou matière ? |

## Cause

`P1163` a traité les titres identiques, pas les titres proches. AC9 est tenu : il y a un mot d'écart.

## Correction

Proposition : `associer-qlm-vivant-cp` devient "Range : vivant, objet ou matière", qui nomme ses trois catégories. Espace
insécable avant les deux-points. Retenu par `camille-po`, écrit dans `catalogue.yaml` et `TITRES_ADMIS`. Reste : relecture par
`relecteur-pedagogique`, avis de `nadia-prof`.

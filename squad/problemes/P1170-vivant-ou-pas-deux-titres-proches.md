# P1170 - Deux titres du CP se confondent : "Vivant ou pas vivant" et "Vivant ou pas"

- Statut : résolu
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
insécable avant les deux-points. Retenu par `camille-po`, écrit dans `catalogue.yaml` et `TITRES_ADMIS`.

## Avis de `nadia-prof`

**VALIDE**, lu dans `catalogue.yaml` à `40e95e82`.

- **Langue et clarté** : français correct, espace insécable présente. Le titre dit le geste et nomme les trois cases du
  plateau, en accord avec la consigne. "vivant" y abrège "Être vivant", sans ambiguïté.
- **Distinction** : aucun autre jeu du catalogue ne porte ce titre. Parmi les 21 cartes de "Questionner le monde" au CP,
  "Vivant ou pas vivant" commence autrement, et "Les matières" n'a qu'un mot en commun.
- **Écran** : deux lignes à 640, 744 et 1024 px de large, "matière" seul sur la seconde, à 24 px, sans débordement, avec ou
  sans la pastille de classe. Mesuré sous Chromium 159 sur une page jetable avec `recreo.css` et Andika, pas sur le jar.

## Relecture de `relecteur-pedagogique`

Rien à changer, titre et consigne lus dans `catalogue.yaml` à `08e54962` : orthographe, accents et espaces insécables
corrects. La consigne dit le geste et reprend les trois catégories du titre.

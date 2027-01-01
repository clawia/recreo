# P1174 - Deux cartes "Décrire une œuvre" sur l'écran des matières

- **Statut** : ouvert
- **Trouvé par** : `nadia-prof`, le 2027-01-01, après le sprint 5, au rejeu de `07eedb9a`
- **Propriétaire** : à désigner par `sofia-sm`

## Symptôme

Sur `/matieres`, avec "Arts plastiques" et "Histoire des arts" ouverts, deux cartes portent le même texte, "Décrire une
œuvre". AC9 demande un mot de différence au moins entre deux cartes d'un même écran.

## Preuve

`catalogue.yaml` : `bandit-manchot-decrire-une-oeuvre-cp` et `associer-hda-decrire-cm1` ont ce titre. Les deux cartes sont
visibles ensemble aux trois fenêtres. C'est la seule paire parmi les 174 cartes.

## Cause

Les deux matières étaient sur deux écrans. Dans "Tous les jeux", la classe écrite sur la carte les distingue. Les cartes de
`/matieres` ne portent pas la classe, elle est dans le titre du groupe.

## Correction

Non faite, non bloquante. L'une des deux suffit : changer le titre d'un des deux jeux, ou écrire la classe sur les cartes de
`/matieres`.

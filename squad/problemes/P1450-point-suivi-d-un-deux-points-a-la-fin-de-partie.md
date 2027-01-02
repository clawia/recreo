# P1450 - L'écran de fin écrit « . : » après une phrase à relier ou à classer
- Statut : résolu
- Trouvé par `lea-dev`, le 2027-01-02, au sprint 7 (S7-7)
- Propriétaire : `lea-dev`, routage par `sofia-sm` ; séparateur jugé par `nadia-prof`

## Symptôme

Quand l'élément d'un plateau est une phrase, la révision de fin colle un deux-points après son point final :
« Le lion dévore sa proie. : manger avec avidité ».

## Preuve

Lecture de `templates/jeu/associer.html`, fragment `revision`, qui écrit ` : ` après chaque élément. Vu à
l'écran par `nadia-prof` à `73b17394`, à la fin de `cm2-mots-sens-associer` et de `cm2-nature-mots-classer`. Parmi les paquets de
S7-7, eux seuls sont concernés : avec 2 ou 3 cibles, un plateau n'est jamais révélé (`P0503`).

## Cause

Le fragment écrit le même séparateur pour tous les éléments. Même fragment que `P1443` (branche `s07-calcul`).

## Correction

Correction faite : `templates/jeu/associer.html`, fragment `revision`, dessine la flèche `droite` de `commun/icones.html` à la
place du deux-points, lue « va avec », et la garde sur la ligne du premier mot de la cible. Test dans `AssocierTest`
(ES1 à ES3). ES4 : **VALIDE**, verdict de `nadia-prof` du 2027-01-02
dans `ecran-associer.md`, sprint 8.

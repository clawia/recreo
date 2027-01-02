# P1443 - L'écran de fin écrit un deux-points entre le calcul et son résultat
- Statut : résolu
- Trouvé par `nadia-prof`, le 2027-01-02, au sprint 7
- Propriétaire : `lea-dev`, routage par `sofia-sm` ; séparateur jugé par `nadia-prof`

## Symptôme

À la fin d'un jeu à relier, une paire révélée s'écrit « 24 ÷ 100 : 0,24 » ou « 8,2 × 5 : 41 ». Le deux-points est aussi un
signe de division : la ligne peut se lire comme un autre calcul.

## Preuve

À `07441886`, en 1024 x 640, fin de `cm2-decimaux-10-100-1000-associer` et de `cm2-double-moitie-associer`, toutes réponses
fausses. `templates/jeu/associer.html`, fragment `revision`.

## Cause

Le fragment écrit le même séparateur pour toutes les paires.

## Correction

Correction faite : `templates/jeu/associer.html`, fragment `revision`, dessine la flèche `droite` de `commun/icones.html` à la
place du deux-points, lue « va avec », et la garde sur la ligne du premier mot de la cible. Test dans `AssocierTest`
(ES1 à ES3). ES4 : **VALIDE**, verdict de `nadia-prof` du 2027-01-02
dans `ecran-associer.md`, sprint 8.

# P0803 - Un mvn verify local dure 31 minutes

- Statut : résolu
- Trouvé par `marc-dev`, le 2026-12-30, sprint s03
- Propriétaire : `yanis-qa`

## Symptôme

`mvn -B verify` local passe 30 min 28 s dans `bootstrap`, sur 30 min 50 s au total.

## Preuve

Branche `s03-collections`, JDK 25.0.2 : `ControleDesItemsTest` 1 194 s. `P0404` mesurait 461,6 s pour cette classe
et 12 min 32 s pour le build.

## Cause

Dans `ControleDesItemsTest`, mesuré par poste sur `5697304d` : avant chaque geste, l'attente des 500 ms de la minuterie
d'A2 ; une page rechargée pour chacune des trois fenêtres ; les boucles hors `aucunItemNEstCoupeNiSuperpose` sur un seul
navigateur.

## Correction

La minuterie d'A2 est ramenée à 0 dans le contrôle (elle reste gardée comme le dit `P0404`). Un écran est chargé et joué
une fois puis mesuré aux trois fenêtres par redimensionnement, sauf `CHOISI`, rejoué à chaque fenêtre. Les quatre autres
boucles longues passent par les mêmes 4 navigateurs.

`ControleDesItemsTest` seul, JDK 25, 20 coeurs, une application tournant en parallèle sur le poste :

| | Avant | Après |
|---|---:|---:|
| Classe entière | 1 525 s | 404 s |
| `aucunItemNEstCoupeNiSuperpose` | 838 s | 275 s |
| `lesPlacesDUneSuiteOntLaMemeTailleEtLePlateauVideTient` | 396 s | 11 s |
| `lesQuestionsSansSupportTiennentSansDefiler` | 97 s | 22 s |
| `lesCiblesNeRemontentPasALaDernierePose` | 66 s | hors des 8 plus longues |
| `lesPlateauxVidesTiennentSansDefiler` | 59 s | 27 s |

Équivalence : un relevé temporaire, non commité, a écrit pour chaque mesure son type, l'adresse de l'écran, la fenêtre et
la valeur lue, avec une empreinte de la position de tous les éléments à chaque passage de `controle-ecran.js`. Avant et
après : 47 731 lignes, identiques une fois triées, dont 21 783 passages de `controle-ecran.js` et 77 484 ordres de
cibles. Le relevé ne contient pas les booléens « le plateau bouge au choix » et « à la pose » de `CHOISI`, dont le code
est inchangé. 23 tests sur 23, cas fautifs compris. Avec une feuille de style cassée (défaut à 744 px seul, marge haute,
message des restants), 6 tests échouent.

`mvn -B verify` à `ba32b726` : 1 239 tests, 0 échec, 16 min 44. En CI, run 52859499873 sur `503f4f5f` : 16 min 38.

Limite : un script qui placerait le contenu selon la taille de la fenêtre au chargement, sans écouter `resize`, ne serait
vu qu'à 640 x 1024. `recreo.js` n'en a pas. Aucune règle exécutable ne l'interdit.

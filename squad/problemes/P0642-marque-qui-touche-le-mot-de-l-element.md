# P0642 - La marque d'un élément touche le mot au-dessus

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s02
- Propriétaire : `lea-dev`, routage par `sofia-sm`

## Symptôme

Après une erreur, l'accent du "À" de "À replacer" rejoint une lettre du mot à associer. Dans "courageux", il prolonge le
"u" comme une cédille. Dans "le poisson", il touche la jambe du "p". Les mots restent lisibles, aucune lettre n'est cachée.

## Preuve

Joué à `8bab0018`, 1024 x 640, encre du mot et encre de la marque comparées à l'échelle 4, sur les 16 jeux à éléments en
mots : 32 cas sur 494 (un mot dans l'état « À replacer » ou « Juste ») ont de l'encre commune. Les plus nets : "le poisson",
"plus haut que large", "courageux", "grand", "gentil", "la règle", "le sanglier", "les crayons".

## Cause

Par lecture de `recreo.css` : la correction de `P0612` (`e8632c5c`) a réduit l'interligne du mot à 1 et celui de la marque à
0,95 pour écarter la marque de la bordure. L'écart n'a pas été mesuré avant `e8632c5c`. `controle-ecran.js` compare des
hauteurs de ligne, pas l'encre.

## Correction

`recreo.css`, éléments en mots seulement :

- le mot remonte de 1 px, sans déplacer rien d'autre ;
- « Choisi », qui n'a pas de jambe, descend de 1 px ;
- après « Valider », 5 px séparent le mot de sa marque. L'élément, les places de la réserve et les cases prennent alors
  64 px. Le plateau vide ne change pas : 5 px de plus sur chaque élément le faisaient finir à 560,6 px sur les
  synonymes.

Test : `AssocierTest.lEncreDUneMarqueNeToucheCelleDeSonMot`, aux trois fenêtres. Avant : 4,5 px d'encre commune sous
« À replacer » pour un mot à jambe. Mesure par les métriques de police, sans tenir compte des colonnes, sur six mots
fictifs : les 16 jeux relevés ne sont pas rejoués.

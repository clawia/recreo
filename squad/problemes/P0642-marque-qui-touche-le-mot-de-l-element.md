# P0642 - La marque d'un élément touche le mot au-dessus

- Statut : ouvert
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

Attendu : aucune encre commune entre le mot et sa marque, sans perdre l'écart avec la bordure (`P0612`) ni dépasser 551 px
en paysage. Le plateau le plus haut, celui des synonymes, finit déjà à 550,6 px.

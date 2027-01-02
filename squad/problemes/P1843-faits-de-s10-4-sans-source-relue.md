# P1843 - Des faits de S10-4 restent sans source relue
- Statut : résolu
- Trouvé par `relecteur-pedagogique`, le 2027-01-02, au sprint 10
- Propriétaire : `lea-dev`

## Symptôme

CU6 (K-11) demande une source par fait. Deux paquets de S10-4 n'en ont pas pour tous les leurs.

## Preuve

Pages lues sur fr.wikipedia.org le 2027-01-02.

Sourcés : solubilité du saccharose (`Saccharose`, 2,0047 g par g d'eau à 20 °C), verre dépoli, calque et papier huilé
(`Translucidité`), papier sulfurisé (`Papier_sulfurisé`), cellophane (`Cellophane`), biche sans bois (`Cerf_élaphe`),
paon et paonne (`Paon`), mulet (`Mulet`), définition de l'espèce (`Espèce`).

Restent :

- `cm1-sciences-espece-choix` : lièvre et lapin sans petits (`Lapin_de_garenne` donne les différences, pas ce fait),
  abeille et guêpe, grenouille et crapaud, caniche et labrador ;
- `cm1-sciences-lumiere-classer` : verre lisse, vitre, eau claire, film alimentaire (transparents) ; verre givré, verre
  sablé (translucides) ; bois, carton, plâtre, brique, tôle d'acier, ardoise, aluminium (opaques).

Non relus : les animaux de `cm1-sciences-reproduction-classer` pris un à un (voir aussi `P1840`).

## Cause

Les sources citées couvrent les définitions, pas chaque exemple.

## Correction

Dans `965c3e1e` : les trois paires d'espèces sont retirées, l'énoncé donne la descendance ; les matériaux sans source sont
remplacés ; les autres faits ont leur source en commentaire du YAML. La fécondation des animaux est sourcée par groupe,
sauf la tortue et le crapaud, sourcés par leur page.

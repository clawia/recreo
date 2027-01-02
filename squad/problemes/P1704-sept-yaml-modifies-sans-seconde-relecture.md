# P1704 - Sept paquets modifiés après leur premier verdict sans nouvelle relecture

- Statut : résolu
- Trouvé par `yanis-qa`, fiche ouverte par `sofia-sm`, le 2027-01-02, au sprint 8
- Propriétaire : `relecteur-pedagogique`

## Symptôme

`cp-alphabet-ranger`, `cp-accents-classer`, `cp-types-phrases-classer`, `cp-genre-classer`,
`cm1-mots-disciplines-choix`, `cm1-formation-mots-associer` et `cm1-fractions-sommes-relier` ont un YAML changé après leur
premier verdict, jugé par `nadia-prof` seule.

## Preuve

`s08.md`, « Tests d'acceptation », ligne K-4.

## Cause

L'ordre de lancement ne prévoit pas de relecture après un refus ou une réserve.

## Correction

Faite le 2027-01-02 par `relecteur-pedagogique` : diffs des sept YAML depuis le commit du premier verdict jusqu'à `HEAD`.
Aucune faute d'orthographe, d'accent ni de ponctuation, aucun texte corrigé. Les paires changées de
`cm1-fractions-sommes-relier` sont justes.

Doutes de clarté signalés à `nadia-prof`, tranchés et corrigés par elle le 2027-01-02 (fiches des deux paquets) :

- `cp-genre-classer`, plateau 4, indice « « Un sac » : masculin. « Une table » : féminin. Essaie. » : « Essaie » ne dit pas
  quoi essayer. Proposition : « Essaie avec « un sac » (masculin) ou « une table » (féminin). »
- `cp-accents-classer`, les quatre plateaux : l'indice répète les deux premières phrases de l'explication et ne dit rien du
  circonflexe.

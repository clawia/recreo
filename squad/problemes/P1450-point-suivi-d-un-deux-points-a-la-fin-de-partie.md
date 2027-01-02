# P1450 - L'écran de fin écrit « . : » après une phrase à relier ou à classer
- Statut : ouvert
- Trouvé par `lea-dev`, le 2027-01-02, au sprint 7 (S7-7)
- Propriétaire : `sofia-sm`, pour le routage

## Symptôme

Quand l'élément d'un plateau est une phrase, la révision de fin colle un deux-points après son point final :
« Le lion dévore sa proie. : manger avec avidité ».

## Preuve

Lecture de `templates/jeu/associer.html`, fragment `revision`, qui écrit ` : ` après chaque élément. Écran non rejoué.
Concerne six des paquets de S7-7, et des paquets déjà servis comme `cm1-emc-fait-opinion-associer`.

## Cause

Le fragment écrit le même séparateur pour tous les éléments. Même fragment que `P1443` (branche `s07-calcul`).

## Correction

À faire, avec `P1443`.

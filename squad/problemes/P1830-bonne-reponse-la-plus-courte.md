# P1830 - La bonne réponse des premiers jeux à choix de S10-3 se devinait à sa longueur
- Statut : résolu
- Trouvé par `marc-dev`, le 2027-01-02, sprint 10
- Propriétaire : `marc-dev`
## Symptôme
Dans le premier jet des quatre paquets à choix, la bonne réponse était le plus souvent la plus courte.
## Preuve
Compte avant correction, avant tout commit : 11 sur 12, 9 sur 12, 12 sur 13 et 11 sur 12.
## Cause
CS8 ne nomme que la réponse la plus longue, la plus grande ou la première. Seule la longueur maximale était évitée.
## Correction
Propositions réécrites. Sur chaque paquet, la bonne réponse est la plus courte dans la moitié des items au plus, et la
plus longue dans 5 sur 12 au plus.

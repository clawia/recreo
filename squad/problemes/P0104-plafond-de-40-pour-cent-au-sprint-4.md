# P0104 - Le plafond de 40 % par famille n'est pas tenable au sprint 4

- Statut : ouvert
- Trouvé par `camille-po`, le 2026-12-27, sprint s00
- Propriétaire : `sofia-sm`, à soumettre à l'utilisatrice

## Symptôme

Au comptage de `DEC-0002`, le catalogue repris est à 93 % en « choisir » au CP (55 jeux sur 59) et à
100 % au CM1 (58 sur 58).

## Preuve

Jeux validés du catalogue de `round-two` (`squad/programme/paquets.md`). Pour tenir un seuil, il faut
réécrire des paquets ou ajouter des jeux d'une autre famille. Chaque contenu réécrit ou ajouté est neuf
(R9) et relu par `nadia-prof`.

| Seuil | CP : réécritures, ou jeux ajoutés | CM1 : réécritures, ou jeux ajoutés |
|---|---|---|
| 40 % | 32, ou 79 | 35, ou 87 |
| 70 % | 14, ou 20 | 18, ou 25 |

Le memory ne couvre seul aucune ligne : un paquet réécrit en memory perd sa couverture.

## Cause

Le seuil a été fixé sans compter le contenu repris. Jugement de `camille-po`, faute de débit mesuré : 67
réécritures ne tiennent pas dans les sprints 2 à 4, qui construisent aussi les mécaniques. La part des 113
paquets à choix convertibles sans perdre la compétence n'a pas été vérifiée.

## Correction

Proposition, **non adoptée** : au plus 70 % de « choisir » par niveau à la clôture du sprint 4, et 40 %
quand les lignes CP et CM1 sont couvertes.

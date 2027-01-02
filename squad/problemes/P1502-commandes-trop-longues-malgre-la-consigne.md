# P1502 - Des commandes trop longues malgré la consigne
- Statut : ouvert
- Trouvé par `sofia-sm`, le 2027-01-02, à la clôture du sprint 7
- Propriétaire : `sofia-sm`

## Symptôme

8 commandes refusées pour leur longueur au sprint 7, contre 0 au sprint 4 et 2 au plus attendues.

## Preuve

`analyser-sessions.py` depuis 2027-01-01T21:36:00Z : `nadia-prof` 4, `marc-dev`, `lea-dev`, `theo-archi` et
`relecteur-pedagogique` 1 chacun. Toutes en heredoc, de 6 347 à 20 498 caractères. Une de plus par `sofia-sm`
pendant la clôture, après le relevé.

Sprints 8 et 9 : 9 commandes, `nadia-prof` 6, `camille-po` 2, `theo-archi` 1 (`sprints/s09.md`, « Revue des sessions »).

## Cause

La consigne « Shell sous Windows » de `CLAUDE.md` n'est pas suivie. Pourquoi : non établi.

## Correction

Action A1 de `sprints/s07.md` manquée : 9 commandes trop longues au sprint 8. Actions A1 des sprints 8 et 9 manquées : au moins 8 commandes trop longues au sprint 10. Suite : action A3 de `sprints/s10.md`.

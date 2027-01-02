# P1780 - La liste K-8 du relecteur manque au sprint 9

- Statut : ouvert
- Trouvé par `yanis-qa`, le 2027-01-02, sprint 9
- Propriétaire : `relecteur-pedagogique`

## Symptôme

K-8 (backlog, sprint 9) demande au relecteur la liste des écarts, ou « aucun ». Aucune fiche ne la donne.

## Preuve

`grep -rn "K-8" squad/conformite squad/sprints squad/problemes`, avant cette fiche : la seule ligne est CT2 de
`criteres-prealables.md`.

## Cause

Inconnue.

## Correction

Aucune. La longueur des énoncés est contrôlée par les tests d'acceptation (CT2) ; la demande de regarder un dessin ne
l'est pas.

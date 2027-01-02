# P1712 - cp-accords-choix : la bonne réponse est toujours la plus longue

- Statut : ouvert
- Trouvé par `relecteur-pedagogique`, le 2027-01-02, sprint 9
- Propriétaire : `nadia-prof`

## Symptôme

Un élève trouve les 12 items en choisissant la proposition la plus longue, sans regarder les accords.

## Preuve

`cp-accords-choix.yaml` à `5204163b` : les 24 distracteurs ont une lettre ou deux de moins que la bonne réponse.

## Cause

La section 17 exige que chaque distracteur oublie une marque, ce qui contredit CS8. Le commentaire du YAML admet une marque en trop, qu'aucun item n'utilise.

## Correction

À arbitrer : admettre une marque en trop. Exemple, item 5 : distracteurs `une petit maison` et `une petitee maison` ; item 10 : `Les filles chante.` et `Les filles chantents.`

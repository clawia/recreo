# P1712 - cp-accords-choix : la bonne réponse est toujours la plus longue

- Statut : résolu
- Trouvé par `relecteur-pedagogique`, le 2027-01-02, sprint 9
- Propriétaire : `nadia-prof`

## Symptôme

Un élève trouve les 12 items en choisissant la proposition la plus longue, sans regarder les accords.

## Preuve

`cp-accords-choix.yaml` à `5204163b` : les 24 distracteurs ont une lettre ou deux de moins que la bonne réponse.

## Cause

La section 17 exige que chaque distracteur oublie une marque, ce qui contredit CS8. Le commentaire du YAML admet une marque en trop, qu'aucun item n'utilise.

## Correction

Arbitrage de `nadia-prof`, appliqué dans `51029d79` : six items sur douze passent au singulier ou au masculin, et leurs
distracteurs ont une marque en trop (« mon jolis dessin », « La fille chantent. »). Les formes inventées « petitee » et
« chantents » ne sont pas retenues. Le critère de `FRA-CP-37` (section 17) admet la marque en trop.

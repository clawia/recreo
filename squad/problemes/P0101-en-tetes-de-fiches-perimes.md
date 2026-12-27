# P0101 - L'en-tête « Statut global » de fiches round-two contredit le dernier verdict

- Statut : ouvert
- Trouvé par `camille-po`, le 2026-12-27, sprint s00
- Propriétaire : `camille-po`

## Symptôme

Lire l'en-tête d'une fiche donne un verdict faux pour le paquet.

## Preuve

`git show round-two:squad/conformite/<fiche>`. En-tête contre verdict postérieur dans la même fiche :

- « Done non prononcé » ou « non reprononcé » : `accord-sujet-verbe-cm1`, `accords-groupe-nominal-cm1`,
  `antonymes-cm1` ;
- « en construction », « ouverte » ou « en attente » : `comprehension-cm1`, `complements-10-cp`,
  `problemes-durees-cm1`, `multiplications-divisions-cm1`, `effets-activite-eps-cm1`,
  `objets-numeriques-cp` ;
- « REFUSE » : `grands-nombres-cm1`, `synonymes-cm1`, `saisie-complements-10-cp`,
  `regles-securite-eps-cp`, `regles-jeu-collectif-eps-cp` ;
- « VALIDE SOUS RESERVE » pour un contenu ensuite VALIDE : `additions-cp`, `culture-anglophone-cp`.

Les noms sont ceux des fiches, sans les préfixes `FICHE-` et `bandit-manchot-`.

## Cause

Les verdicts sont ajoutés dans la fiche sans réécrire l'en-tête.

## Correction

`round-two` est en lecture seule : les en-têtes restent. `squad/programme/paquets.md` cite la ligne du
verdict retenu, et R1 retient le dernier verdict portant sur le contenu.

`paquets.md` avait repris l'en-tête à tort pour `cp-additions-jusqu-a-10` et `cp-anglais-culture`, corrigés
en « validé ». Reste à faire avant S1-4, avec la liste des réserves (R5) :

- relire les réserves des autres paquets « validé sous réserve » ;
- appliquer R8 à `cm1-emc-principes-republique` et `cm1-emc-respect-differences`, dont les fiches disent
  « plus aucune réserve ouverte » et « statut global inchangé ».

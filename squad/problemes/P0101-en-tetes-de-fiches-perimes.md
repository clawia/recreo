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
en « validé ».

**`cm1-emc-principes-republique` et `cm1-emc-respect-differences` : VALIDE** (`nadia-prof`, 2026-12-28), par
R8. Chacun n'avait qu'une réserve, levée après rejeu le 2026-10-11 :

| Paquet | Réserve | Levée, dans la fiche de `round-two` | Texte corrigé, présent à `69d13a14` |
|---|---|---|---|
| `cm1-emc-principes-republique` | `EMC-CM1-R9` | `FICHE-bandit-manchot-principes-republique-cm1.md:167` | indice de l'item 3 (`02b938bd`) |
| `cm1-emc-respect-differences` | `EMC-CM1-R8` | `FICHE-bandit-manchot-respect-differences-cm1.md:178` | indices des items 10 et 11 (`1d1d3ae6`) |

Le verdict porte sur le texte ; l'écran suit R12. La mention de couverture des deux fiches reste attachée à
`EMC-CM1-03` et `EMC-CM1-06` : « connaissances civiques et reconnaissance de situations seules ; aucun
comportement, aucun engagement et aucune participation à une décision collective ne sont servis par ce
produit. »

Reste à faire par `camille-po` avant S1-4 :

- passer ces deux paquets et leurs lignes à « validé » dans `paquets.md` et `matrice.md` ;
- relire les réserves des autres paquets « validé sous réserve », pour la liste de R5.

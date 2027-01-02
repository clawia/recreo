# P1401 - La droite graduée ne sert pas toute la part « placer et repérer »

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2027-01-01, sprint 7 (S7-2)
- Propriétaire : `camille-po`

## Symptôme

`competences-cm2.md` dit `MAT-CM2-02`, `-05` et `-10` atteignables par la droite graduée, sans part non servie. Deux objectifs
du texte ne le sont pas par cette mécanique.

## Preuve

- Repérer un point, c'est donner le nombre d'une graduation montrée. `QuestionASituer` donne le nombre et attend le rang.
- Le texte demande de placer « la somme d'un nombre entier et d'une fraction inférieure à un » (p. 10). `Nombre.lire` n'accepte
  qu'un entier, un décimal ou `a/b`.

## Cause

Les lignes ont été rattachées aux mécaniques sans séparer placer et repérer.

## Correction

Arbitrage `camille-po`, S7-9 : `MAT-CM2-02`, `-05` et `-10` sont « en cours ». « Repérer » se servira par une question à
choix avec une demi-droite dessinée : story sous « Sprints suivants » de `programme/backlog.md`.

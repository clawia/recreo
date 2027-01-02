# P1715 - S9-1 : deux items ambigus, une majuscule peu visible, la réponse la plus courte

- Statut : résolu
- Trouvé par `nadia-prof`, le 2027-01-02, sprint 9
- Propriétaire : `nadia-prof`

## Symptôme

- `cp-sens-des-mots-choix`, item 5 : « La feuille jaunit. » est vrai aussi d'une feuille de cahier, comptée fausse. Item 6 : l'indice
  « Sur quoi écris-tu à l'école ? » mène à « une ardoise », comptée fausse.
- `cp-phrase-bien-ecrite-choix`, item 1 : « Le Chien » et « Le chien » ne diffèrent que par la hauteur du c.
- `cp-niveaux-de-langue-choix`, items 6 à 12 : la bonne réponse est toujours la plus courte (C3).

## Preuve

YAML à `cd0c570d`.

## Cause

Rédaction. La section 17 n'écarte c, o, s, u, v, w, x et z qu'en début de phrase.

## Correction

Textes remplacés par `nadia-prof` dans `51029d79`, puis joués aux trois fenêtres.

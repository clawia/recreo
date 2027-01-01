# P1317 - `FRA-CP-01` demande de dénombrer les syllabes, les pages citées ne le disent pas

- Statut : résolu
- Trouvé par `camille-po`, 2027-01-01, sprint 6 (R-2)
- Propriétaire : `nadia-prof`

## Symptôme

Intitulé : « Segmenter un mot en syllabes orales et les dénombrer. » Sources : p. 4 et 10.

## Preuve

Texte de français du cycle 2 (SHA-256 `4a15d144...`) : p. 4, consolider la conscience phonologique ; p. 10, « segmente
la chaine orale (la phrase en mots, les mots en syllabes et phonèmes) ». Aucune ligne du texte contenant « syllabe »
ne demande de les compter ou de les dénombrer. La ligne est dite « couverte » par `cp-syllabes` et
`cp-syllabes-associer`.

## Cause

L'intitulé d'avant, « Dénombrer les syllabes orales d'un mot », a été reformulé en gardant le dénombrement, alors que G2
limite l'intitulé à ce que le texte demande au niveau. L'écart disait déjà que dénombrer est au cycle 1.

## Correction

Jugé par `nadia-prof`, 2027-01-01, sur le texte du cycle 2 : p. 4 et 10 demandent de consolider la conscience
phonologique et de segmenter les mots en syllabes, rien ne demande de les compter.

- Intitulé : « Segmenter un mot en syllabes orales. », dans `competences-cp.md` et `matrice.md`.
- La ligne reste « couverte » : l'enfant découpe le mot pour trouver le nombre, qui atteste le découpage. Le découpage
  dit à voix haute n'est pas entendu : « Atteignable en partie », et mention dans « Couvertures partielles » (G8).
- `jeux-a-revoir.md` ne change pas : les deux jeux consolident la conscience phonologique (p. 4). Motif dans
  `referentiels-s06-francais.md`.

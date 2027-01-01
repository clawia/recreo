# P1317 - `FRA-CP-01` demande de dénombrer les syllabes, les pages citées ne le disent pas

- Statut : ouvert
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

Inconnue.

## Correction

À juger : retirer « et les dénombrer », ou citer le texte qui le demande.

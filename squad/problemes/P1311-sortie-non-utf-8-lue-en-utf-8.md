# P1311 - Des scripts lisent en UTF-8 un texte qui ne l'est pas

- Statut : ouvert
- Trouvé par `sofia-sm`, 2027-01-01, revue des sessions du sprint 6
- Propriétaire : `nadia-prof`

## Symptôme

Des commandes de lecture des textes officiels échouent sur `UnicodeDecodeError`.

## Preuve

`analyser-sessions.py`, cause « autre exception Python » : trois appels de `nadia-prof` au sprint 6 (18:05, 18:07 et
18:09 UTC), « can't decode byte 0xe9 ... invalid continuation byte ».

## Cause

Non établie. 0xe9 est « é » en Latin-1 : la sortie d'un extracteur lancé sans `-enc UTF-8` est probable.

## Correction

À établir. Piste : `pdftotext -enc UTF-8`, déjà employé par d'autres commandes des mêmes sessions.

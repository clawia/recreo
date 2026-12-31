# P1161 - Au puzzle, une tuile révélée a le contour d'une tuile juste

- Statut : ouvert
- Trouvé par `nadia-prof`, le 2026-12-31, sprint s04
- Propriétaire : `lea-dev`, routage par `sofia-sm`

## Symptôme

À la révélation, les tuiles que l'enfant n'a pas trouvées ont le contour vert plein des tuiles justes. La légende montre un cadre double
bleu pour "Réponse", et aucune tuile ne l'a. Motif du refus de `ecran-puzzle.md`.

## Preuve

Jar de `01bd2df1`, `puzzle-geographie-cm1`, "périurbain" révélé avec deux tuiles justes. `getComputedStyle` :

| Tuile | `01bd2df1` | Style de `4d4cc7e5` |
|---|---|---|
| révélée | contour `5px solid`, vert `rgb(27, 122, 50)` | bordure `5px double`, bleu `rgb(28, 111, 184)` |
| juste | contour `5px solid`, vert `rgb(27, 122, 50)` | bordure `5px solid`, vert `rgb(27, 122, 50)` |

## Cause

`recreo.css`, correction de `P0893` : `.suite--mot .element--REPONSE` est moins spécifique que
`.suite--mot .element:is(.element--JUSTE, .element--REPONSE)`, écrite juste avant. Le contour double ne s'applique jamais.

## Correction

Essayée dans le navigateur, non codée :
`.suite--mot .element.element--REPONSE { outline: 5px double var(--bleu-fonce); outline-offset: -3px; }`. Le contour redevient double et
bleu. Un cas fautif reste à écrire : une tuile révélée au contour d'une tuile juste.

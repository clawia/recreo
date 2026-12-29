# P0504 - Des étiquettes à 28 px dépassent les largeurs du design des plateaux

- Statut : résolu
- Trouvé par `theo-archi`, le 2026-12-29, sprint s02
- Propriétaire : `nadia-prof`

## Symptôme

`design-s02-proposition.md` prévoit, en paysage, une réserve sur deux colonnes dans 300 px, et au memory des cartes de
148 px. Des mots de cette longueur n'y tiennent pas à 28 px, la taille de M2l et M3m.

## Preuve

Largeurs mesurées avec Andika Regular à 28 px, Chromium sans interface, le 2026-12-29 :

| Texte | Largeur |
|---|---|
| "trois quarts" | 152 px |
| "malheureux" | 152 px |
| "Marseillaise" | 155 px |
| "Thanksgiving" | 170 px |
| "quarante-deux" | 192 px |
| "à jeter en premier !" (20 caractères) | 250 px |

- Réserve : 300 px en deux colonnes laissent moins de 150 px par élément, bordures comprises.
- Memory : une carte de 148 px à bordure de 5 px laisse au plus 138 px. Un mot plus large ne se coupe pas (D5).

## Cause

Les hauteurs du design sont calculées à la main, et il ne donne aucune largeur de texte mesurée.

## Correction

- **Réserve** : tranché par `nadia-prof` (B4 de `design-s02.md`). La réserve passe sur 936 px, en 3 colonnes jusqu'à 6
  éléments.
- **Memory** : B9 fixe 130 px au plus par mot sur 4 colonnes, sinon 3 colonnes et 6 paires au plus. Le serveur ne mesure
  pas un mot. `ADR-0008` met donc 3 colonnes jusqu'à 6 paires dans tous les cas, 4 au-delà, et le contrôle d'écran refuse
  un mot trop large. **Accepté** par `nadia-prof` le 2026-12-29, aussi quand les mots sont courts : 12 cartes sur 3
  colonnes finissent à 540 px en paysage, sous les 551 px de F1 (mesure de B9), et les cartes sont plus larges. La
  dernière rangée est incomplète avec 4 ou 5 paires, ce qui ne gêne pas le jeu. B9 est corrigé.

# P0720 - Écarts entre le backlog du sprint 3 et les critères préalables

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-30, sprint s03
- Propriétaire : `camille-po`

## Symptôme

Quatre points de la section « Sprint 3 » de `squad/programme/backlog.md` (`7c5ef3e2`) ne s'accordent pas avec les
critères ou avec les paquets sources.

## Preuve

1. **S3-3** demande des tests « avec deux et trois propositions ». 33 items en ont quatre : les 25 de
   `cm1-conjugaison-present` et 8 de `cm1-accords-groupe-nominal`, comptés dans les YAML.
2. **S3-7** demande 5 images. Il en faut 6 (`criteres-prealables.md`, section 9).
3. **S3-5** : `FRA-CP-05` au puzzle est refusée (même section). L'objectif reste à 122 lignes.
4. **`cm1-sciences-chaine-glisser`** : la source n'enchaîne que 3 maillons, M5a en demande 4.

## Cause

Points 1, 2 et 4 : les sources n'ont pas été comptées à l'écriture des stories. Point 3 : la question était ouverte.

## Correction

Faite dans `backlog.md` par `camille-po` le 2026-12-30 : S3-3 teste jusqu'à quatre propositions ; 6 images sont
demandées pour `HDA-CM1-04` ; `FRA-CP-05` sort du sprint 3 et passe au sprint 4 sous la forme A1 à A4, l'objectif
reste à 122 lignes ; les chaînes de 4 maillons de `cm1-sciences-chaine-glisser` sont à écrire.

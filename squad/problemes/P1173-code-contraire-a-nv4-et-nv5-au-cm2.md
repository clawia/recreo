# P1173 - Le code ne suit pas NV4 et NV5 au CM2

- Statut : résolu
- Trouvé par `camille-po`, 2027-01-01, au relevé de S5-3, après le sprint 5
- Propriétaire : `sofia-sm`

## Symptôme

Aucun jeu CM2 n'est servi. Un paquet de droite CM2 écrit selon la section 12 serait refusé au chargement.

## Preuve

Lecture du code et des tests, sans exécution.

| Code | Critère | Constat |
|---|---|---|
| F1 | NV5, fractions. Condition remplie par `MAT-CM2-04` (fraction supérieure à 1) et `MAT-CM2-05` (demi-droite graduée) | `Paquet.verifierLesFractions` exige une droite de 0 à 1 à tout niveau ; `CatalogueYamlTest.lesDroitesSontBornees` attend le refus de `0 2` au CM2 |
| F2 | NV5, centièmes. `MAT-CM2-09` porte sur les centièmes ; `MAT-CM2-10` sur les décimaux à la droite graduée | `Paquet.verifierLeNiveau` n'admet au CM2 que le pas entier, 0,1 ou écrit en fraction |
| F3 | NV4 | corrigé sur `s05-nv4`, fusionné (`e784d949`) : les refus de bornes, de droites (fractions comprises) et de dénombrement de `Paquet` nomment le niveau ; `CatalogueYamlTest.unRefusDeBornesDeDroitesOuDeDenombrementNommeLeNiveau` |

## Cause

`criteres-prealables.md`, section 12, écrit que `competences-cm2.md` n'existe pas encore : NV5 y est conditionnel.
Pourquoi le code ne l'a pas suivi après l'écriture du référentiel : non établi.

## Correction

F1 et F2 : corrigés en S7-3 sur `s07-droite-regles`. Au CM2, `Paquet` applique DC1 à DC8 (`ADR-0018`) à la place de M7b
et M7q ; `CatalogueYamlTest.lesDroitesDuCm2SontBornees` juge la droite limite de chaque règle. F3 : fait.

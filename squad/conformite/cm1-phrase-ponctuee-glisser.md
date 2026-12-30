# Texte : cm1-phrase-ponctuee-glisser

- **Juge** : `nadia-prof`, 2026-12-30, sprint s03
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-phrase-ponctuee-glisser.yaml`, `d1532068`
- **Source** : `cm1-reperes`. Contenu neuf (R9), relu plateau par plateau. Écran non jugé (R12)
- **Critères** : `criteres-prealables.md` (sections 3, 5 (M5) et 9)
- **Verdict** : **REFUSE** : une phrase correcte est comptée fausse (C1, M5c)
- **Couverture** : `FRA-CM1-10`, déjà couverte. Exercice de plus.

## Motif

- **PHR-1** (C1, M5c, M5e), plateau 4 : avec "ma" en trop, « Ma sœur range ma chambre. » se forme aussi. La phrase est
  juste, avec sa majuscule et son point, et le jeu la refuse.

## Correction

Les textes ci-dessous sont acceptés d'avance, mot pour mot. Le reste du paquet est accepté et ne change pas.

Plateau 4 :

- éléments : "Ma", "sœur", "joue", "dehors", "."
- en trop : "ma"
- indice et explication inchangés.

## Relu

- Plateaux 1, 2, 3 et 5 : une seule phrase possible avec les étiquettes. L'étiquette en trop vise chaque fois la majuscule
  ou le signe (section 9).
- Entre 4 et 7 étiquettes par plateau, celle en trop comprise (M5a).
- Titre et consigne proposés : acceptés.

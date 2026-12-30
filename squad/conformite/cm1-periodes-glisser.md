# Texte : cm1-periodes-glisser

- **Juge** : `nadia-prof`, 2026-12-30, sprint s03
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-periodes-glisser.yaml`, `d1532068`
- **Source** : `cm1-histoire-geographie-situer-dans-le-temps`. Contenu neuf (R9), relu plateau par plateau. Écran non jugé (R12)
- **Critères** : `criteres-prealables.md` (sections 3, 5 (M5) et 9)
- **Verdict** : **VALIDE SOUS RESERVE**, à lever avant l'entrée au catalogue
- **Couverture** : `HG-CM1-01`, déjà couverte. Exercice de plus sur l'ordre des périodes.

## Réserves

- **PER-R1** (E9), plateau 3 : il repose le plateau 2. Silex, arènes, châteaux forts et Louis XIV y reviennent au même rang.
- **PER-R2** (M5j), plateaux 1 et 3 : "l'époque contemporaine" fait 22 caractères et "on bâtit des châteaux forts" 27. C'est
  admis à 20 px, mais ces plateaux perdent le glisser (T1 de `design-s03.md`) pour un article et une tournure.
- **PER-R3** (exactitude), plateau 2 : le Roi-Soleil est un homme, pas une « trace ».
- **PER-R4** (exactitude), plateau 1, explication : l'écriture apparaît vers 3300 avant Jésus-Christ, et non 3000.
- **PER-R5** (HIS-3) : aucun fait ne porte sa source en commentaire du YAML. Recopier le tableau « Faits ».

## Corrections

Les textes ci-dessous sont acceptés d'avance, mot pour mot. Le reste du paquet est accepté et ne change pas. Chaque texte s'écrit sur une ligne. L'espace de 3 300 et de 20 000 est insécable.

Plateau 1 :

- éléments : "Préhistoire", "Antiquité", "Moyen Âge", "Temps modernes", "époque contemporaine"
- indice : "Pense à un objet ou à un monument de chaque période."
- explication : "La Préhistoire finit avec l'écriture, vers 3 300 avant Jésus-Christ, l'Antiquité en 476, le Moyen Âge en 1492
  et les Temps modernes en 1789."

Plateau 2 :

- éléments : "un silex taillé", "des arènes romaines", "un château fort", "Versailles", "une locomotive"
- indice inchangé.
- explication : "Le silex : Préhistoire. Les arènes : Antiquité. Le château fort : Moyen Âge. Le château de Versailles : Temps
  modernes. La locomotive : époque contemporaine."

Plateau 3 :

- éléments : "on peint à Lascaux", "César en Gaule", "les croisades", "l'édit de Nantes", "la tour Eiffel"
- indice inchangé.
- explication : "Lascaux : il y a environ 20 000 ans. César en Gaule : à partir de 58 avant Jésus-Christ. Les croisades : de
  1095 à 1291. L'édit de Nantes : 1598. La tour Eiffel : 1889."

## Faits

Lus le 2026-12-30 sur Wikipédia en français.

| Fait | Vérifié | Page |
|---|---|---|
| Écriture vers 3300 avant J.-C., fin de la Préhistoire | oui, repère conventionnel | Préhistoire |
| Fin de l'Antiquité, 476 | oui, repère conventionnel | Antiquité |
| Fin du Moyen Âge, 1492 | oui, 1453 existe aussi | Époque moderne |
| Fin des Temps modernes, 1789 | oui | Époque moderne, Époque contemporaine |
| Versailles voulu par Louis XIV | oui | Château de Versailles |
| Louis XIV roi, 1643 | oui. Le fait disparaît avec le plateau 3 | Louis XIV |
| Première locomotive à vapeur, 1804 | oui | Locomotive à vapeur |
| Avion « vers 1900 » | en partie : Ader, 1890. Le fait disparaît avec le plateau 3 | Clément Ader |
| Lascaux | oui, datation débattue, autour de 21 000 ans | Grotte de Lascaux |
| César en Gaule, 58 avant J.-C. | oui | Guerre des Gaules |
| Croisades, 1095 à 1291 | oui, définition traditionnelle | Croisade |
| Édit de Nantes, 1598 ; tour Eiffel, 1889 | oui | Édit de Nantes, Tour Eiffel |
| Silex taillé, arènes romaines, château fort | non sourcé ici | arènes et châteaux : déjà validés dans le paquet source ; silex : accepté sur mes connaissances |

Titre et consigne proposés : acceptés.

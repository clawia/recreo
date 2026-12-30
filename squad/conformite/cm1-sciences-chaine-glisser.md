# Texte : cm1-sciences-chaine-glisser

- **Juge** : `nadia-prof`, 2026-12-30, sprint s03
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-sciences-chaine-glisser.yaml`, `d1532068`
- **Source** : `cm1-sciences-chaine-alimentaire`. Contenu neuf (R9), relu plateau par plateau. Écran non jugé (R12)
- **Critères** : `criteres-prealables.md` (sections 3, 5 (M5) et 9)
- **Verdict** : **VALIDE** le 2026-12-30, après un refus le même jour
- **Couverture** : `SCI-CM1-17`, déjà couverte. Exercice de plus sur la chaîne alimentaire. La mer du plateau 4 n'est pas un « milieu proche » pour tous : accepté comme un plateau sur cinq.

## Motif levé (R2)

Textes identiques aux textes acceptés d'avance, comparés mot pour mot dans `4b3ad2fd`. Aucun autre plateau n'a changé.

- **CHA-1** (C1), plateau 2 : la sauterelle était donnée comme mangeuse d'herbe. Le criquet la remplace, dans l'élément
  et dans l'explication.

## Faits

Lus le 2026-12-30 sur Wikipédia, en français sauf mention « en ».

| Plateau | Relation | Vérifié | Page |
|---|---|---|---|
| 1 | chenille, feuille de chêne | oui | Tordeuse verte du chêne |
| 1 | mésange, chenille | oui | Mésange charbonnière, Mésange bleue |
| 1 | épervier, mésange | oui | Épervier d'Europe |
| 2 | sauterelle, herbe | **faux** | Tettigonia viridissima : « surtout composé d'insectes ». N'est plus dans le paquet |
| 2 | criquet, plantes | oui | Caelifera : « insectes phytophages » |
| 2 | grenouille, criquet | en partie | Grenouille rousse, Pelophylax kl. esculentus : « insectes ». Le criquet n'est pas nommé |
| 2 | couleuvre, grenouille | oui | Natrix natrix (couleuvre à collier) |
| 3 | têtard, algues | oui | Têtard, Grenouille rousse |
| 3 | larve de libellule, têtard | oui | Anax empereur |
| 3 | perche, larve de libellule | en partie | Perca fluviatilis : « larves, d'insectes » ; Dragonfly (en) : larves mangées par des poissons. La perche et la libellule ne sont pas citées ensemble |
| 3 | héron, perche | oui | Perca fluviatilis |
| 4 | plancton animal, micro-algues | oui | Zooplancton |
| 4 | sardine, plancton animal | oui | Sardina pilchardus |
| 4 | thon, sardine | oui | Thunnus thynnus |
| 4 | requin, thon | oui | Requin mako |
| 5 | mulot, grain | en partie | Apodemus sylvaticus : « principalement des graines ». Le blé n'est pas nommé |
| 5 | vipère, mulot | oui | Vipère aspic |
| 5 | buse, vipère | oui | Common buzzard (en) |

Les trois « en partie » sont acceptés : la source donne le groupe entier, et l'élément en fait partie.

## Relu

- Un seul ordre par plateau, 4 ou 5 maillons (M5a), le sens est écrit (section 9).
- Plateau 3 : "la larve de libellule" fait 21 caractères. **Accepté** (M5j) : ce plateau se joue à 20 px, en deux appuis,
  sans glisser (T1 de `design-s03.md`).
- Titre et consigne proposés : acceptés.

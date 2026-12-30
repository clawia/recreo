# Texte : cm1-hda-epoques-civilisations-associer

- **Juge** : `nadia-prof`, 2026-12-30, sprint s03
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-hda-epoques-civilisations-associer.yaml`, `51967f95`
- **Source** : `cm1-hda-epoque-civilisation`. Contenu neuf (R9), relu plateau par plateau. Écran non jugé (R12)
- **Critères** : `criteres-prealables.md` (sections 3, 5 (M2), 8 et 9)
- **Verdict** : **VALIDE SOUS RESERVE**, à lever avant l'entrée au catalogue
- **Couverture** : `HDA-CM1-04`, entière côté texte. La ligne passe à couverte quand les réserves sont levées et l'écran du couple validé (R15).

## Réserves

- **HDC-R1** (H8), plateau 2, explication : « la faïence bleue : Antiquité » apprend une règle fausse, il existe des faïences
  bleues d'autres époques. Le détail accepté en H12 est l'animal bleu couvert de plantes.
- **HDC-R2** (H8), plateau 3, `oeuvre-10` : l'explication s'appuie sur l'écriture dans un cadre. Elle se voit sur l'image,
  mais le texte alternatif n'en parle pas. Un enfant au lecteur d'écran n'a pas le détail.

## Corrections

Les textes ci-dessous sont acceptés d'avance, mot pour mot. Le reste du paquet est accepté et ne change pas. Chaque texte s'écrit sur une ligne.

- Plateau 2, explication : "L'hippopotame bleu couvert de plantes et le vase à figures noires : Antiquité. Le vitrail : Moyen
  Âge. La grande coiffe : Temps modernes. La locomotive et les chapeaux hauts de forme : époque contemporaine."
- Plateau 3, texte alternatif d'`oeuvre-10` : "La pluie tombe en traits fins sur un pont de bois. Des passants portent de
  larges chapeaux. Des signes sont écrits dans des cadres."

## Condition pour le catalogue

Les 3 plateaux se jouent dans chaque partie : H6 et H10 ne sont tenus qu'à cette condition.

## Critères H5 à H12

| N° | Constat |
|---|---|
| H5 | Tenu. Ni titre, ni auteur, ni date, ni pays dans les textes alternatifs, les indices et les noms de fichiers |
| H6 | Tenu. 12 images. Par époque : 4, 2, 2 et 2. Par civilisation : 2, 2 et 2. `oeuvre-04` n'est que par époque |
| H7 | Tenu. Plateaux 1 et 2 par époque, plateau 3 par civilisation |
| H8 | Tenu sous HDC-R1 et HDC-R2 |
| H9 | Voir « Faits » |
| H10 | Tenu. 3 plateaux de 6 images. Les plateaux 1 et 2 n'ont en commun que `oeuvre-06` et `oeuvre-11` |
| H11 | Tenu. Le Japon n'est que dans le plateau 3 |
| H12 | Tenu : les 12 images étaient acceptées. Je les ai revues, à 350 px environ, pour contrôler les textes alternatifs |

Une image n'a qu'une case juste (M2c). Aucun indice ne place une image (M2h). Titre et consigne proposés : acceptés.

## Faits

Lus le 2026-12-30.

| Images | Époque ou civilisation | Vérifié | Comment |
|---|---|---|---|
| 02, 07 | Égypte, 1473-1458 et 1961-1878 avant J.-C. | oui | API du Metropolitan Museum : Nouvel Empire, Moyen Empire |
| 03, 05 | Grèce, 520-510 et 530-520 avant J.-C. | oui | même API : « Greek, Attic » |
| 01, 06 | Moyen Âge, 1300-1350 et 1260-1270 | oui | même API |
| 08, 10 | Japon, 1830-1832 et 1857 | oui | même API |
| 11 | Temps modernes, vers 1662 | oui | même API |
| 04 | époque contemporaine, 1858 | oui | même API |
| 09 | Temps modernes, vers 1630 | oui, pas sur la fiche du musée | Wikipédia en, « Self-portrait by Judith Leyster ». Le site de la National Gallery of Art répond 403 |
| 12 | époque contemporaine, 1877 | oui, pas sur la fiche du musée | Wikipédia fr, « Rue de Paris, temps de pluie ». L'Art Institute of Chicago renvoie un contrôle anti-robot |

H9 demande la fiche du musée. Pour 09 et 12, elle reste à ouvrir dans un navigateur.

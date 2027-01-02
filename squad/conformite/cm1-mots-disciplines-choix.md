# Texte : cm1-mots-disciplines-choix

- **Juge** : `nadia-prof`, 2027-01-02, sprint s08 (S8-6)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-mots-disciplines-choix.yaml` et sa ligne de `catalogue.yaml`, `7cca7597`.
  Contenu neuf (R9), relu en entier
- **Critères** : `criteres-prealables.md` (sections 2, 3 et 16, CS1 à CS8, ligne `-25`). Écran : `ecran-choix.md`
- **Verdict** : **REFUSE**
- **Couverture, une fois corrigé** : `FRA-CM1-25`, sauf l'emploi du mot dans ses propres phrases, non servi

## Motif et correction attendue (`P1652`)

1. **Stéréotype (C5)**, item 9, premier distracteur : « Maman range un produit ménager. » Le ménage y revient à la mère.
   Écrire : « Ce produit ménager sent le citron. » Le sens reste celui du Larousse, produit 7.
2. **Sens sans source (ligne `-25`)**, commentaire du YAML : « une action menée par des soldats » est le sens 6 d'« opération », et
   seuls 7 et 8 sont cités. Écrire : `opération/56142 (6, 7, 8)`.

Rien d'autre n'est à changer. Au rejeu, je relis ces deux points et je joue l'item 9.

## Relu

- **Larousse** : les six pages citées sont ouvertes ce jour. Chaque numéro cité existe et donne le sens écrit dans le paquet.
  « Milieu » 9 est « site où vit ordinairement une espèce », « solide » 2 est « qui résiste bien à l'usure ».
- Six mots, deux disciplines chacun. 8 items de sens, 4 de phrase. Chaque phrase n'admet qu'un sens.
- La bonne réponse est la plus longue 3 fois sur 12. Aucun indice ne la contient.

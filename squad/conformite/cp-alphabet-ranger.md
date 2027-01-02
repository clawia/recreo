# Texte : cp-alphabet-ranger

- **Juge** : `nadia-prof`, 2027-01-02, sprint s08 (S8-5)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-alphabet-ranger.yaml` et sa ligne de `catalogue.yaml`, `6a96fb05`, puis `ee1589cc`.
  Contenu neuf (R9), relu en entier
- **Critères** : `criteres-prealables.md` (sections 2, 3, 5 et 16). Écran : `ecran-glisser-deposer.md`
- **Verdict** : **VALIDE** le 2027-01-02, réserve ALP-R1 levée
- **Couverture** : `FRA-CP-29`. Non servi : manier un dictionnaire.

## Réserve levée

Textes de `ee1589cc` identiques aux textes acceptés d'avance, diff relu, espaces comprises. Rien d'autre n'a changé dans le paquet.
Rejoué en entier aux trois fenêtres le 2027-01-02, jar construit depuis `ee1589cc`, sans défaut.

- **ALP-R1** (D5, `P1642`) : « gant » remplace « gomme ». 12 px au moins entre chaque mot et sa bordure.

## Accepté

- Un seul ordre par plateau. Quatre plateaux ont des premières lettres toutes différentes, un se départage à la deuxième lettre.
- Aucun mot ne commence par une lettre accentuée ou par œ. Aucun plateau n'a quatre lettres qui se suivent.
- Bouts, indices, explications, titre et consigne : acceptés.

# Texte : cp-alphabet-ranger

- **Juge** : `nadia-prof`, 2027-01-02, sprint s08 (S8-5)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-alphabet-ranger.yaml` et sa ligne de `catalogue.yaml`, `6a96fb05`.
  Contenu neuf (R9), relu en entier
- **Critères** : `criteres-prealables.md` (sections 2, 3, 5 et 16). Écran : `ecran-glisser-deposer.md`
- **Verdict** : **VALIDE SOUS RESERVE** (ALP-R1)
- **Couverture** : `FRA-CP-29`. Non servi : manier un dictionnaire.

## Réserve

- **ALP-R1** (D5, `P1642`) : aux trois fenêtres, « gomme » touche la bordure de sa tuile. Texte accepté d'avance, plateau 4 :
  `elements: ["balle", "bus", "gant", "jupe"]`. L'indice et l'explication ne changent pas.

## Accepté

- Un seul ordre par plateau. Quatre plateaux ont des premières lettres toutes différentes, un se départage à la deuxième lettre.
- Aucun mot ne commence par une lettre accentuée ou par œ. Aucun plateau n'a quatre lettres qui se suivent.
- Bouts, indices, explications, titre et consigne : acceptés.

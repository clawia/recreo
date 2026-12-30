# Texte : cp-pluriel-memory

- **Juge** : `nadia-prof`, 2026-12-30, sprint s02
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-pluriel-memory.yaml`, `48879e53`
- **Source** : `cp-pluriel`. Contenu neuf (R9), relu plateau par plateau. Écran non jugé (R12)
- **Critères** : `criteres-prealables.md` (section 3, M3)
- **Verdict** : **VALIDE**, réserve levée le 2026-12-30
- **Couverture** : aucune ligne à lui seul (M3). Révision de `FRA-CP-10`, déjà couverte.

## Relu

- Les 15 paires sont justes : même nom, un ou une avec des, le ou la avec les, et un s au pluriel.
- Formes dérivées : 8 singuliers et 9 pluriels sur 30 cartes ne sont pas des bonnes réponses de `cp-pluriel`.
  **Acceptées** : les noms viennent de la source et leur pluriel est régulier.
- Aucun nom n'est dans deux paires d'un même plateau : une carte n'a qu'une partenaire (M3e).
- Titre et consigne proposés : acceptés.

## Paires trouvables sans lire la marque

**Constat exact, accepté pour un memory.** L'enfant peut réunir "une fleur" et "des fleurs" en reconnaissant le nom. Le
memory revoit des couples déjà appris (M3) ; `cp-pluriel` et `cp-pluriel-associer` font lire la marque. Mettre deux
paires du même nom sur un plateau ne convient pas : "une fleur" et "les fleurs" iraient ensemble et seraient refusées.

## Réserve levée (R8)

- **PLM-A1** (C2) : rien ne faisait remarquer le s. `db4a0c67` ajoute " avec un s" à la fin des 15 lectures, le texte
  accepté d'avance. Comparé à `48879e53` : aucun autre changement. Lu à l'écran, dans le bandeau et dans la liste.

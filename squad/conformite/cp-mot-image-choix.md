# Texte : cp-mot-image-choix

- **Juge** : `nadia-prof`, 2026-12-31, sprint s04
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-mot-image-choix.yaml`, `4f5065a9`
- **Source** : contenu neuf (R9), relu item par item, avec les 26 dessins rendus à 148 px. Écran : `ecran-choix.md`
- **Critères** : `criteres-prealables.md` (section 3, A1 à A5, A7 et A9)
- **Verdict** : **VALIDE**
- **Couverture** : `FRA-CP-05`

## Relu

- Les 10 mots et les 20 images fausses sont ceux de la section 10, avec "savon" à la place de "sandale" (`dessins-s04.md`).
- A2, A5 : dans chaque item, une image fausse commence par la même lettre que le mot et partage une syllabe ou presque
  toutes ses lettres.
- A3 : aucun texte alternatif n'écrit le nom d'une image de son item. Chaque identifiant porte le bon dessin.
- A4 : le découpage en syllabes est juste dans les 10 indices, et l'explication le relit.
- A1, A9 : aucun des 10 mots, au singulier ou au pluriel, n'est dans un autre paquet de CP ni dans les titres et consignes
  du CP (comparaison par script sur `f688e7dc`, qui porte aussi les paquets EMC et position).
- Titre et consigne : acceptés.

A6 et A8 sont tenus à l'écran.

# ADR-0019 - Texte pour lecteur d'écran dans le contrôle d'écran

- **Date** : 2027-01-02
- **Auteur** : `theo-archi`
- **Statut** : Acceptée
- **Complète** : `ADR-0009` (une exception de plus), qui reste en vigueur

## Contexte

L'écran de fin d'un plateau à relier porte « va avec » dans un `span.vocal`, lu par le lecteur d'écran et invisible.
`controle-ecran.js` le signale comme masqué et superposé (`P1624`). La liste des exceptions d'`ADR-0009` est fermée.

## Décision

Le contrôle ignore un texte de classe `vocal` dont la boîte fait 1 x 1 px au plus, avec `clip-path: inset(50%)`. La classe
seule ou le découpage seul ne suffit pas. Les boutons, les liens et les images gardent leurs contrôles.

## Règle exécutable

`EcranTest` : le texte conforme est sans défaut ; la classe sans la réduction, la classe sans le découpage et le découpage
sans la classe sont refusés. `ControleDesItemsTest` mesure l'écran de fin des plateaux servis.

## Conséquences

Un texte pour lecteur d'écran s'écrit avec la classe `vocal` de `recreo.css`. Son contenu se vérifie dans un test, pas par le
contrôle d'écran.

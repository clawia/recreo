# Texte : cm2-droite-fractions

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07, story S7-5
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-droite-fractions.yaml` et sa ligne de `catalogue.yaml`, `55a93e5e`
- **Source** : contenu neuf (R9), relu nombre par nombre, avant fusion. Relecture : `P1431`. Écran : `ecran-droite-graduee.md`
- **Critères** : `criteres-prealables.md` (sections 3 et 12 ; section 15, DC2 à DC6, DL2, DL3, DL7, CC1, CC7)
- **Verdict** : **REFUSE**, un seul motif, DRF2-1 (`P1432`)
- **Couverture** : `MAT-CM2-05`, la part « placer », une fois le refus levé

## Motif du refus

**DRF2-1** (CC1, « Aucun item ne vient d'un paquet du CM1 »). Placer 1/3 de 0 à 1 par 1/6 est déjà un item de
`cm1-droite-fractions`, explication comprise. À remplacer, dernière droite, second nombre :

| Champ | À `55a93e5e` | Texte accepté |
|---|---|---|
| `nombre` | "1/3" | "2/3" |
| `explication` | "De 0 à 1, il y a 6 parts égales. 1/3 est égal à 2/6 : 2 parts depuis 0." | "De 0 à 1, il y a 6 parts égales. 2/3 est égal à 4/6 : 4 parts depuis 0." |

L'espace avant le deux-points reste U+00A0. Rien d'autre à changer. Avec ce texte, essayé hors du dépôt, mes calculs donnent
toujours 12 valeurs, 8 questions au-delà de 1, et 6 dont le dénominateur n'est pas le nombre de parts.

Pour lever le refus : ce diff seul, et les tests de chargement et d'écran du paquet au vert.

## Parts de la ligne non servies

- « Repérer » : donner le nombre d'une graduation montrée (`P1401`).
- Placer une somme comme 1 + 3/4 (`P1401`). L'explication dit « 1 et 3/4 », l'enfant ne le place pas.
- Comparer et encadrer entre deux entiers ne sont pas demandés ici. Ils relèvent des paquets de S7-4.

## Relu et accepté

- DC2 à DC6 : droites de 0 à 1, 2, 3 ou 5, pas de 1/2 à 1/6. 8 questions sur 12 au-delà de 1. 9 dénominateurs écrits. Pour 6
  questions sur 12, le dénominateur n'est pas le nombre de parts de l'unité.
- DL2 : cinq dénominateurs de 21 à 60 (21, 24, 30, 48, 55), aucun au-delà.
- DL3, CC7 : parts de l'unité, égalités, entier et reste des 12 explications recalculés par script : exacts.
- 3/4 est aussi au CM1, mais sur une droite de 0 à 1. De 0 à 2, prendre toute la droite pour l'unité donne une erreur : l'item
  est différent.
- Titre et consigne : acceptés.

## Condition de levée de DRF2-1

`lea-dev`, le 2027-01-02. Texte accepté appliqué au YAML, ce diff seul sur le paquet. Tests de chargement et contrôle
d'écran du paquet verts en local, sans run CI. La condition de levée écrite ci-dessus est tenue. Le verdict de
`nadia-prof` n'est pas modifié.

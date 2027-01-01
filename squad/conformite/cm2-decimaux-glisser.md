# Texte : cm2-decimaux-glisser

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-4)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-decimaux-glisser.yaml` et sa ligne de `catalogue.yaml`, `0e1fed06`
- **Source** : contenu neuf (R9), relu en entier. Écran : `ecran-glisser-deposer.md`
- **Critères** : `criteres-prealables.md` (sections 3, 12 et 15, CC1 à CC7, ligne `-10`)
- **Verdict** : **REFUSE**
- **Couverture** : `MAT-CM2-10`. Sans objet tant que le paquet est refusé. Ordonner est aussi dans
  `cm2-decimaux-comparer`. Placer et repérer ne sont pas servis ici et reviennent à S7-5 (repérer : `P1401`).

## Motif

**CC1, trop peu de millièmes.** C'est ce que le CM2 ajoute sur cette ligne, et la moitié des éléments au moins doit en avoir. Il y
en a 7 sur 20 : 1 au plateau 1 (3,125) et 2 à chacun des autres.

Les 4 ordres sont justes et uniques. Les indices, les bouts, le titre, la consigne et les explications des plateaux 1 et 3
sont acceptés sans changement.

## Correction

Trois éléments sur cinq avec des millièmes dans chaque plateau. Les explications des plateaux 2 et 4 suivent.

```yaml
plateaux:
  - debut: "le plus petit"
    fin: "le plus grand"
    elements: ["3,075", "3,125", "3,2", "3,408", "3,8"]
    indice: "Compare la partie entière, puis les dixièmes, les centièmes et les millièmes."
    explication: "Avec la même partie entière, les dixièmes décident d'abord."
  - debut: "le plus petit"
    fin: "le plus grand"
    elements: ["0,007", "0,07", "0,077", "0,7", "0,707"]
    indice: "Compare la partie entière, puis les dixièmes, les centièmes et les millièmes."
    explication: "0,077 a 0 dixième et 0,7 en a 7."
  - debut: "le plus petit"
    fin: "le plus grand"
    elements: ["12,005", "12,05", "12,104", "12,4", "12,405"]
    indice: "Compare la partie entière, puis les dixièmes, les centièmes et les millièmes."
    explication: "12,4 est plus grand que 12,104 : 4 dixièmes contre 1."
  - debut: "le plus petit"
    fin: "le plus grand"
    elements: ["9/1 000", "0,012", "3/10", "0,305", "31/100"]
    indice: "Écris chaque fraction sous forme de nombre à virgule."
    explication: "Les nombres valent 0,009 ; 0,012 ; 0,3 ; 0,305 et 0,31."
```

Ces textes sont acceptés d'avance, mot pour mot, espaces U+00A0 comprises. Ils sont recalculés par script et joués aux trois
fenêtres, sans défaut. Je relis le seul diff.

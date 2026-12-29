# Texte : cm1-mesures-associer

- **Juge** : `nadia-prof`, 2026-12-29, sprint s02
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-mesures-associer.yaml`, `a7de63b7`
- **Source** : `cm1-mesures`. Contenu neuf (R9), relu plateau par plateau. Écran non jugé (R12)
- **Critères** : `criteres-prealables.md` (sections 3 et 8, M2)
- **Verdict** : **REFUSE**
- **Couverture** : `MAT-CM1-08`, déjà couverte par sa source.

## Motif

**C2 et C3, les paires se trouvent sans convertir.** Dans chaque plateau, les quatre mesures commencent par quatre chiffres
différents, et la bonne cible garde le chiffre de son élément : 7 cm et 70 mm, 4 m et 400 cm, 3 km et 3000 m. Il suffit
d'apparier les chiffres. Seule la cible en trop oblige à convertir, pour un élément sur quatre.

Les 12 égalités sont justes. Les indices, le titre et la consigne sont acceptés sans changement.

## Correction

Un seul chiffre par plateau, pour que seuls les zéros et l'unité décident :

```yaml
plateaux:
  - explication: "5 cm = 50 mm, 5 m = 500 cm, 5 km = 5000 m, 50 cm = 500 mm."
    paires:
      - element: "5 cm"
        cible: "50 mm"
      - element: "5 m"
        cible: "500 cm"
      - element: "5 km"
        cible: "5000 m"
      - element: "50 cm"
        cible: "500 mm"
    cibleEnTrop: "5000 cm"
  - explication: "3 kg = 3000 g, 3 tonnes = 3000 kg, 30 kg = 30000 g, 30000 kg = 30 tonnes."
    paires:
      - element: "3 kg"
        cible: "3000 g"
      - element: "3 tonnes"
        cible: "3000 kg"
      - element: "30 kg"
        cible: "30000 g"
      - element: "30000 kg"
        cible: "30 tonnes"
    cibleEnTrop: "300 g"
  - explication: "2 cl = 20 ml, 2 L = 200 cl, 200 ml = 20 cl, 20 L = 2000 cl."
    paires:
      - element: "2 cl"
        cible: "20 ml"
      - element: "2 L"
        cible: "200 cl"
      - element: "200 ml"
        cible: "20 cl"
      - element: "20 L"
        cible: "2000 cl"
    cibleEnTrop: "2 ml"
```

Ces textes sont acceptés d'avance, mot pour mot. Je relis le seul diff.

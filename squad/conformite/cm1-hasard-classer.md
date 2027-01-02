# Texte : cm1-hasard-classer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s10 (S10-1)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-hasard-classer.yaml` et sa ligne de `catalogue.yaml`, `897dd751`
- **Source** : contenu neuf (R9), relu en entier. Écran : `ecran-associer.md`
- **Critères** : `criteres-prealables.md` (sections 3, 5 et 18, ligne `MAT-CM1-48`)
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CM1-48` : hasard ou non (1 plateau), issues (2), impossible, possible, certain (1), probabilité et une chance sur deux (2). Aucune part
  non servie

## Corrigé avant le verdict

- R1 de `P1811` : « Le nombre de jours d'une semaine » remplace « Le feutre que Léa choisit », que l'on ne connaît pas à l'avance
  (CU2). Explication : « Un calcul ou le calendrier, si. »

## Relu

- 6 plateaux. Chaque évènement du dé et du sac recompté : une seule catégorie juste.
- Seuil du programme tenu : « peu probable » sous une chance sur deux, « probable » au-dessus.
- « Possible, pas certain » évite de ranger un évènement certain à deux endroits.

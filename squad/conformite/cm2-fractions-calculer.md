# Texte : cm2-fractions-calculer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-4)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-fractions-calculer.yaml` et sa ligne de `catalogue.yaml`, `0e1fed06`
- **Source** : contenu neuf (R9), relu en entier. Écran : `ecran-choix.md`
- **Critères** : `criteres-prealables.md` (sections 3, 12 et 15, CC1 à CC7, ligne `-06`)
- **Verdict** : **VALIDE**
- **Couverture** : `MAT-CM2-06`. Les deux parts : additionner (7 items) et soustraire (5 items).

## Relu

- Les 12 résultats sont recalculés : exacts. Aucun distracteur n'a la valeur de la réponse (CC3).
- Aucun calcul n'a deux dénominateurs égaux. 2/5 est proposé pour 1/2 + 1/3. Six items demandent un multiple commun différent
  des deux dénominateurs, deux autres ont un dénominateur de plus de 20 (CC1).
- Item 5 : 2/6 n'est pas simplifié. Accepté, 1/3 n'est pas proposé et l'explication finit par 2/6.
- Indice, explications, titre et consigne : acceptés.

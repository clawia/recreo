# Texte : cm2-division-decimale-choix

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-6)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-division-decimale-choix.yaml`, `07441886`. Contenu neuf (R9), relu en entier
- **Critères** : `criteres-prealables.md` (sections 2, 3, 12 et 15). Écran : `ecran-choix.md`
- **Verdict** : **VALIDE SOUS RESERVE**
- **Couverture** : `MAT-CM2-19`, les deux parts : dividende entier, dividende décimal. Le résultat est vérifié, la technique
  posée n'est pas servie

## Réserves

- **DIV-R1**, 2027-01-02 : la technique posée n'est pas servie, comme la section 15 l'annonce. La ligne n'est pas couverte en entier.
- **DIV-R2**, 2027-01-02 (CC4) : 6,625 (45 ÷ 8), 3,25 (9 ÷ 4) et 13,5 (100 ÷ 8) ont une cause, le rang du multiple compté
  depuis zéro (0, 8, 16, 24, 32, 40 : « 6 fois 8 »), puis un reste juste. Ce n'est pas un refus. Ces réponses dépassent le quotient
  d'une unité, et un élève qui sait que 6 × 8 = 48 les écarte sans poser. À remplacer si le paquet est repris.
- **DIV-R3**, 2027-01-02 (CC5) : les 13 indices sont identiques et ne parlent que de la virgule. À l'item 12 (32,4 ÷ 8), l'erreur
  visée est le zéro oublié de 4,05. Texte accepté d'avance pour cet `indice` : "Pose la division. Si un chiffre abaissé est trop
  petit pour être partagé, écris 0 au quotient."

## Relu

- Les 13 résultats sont justes, recalculés par script. Aucun quotient ne dépasse les millièmes, tous les diviseurs ont un chiffre.
- CC1 : les 13 quotients sont décimaux. 6 dividendes sont entiers, 7 décimaux.
- Les autres distracteurs : reste écrit après la virgule (4,1, 4,3, 12,4, 1,2 et 1,13), virgule oubliée ou au mauvais rang, zéro
  ajouté ou oublié, chiffre du quotient oublié (2,4).
- CC5 : l'explication prouve le quotient par le produit. Acceptée.
- Titre et consigne : acceptés.

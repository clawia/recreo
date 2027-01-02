# P1832 - Écarts de texte dans les paquets EMC de S10-3
- Statut : résolu
- Trouvé par `relecteur-pedagogique`, le 2027-01-02, sprint 10
- Propriétaire : `relecteur-pedagogique`
## Symptôme
Des textes renvoient à une chose que l'énoncé ne dit pas, une faute de construction, des bonnes réponses repérables à
leur premier mot, et des phrases de CP de plus de 8 mots (CS7).
## Preuve
À `22b24b24` : distracteur « les planètes » sans planètes dans l'énoncé, « arrêter de danser » sans danse, « Dire que
c'est facile » sans distracteur correspondant, « le chien est à Sami » ; « le faire réparer sa faute » ; seule réponse
en « non » face à deux « oui » (dignité 2 et 3, empathie 2 et 3), et l'inverse (intimité 12) ; deux éléments de
`cp-emc-biens-communs-classer` de 9 mots.
## Cause
Non connue.
## Correction
Textes réécrits dans les YAML, dans le commit de cette fiche.

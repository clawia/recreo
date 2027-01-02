# P1652 - Stéréotype, source manquante et définition fausse dans S8-6
- Statut : résolu
- Trouvé par : `nadia-prof`, 2027-01-02, sprint 8
- Propriétaire : `lea-dev`
## Symptôme
Deux paquets sur sept sont refusés à `7cca7597` : `cm1-mots-disciplines-choix` et `cm1-formation-mots-associer`.
## Preuve
À `7cca7597` :
- `cm1-mots-disciplines-choix`, item 9 : « Maman range un produit ménager. » Commentaire des sources : le sens 6 d'« opération »
  manque.
- `cm1-formation-mots-associer`, plateau 2 : « décoller » relié à « ne plus coller ».
## Cause
Non recherchée.
## Correction
Textes des fiches de `squad/conformite/` appliqués par `lea-dev`. Tests ciblés et contrôle d'écran des 2 paquets verts.
Rejoués par `nadia-prof` à `d5a7f527` : VALIDE tous les deux.

# P1640 - Deux controles generiques refusent le premier jet du francais CP
- Statut : résolu
- Trouvé par, le, dans quel sprint : `lea-dev`, 2027-01-02, sprint 8
- Propriétaire : `lea-dev`
## Symptôme
`PonctuationTest` puis `JeuxJouablesTest#aucunMotALireNEstEcritAilleursAuCp` rouges sur les paquets de S8-5.
## Preuve
Espaces sécables avant `:` et `?` dans les nouveaux paquets ; « château dans le paquet cp-accents-classer ».
## Cause
YAML écrit avec des espaces ordinaires ; « château » est un mot à lire d'un paquet en images du CP.
## Correction
Espaces insécables ; « château » remplacé par « fête ».

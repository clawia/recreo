# P0750 - Six noms de fichiers d'oeuvres retenues pour `HDA-CM1-04` donnent le titre ou l'auteur

- Statut : ouvert
- Trouvé par `marc-dev`, le 2026-12-30, sprint s03
- Propriétaire : `marc-dev`, à traiter avec les plateaux de S3-7

## Symptôme

H5 interdit titre, auteur, date et pays dans le nom du fichier avant la révélation. Les 6 images ajoutées s'appellent
`oeuvre-01` à `oeuvre-06`. Les 6 oeuvres du registre retenues par `nadia-prof` gardent leur nom :
`oeuvre-hippopotame`, `oeuvre-grande-vague`, `oeuvre-averse-sur-le-pont`, `oeuvre-autoportrait-leyster`,
`oeuvre-jeune-femme-aiguiere`, `oeuvre-rue-sous-la-pluie`.

## Preuve

`criteres-prealables.md`, H5 et le tableau de la section 9. `supports.html` sert l'image sous `/oeuvres/<identifiant>.jpg`.

## Cause

Les identifiants viennent de `round-two`, où aucune question ne portait sur l'époque.

## Correction

À faire avant les plateaux. Renommer touche les paquets repris qui nomment ces fichiers et la comparaison R1. Ajouter des
copies sous un nom neutre ne touche ni l'un ni l'autre.

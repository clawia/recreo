# P0750 - Six noms de fichiers d'oeuvres retenues pour `HDA-CM1-04` donnent le titre ou l'auteur

- Statut : résolu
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

Les six fichiers sont renommés, avec le registre et les paquets qui les nomment. `comparer-contenu.py` les compare à
`round-two` sous leur ancien nom.

| Ancien identifiant | Nouveau |
|---|---|
| `oeuvre-hippopotame` | `oeuvre-07` |
| `oeuvre-grande-vague` | `oeuvre-08` |
| `oeuvre-autoportrait-leyster` | `oeuvre-09` |
| `oeuvre-averse-sur-le-pont` | `oeuvre-10` |
| `oeuvre-jeune-femme-aiguiere` | `oeuvre-11` |
| `oeuvre-rue-sous-la-pluie` | `oeuvre-12` |

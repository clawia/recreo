# P1622 - Relecture des textes de S8-3

- Statut : résolu
- Trouvé par `relecteur-pedagogique`, le 2027-01-02, sprint 8 (S8-3)
- Propriétaire : `marc-dev`

## Symptôme

Des formulations des paquets de `55a484a8` sont peu claires pour un enfant de CP.

## Preuve

Relecture des sept paquets `cp-*` et de leurs entrées de `catalogue.yaml`.

| Code | Paquet | Texte | Proposition |
|---|---|---|---|
| F1 | `cp-rangs-choix` | « Quel est le rang de gris ? », « gris est huitième » | « le rang du gris », « le gris est huitième » |
| F2 | `cp-rangs-choix` | « 12e se lit douzième : c'est douze. » | « 12e se lit douzième : le rang numéro douze. » |
| F3 | `cp-problemes-deux-etapes-choix` | « 9 bleus et le reste en vert », « 11 jaunes et le reste en noir » | « 9 bleus et les autres verts », « 11 jaunes et les autres noirs » |
| F4 | `cp-doubles-moities-relier` | « Une moitié, c'est une de deux parts égales. » (3 indices) | « c'est l'une des deux parts égales » |
| F5 | `cp-signes-calcul-choix` | « Les deux côtés valent-ils pareil ? » (3 indices) | « Les deux côtés ont-ils la même valeur ? » |

## Cause

Rédaction.

## Correction

Faite par le relecteur : espaces insécables devant les deux-points de six explications de `cp-sommes-saisie`
(`P1620` : une saisie ne les pose pas au chargement). F1 à F5 appliquées par `marc-dev`.

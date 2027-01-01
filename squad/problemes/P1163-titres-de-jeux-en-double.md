# P1163 - Des jeux de même classe et même matière ont le même titre

- Statut : ouvert
- Trouvé par `ines-design`, 2027-01-01, sprint 5
- Propriétaire : `camille-po` (titres), `nadia-prof` (avis)

## Symptôme

Sur les écrans de choix de S5-1, deux cartes sont identiques et mènent à deux jeux différents.

## Preuve

Croisement de `catalogue.yaml` avec le `descripteur` des paquets, à `945a15cc` :

| Classe | Titre | Jeux |
|---|---|---|
| CP | Les syllabes | `bandit-manchot-syllabes-cp`, `associer-syllabes-cp` |
| CP | Range les nombres | `bandit-manchot-ranger-nombres-cp`, `glisser-ranger-nombres-cp` |
| CP | Les mois et les saisons | `bandit-manchot-saisons-cp`, `glisser-qlm-saisons-cp` |
| CM1 | Les synonymes | `bandit-manchot-synonymes-cm1`, `associer-synonymes-cm1` |
| CM1 | Les mesures | `bandit-manchot-conversions-unites-cm1`, `associer-mesures-cm1` |
| CM1 | Fait ou opinion | `bandit-manchot-fait-opinion-cm1`, `associer-emc-fait-opinion-cm1` |
| CP | Nom ou verbe, au « ? » près | `bandit-manchot-nature-mot-cp`, `associer-nature-mot-cp` |
| CP | Un ou plusieurs, au « ? » près | `bandit-manchot-pluriel-cp`, `associer-pluriel-cp` |

Les deux dernières paires sont relevées par `nadia-prof` (`criteres-prealables.md`, section 11).

## Cause

La carte ne montre que le titre, et le catalogue n'impose pas de titre unique par classe et matière.

## Correction

Décision de `camille-po` : un titre change dans chaque paire, sans seconde ligne sur la carte. `marc-dev` les écrit
dans `catalogue.yaml` avec S5-1 ; `relecteur-pedagogique` les relit, `nadia-prof` les juge (AC9).

| Jeu | Titre | Nouveau titre |
|---|---|---|
| `associer-syllabes-cp` | Les syllabes | Range les syllabes |
| `glisser-ranger-nombres-cp` | Range les nombres | Les nombres dans l'ordre |
| `glisser-qlm-saisons-cp` | Les mois et les saisons | Range les mois et les saisons |
| `associer-nature-mot-cp` | Nom ou verbe | Range les noms et les verbes |
| `associer-pluriel-cp` | Un ou plusieurs | Range : un ou plusieurs |
| `associer-synonymes-cm1` | Les synonymes | Relie les synonymes |
| `associer-mesures-cm1` | Les mesures | Relie les mesures |
| `associer-emc-fait-opinion-cm1` | Fait ou opinion | Range les faits et les opinions |

Dans « Range : un ou plusieurs », l'espace avant les deux-points est insécable.

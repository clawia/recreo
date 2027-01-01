# P1163 - Des jeux de même classe et même matière ont le même titre

- Statut : résolu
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

Décision de `camille-po` : un titre change dans chaque paire, sans seconde ligne sur la carte, et celui
du memory du pluriel au CP. `marc-dev` les écrit
dans `catalogue.yaml` avec S5-1 ; `relecteur-pedagogique` les relit, `nadia-prof` les juge (AC9).

| Jeu | Titre | Nouveau titre |
|---|---|---|
| `associer-syllabes-cp` | Les syllabes | Range les mots par syllabes |
| `bandit-manchot-ranger-nombres-cp` | Range les nombres | Trouve la bonne liste |
| `glisser-qlm-saisons-cp` | Les mois et les saisons | Range les mois et les saisons |
| `associer-nature-mot-cp` | Nom ou verbe | Range les noms et les verbes |
| `associer-pluriel-cp` | Un ou plusieurs | Range : un ou plusieurs |
| `associer-synonymes-cm1` | Les synonymes | Relie les synonymes |
| `associer-mesures-cm1` | Les mesures | Relie les mesures |
| `associer-emc-fait-opinion-cm1` | Fait ou opinion | Range les faits et les opinions |
| `memory-pluriel-cp` | Un et plusieurs | Le memory du pluriel |

Dans « Range : un ou plusieurs », l'espace avant les deux-points est insécable.

## Relecture (`relecteur-pedagogique`)

Orthographe, accents et ponctuation des huit nouveaux titres : rien à corriger. Trois doutes, tranchés par `camille-po` :

- **R1**, `associer-syllabes-cp` : « Range les syllabes » annonce qu'on range des syllabes, or la consigne fait ranger des
  mots. Proposition : « Range selon les syllabes ».
- **R2**, paire des nombres : « Range les nombres » reste au jeu où l'on choisit une liste, et le jeu où l'on range perd
  « Range ». Proposition : `bandit-manchot-ranger-nombres-cp` devient « Trouve la bonne liste », et
  `glisser-ranger-nombres-cp` garde « Range les nombres ».
- **R3**, pluriel au CP : « Un ou plusieurs ? » et « Un et plusieurs » se confondent (`design-s05.md`, section 4).
  Proposition : `memory-pluriel-cp` devient « Le memory du pluriel », sur le modèle de « Le memory des tables ».

Suite :

- **R1** retenu, avec « Range les mots par syllabes », qui nomme ce que l'enfant range.
- **R2** retenu tel que proposé.
- **R3** retenu tel que proposé.

## Avis de `nadia-prof`

**VALIDE**, les neuf titres du tableau, lus dans `catalogue.yaml` et à l'écran à `be0bd833` : `ecran-accueil.md`, section 3.

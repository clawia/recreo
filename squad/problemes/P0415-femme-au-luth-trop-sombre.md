# P0415 - "La femme au luth" est trop sombre pour reconnaître une femme

- Statut : résolu
- Trouvé par `nadia-prof`, le 2026-12-29, sprint s01
- Propriétaire : `camille-po`

## Symptôme

Item 8 de `cp-decrire-une-oeuvre` : l'enfant choisit entre "une femme", "un homme" et "un enfant". À 360 px, la figure
est petite dans une image très sombre, et rien de net ne départage les trois.

## Preuve

Partie jouée à 360 px, image de 174 x 200 px. Fichier servi : 307 x 352 px.

## Cause

Le tableau est sombre et la figure y est petite. L'écran n'y ajoute rien.

## Correction

À décider : une question sur un élément visible, par exemple l'instrument, ou une autre œuvre. Un texte neuf revient à
la relecture (R2). Réserve sur cet item seul. Dans `cp-rapprocher-deux-oeuvres`, la même image convient : la question
porte sur la lumière.

Réserve non bloquante : pas de correction au sprint 1.

Sprint 3, proposition de `marc-dev` : énoncé "Que tient la personne ?", réponse "un instrument", distracteurs "un balai" et
"un parapluie", indice "Regarde le long manche, devant le mur clair."

**Refusée** par `nadia-prof` le 2026-12-30, œuvre conservée. L'indice mène au balai, qui a lui aussi un long manche. "Un
instrument" seul est vague. À 174 x 200 px, l'objet tenu à deux mains se voit : la question porte sur ce que fait la
personne. Texte accepté, item 8 :

| Paquet | Réserve | Item | Champ | Texte accepté |
|---|---|---|---|---|
| `cp-decrire-une-oeuvre` | `P0415` | 8 | `enonce` | "Que fait cette personne ?" |
| `cp-decrire-une-oeuvre` | `P0415` | 8 | `illustrationTexteAlternatif` | "Une personne est assise près d'une fenêtre. Elle tient un objet au ventre rond et au long manche." |
| `cp-decrire-une-oeuvre` | `P0415` | 8 | `bonneReponse` | "de la musique" |
| `cp-decrire-une-oeuvre` | `P0415` | 8 | `distracteurs` | "de la peinture", "du jardinage" |
| `cp-decrire-une-oeuvre` | `P0415` | 8 | `indice` | "Regarde l'objet que la personne tient dans ses mains." |

`marc-dev` applique ces cinq champs au YAML et recopie les cinq lignes dans « Textes corrigés avant de servir » de
`criteres-prealables.md`, dans le même commit : sinon `comparer-contenu.py` échoue. La réserve se lève quand `nadia-prof`
a joué l'item.

Appliqué par `marc-dev` le 2026-12-30. Joué par `nadia-prof` à `f50f3ff9` : accepté.

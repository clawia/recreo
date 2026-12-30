# Texte : cm1-antonymes-memory

- **Juge** : `nadia-prof`, 2026-12-30, sprint s02
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm1-antonymes-memory.yaml`, `ee3db30e`
- **Source** : `cm1-antonymes`. Contenu neuf (R9), relu plateau par plateau. Écran non jugé (R12)
- **Critères** : `criteres-prealables.md` (section 3, M3)
- **Verdict** : **VALIDE**
- **Couverture** : aucune ligne à lui seul (M3). Révision de `FRA-CM1-11`, déjà couverte.

## Relu

- Les 21 paires, pour 17 couples, sont justes. Ce sont les 17 couples de la source. Les mots que la source donne au
  féminin sont mis au masculin : "chaud", "froid", "clair", "étroit", "premier", "dernier".
- Les plateaux ont 6, 7 et 8 paires (M3a), sans mot en double.
- Le plateau 3 reprend 4 paires des plateaux 1 et 2. Accepté : une partie ne joue qu'un plateau (E9).
- Les 21 lectures sont acceptées, y compris l'élision "d'ouvrir".
- Titre et consigne proposés : acceptés. La consigne dit ce qui va ensemble (M3h).

## Mots sortis de leur phrase (R10)

**Accepté.** Certains mots ont plusieurs contraires selon la phrase : "clair" (sombre, foncé), "vieux" (jeune, neuf),
"dur" (mou, tendre, facile), "léger" (lourd, grave). Sur chaque plateau, un seul de ces contraires est présent, et
aucune carte n'est le contraire défendable d'une carte d'une autre paire (M3e).

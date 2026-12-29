# P0600 - Deux pièges de Thymeleaf dans le gabarit du memory

- Statut : résolu
- Trouvé par `lea-dev`, le 2026-12-30, sprint s02
- Propriétaire : `lea-dev`

## Symptôme

Avant le premier commit du gabarit, le focus ne restait pas sur la carte retournée au clavier.

## Preuve

`MemoryTest.auClavierLeFocusResteSurLaCarteRetournee` : `expected: <3> but was: <null>`.

## Cause

- Thymeleaf n'écrit pas un attribut posé par `th:attr` avec une valeur vide : `data-focus` n'était pas servi.
  Même cause que `data-refusees` dans `P0561`.
- Vu à la relecture du gabarit, sans run : `th:replace` passe avant `th:if` sur un même élément, qui ignore alors
  la condition.

## Correction

`data-focus` vaut `true`. La condition de l'étoile est portée par un `th:block` autour du fragment.

# P0402 - Le refus d'une exigenceDeForme inconnue n'a pas de cas fautif

- Statut : ouvert
- Trouvé par `sofia-sm`, le 2026-12-29, sprint s01
- Propriétaire : `lea-dev`

## Symptôme

Le chargement d'un paquet de saisie refuse une `exigenceDeForme` autre que `libre`, mais aucun test ne le
vérifie : la suppression du contrôle ne ferait échouer aucun test.

## Preuve

`TypeDePaquet.saisies` lève "exigence de forme inconnue". `git grep -i exigence` ne rend aucune ligne dans les
classes de test.

## Cause

Contrôle livré avec S1-6 (`d7a86987`) sans son cas fautif.

## Correction

À faire : un cas fautif avec un paquet fabriqué, sans test dédié à un paquet réel.

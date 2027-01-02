# P1681 - Le code refuse au CM1 la saisie d'un nombre

- Statut : résolu
- Trouvé par `nadia-prof`, le 2027-01-02, sprint 8 (K-1)
- Propriétaire : `theo-archi` (F1), puis `marc-dev`

## Symptôme

Le paquet de saisie proposé pour `MAT-CM1-32` ne peut pas être chargé.

## Preuve

`Paquet.java` à `c76ffeaa` : « ni saisie ni désignation » pour tout niveau autre que le CP. `PaquetTest` le vérifie
(`laSaisieEtLaDesignationSontRefuseesApresLeCp`).

## Cause

Mon avis de `P1167` : M9a accepte « velo » pour « vélo », ce qui ne convient pas à l'orthographe du CM1. Un nombre n'est pas
concerné.

## Correction

M9 est ouverte au CM1 quand toutes les réponses de référence sont des nombres en chiffres (section 16 de
`criteres-prealables.md`). Un mot reste refusé au CM1, et toute saisie au CM2.

Fait dans `Paquet.java`. `PaquetTest.laSaisieDUnNombreEstOuverteAuCm1EtPasAuCm2`, rouge avant, vert après. Un paquet de
saisie fictif du CM1, ajouté au catalogue servi puis retiré, passe `JeuxJouablesTest` et le contrôle d'écran de ses items.
L'écran de saisie au CM1 reste à juger par `nadia-prof` avec le paquet de `MAT-CM1-32` (K-6).

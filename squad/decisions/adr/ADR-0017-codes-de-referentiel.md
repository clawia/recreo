# ADR-0017 - Codes des lignes de référentiel

- **Date** : 2027-01-01
- **Auteur** : `theo-archi`
- **Statut** : Acceptée
- **Reprend** : `ADR-0081` de `round-two`, réduite à ce qui sert ici

## Contexte

Le sprint 6 retire, scinde et ajoute des lignes dans les référentiels CP et CM1. Les 174 paquets servis citent ces lignes
dans `lignesDeReferentiel`, et leurs YAML ne changent pas (G11 de `squad/programme/backlog.md`). Un intitulé change à la
reformulation, un rang change à l'insertion : aucun des deux n'identifie une ligne.

## Décision

1. **Une ligne a un code** `<MATIÈRE>-<NIVEAU>-<NN>`, écrit `- [CODE] intitulé` dans
   `squad/programme/<matière>/competences-<niveau>.md`.
2. **Un code est alloué une fois.** Reformuler garde le code. Une ligne neuve prend le numéro libre suivant, codes
   retirés compris. Ligne scindée : la part déjà jouée garde le code.
3. **Un code retiré n'est ni réutilisé ni effacé.** Il passe dans une table « Codes retirés », sans puce `- [CODE]`, et
   quitte les lignes de couverture de la matrice. La numérotation, codes retirés compris, n'a donc pas de trou.
4. **Un paquet peut citer un code retiré.** `paquets.md` garde les codes du YAML, et le paquet est listé « à revoir ».
5. **Un paquet ne cite que des codes de son niveau.** Une ligne partie au CM2 ne rend pas la ligne CM2 couverte.
6. **La matrice recopie le référentiel** : même intitulé, statut compatible. Chaque ligne cite sa source.

Non repris d'`ADR-0081` : l'attribution de chaque item à une seule ligne. `ligneDeReferentiel` reste une note d'auteur,
aucun outil ne la lit.

## Règle exécutable

`squad/outils/camille-po/totaux-couverture.py`, et ses cas fautifs dans `totaux-couverture-test.py`.

| Contrôle | Clause | État |
|---|---|---|
| Code en double dans les référentiels, absent de la matrice ou des référentiels, ou inconnu et cité par `paquets.md` | 1, 3 | en place |
| Code retiré accepté dans `paquets.md`, refusé dans la matrice ; trou de numérotation ; liste « à revoir » | 2 à 4 | en place (T1, `f9e99e04`) |
| Ligne sans source ; statut ou intitulé de la matrice contraire au référentiel | 6 | en place (T2, `f9e99e04`) |
| Niveau du paquet différent de celui du code | 5 | en place (T3, `f9e99e04`) |
| Lancement par la CI sur `squad/programme/` | toutes | présent dans `ci.yml` (T5, `e74e06a8`), pas encore exécuté en CI (`P1190`) |

Tant que T5 n'a pas de run de CI, ces contrôles ne sont constatés que par un lancement local.

## Conséquences

- Aucun code Java ne change : le catalogue lit `lignesDeReferentiel` comme du texte.
- **Un code réutilisé avec un autre sens n'est vu par aucun outil.** R-4 le vérifie à la relecture, contre `70b5d6df`.
- Aucun outil ne compare `paquets.md` aux codes des YAML. Les 174 concordent au 2027-01-01.

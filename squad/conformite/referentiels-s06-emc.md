# Référentiels CP et CM1 - Enseignement moral et civique (S6-7)

- **Juge** : `nadia-prof`, 2027-01-01, sprint 6
- **Objet** : [`competences-cp.md`](../programme/enseignement-moral-et-civique/competences-cp.md) et
  [`competences-cm1.md`](../programme/enseignement-moral-et-civique/competences-cm1.md)
- **Entrée** : [écart mesuré](../programme/ecarts/enseignement-moral-et-civique.md), ancien référentiel à `70b5d6df`
- **Critères** : R-1 à R-6 et G1 à G12 de [`backlog.md`](../programme/backlog.md)
- **Méthode** : les pages 3 à 12 du programme lues, puis les 25 YAML d'EMC servis relus item par item. Les pages 13 et 14, pour
  les destinations CM2, sont reprises de l'écart et du référentiel CM2. Aucun jeu n'a été rejoué. L'item n est le n-ième du YAML.

| Niveau | Lignes d'avant | Gardées | Retirées | Neuves | Lignes actives | Atteignables | Couvertes | En cours | Non couvertes |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| CP | 14 | 8 | 6 | 7 | 15 | 12 | 2 | 5 | 8 |
| CM1 | 12 | 7 | 5 | 3 | 10 | 9 | 2 | 4 | 4 |

## 1. Codes

### Codes retirés

Texte lu : le programme cité en tête des référentiels. Les pages sont les siennes.

| Code | Intitulé retiré | Statut | Destination | Texte lu |
|---|---|---|---|---|
| EMC-CP-04 | Reconnaître que les personnes sont différentes et qu'aucune différence ne justifie de traiter quelqu'un moins bien. | déplacée | CE1 | p. 9 |
| EMC-CP-05 | Employer les formules de politesse et de respect dans les échanges (saluer, remercier, demander, écouter sans couper). | déplacée | CE1, et la politesse au CM1 : EMC-CM1-04 | p. 9 et 11 |
| EMC-CP-07 | Distinguer une règle qui vaut pour tous d'un simple souhait, et reconnaître qu'une loi s'impose à tous. | déplacée | CM2 : EMC-CM2-04 | p. 12 et 13 |
| EMC-CP-09 | Connaître la devise de la République et donner un exemple concret de liberté, d'égalité et de fraternité. | déplacée | CE1, approfondie au CE2 | p. 9 et 10 |
| EMC-CP-11 | Participer à une décision collective par un vote et accepter le résultat du vote. | déplacée | CE2 | p. 10 |
| EMC-CP-14 | Connaître les gestes d'alerte les plus simples et savoir donner l'alerte (prévenir un adulte, numéro d'urgence). | déplacée | CE1 | p. 9 |
| EMC-CM1-01 | Identifier et nommer l'émotion d'une personne dans une situation donnée, et distinguer ce que l'on ressent de ce que l'on fait. | déplacée | CP : EMC-CP-01, et CE1 | p. 7 et 8 |
| EMC-CM1-05 | Reconnaître les symboles de la République française et dire ce qu'ils représentent (drapeau, devise, Marianne, hymne, fête nationale). | déplacée | CE1, et CM2 : EMC-CM2-06 | p. 9 et 13 |
| EMC-CM1-07 | Distinguer un droit d'un devoir, et connaître quelques droits et devoirs de l'élève et de l'enfant. | déplacée | CP : EMC-CP-10 et EMC-CP-15, et CM2 : EMC-CM2-04 | p. 7, 8, 12 et 13 |
| EMC-CM1-08 | Distinguer une règle d'une loi, et identifier ce que la loi autorise, interdit et protège. | déplacée | CM2 : EMC-CM2-03, EMC-CM2-04 et EMC-CM2-10 | p. 12 à 14 |
| EMC-CM1-09 | Identifier le rôle de quelques institutions proches (mairie, conseil municipal, école) et à qui s'adresser selon la situation. | déplacée | CE2 | p. 10 |

Chaque destination CM2 a une ligne au référentiel CM2 : aucun problème à ouvrir (G3).

Écarts avec les statuts mesurés (G7) :

- `EMC-CP-05` était « modifiée » : il restait l'écoute dans une discussion. `EMC-CP-12` la porte déjà, d'après la même
  phrase du texte (p. 7). Deux lignes auraient dit la même chose.
- `EMC-CP-07` était « modifiée » : il restait la règle collective. `EMC-CP-06` la porte déjà (p. 7 et 8). Le souhait
  n'est nommé à aucun niveau.
- `EMC-CM1-06` gardait le refus des discriminations : il passe à `EMC-CM1-03`, avec les situations de discrimination
  (p. 11). La dignité, objectif distinct du texte, a sa ligne neuve, `EMC-CM1-14`.
- `EMC-CM1-02` était « identique » : le texte ajoute les cyberviolences, la règle et le droit. L'intitulé les prend.

### Codes actifs

| Code | Gardé ou neuf | Couverture | Paquets | Motif |
|---|---|---|---|---|
| EMC-CP-01 | gardé | en cours | cp-emc-emotions-autrui | Quatre émotions sur six. Manquent le dégoût et la surprise |
| EMC-CP-02 | gardé | en cours | cp-emc-permis-interdit | Les items 2, 4, 6 et 10 disent le tort fait à l'autre. Manquent les conséquences pour l'auteur et la gravité |
| EMC-CP-03 | gardé | en cours | cp-emc-exclusion | Les items 7 à 11 font choisir l'adulte, pour un seul besoin : une moquerie ou une exclusion |
| EMC-CP-06 | gardé | couverte | cp-emc-regles-de-vie | Les onze items servent la règle et son utilité. L'application en situation n'est pas servie |
| EMC-CP-08 | gardé | en cours | cp-emc-symboles | Les items 1, 2, 5, 6, 9 et 11 servent le nom et le rôle. Le drapeau n'est jamais montré, aucune parole de l'hymne n'est citée |
| EMC-CP-10 | gardé | couverte | cp-emc-droits-enfant | Quatre droits nommés et expliqués. La Convention, que le texte donne comme référence, n'est pas nommée |
| EMC-CP-12 | gardé | non couverte | - | Non couvrable |
| EMC-CP-13 | gardé | en cours | cp-emc-roles-ecole-commune | Les items 3, 5 et 7 servent le directeur ou la directrice. Les autres adultes de l'école manquent |
| EMC-CP-15 | neuf | non couverte | - | Aucun paquet du CP. Part de l'ancien `EMC-CM1-07` |
| EMC-CP-16 | neuf | non couverte | - | À rattacher, section 3 |
| EMC-CP-17 | neuf | non couverte | - | Non couvrable |
| EMC-CP-18 | neuf | non couverte | - | Non couvrable |
| EMC-CP-19 | neuf | non couverte | - | À rattacher, section 3 |
| EMC-CP-20 | neuf | non couverte | - | À rattacher, section 3 |
| EMC-CP-21 | neuf | non couverte | - | Aucun paquet |
| EMC-CM1-02 | gardé | en cours | cm1-emc-atteinte-autrui | Atteintes et adulte à prévenir servis, messages méchants aux items 4 et 9. Manquent le harcèlement en ligne nommé comme tel et ce que dit le droit |
| EMC-CM1-03 | gardé | couverte | cm1-emc-respect-differences | Les onze items servent la situation injuste, son motif et la diversité. Le respect en situation n'est pas servi |
| EMC-CM1-04 | gardé | en cours | cm1-emc-regles-vie-collective | Règles de l'école et leur raison, utiles aux autres. Manquent les incivilités et la politesse en société |
| EMC-CM1-06 | gardé | couverte | cm1-emc-principes-republique, cm1-emc-principes-puzzle | Égalité : items 2 et 7, plateau 2. Fraternité : items 3 et 8, plateau 3. Un exemple et un sens pour chaque notion |
| EMC-CM1-10 | gardé | en cours | cm1-emc-vote-election | Les items 3, 4 et 9 servent l'élection directe. Le mot « démocratie » n'est pas servi |
| EMC-CM1-11 | gardé | en cours | cm1-emc-fait-opinion, cm1-emc-fait-opinion-associer | Les items 2, 4, 6, 8 et 10 du premier servent l'origine d'une information. Manquent l'émetteur, le récepteur, le lien texte et image. Le second paquet ne sert pas la ligne |
| EMC-CM1-12 | gardé | non couverte | - | Non couvrable |
| EMC-CM1-13 | neuf | non couverte | - | À rattacher, section 3 |
| EMC-CM1-14 | neuf | non couverte | - | À rattacher, section 3 |
| EMC-CM1-15 | neuf | non couverte | - | Aucun paquet. Nommer une émotion ne dit pas ce que permet l'empathie |

Mentions pour « Couvertures partielles » :

- `EMC-CP-06` : connaissance de la règle et de son utilité seule ; son application en situation n'est pas servie.
- `EMC-CM1-03` : reconnaissance de la situation et de son motif seule ; le respect en situation n'est pas servi.

Les mentions actuelles de `EMC-CP-05` et de `EMC-CM1-10` n'ont plus d'objet : la première ligne est retirée, l'intitulé
de la seconde ne demande plus de participer.

## 2. Objectifs du texte

Un objectif est une entrée de la colonne « Contenus d'enseignement ».

### CP, 16 objectifs

| N° | Objectif | Page | Code |
|---:|---|---|---|
| 1 | Comprendre ses émotions et ses sentiments : leur origine et leurs manifestations | p. 7 | EMC-CP-01 |
| 2 | Trouver les réponses appropriées aux besoins exprimés | p. 7 | EMC-CP-16 |
| 3 | Consolider sa confiance en soi | p. 7 | EMC-CP-17 |
| 4 | Acquérir une estime de soi | p. 7 | EMC-CP-17 |
| 5 | S'approprier les règles de l'école (droits et devoirs), pour soi-même | p. 7 | EMC-CP-06 |
| 6 | Respecter les différents adultes de l'école en identifiant leur rôle | p. 7 | EMC-CP-13 |
| 7 | Développer son autonomie | p. 7 | EMC-CP-18 |
| 8 | Prendre des initiatives personnelles et faire des choix sans craindre de se tromper | p. 7 | EMC-CP-18 |
| 9 | Identifier les risques et les dangers de son environnement immédiat et adopter un comportement adapté | p. 8 | EMC-CP-19 |
| 10 | Respecter les équipements de la collectivité, condition du partage de biens communs | p. 8 | EMC-CP-20 |
| 11 | Savoir que les enfants ont des droits (Convention de 1989) | p. 8 | EMC-CP-10 |
| 12 | Avoir conscience de son intégrité | p. 8 | EMC-CP-21 |
| 13 | Connaître et appliquer les règles élémentaires d'hygiène personnelle | p. 8 | QLM-CP-04 |
| 14 | Connaître et respecter les règles élémentaires de l'intimité personnelle | p. 8 | EMC-CP-21 |
| 15 | Identifier le drapeau français | p. 8 | EMC-CP-08 |
| 16 | Reconnaître La Marseillaise | p. 8 | EMC-CP-08 |

`EMC-CP-02`, `EMC-CP-03`, `EMC-CP-12` et `EMC-CP-15` viennent des démarches ou des méthodes et ne portent aucun objectif.
`QLM-CP-04` est réécrite par le lot `qlm-sciences` : son maintien, hygiène du corps comprise, est à vérifier à la fusion.

### CM1, 8 objectifs

| N° | Objectif | Page | Code |
|---:|---|---|---|
| 1 | Définir le civisme comme l'action d'un individu en fonction du bien public et dans le respect des règles | p. 11 | EMC-CM1-13 |
| 2 | Aborder des exemples de comportement civique : classe, école, vie quotidienne, en ligne, environnement | p. 11 | EMC-CM1-13 |
| 3 | Connaître et appliquer les règles de civilité, identifier les incivilités et comprendre pourquoi elles nuisent | p. 11 | EMC-CM1-04 |
| 4 | Apprendre la signification du terme « démocratie » et le fonctionnement du suffrage direct | p. 11 | EMC-CM1-10 |
| 5 | Comprendre la notion d'égalité en droit | p. 11 | EMC-CM1-06 |
| 6 | Comprendre ce qu'implique le principe de dignité de la personne humaine | p. 11 | EMC-CM1-14 |
| 7 | Comprendre la notion de fraternité, valeur et principe de la République | p. 12 | EMC-CM1-06 |
| 8 | Comprendre ce qu'implique et permet l'empathie | p. 12 | EMC-CM1-15 |

`EMC-CM1-02`, `EMC-CM1-03`, `EMC-CM1-11` et `EMC-CM1-12` viennent des démarches et ne portent aucun objectif.

## 3. Jeux

Tous ces jeux restent servis (G10), sauf `cp-emc-personnes-differentes`, qui n'est pas au catalogue.

### À revoir

« Aucun niveau » : la compétence n'est nommée à aucun niveau du CP à la sixième, d'après l'écart mesuré.

| Paquet | Ligne citée | Items à revoir ou à déplacer | Destination |
|---|---|---|---|
| cp-emc-alerte | EMC-CP-14, retirée | 1 à 4, 8, 10 | CE1. Les items 5, 6, 7, 9 et 11 restent au CP : EMC-CP-19 |
| cp-emc-devise | EMC-CP-09, retirée | tous | CE1, puis CE2 |
| cp-emc-differences-choix | EMC-CP-04, retirée | 1 à 4, 6, 7, 9, 10 | CE1. Les items 5 et 8 peuvent rester au CP : EMC-CP-16 |
| cp-emc-personnes-differentes | EMC-CP-04, retirée | tous, non relus ici | CE1 |
| cp-emc-formules-de-politesse | EMC-CP-05, retirée | tous | CE1. Les items 7 et 11, sur la parole coupée, peuvent rester au CP : EMC-CP-06 |
| cp-emc-regle-souhait-loi | EMC-CP-07, retirée | tous | Items 1 à 5, règle ou souhait : aucun niveau. Items 6 à 11 : CM2, EMC-CM2-04 |
| cp-emc-emotions-autrui | EMC-CP-01, réduite | tous | Ajouter le dégoût et la surprise. Nommer l'émotion d'autrui est un contenu du CE1, admis au CP par les démarches |
| cp-emc-permis-interdit | EMC-CP-02, réduite | 1, 3, 5, 7, 8, 9, 11 | CE1, reconnaître une violence physique ou verbale |
| cp-emc-exclusion | EMC-CP-03, réduite | 1 à 6 | CE1, reconnaître le harcèlement |
| cp-emc-symboles | EMC-CP-08, réduite | 3, 4, 7, 8, 10, 12 | CM2, EMC-CM2-06 : Marianne et le 14 juillet |
| cp-emc-roles-ecole-commune | EMC-CP-13, réduite | 1, 2, 4, 6, 8 à 11 | CE2 : mairie, pompiers, médecin |
| cm1-emc-emotion-ressentir-agir | EMC-CM1-01, retirée | tous | CE1, émotions d'autrui |
| cm1-emc-symboles | EMC-CM1-05, retirée | tous | Items 1 à 5, histoire des symboles, et 6 à 13 : CE1, ou CM2, EMC-CM2-06 |
| cm1-emc-droit-devoir | EMC-CM1-07, retirée | tous | CP. Items 3, 4, 7 et 11 : EMC-CP-15. Items 1, 2, 5, 6, 8, 9 et 10 : EMC-CP-10 |
| cm1-emc-regle-loi | EMC-CM1-08, retirée | tous | CM2, EMC-CM2-04 et EMC-CM2-10 |
| cm1-emc-institutions | EMC-CM1-09, retirée | tous | Mairie et conseil municipal, items 1 à 4, 7 à 9 et 12 : CE2. École, items 5, 6, 10 et 11 : CP, EMC-CP-03 et EMC-CP-13 |
| cm1-emc-principes-republique | EMC-CM1-06, réduite | 1, 4, 6, 9, 11 | Liberté, items 1 et 6 : CM2, EMC-CM2-10. Laïcité, items 4, 9 et 11 : CE1, ou CM2, EMC-CM2-15 et EMC-CM2-16 |
| cm1-emc-principes-puzzle | EMC-CM1-06, réduite | plateaux 1 et 4 | Liberté : CM2, EMC-CM2-10. Laïcité : CE1, ou CM2, EMC-CM2-15 |
| cm1-emc-vote-election | EMC-CM1-10, réduite | 1, 2, 5 à 8, 10 à 12 | Délégué, items 1, 2, 7 et 8 : CE2. Suffrage universel, items 5, 6 et 11 : CM2, EMC-CM2-09. Élection du maire et mandat, items 10 et 12 : CE2 ou CM2, EMC-CM2-03 |
| cm1-emc-fait-opinion | EMC-CM1-11, réduite | 1, 3, 5, 7, 9, 11 | Fait ou opinion : aucun niveau |
| cm1-emc-fait-opinion-associer | EMC-CM1-11, réduite | les trois plateaux | Fait ou opinion : aucun niveau. Le plus proche au CM2 est EMC-CM2-12 |
| cm1-emc-regles-vie-collective | EMC-CM1-04, réduite | tous | Règles de l'école : CP, EMC-CP-06. Restent utiles au CM1 les lieux et le matériel partagés, items 1, 3, 6, 7, 9 et 11 |

`cp-emc-regles-de-vie`, `cp-emc-droits-enfant`, `cm1-emc-atteinte-autrui` et `cm1-emc-respect-differences` n'ont aucun item
à déplacer.

### À rattacher

Le YAML ne cite pas la ligne. Aucun de ces paquets ne la couvre en entier.

| Ligne | Paquet | Items | Ce qui manquerait encore |
|---|---|---|---|
| EMC-CP-16 | cp-emc-differences-choix | 5 et 8 | D'autres besoins dits par un personnage |
| EMC-CP-19 | cp-emc-alerte | 5, 6, 7, 9, 11 | Les dangers de la rue et de l'école |
| EMC-CP-19 | cp-eps-regles-de-securite | 2 et 7, le casque à vélo | Les autres dangers de la rue |
| EMC-CP-20 | cp-emc-regles-de-vie | 3, 4, 11 | Ce qui est à soi et ce qui est à tous, hors de la classe |
| EMC-CM1-13 | cm1-emc-regles-vie-collective | 1, 3, 6, 7, 9, 11 | La définition du civisme, les exemples en ligne et pour l'environnement |
| EMC-CM1-14 | cm1-emc-respect-differences | 8 | Le mot « dignité » et ce qu'il implique |
| EMC-CM1-03 | cm1-emc-principes-republique | 5 et 10 | Rien, ligne déjà couverte |
| EMC-CM1-03 | cm1-emc-principes-puzzle | plateau 5 | Rien, ligne déjà couverte |

## 4. Verdict

**VALIDE SOUS RESERVE** pour les deux référentiels et la couverture rejugée.

| Critère | Constat |
|---|---|
| R-1 | Tableau « Source » en tête des deux fichiers. Exemplaire téléchargé de nouveau le 2027-01-01, même SHA-256 |
| R-2 | 15 lignes et 15 sources au CP, 10 et 10 au CM1 |
| R-3 | 16 et 8 objectifs, un code chacun |
| R-4 | 26 lignes d'avant : 15 gardées, 11 retirées. Les codes neufs suivent le dernier numéro |
| R-5 | 15 et 10 rubriques |
| R-6 | 25 lignes jugées |

- **EMC-S6-R1** : `QLM-CP-04` appartient à un autre lot. La réserve tombe si la ligne garde son code et l'hygiène du corps.
- La couverture est jugée sur le texte des items, pas sur une partie rejouée. Les verdicts de contenu et d'écran des paquets
  ne changent pas.

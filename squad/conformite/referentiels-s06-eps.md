# Référentiels du sprint 6 : éducation physique et sportive

- **Juge** : `nadia-prof`, 2027-01-01, S6-6
- **Objet** : [`competences-cp.md`](../programme/education-physique-et-sportive/competences-cp.md) et
  [`competences-cm1.md`](../programme/education-physique-et-sportive/competences-cm1.md), qui donnent les textes lus
- **Entrée** : [`education-physique-et-sportive.md`](../programme/ecarts/education-physique-et-sportive.md)
- **Paquets** : relus dans leur YAML à `32c3470c`. Aucune partie n'a été rejouée à l'écran.

| Niveau | Avant | Gardées | Retirées | Neuves | Total | Atteignables | Couvertes | En cours |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| CP | 11 | 9 | 2 | 3 | 12 | 5 | 2 | 0 |
| CM1 | 10 | 10 | 0 | 2 | 12 | 2 | 1 | 1 |

## Codes retirés

| Code | Intitulé | Statut | Destination | Texte lu |
|---|---|---|---|---|
| EPS-CP-10 | Reconnaître les effets de l'effort sur son corps (essoufflement, cœur qui bat vite, chaleur, soif). | déplacée | CE2, en sciences ; sixième, en EPS | Sciences cycle 2, p. 10 ; EPS cycle 3, p. 8 |
| EPS-CP-11 | Connaître quelques règles d'échauffement, d'hydratation et de récupération autour de l'effort. | déplacée | sixième pour l'échauffement ; aucune pour l'hydratation et la récupération | EPS cycle 3, p. 7 et 8 |

Écart corrigé (G7) : pour `EPS-CP-10`, l'écart ne donnait que la sixième. Le programme de sciences du cycle 2 (exemplaire
cité dans [`questionner-le-monde.md`](../programme/ecarts/questionner-le-monde.md)) demande au CE2 de relier l'activité
physique au rythme respiratoire et au rythme cardiaque. Il y cite l'essoufflement, la transpiration et la rougeur de la
peau (`P1251`).

## Codes actifs

### CP

| Code | État | Couverture | Paquets | Motif |
|---|---|---|---|---|
| EPS-CP-01 | gardé | non couverte | - | Aucun paquet. Non couvrable : activité physique. |
| EPS-CP-02 | gardé | non couverte | - | Aucun paquet. Non couvrable : le résultat mesuré est celui de l'action de l'enfant ou d'un camarade. |
| EPS-CP-03 | gardé | non couverte | - | Aucun paquet. Non couvrable : activité physique. |
| EPS-CP-04 | gardé | couverte | `cp-eps-regles-de-securite` | 11 items sur la règle et sa raison : piscine, vélo, cage à grimper, toboggan, tapis. Part non servie : respecter la règle en situation. |
| EPS-CP-05 | gardé | non couverte | - | Aucun paquet. Non couvrable : activité physique. |
| EPS-CP-06 | gardé | non couverte | - | Aucun paquet. Devient atteignable en partie : le texte demande de reconnaître un élément et de le nommer. |
| EPS-CP-07 | gardé | non couverte | - | Aucun paquet. Devient atteignable en partie : au CP, le texte demande d'identifier les rôles, pas de les tenir. L'arbitre est au CE1. |
| EPS-CP-08 | gardé | couverte | `cp-eps-regles-jeu-collectif` | 11 items sur les règles de 6 jeux, dont 2 sur une règle enfreinte (items 10 et 11). Parts non servies : reformuler avec ses mots, suivre la règle en jeu. « Respecter » quitte l'intitulé : l'objectif du CP est d'explorer les règles, celui du CE1 de les respecter (p. 15). |
| EPS-CP-09 | gardé | non couverte | - | Aucun paquet. Non couvrable : conduite en situation. |
| EPS-CP-12 | neuf | non couverte | - | Atteignable en partie. Un paquet à rattacher (G9). |
| EPS-CP-13 | neuf | non couverte | - | Aucun paquet. Non couvrable : activité physique. |
| EPS-CP-14 | neuf | non couverte | - | Aucun paquet. Non couvrable : activité physique. |

### CM1

| Code | État | Couverture | Paquets | Motif |
|---|---|---|---|---|
| EPS-CM1-01 | gardé | non couverte | - | Aucun paquet. Non couvrable : activité physique. |
| EPS-CM1-02 | gardé | non couverte | - | Aucun paquet. Non couvrable : activité physique. |
| EPS-CM1-03 | gardé | non couverte | - | Aucun paquet. Non couvrable : activité physique. |
| EPS-CM1-04 | gardé | non couverte | - | Aucun paquet. Non couvrable : déplacement réel. |
| EPS-CM1-05 | gardé | non couverte | - | Aucun paquet. Non couvrable : activité physique. |
| EPS-CM1-06 | gardé | non couverte | - | Aucun paquet. Non couvrable : parole libre adressée à un camarade, sans bonne réponse unique. |
| EPS-CM1-07 | gardé | non couverte | - | Aucun paquet. Non couvrable : activité physique. |
| EPS-CM1-08 | gardé | non couverte | - | Aucun paquet. Non couvrable : activité physique. |
| EPS-CM1-09 | gardé | couverte | `cm1-eps-roles` | Les items 1 à 4 appliquent une règle rappelée, comme l'arbitre. Parts non servies : arbitrer et organiser en jeu. Observateur et marqueur quittent l'intitulé. |
| EPS-CM1-10 | gardé | en cours | `cm1-eps-effets-activite` | Les items 10 à 13 servent la sécurité pour soi : s'arrêter, prévenir un adulte. Manquent la sécurité pour les autres et toute situation de grimpe, d'engin ou d'eau. Les effets de l'effort quittent l'intitulé. |
| EPS-CM1-11 | neuf | non couverte | - | Aucun paquet. Non couvrable : l'action mesurée est celle des élèves. |
| EPS-CM1-12 | neuf | non couverte | - | Aucun paquet. Non couvrable : activité physique. |

`EPS-CP-06` et `EPS-CP-07` étaient « non couvrable » dans la matrice. Elles passent à « non couvert ».

## Objectifs du texte

### CP, annexe 1

| N° | Objectif | Page | Code |
|---:|---|---|---|
| 1 | Découvrir une diversité de signaux de départ. | p. 3 | EPS-CP-01 |
| 2 | Courir vite de façon équilibrée. | p. 3 | EPS-CP-01 |
| 3 | Courir et franchir sans ralentir des obstacles horizontaux. | p. 3 | EPS-CP-01 |
| 4 | Courir longtemps en limitant les arrêts. | p. 3 | EPS-CP-01 |
| 5 | Varier les impulsions pour sauter loin ou haut. | p. 3 | EPS-CP-01 |
| 6 | Lancer loin et de manière variée différents objets. | p. 4 | EPS-CP-01 |
| 7 | Repérer des éléments visibles pour se situer dans un espace connu. | p. 4 | EPS-CP-12 |
| 8 | Explorer et utiliser des outils de mesure concrets. | p. 4 | EPS-CP-02 |
| 9 | Explorer un nouvel équilibre avec le corps qui roule vers l'avant. | p. 7 | EPS-CP-13 |
| 10 | Explorer un nouvel équilibre de suspension en l'air avec le corps droit. | p. 7 | EPS-CP-13 |
| 11 | Explorer un nouvel équilibre avec le corps qui se renverse. | p. 7 | EPS-CP-13 |
| 12 | Explorer un nouvel équilibre avec le corps en mouvement sur une surface réduite. | p. 7 | EPS-CP-03 |
| 13 | Explorer un nouvel équilibre vertical en se déplaçant sur un support vertical. | p. 7 | EPS-CP-13 |
| 14 | Rouler et glisser, avec un moyen de locomotion, en ligne droite. | p. 7 | EPS-CP-03 |
| 15 | Explorer le milieu aquatique et découvrir une nouvelle locomotion. | p. 7 | EPS-CP-03 |
| 16 | Respecter les règles pour ne pas se mettre en danger. | p. 7 | EPS-CP-04 |
| 17 | Explorer des actions à visée artistique. | p. 11 | EPS-CP-05 |
| 18 | Explorer l'espace scénique. | p. 11 | EPS-CP-05 |
| 19 | Reproduire un enchainement artistique. | p. 11 | EPS-CP-05 |
| 20 | Explorer la posture d'artiste. | p. 11 | EPS-CP-05 |
| 21 | Apprécier et décrire une prestation à l'aide d'un vocabulaire approprié. | p. 11 | EPS-CP-06 |
| 22 | Maitriser des actions d'opposition simples. | p. 14 | EPS-CP-14 |
| 23 | Explorer la zone de jeu dans toutes ses dimensions. | p. 14 | EPS-CP-14 |
| 24 | Se situer pour agir seul ou à plusieurs. | p. 15 | EPS-CP-07 |
| 25 | Explorer les règles du jeu. | p. 15 | EPS-CP-08 |
| 26 | Explorer les interactions dans le jeu. | p. 15 | EPS-CP-09 |

### CM1, annexe 2

| N° | Objectif | Page | Code |
|---:|---|---|---|
| 1 | Courir vite du départ jusqu'à l'arrivée. | p. 3 | EPS-CM1-01 |
| 2 | Se relayer avec de la vitesse. | p. 3 | EPS-CM1-01 |
| 3 | Courir et franchir sans ralentir des obstacles horizontaux et verticaux. | p. 3 | EPS-CM1-01 |
| 4 | Courir longtemps à l'aide de repères externes. | p. 3 | EPS-CM1-01 |
| 5 | Construire une course d'élan réduite et une impulsion sur le pied d'appel pour sauter loin ou haut. | p. 3 | EPS-CM1-01 |
| 6 | Construire une course d'élan réduite pour lancer loin différents objets. | p. 3 | EPS-CM1-01 |
| 7 | S'orienter dans un espace partiellement connu à l'aide de repères simples et variés. | p. 3 | EPS-CM1-04 |
| 8 | Mesurer avec précision une action motrice sans porter de jugement de valeur. | p. 3 | EPS-CM1-11 |
| 9 | Construire un nouvel équilibre avec le corps qui roule vers l'arrière. | p. 4 | EPS-CM1-12 |
| 10 | Conserver un équilibre de suspension en l'air en variant les positions du corps. | p. 4 | EPS-CM1-12 |
| 11 | Construire son équilibre avec le déplacement du corps en position renversée. | p. 4 | EPS-CM1-12 |
| 12 | Construire un nouvel équilibre avec le corps suspendu. | p. 4 | EPS-CM1-12 |
| 13 | Stabiliser son équilibre vertical en se déplaçant de manière coordonnée sur une paroi verticale. | p. 4 | EPS-CM1-03 |
| 14 | Savoir circuler, glisser, avec un moyen de locomotion, seul et en groupe. | p. 4 | EPS-CM1-03 |
| 15 | Accepter le déséquilibre et se déplacer de différentes façons grâce à un nouvel équilibre horizontal. | p. 4 | EPS-CM1-02 |
| 16 | Agir en sécurité pour soi et pour les autres dans des situations simples. | p. 4 | EPS-CM1-10 |
| 17 | Enrichir ses actions à visée artistique. | p. 5 | EPS-CM1-05 |
| 18 | Coordonner ses actions dans l'espace scénique. | p. 5 | EPS-CM1-05 |
| 19 | Enrichir un enchainement artistique fluide et mémorisé. | p. 5 | EPS-CM1-05 |
| 20 | Se présenter en tant qu'artiste. | p. 5 | EPS-CM1-05 |
| 21 | Apprécier une prestation avec précision et donner des conseils. | p. 5 | EPS-CM1-06 |
| 22 | Coordonner plusieurs actions d'opposition. | p. 6 | EPS-CM1-08 |
| 23 | Orienter ses déplacements vers la cible. | p. 6 | EPS-CM1-07 |
| 24 | Mener un projet d'action individuel ou collectif. | p. 6 | EPS-CM1-07 |
| 25 | Faire respecter les règles du jeu. | p. 6 | EPS-CM1-09 |
| 26 | Coopérer dans l'organisation du jeu. | p. 6 | EPS-CM1-09 |

## À revoir

Ces jeux restent servis (G10). Le motif est le niveau ou le rôle, pas l'exactitude (`P1250`).

| Paquet | Items | Constat | Destination |
|---|---|---|---|
| cp-eps-corps-effort | 1 à 11 | Effets de l'effort, hors du CP (`EPS-CP-10` retirée) | CE2, sciences |
| cp-eps-corps-effort | 12, 15, 18, 21 | Échauffement, hors du CP (`EPS-CP-11` retirée) | sixième |
| cp-eps-corps-effort | 13, 14, 16, 17, 19, 20, 22 | Boire, se reposer, récupérer (`EPS-CP-11` retirée) | aucune dans les textes d'EPS lus |
| cm1-eps-effets-activite | 1 à 9 | Causes et types d'effort, hors de `EPS-CM1-10` | sixième pour les types d'effort ; cœur et muscles au CM2 en sciences dès 2027, sans ligne au référentiel CM2 |
| cm1-eps-effets-activite | 10 à 13 | Gardés. À compléter : sécurité pour les autres, grimpe, engin, eau | CM1 |
| cm1-eps-roles | 5 à 8 | Rôle d'observateur, nommé en sixième seulement | garder la situation, la confier à l'arbitre |
| cm1-eps-roles | 9 à 12 | Le marqueur n'est nommé à aucun niveau. Compter les points est un acte d'arbitre au CE2 (EPS cycle 2, p. 16) | garder la situation, la confier à l'arbitre |

## À rattacher

| Paquet | Code | Items | Part servie |
|---|---|---|---|
| cp-plan-de-la-classe | EPS-CP-12 | 1 à 6 | Retrouver un élément sur le plan de la classe. La photographie n'est pas servie. |

## Verdict

**VALIDE SOUS RÉSERVE** pour le lot `eps`.

- Les 52 objectifs, 26 par niveau, sont rattachés à un code et un seul.
- **Réserve EPS-S06-R1** : les annexes ont été lues dans la copie de l'académie d'Amiens, non comparée au fichier du
  ministère. Levée quand l'empreinte ou le texte du fichier officiel est comparé.
- `EPS-CM1-10` perd « couverte ». Deux lignes « couverte » du CP sont retirées.

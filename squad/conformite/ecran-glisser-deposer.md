# Audit d'écran : glisser-déposer

- **Juge** : `nadia-prof`, 2026-12-30, sprint s03
- **Objet** : jar construit depuis `round-three` à `f50f3ff9`, puis rejeu complet à `9a60ee68` et
  rejeu à `4d4cc7e5` pour `P0894`, puis, au sprint s04, à `01bd2df1`, `bd84c02c` et `545edc3d`
- **Critères** : `criteres-prealables.md` (R11 à R14, G1 à G9, M5, sections 1, 2 et 4), `design-s03.md` (T1 à T7), fenêtres
  d'`ADR-0009`
- **Couples** : `python squad/outils/marc-dev/couples-r11.py` donne un seul couple, « ordre ». Je le juge par forme, car le
  style diffère

| Couple | Jeux joués (paquet) | Verdict | Problèmes |
|---|---|---|---|
| ordre, en Rang | `cp-ranger-nombres`, `cm1-fractions` | **VALIDE** | |
| ordre, en colonne | `cp-semaine`, `cp-qlm-saisons`, `cp-frise`, `cp-qlm-cycle-de-vie`, `cp-qlm-hygiene`, `cm1-grands-nombres`, `cm1-mesures`, `cm1-periodes`, `cm1-faits-dates`, `cm1-sciences-developpement`, `cm1-sciences-chaine` | **VALIDE** | |
| ordre, en phrase | `cm1-phrase-ponctuee` | **VALIDE** | |

Les noms de paquets sont écrits sans leur fin `-glisser`.

## Sprint 8 à `6a96fb05` : des mots au CP (S8-5)

2027-01-02, jar construit depuis `6a96fb05`, aux trois fenêtres d'`ADR-0009`. `controle-ecran.js` à chaque état joué et à la fin,
sans défaut.

**Ordre, en Rang, au CP, avec des mots : VALIDE SOUS RESERVE (`P1642`).** Joué sur `cp-alphabet-ranger`.

- Les 5 plateaux à chaque fenêtre : du premier coup, après une erreur, après deux erreurs, et révélés dès 4 mots (`P0503`).
- Réserve : aux trois fenêtres, le bloc de « gomme » dépasse de 1 px l'intérieur de la bordure de sa tuile. Le mot se lit. Les autres mots laissent 10 px
  au moins. `controle-ecran.js` ne mesure cet écart qu'au puzzle. Levée avec ALP-R1 de la fiche du paquet.
- Plateau vide : 803 px sur 1024, 776 sur 1133 et 480 sur 551. Après une erreur : 898, 871 et 575. Verdict : 242, 215 et 215.
- Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant, glissement, clavier.
- Les textes acceptés d'avance des fiches ne sont pas joués : à rejouer à la levée.

## Sprint 7 à `73b17394` : une phrase au CM2

2027-01-02, jar construit depuis `73b17394`, aux trois fenêtres d'`ADR-0009`. `controle-ecran.js` à chaque état joué et à la fin,
sans défaut.

**Ordre, en phrase, au CM2 : VALIDE.** Joué sur `cm2-negation-temps-composes`.

- Les 8 plateaux à chaque fenêtre : du premier coup, après une erreur, après deux erreurs, et révélés.
- L'écran annonce « Il restera 1 étiquette. », sans dire laquelle.
- Plateau vide : 660 px sur 1024, 525 sur 1133 et 441 sur 551. Après une erreur : 755, 620 et 536. Verdict : 269, 242 et 215.
- Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant, glissement, clavier.

## Sprint 7 : premier passage au CM2 (C-7)

2027-01-02, jar construit depuis `0e1fed06`, aux trois fenêtres d'`ADR-0009`. `controle-ecran.js` à chaque état joué et à la fin,
sans défaut.

| Couple au CM2 | Jeux joués (paquet) | Verdict |
|---|---|---|
| ordre, en Rang | `cm2-fractions` | **VALIDE** |
| ordre, en colonne | `cm2-entiers`, `cm2-decimaux` | **VALIDE** |

Ces verdicts portent sur l'écran. Les textes sont jugés dans les fiches des paquets.

- Les 12 plateaux, chacun trouvé du premier coup, après une erreur, après deux erreurs, et révélé, à chaque fenêtre.
- G4 à G8 : tenus. Révélation à la troisième erreur, rien ne bouge au choix, un appui sur une place refusée est sans effet.
- Plateau vide, bas le plus bas : 803 px sur 1024, 776 sur 1133, 480 sur 551. Verdict : 269, 215 et 215 px.
- Vies : un cœur perdu à la révélation, aucun rendu.
- `cm2-decimaux-glisser` corrigé, rejoué en entier à `d1c64cd3` : sans défaut.

Une partie des captures relue. Non joué : vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant, glissement, clavier.

## S7-8 à `c06df2dc`

2027-01-02, jar construit depuis `c06df2dc`, aux trois fenêtres d'`ADR-0009` : `cm1-grands-nombres`, plateau 4 changé, avec erreurs,
révélation et fin. Les éléments sont choisis puis posés par appui, pas glissés. `controle-ecran.js` sans défaut. 5 captures relues.
Plateau vide : 841 px au plus sur 1024, 814 sur 1133, 505 sur 551 (G8). Verdict maintenu.

## Sprint 4 à `545edc3d` : réserve levée

Les 64 plateaux des 14 jeux aux trois fenêtres, aux échelles 2 et 4, trois réponses fausses ou jusqu'à la bonne.

- **`P0881`, levé** : 1,5 px vide au moins entre le mot et sa marque, pour 1 px demandé. Mesures dans la fiche du problème.
- G8 : 0 px de mouvement au choix et à la pose, avant et après une erreur. `controle-ecran.js` après chaque réponse, sans défaut.

## Sprint 4 à `01bd2df1`

Les 14 jeux aux trois fenêtres, quatre parties chacun : que des réponses fausses, une erreur par plateau, sans faute, mêlées.
`controle-ecran.js` à chaque état, sans défaut.

- **`P0881`, réserve, levée depuis** : l'accent du "À" ne touche plus aucune lettre, mais le critère du backlog, 1 px vide au moins, n'est pas
  tenu. Mesure refaite à `bd84c02c` : voir la fiche. J'avais accepté 0,5 px à `01bd2df1` : c'était assouplir un critère écrit.
  Le Rang n'est pas touché.
- Bouts neufs de `cp-semaine` et `cp-qlm-saisons` (SEM-R1, SAI-R1) : ils tiennent aux trois fenêtres.
- G8 : le plateau vide finit au plus bas à 895 px sur 1024, 836 sur 1133 et 505 sur 551. E7 : verdict à 296, 269 et 242 px.

## Rejeu à `4d4cc7e5` (`P0894`)

Les 14 jeux aux trois fenêtres, chaque plateau avec une erreur puis avec des réponses fausses, et une partie sans faute. À chaque état
relevé, la même page est mesurée avec le style d'avant `7a8b3f5a` et avec le nouveau.

- **Colonne à 1024 x 640, accepté** : le mot et sa marque se rapprochent, 8 px au lieu de 12, et restent distincts. Aucun
  texte ne passe à la ligne. Les rangées des 11 jeux mesuraient déjà 48 px et y restent : le passage de 72 à 48 px ne
  concerne que le plateau fictif du contrôle.
- Tuile la plus large du catalogue, "Charlemagne empereur" avec « À replacer » : 9,8 px libres de chaque côté, 7,8 avant.
- **Portrait inchangé** : 0 écart de position ou de taille sur 1892 états en colonne, à 640 et 744 px de large.
- **Rang et phrase inchangés** : 0 écart sur 932 états, aux trois fenêtres.
- G8 : rien ne bouge au choix ni à la pose, 8340 poses comparées. Plateau vide à 536 px au plus sur 551. E7 : verdict à
  242 px au plus en paysage.
- `controle-ecran.js` à chaque état relevé et à la fin de partie, sans défaut.
- `P0881` reste ouvert : le portrait n'a pas changé. La réserve et le verdict de la colonne sont maintenus.

Joué sous Windows seulement, à la souris. Une partie des captures relue.

## Rejeu à `9a60ee68`

Les 14 jeux aux trois fenêtres, quatre parties chacun au moins : que des réponses fausses, une erreur par plateau, deux
erreurs, sans faute.

- **`P0880`, levé** : la phrase, refusée à `f50f3ff9`, ne bouge plus. Places, réserve, bouts et « Valider » comparés avant et
  après chaque choix et chaque pose, avant et après une erreur : 0 px d'écart dans les trois formes.
- **`P0883` point 1, levé** : à la fin, les deux bouts se lisent comme sur le plateau, avec leur flèche. « est mangé par le
  suivant » et « au bout de la chaîne » encadrent la liste : accepté.
- **`P0881`, rouvert** : l'accent du "À" touche encore la lettre qui descend. Les mots se lisent, donc réserve et non refus.
- G8 : le plateau vide finit au plus bas à 895 px sur 1024, 836 sur 1133 et 536 sur 551.
- E7 : le verdict finit au plus bas à 296, 269 et 242 px.
- `controle-ecran.js` à chaque état, sans défaut.

Les sections suivantes sont celles du passage à `f50f3ff9`.

## Points demandés

- **`P0802`, tenu** : avec "Charlemagne empereur" et "époque contemporaine", « Valider » ne bouge à aucune pose. Toutes les
  tuiles de la réserve ont la hauteur de la plus grande.
- **`P0771`, accepté** : en Rang, "À" et "replacer" sur deux lignes ne touchent ni la bordure ni le nombre.
- **Milliers** : aucune espace ordinaire entre les milliers dans les textes affichés, ni dans les textes des YAML.

## Tenu

- G3, M5d : plateau vide au départ, jamais dans l'ordre juste.
- G4, G5 : révélation à la troisième erreur, jamais avant. Les justes restent, et le nombre de places à remplir est exact.
- G6 : la croix est sur les places refusées et sur elles seules. Un appui dessus est sans effet.
- G7 : à la révélation, chaque élément est à sa place, avec "Réponse" ou "Juste", et l'explication. L'écran de fin relit les
  plateaux révélés dans l'ordre.
- G8, Rang et colonne : le plateau vide finit au plus bas à 870 px sur 1024, 811 sur 1133 et 505 sur 551. Choisir ou
  poser ne déplace rien.
- E7 : le verdict finit au plus bas à 296, 269 et 242 px.
- G1, G2 : un élément se glisse à la souris, un geste manqué le remet en place sans erreur, un élément posé se reprend.
- G9, D8 : une partie entière au clavier seul, avec une erreur. Le nom accessible dit "jeudi, place 2 sur 3". Le focus reste
  sur le plateau.
- Vies : au CP, partie menée au bout. Au CM1, fin après la troisième révélation.
- E11 : quitter demande une confirmation, recharger garde le verdict, une session perdue mène aux jeux.

## Joué

Chromium sans fenêtre, piloté par script, contre l'application lancée. 640 x 1024, 744 x 1133, 1024 x 640.

- Les 14 jeux aux trois fenêtres, trois parties chacun au moins : que des réponses fausses, une erreur corrigée par plateau,
  sans faute. `controle-ecran.js` à chaque état, sans défaut.
- Glisser, clavier, rechargement et session perdue : `cp-semaine`, `cp-ranger-nombres`, `cm1-sciences-chaine`,
  `cm1-phrase-ponctuee`, aux trois fenêtres.
- Une partie des captures relue.

## Non joué

- Quelques plateaux n'ont pas été tirés à l'une des fenêtres.
- Le glisser au doigt : seule la souris est jouée. Vraie tablette, autre navigateur, lecteur d'écran, enfant. La réserve
  F1 des critères reste ouverte.

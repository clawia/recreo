# Réserves ouvertes des paquets « validé sous réserve » (R5, R6)

Pour S1-4 ([`backlog.md`](backlog.md)). Règles R5 à R8 :
[`criteres-prealables.md`](../conformite/criteres-prealables.md). La fiche de chaque paquet est dans la
colonne « Preuve » de [`paquets.md`](paquets.md), sur `round-two` à `69d13a14`.

## Périmètre

Les 61 paquets « validé sous réserve » à l'ouverture de S1-4 se répartissaient ainsi (ils étaient 63, `P0101`
en a passé deux à « validé ») :

- 4 sont listés en section 6 des critères : `cp-comparer-nombres`, `cp-soustractions`,
  `cp-problemes-additifs`, `cp-le-bon-son`. Aucune de leurs réserves ne relève de R6.
- 57 sont traités ici, dont 5 sans réserve ouverte sur le texte : `cp-figures-planes`, `cp-qlm-corps-sens`,
  `cm1-antonymes`, `cm1-synonymes`, `cm1-sciences-objet-technique`. Leurs réserves sont levées, portent sur
  l'écran (R7) ou sur `nombreDeManches`.

## Lecture

- État : dernier écrit trouvé sur `round-two` (fiches, verdicts de sprint). Une correction du contenu sans
  levée écrite laisse la réserve ouverte.
- Sont omises : les réserves levées, sur l'écran ou la mécanique (R7), sur les tests, les commentaires du
  YAML ou `nombreDeManches`, et les mentions de couverture partielle, qui suivent la matrice.
- Les codes sont ceux des fiches. « n° » désigne une réserve numérotée sans code.
- Colonne R6 : **oui** = à corriger avant de servir (C1). Vide = non. Les fiches n'écrivent pas ce
  classement. `MAT-R1`, `RGA-R1` et `EMC-CM1-R5` sont classées par `nadia-prof` (section 6 des critères), les
  autres par moi.

## Levées par S1-4

Commit `56367e68`. Condition de levée (R8) : section 6 des critères, vérifiée par
`python squad/outils/marc-dev/comparer-contenu.py` (64 corrections admises, 0 écart).

| Paquet | Réserves levées |
|---|---|
| cp-comparer | GRA-15 |
| cp-deplacements-quadrillage | DEP-CP-R1 |
| cp-eps-corps-effort | EFF-R6, EFF-R8 (`P0202`, ouverte et levée par cet import) |
| cp-eps-regles-jeu-collectif | JEU-R11 |
| cp-mot-manquant | PRE-9 |
| cp-qlm-matiere | MOB-R4 |
| cp-qlm-objets-numeriques | NUQ-CP-R1 (avec le distracteur de `P0202`) |
| cm1-conjugaison-present | n° 2 (2026-08-10), n° 2 et n° 3 (2026-08-11), par `P0003` |
| cm1-eps-roles | EPS-CM1-R5 |
| cm1-grands-nombres | E |
| cm1-sciences-etapes-developpement | DEV-R2 |
| cm1-sciences-evolution-objet-technique | EVO-CM1-R2, EVO-CM1-R3 |
| cm1-sciences-familles-materiaux | MAT-R1 (R6 : oui) |
| cm1-sciences-mouvement | MVT-CM1-R1 |
| cm1-sciences-regimes-alimentaires | RGA-R1, item 8 seul (R6 : oui) |
| cm1-sciences-usages-numeriques | USN-CM1-R5 |

Aucun de ces paquets ne passe à VALIDE : chacun garde une autre réserve ouverte.

## Levées par S1-7

Commit `78717ad7`. Condition de levée (R8) : textes de la désignation (section 5 des critères), vérifiée par
`python squad/outils/marc-dev/comparer-contenu.py` (0 écart).

| Paquet | Réserves levées |
|---|---|
| cp-frise-de-la-journee | FRI-R6 (R6 : oui), FRI-R7 |
| cp-plan-de-la-classe | PCL-R2 (R6 : oui) |

Aucun de ces paquets ne passe à VALIDE : chacun garde une autre réserve ouverte.

## Levées au sprint 4

Commit `6381f5f3`. Levée et verdict VALIDE de `nadia-prof` : [`ecran-designation.md`](../conformite/ecran-designation.md).

| Paquet | Réserves levées |
|---|---|
| cp-frise-de-la-journee | FRI-R3 |
| cp-plan-de-la-classe | PCL-R1 |

Les deux paquets passent à VALIDE.

## Levées au sprint 7

Commit `c06df2dc` (S7-8). Levée par `nadia-prof` : [`cm1-grands-nombres.md`](../conformite/cm1-grands-nombres.md).

| Paquet | Réserves levées |
|---|---|
| cm1-grands-nombres | F, I |

Le paquet reste « validé sous réserve ».

## Ouvertes au sprint 8

Paquet neuf de `round-three`, fiche [`cp-rangs-choix.md`](../conformite/cp-rangs-choix.md).

| Paquet | Réserve | Objet | R6 |
|---|---|---|---|
| cp-rangs-choix | RAN-R1 | Dans les 4 items « Combien d'enfants sont devant », la bonne réponse est le plus petit des trois nombres | |

## CP

| Paquet | Réserve | Objet | R6 |
|---|---|---|---|
| cp-comparer | GRA-11 | `thermos` illisible au CP | |
| cp-comparer | GRA-12 | Titre « Compare les grandeurs », mot d'adulte | |
| cp-comparer | GRA-13 | Quatre énoncés servis trois fois chacun | |
| cp-comparer | GRA-14 | Deux paires d'items font double emploi | |
| cp-comparer | GRA-16 | Deux indices reformulent l'énoncé | |
| cp-comparer | GRA-17 | La consigne ne dit pas quoi comparer | |
| cp-deplacements-quadrillage | DEP-CP-R2 | L'enfant lit un déplacement, ne le décrit pas | |
| cp-deplacements-quadrillage | DEP-CP-R3 | Aucune progression, toujours un pas | |
| cp-deplacements-quadrillage | DEP-CP-R4 | Six énoncés au plafond de 15 mots | |
| cp-emc-devise | sans code | Verbe « illustre » sur dix énoncés | |
| cp-emc-droits-enfant | n° 1 | « Quel droit est illustré ? » sur huit items | |
| cp-emc-droits-enfant | n° 2 | « lui » sans antécédent sur quatre items | |
| cp-emc-emotions-autrui | EMO-R3 | Item 6 : 16 mots et « à laquelle » | |
| cp-emc-exclusion | EXC-R1 | La consigne n'annonce pas la tâche servie | |
| cp-emc-exclusion | EXC-R3 | Items 5 et 6 : un distracteur exclu par les mots de l'énoncé | |
| cp-emc-exclusion | EXC-R6 | Item 2 : 16 mots et « dont » | |
| cp-emc-exclusion | EXC-R9 | « À quel adulte en parler » n'est plus servi en bonne réponse. Tâche B refaite depuis, sans levée écrite | |
| cp-emc-exclusion | EXC-R12 | Items 8 et 11 : phrase non simplifiée (levée à moitié) | |
| cp-emc-exclusion | EXC-R13 | Items 8 et 11 : passif avec agent | |
| cp-emc-exclusion | EXC-R14 | Indices de la tâche B : 19 à 24 mots | |
| cp-emc-formules-de-politesse | POL-R3 | Trois énoncés de 16 à 19 mots | |
| cp-emc-formules-de-politesse | POL-R4 | Question et propositions recollées incorrectes (« ne respecte pas dire merci ») | |
| cp-emc-permis-interdit | PER-R2 | Item 6 : « lui » sans personne nommée | |
| cp-emc-permis-interdit | PER-R3 | Le même distracteur sur le règlement sert deux fois | |
| cp-emc-regle-souhait-loi | RSL-R1 | L'item du casque à vélo ne nomme pas la loi, son indice dit « cette règle » | |
| cp-emc-regle-souhait-loi | RSL-R2 | Bonne réponse de 10 mots avec « concernés » | |
| cp-emc-regles-de-vie | REG-R3 | Adulte de l'école presque toujours une femme | |
| cp-emc-regles-de-vie | REG-R4 | Item 7 : la bonne réponse est la seule polie | |
| cp-emc-regles-de-vie | REG-R5 | Amorce « pour montrer qu'on » propre à trois distracteurs | |
| cp-eps-corps-effort | EFF-R1 | Deux propositions hors vocabulaire CP (« somnolent ») | |
| cp-eps-corps-effort | EFF-R2 | Item 2 : « il s'arrête un instant » (le cœur) fait peur | |
| cp-eps-corps-effort | EFF-R3 | Item 6 : la rougeur n'est pas visible sur toutes les peaux | |
| cp-eps-corps-effort | EFF-R4 | Item 17 compté sur la mauvaise ligne | |
| cp-eps-corps-effort | EFF-R5 | Deux indices ne disent pas quand la proposition choisie serait vraie | |
| cp-eps-corps-effort | EFF-R7 | La consigne n'annonce pas le genre de réponse attendu | |
| cp-eps-regles-de-securite | SEC-R6 | Item 3 : l'indice n'écarte aucun des deux distracteurs | |
| cp-eps-regles-jeu-collectif | JEU-R12 | Seul un garçon enfreint les règles | |
| cp-mot-manquant | PRE-10 | Trois items aux distracteurs faibles | |
| cp-mot-manquant | PRE-12 | Items 13 et 15 : même triplet | |
| cp-mot-manquant | PRE-13 | « salé » toujours distracteur | |
| cp-mot-manquant | PRE-14 | Seule adulte : une mère qui balaie | |
| cp-mot-manquant | PRE-15 | « imperméable » illisible au CP | |
| cp-mot-manquant | PRE-16 | L'indice de l'item 4 reformule l'énoncé | |
| cp-musique-instruments | MUS-CP-R2 | Items 1 et 2 : l'indice contient le mot de la réponse | |
| cp-musique-vocabulaire | MUS-CP-R1 | Items 1 et 4 : l'énoncé nomme et exclut un distracteur | |
| cp-qlm-cycle-de-vie | CONS-2 | Consigne de 16 mots | |
| cp-qlm-etats-eau | CONS-2 | Consigne de 15 mots, terme absent des items | |
| cp-qlm-matiere | MOB-R1 | « propriétés » dans la consigne | |
| cp-qlm-matiere | MOB-R2 | Item 11 : « reste légère même en grand objet » | |
| cp-qlm-matiere | MOB-R3 | Item 6 : première phrase sans verbe | |
| cp-qlm-objets-numeriques | NUQ-CP-R2 | Items 8 et 10 : distracteurs de poids sans rapport | |
| cp-qlm-vivant-non-vivant | CONS-2 | Consigne de 14 mots, pronom « l'est » | |
| cp-semaine | n° 1 (2026-09-24) | Deux paires d'items aux mêmes propositions et même réponse | |
| cp-semaine | n° 2 (2026-09-24) | Deux items sans le moment voisin en distracteur | |
| cp-semaine | 4bis (2026-08-31) | « Le soleil se lève à quel moment ? » : forme orale sur deux items | |
| cp-syllabes | SEG-13 | La forme de l'indice donne la réponse sur cinq items | |

## CM1

| Paquet | Réserve | Objet | R6 |
|---|---|---|---|
| cm1-accord-sujet-verbe | ASV-2 | L'indice nomme une terminaison qu'une seule proposition porte | |
| cm1-accord-sujet-verbe | ASV-3 | Item 2 : la réponse est contenue dans l'infinitif de l'indice | |
| cm1-accords-groupe-nominal | AGN-2 | Huit items à deux propositions | |
| cm1-accords-groupe-nominal | AGN-3 | Mots cités entre apostrophes droites dans les indices | |
| cm1-anglais | ANG-R8 | Deux gloses entre parenthèses écartent les distracteurs | |
| cm1-conjugaison-present | n° 1 (2026-08-10) | Sujet toujours pronominal, collé au trou | |
| cm1-conjugaison-present | n° 4 (2026-08-10) | La seule fille sujet range ses affaires | |
| cm1-conjugaison-present | n° 5 (2026-08-10) | « récréation » dans trois items | |
| cm1-conjugaison-present | n° 1 (2026-08-11) | Imparfait sans verbe du 2e groupe | |
| cm1-conjugaison-present | n° 4 (2026-08-11) | Le premier mot de la phrase donne le temps | |
| cm1-division-posee | POS-R3 | La bonne réponse se devine par le reste unique | |
| cm1-division-posee | [`P0430`](../problemes/P0430-egalite-d-une-division-avec-reste.md) | Après la réponse, « 224 ÷ 6 = 37 reste 2 » : le signe « = » est faux avec un reste (11 items). Réserve de `round-three`, non bloquante pour `nadia-prof` | |
| cm1-emc-droit-devoir | DRO-R4 | Trois indices résolvent un autre item | |
| cm1-emc-droit-devoir | sans code | Enseignante toujours au féminin | |
| cm1-emc-emotion-ressentir-agir | EMC-CM1-R5 | Items 3, 5, 11 : l'émotion la plus évidente n'est pas proposée || |
| cm1-emc-emotion-ressentir-agir | EMC-CM1-R6 | Items 8 et 10 : la réponse se reconnaît à son ton | |
| cm1-emc-fait-opinion | FOP-R4 | L'amorce des distracteurs les désigne | |
| cm1-emc-institutions | EMC-CM1-R7 | Items 10 et 11 redisent le CP | |
| cm1-emc-symboles | EMC-CM1-R1 | Items 9 à 13 de niveau CP | |
| cm1-emc-symboles | EMC-CM1-R3 | « uniquement », « seulement » désignent les distracteurs | |
| cm1-emc-symboles | EMC-CM1-R4 | « fronton » non glosé à l'item 13 | |
| cm1-eps-effets-activite | EPS-CM1-R1 | Item 3 : un seul effet présenté comme deux | |
| cm1-eps-effets-activite | EPS-CM1-R2 | Item 4 : réponse circulaire, reconnaissable à sa longueur | |
| cm1-eps-effets-activite | EPS-CM1-R3 | Aucun item sur l'échauffement | |
| cm1-eps-effets-activite | EPS-CM1-R4 | Items 5 à 7 : seule la réponse parle de durée | |
| cm1-eps-roles | EPS-CM1-R6 | Items 1, 4, 8 : un distracteur que personne ne choisit | |
| cm1-grands-nombres | B (2026-08-15) | `=` n'est jamais la réponse | |
| cm1-grands-nombres | D | Deux distracteurs non plausibles | |
| cm1-grands-nombres | G | Aucun nombre ne désigne quelque chose | |
| cm1-grands-nombres | H | Séparateur de milliers : U+202F attendu | |
| cm1-homophones | n° 2 | Phrases anciennes : le mot voisin suffit | |
| cm1-homophones | n° 3 | Déséquilibre des sujets masculins et féminins | |
| cm1-homophones | n° 4 | « Papa ___ maman » suppose une configuration familiale | |
| cm1-homophones | n° 5 | Deux propositions, une chance sur deux | |
| cm1-homophones | n° 8 | « du thé ou du café » : choix d'adulte | |
| cm1-homophones | n° 9 | `ce` et `se` sans majuscule en début de phrase | |
| cm1-homophones | n° 10 | L'indice donne la réponse. La fiche s17 compte 0 indice sur 24 qui la nomme, sans levée du n° 10 | |
| cm1-homophones | n° 11 | « un participe » : terme abstrait | |
| cm1-homophones | n° 12 | Pronom « la » sans antécédent | |
| cm1-homophones | n° 13 | Les deux sens de deux paires ne sont pas équilibrés | |
| cm1-homophones | observation (2026-08-19) | Item « Papa ___ maman font la cuisine » | |
| cm1-mesures | n° 2 (2026-08-14) | Aucun vrai nombre à convertir, que des zéros | |
| cm1-mesures | K | La proposition la plus courte gagne 47,5 % du temps | |
| cm1-perimetre | n° 1 | La réponse est le nombre du milieu 9 fois sur 10 | |
| cm1-perimetre | n° 3 | Aucun énoncé en situation | |
| cm1-problemes-durees | D | Horaire d'arrivée : la réponse n'est presque jamais la plus petite | |
| cm1-problemes-durees | constat s23 n° 1 | Une durée de plus de 59 minutes s'élimine à vue | |
| cm1-reperes | REP-7 | Le jeu de propositions prédit la réponse | |
| cm1-reperes | REP-10 | Indice de l'item 15 trop proche de la réponse | |
| cm1-sciences-chaine-alimentaire | CHA-R1 | Distracteurs impossibles (une mésange mangeant un lapin) | |
| cm1-sciences-etapes-developpement | DEV-R1 | Deux items enseignent le même fait | |
| cm1-sciences-evolution-objet-technique | EVO-CM1-R1 | L'amorce désigne la bonne réponse | |
| cm1-sciences-evolution-objet-technique | EVO-CM1-R4 | Item 8 : « pendant longtemps » présente l'ancien comme pénible | |
| cm1-sciences-familles-materiaux | MAT-R2 | Tuyau d'arrosage : aucune alternative sérieuse | |
| cm1-sciences-melanges | MEL-R4 | Item 10 : l'énoncé élimine les distracteurs | |
| cm1-sciences-mouvement | MVT-CM1-R2 | Quatre items sur six se répondent sans lire l'observation | |
| cm1-sciences-mouvement | MVT-CM1-R3 | Consigne « le plus vite », deux items demandent « le moins vite » | |
| cm1-sciences-mouvement | MVT-CM1-R4 | Formulations des items 3 et 9 | |
| cm1-sciences-regimes-alimentaires | RGA-R1 | Items 9 à 11 : distracteurs faux mais peu plausibles (C3). Item 8 levé | |
| cm1-sciences-regimes-alimentaires | RGA-R2 | Item 11 : « esthétique » et « seulement » hors registre CM1 | |
| cm1-sciences-signal-information | SIG-R1 | La tâche A donne la réponse dans l'énoncé | |
| cm1-sciences-signal-information | SIG-R2 | « un signal qui se sent » : troisième proposition sans valeur | |
| cm1-sciences-usages-numeriques | USN-CM1-R1 | Items 4 et 9 : même règle | |
| cm1-sciences-usages-numeriques | USN-CM1-R2 | Items 3, 5, 6 : l'indice ne vaut que pour un distracteur | |
| cm1-sciences-usages-numeriques | USN-CM1-R3 | Items 7, 8, 10 : l'indice redit la réponse | |
| cm1-sciences-usages-numeriques | USN-CM1-R4 | « peut » et les absolus désignent la réponse | |
| cm1-sciences-usages-numeriques | USN-CM1-R6 | Item 7 : suppose qu'on donne une fausse date de naissance | |
| cm1-sciences-usages-numeriques | USN-CM1-R7 | Item 2 : distracteur contradictoire | |
| cm1-sciences-usages-numeriques | USN-CM1-R8 | Item 6 : réponse reconnaissable à sa longueur | |

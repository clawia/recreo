# ADR-0002 - Contrôle d'écran de tous les items

- **Date** : 2026-12-28
- **Auteur** : `theo-archi`
- **Statut** : Remplacée par `ADR-0004`

## Contexte

R13 (`squad/conformite/criteres-prealables.md`) demande d'afficher tous les items servis à 360 et
744 px, avant réponse, avec l'indice et à la révélation, et d'y vérifier D5. Le test de débordement
d'`ADR-0001` ne voit ni un mot coupé dans un bloc, ni deux éléments superposés.

## Décision

**Le contrôle est faisable et tourne dans `mvn verify`.** Un test Playwright ouvre chaque item dans
chaque état et chaque fenêtre (360 x 640 et 744 x 551), sur Chromium, avec 4 navigateurs en parallèle.
Un script lit la position réelle des lignes de texte et des éléments, et refuse :

- un défilement horizontal ou un texte hors de l'écran ;
- un texte qui sort de son bloc ou d'un bloc qui masque ce qui dépasse ;
- un mot écrit sur deux lignes ;
- deux textes, boutons, images ou blocs vides qui se recouvrent de plus de 1 px.

## Mesure

Essai jetable du 2026-12-28, sur un poste à 20 processeurs logiques : page factice Thymeleaf servie par
l'application, textes réels des 136 paquets CP et CM1 de `round-two` (commit `69d13a14`), soit 2 069
items écrits et les 66 additions de `cp-additions-jusqu-a-10`. 2 135 items x 3 états x 2 fenêtres =
**12 810 affichages**. Les 117 paquets du catalogue en représentent 11 304. La durée exclut Maven et le
démarrage de Spring.

| Navigateur | En parallèle | Durée |
|---|---|---|
| Chromium | 4 | **51 s et 58 s** (deux passages) |
| Chromium | 1 | 155 s |
| WebKit | 4 | 127 s |

- **Détecté sur Chromium, aux deux fenêtres** : mot coupé dans un bloc, points de suspension, texte
  coupé en hauteur, mot sur deux lignes, texte sorti de son bouton, deux textes superposés, deux boutons
  superposés, bloc vide posé sur un texte. L'ancien test ne signale que le bouton, et à 360 px seulement.
- **Défaut non provoqué** : les boutons trop étroits de la première page factice ont été signalés.
  Après correction, 0 défaut sur les 12 810 affichages, donc aucune fausse alerte sur cette page.
- WebKit n'a pas signalé le texte sorti de son bouton à 744 px, pour une cause non recherchée. Chromium
  est retenu.

La durée en CI et celle avec les vraies pages restent à mesurer au sprint 1.

## Ce que le sprint 1 doit prévoir

- **Un écran calculé depuis l'état seul** : item, réponses essayées, cœurs. Le même gabarit sert au jeu
  et au contrôle, sans lire la session ni tirer au hasard pendant l'affichage.
- **Un état obtenu par les règles du jeu** : le contrôle crée la question, puis joue une erreur, puis les
  erreurs jusqu'à la révélation. Il ne fabrique pas d'état à la main.
- **La porte reste dans les tests** : l'adresse qui affiche un item dans un état est un contrôleur de
  `bootstrap/src/test`, absent du fat jar. Ni profil, ni propriété, ni paramètre d'adresse ne l'ouvre
  dans l'application.
- **La liste des paquets vient du catalogue servi**. Le contrôle échoue si un paquet ne donne aucun item
  ou si le nombre d'affichages diffère du nombre attendu.
- **La police embarquée (D2) est chargée avant la mesure**, et les animations sont arrêtées.
- Une face de carte ou un élément caché l'est par `visibility` ou `display`, sinon il compte comme
  superposé. Le curseur de la droite graduée demandera une exception écrite.

## Ce que le contrôle ne voit pas

`nadia-prof` regarde elle-même, en jouant chaque couple (R12) :

- un texte masqué par un pseudo-élément CSS ou un `clip-path` : essayé, non détecté ;
- un texte ou un dessin coupé à l'intérieur d'une image ;
- l'écran pendant une animation, un glissement ou un retournement de carte ;
- la confirmation d'une bonne réponse (E5), l'écran de fin et un autre ordre des propositions, absents
  des trois états de R13 ;
- E7, car le défilement après une réponse n'existe pas quand l'état est ouvert directement ;
- le rendu de Safari sur iPad, la lisibilité, les contrastes et le sens.

D6 n'a pas été essayé. Les plateaux (associer, memory, puzzle, glisser-déposer, droite) non plus : la
page factice est une question à choix. Chaque nouvelle mécanique apporte ses propres cas fautifs.

## Règle exécutable

Aucune à ce stade : l'essai n'est pas dans le dépôt. Le contrôle et ses cas fautifs arrivent dans le même
commit que la première mécanique. D'ici là, R13 n'est pas rempli.

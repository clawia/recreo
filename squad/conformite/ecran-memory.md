# Audit d'écran : memory

- **Juge** : `nadia-prof`, 2026-12-30. Sprint s02 à `8bab0018`, rejoué au sprint s03 à `f50f3ff9`
- **Objet** : jar construit depuis `round-three` à `f50f3ff9`
- **Critères** : `criteres-prealables.md` (R11 à R14, M3, V8, sections 2 et 4), `design-s02.md` (B9, B10), fenêtres
  d'`ADR-0009`
- **Couples** : `python squad/outils/marc-dev/couples-r11.py`

| Couple | Jeux joués (paquet) | Verdict | Réserves |
|---|---|---|---|
| paires | `cp-complements-10`, `cp-pluriel`, `cm1-tables`, `cm1-anglais`, `cm1-antonymes` | **VALIDE** | |

Les noms de paquets sont écrits sans leur fin `-memory`.

## Sprint 3

Les 5 jeux rejoués aux trois fenêtres, deux parties chacun, jusqu'à la fin :

- **`P0643`, levé** : en paysage, un trait et 8 px de chaque côté séparent deux paires trouvées.
- **`P0644`, levé** : plus d'espace ordinaire avant un signe double dans les textes affichés.
- Aucune carte ne bouge, `controle-ecran.js` sans défaut pendant le jeu.

## Tenu au sprint 2

- M3a : la dernière carte finit au plus bas à 757 px sur 1024, 724 sur 1133 et 540 sur 551.
- M3b, B10 : deux cartes différentes restent visibles, le bandeau dit "Appuie sur une carte pour continuer." L'appui
  suivant les cache et retourne la carte touchée.
- M3c, M3k : la paire se lit réunie dans le bandeau, puis dans la liste jusqu'à "Continuer".
- M3d, M3l : "Montrer une paire" arrive au sixième essai de suite sans paire, jamais avant. La paire montrée reste trouvée et
  le compte repart à 0. Aucun nombre d'essais, ni cœur, ni mot d'erreur.
- M3e : tout 3 va avec tout 7 dans les compléments, et le plateau se finit.
- M3f : le texte d'une carte cachée est absent des 60 réponses du serveur relues et de son nom accessible.
- M3j : aucune carte ne bouge ni ne change de taille. Un second appui sur une carte retournée est sans effet. Quatre
  appuis immédiats sur quatre cartes sont tous joués, dans l'ordre.
- M3m : texte à 28 px, deux lignes au plus. Partie menée au bout au clavier seul aux trois fenêtres, le focus reste sur la
  carte touchée et son nom accessible devient son texte.
- E10, E11 : l'écran de fin dit "Tu as trouvé toutes les paires." "Rejouer" remet des cartes cachées. Recharger garde les
  cartes. Quitter demande une confirmation. Une session perdue mène aux jeux.
- La coche ne touche pas les lettres qui descendent ("léger", "des nappes").

## Joué au sprint 2

Chromium sans fenêtre, piloté par script : chaque carte est un clic sur l'écran servi. 640 x 1024, 744 x 1133, 1024 x 640.

- 78 parties menées à la fin, chacune avec des essais sans paire, l'aide demandée et l'écran de fin. Les 15 plateaux sont joués
  à chacune des trois fenêtres, dont le plus long du couple (`cm1-antonymes`, 8 paires).
- `controle-ecran.js` à chaque état, sans défaut.
- Une partie des captures relue, au moins une par jeu.

## Non joué

- Vraie tablette, autre navigateur que Chromium, lecteur d'écran, enfant. La réserve F1 des critères reste ouverte.

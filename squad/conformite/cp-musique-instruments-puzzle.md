# Texte : cp-musique-instruments-puzzle

- **Juge** : `nadia-prof`, 2026-12-30, sprint s03
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-musique-instruments-puzzle.yaml`, `d3c8db7b`
- **Source** : `cp-musique-instruments`. Contenu neuf (R9), relu plateau par plateau. Écran non jugé (R12)
- **Critères** : `criteres-prealables.md` (sections 3, 5 (M4) et 9)
- **Verdict** : **REFUSE** (C2, C1, M4a)
- **Couverture** : `MUS-CP-05`, déjà couverte. Une fois corrigé : exercice de plus sur le nom et la famille. La
  reconnaissance à l'oreille reste non couverte.

## Motifs

- **C2** : l'adulte dit "guitare" et l'enfant l'écrit. Il n'identifie ni un instrument ni une famille. C'est encoder, donc
  `FRA-CP-09`, comme écrit pour `FRA-CP-05` (critères, section 9).
- **C1, M4g**, plateau 3 : "flute" sans accent est l'orthographe rectifiée de 1990 (Wiktionnaire, lu le 2026-12-30). La
  tuile en trop "u" forme donc un mot juste, que le jeu refuse.
- **M4a**, plateaux 4 et 5 : "our" et "tr" ne sont ni des graphèmes ni des syllabes.

## `P0840` : la voix de l'adulte est acceptée

`MUS-2` interdit à l'adulte de chanter, de fredonner ou de frapper un rythme, et admet la lecture d'un texte. Dire le nom
d'un instrument est permis, sans image au registre. La clause plus stricte de l'en-tête de `cp-musique-instruments` ne
vaut que pour ce paquet. La voix ne suffit pas à C2 : une devinette la précède.

## Correction demandée

Chaque plateau reçoit un `enonce` et garde son `texteAVoixHaute`, replié. Textes acceptés d'avance, à recopier mot pour mot.

| Plateau | `enonce` | Tuiles, puis en trop | Indice |
|---|---|---|---|
| guitare | "C'est un instrument à cordes. On les pince ou on les gratte." | inchangées | inchangé |
| violon | "C'est un instrument à cordes. On en joue avec un archet." | inchangées | inchangé |
| flûte | "C'est un instrument à vent. C'est un tube percé de trous." | `["f", "l", "û", "te"]`, `["ou"]` | "Dis le mot lentement : « u » ou « ou » ?" |
| tambour | "C'est une percussion. On frappe sur sa peau tendue." | `["t", "am", "bour"]`, `["an"]` | inchangé |
| trompette | "C'est un instrument à vent en métal, avec des pistons." | `["trom", "pet", "te"]`, `["tron"]` | inchangé |

- Titre : "Devine l'instrument"
- Consigne : "Trouve le mot de la devinette, puis écris-le avec les tuiles."
- Consigne de l'adulte : "Lisez la devinette. S'il ne trouve pas, dites le mot sans l'épeler."

Explications : acceptées.

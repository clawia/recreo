# Texte : cp-qlm-corps-puzzle

- **Juge** : `nadia-prof`, 2026-12-30, sprint s03
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-qlm-corps-puzzle.yaml`, `d3c8db7b`
- **Source** : `cp-qlm-corps-sens`. Contenu neuf (R9), relu plateau par plateau. Écran non jugé (R12)
- **Critères** : `criteres-prealables.md` (sections 3, 5 (M4) et 9)
- **Verdict** : **REFUSE** (C2, C1, M4a)
- **Couverture** : `QLM-CP-03`, déjà couverte. Une fois corrigé : exercice de plus sur les parties du corps. Les cinq sens
  n'y sont pas.

## Motifs

- **C2** : l'adulte dit "main" et l'enfant l'écrit. Il ne nomme pas une partie du corps. Même motif que
  `cp-musique-instruments-puzzle`.
- **M4a**, plateau 3 : "tr" n'est ni un graphème ni une syllabe.
- **C1**, plateau 3 : le son de "en" a plus de deux écritures, et l'indice n'aide pas à choisir.

## Correction demandée

Chaque plateau reçoit un `enonce` et garde son `texteAVoixHaute`, replié. Textes acceptés d'avance, à recopier mot pour mot.

| Plateau | `enonce` | Tuiles, puis en trop | Indice |
|---|---|---|---|
| main | "Elle est au bout du bras. Elle a cinq doigts." | inchangées | inchangé |
| genou | "Il est entre la cuisse et le mollet. Il se plie." | inchangées | inchangé |
| ventre | "Il est devant, sous la poitrine. Il gargouille quand on a faim." | `["v", "en", "tre"]`, `["an"]` | "Deux tuiles font le même son : choisis celle de « dent »." |
| tête | "Elle est tout en haut du corps." | inchangées | inchangé |
| jambe | "Elle sert à marcher. Le pied est au bout." | inchangées | inchangé |

- Titre : "Devine la partie du corps"
- Consigne : "Trouve le mot de la devinette, puis écris-le avec les tuiles."
- Consigne de l'adulte : "Lisez la devinette. S'il ne trouve pas, dites le mot sans l'épeler."

Explications : acceptées.

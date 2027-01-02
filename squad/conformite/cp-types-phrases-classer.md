# Texte : cp-types-phrases-classer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s08 (S8-5)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cp-types-phrases-classer.yaml` et sa ligne de `catalogue.yaml`, `6a96fb05`.
  Contenu neuf (R9), relu en entier
- **Critères** : `criteres-prealables.md` (sections 2, 3, 5 et 16). Écran : `ecran-associer.md`
- **Verdict** : **REFUSE, premier refus** (`P1643`)
- **Couverture** : `FRA-CP-35`. Trois types (3 plateaux), forme négative (1), forme exclamative (1). Rien n'est couvert avant la levée du refus.

## Motif du refus

- **TYP-1** (C5) : « Papa lit le journal. », « Mon frère joue au ballon. » et « Écoute bien la maîtresse. » Le père lit, le garçon joue au
  ballon, l'enseignante est une femme. Trois phrases sur les dix-huit des plateaux de types, et aucune ne montre l'inverse.

À corriger dans le même passage, non motifs de refus à eux seuls :

- **TYP-2** (C6) : on dit « Lave-toi les mains », pas « Lave tes mains ».
- **TYP-3** (M2h) : l'indice fait chercher « ne », que « Tom n'a plus soif. » n'a pas sous cette forme.

## Textes acceptés d'avance

Tout autre champ ne change pas. Espaces insécables à l'intérieur des guillemets.

| Plateau | Catégorie ou champ | Texte |
|---|---|---|
| 2 | « Elle raconte » | "Il pleut ce matin.", "Léo plie le linge." |
| 2 | « Elle donne un ordre » | "Mets ton manteau.", "Lave-toi les mains." |
| 3 | « Elle raconte » | "Ma sœur joue au ballon.", "Les oiseaux chantent." |
| 3 | « Elle donne un ordre » | "Viens avec moi.", "Écoute bien la consigne." |
| 4 | `indice` | "Cherche « ne » ou « n' », avec « pas » ou « plus »." |

## Accepté

- Les 30 classements sont justes. Types et formes sont sur des plateaux distincts, sans « ! » sur un plateau de types.
- Une phrase qui raconte et une qui ordonne finissent toutes deux par un point : l'indice demande aussi ce que fait la phrase.
- Les termes exacts sont dans l'explication. « Pas négative » et « Pas exclamative » : acceptés.
- Autres indices, supports, explications, titre et consigne : acceptés.

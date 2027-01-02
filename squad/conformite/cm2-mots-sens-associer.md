# Texte : cm2-mots-sens-associer

- **Juge** : `nadia-prof`, 2027-01-02, sprint s07 (S7-7)
- **Objet** : `adapters/adapter-content/src/main/resources/contenu/cm2-mots-sens-associer.yaml` et sa ligne de `catalogue.yaml`, `73b17394`, puis `df42f303`.
  Contenu neuf (R9), relu en entier
- **Critères** : `criteres-prealables.md` (sections 2, 3, 12 et 15, CC1 à CC5, ligne `-18`). Écran : `ecran-associer.md`
- **Verdict** : **VALIDE** le 2027-01-02, réserves MOT-R1 et MOT-R2 levées
- **Couverture** : `FRA-CM2-18`. Neuf mots, deux sens chacun : toute la ligne.

## Réserves levées

Textes de `df42f303` identiques aux textes acceptés d'avance, comparés par script, espaces comprises. Rien d'autre n'a changé dans le
paquet. Rejoué en entier aux trois fenêtres le 2027-01-02, jar construit depuis `63dc62a9`, sans défaut.

- **MOT-R1** : la consigne et l'indice disent « le mot entre guillemets ».
- **MOT-R2** : l'explication du plateau 3 oppose la lumière du soleil et le sens figuré de « briller ».

## Dictionnaire de chaque sens

Wiktionnaire français (`fr.wiktionary.org`), article du mot, lu le 2027-01-02. Les 18 sens et les trois cibles en trop y sont.
Aucun autre dictionnaire n'a été consulté.

| Mot | Sens propre, dans l'article | Sens figuré ou abstrait, dans l'article | Cible en trop |
|---|---|---|---|
| dévorer | « manger avidement » | « Lire avec avidité », figuré | |
| racine | « Organe végétal, généralement souterrain » | « Principe du commencement de certaines choses ; origine », figuré | |
| clé | « Instrument de métal que l'on introduit dans une serrure » | « Ce qui permet l'accès à quelque chose », exemple : « la clé de la réussite » | « Caractère disposé au commencement d'une portée » |
| sommet | « Partie la plus élevée de quelque chose » | « Degré le plus haut » | |
| froid | « De basse température » | « réservé, indifférent », figuré, étendu à l'air et au ton | |
| poids | « Pesanteur, qualité de ce qui est pesant » | « Importance ; considération ; force », figuré | « Boule de métal que l'on lance » |
| fruit | « Organe [...] contenant une ou plusieurs graines » | « Effet ou résultat d'une cause », figuré | |
| briller | « Émettre une lumière vive » | « Exceller », figuré | |
| cœur | « Organe musculaire [...] assurant la circulation sanguine » | « Milieu [...] d'une ville, centre », par analogie | « Une des quatre enseignes d'un jeu de cartes » |

## Accepté

- Aucun sens ne convient à l'autre phrase du même mot, et aucune cible en trop ne convient à une phrase du plateau.
- CC1 : 9 phrases sur 18 ont un sens figuré ou abstrait, la moitié demandée.
- « Le soleil brille dans le ciel » est aussi dans `cm1-reperes`, où l'enfant cherche le point final : ce n'est pas le même item.

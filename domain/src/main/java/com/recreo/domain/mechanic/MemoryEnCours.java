package com.recreo.domain.mechanic;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.IntStream;

/**
 * Un memory en cours de partie (ADR-0008) : ni cœur, ni erreur, ni révélation. Immuable, et l'état ne s'obtient
 * qu'en jouant. Une action sans effet rend le même objet.
 */
public final class MemoryEnCours {

    /** M3d. */
    public static final int ESSAIS_AVANT_AIDE = 6;

    /** Une paire trouvée et ce qu'elle se lit (M3c). */
    private record Trouvee(int premiere, int seconde, String lecture) {
    }

    private final PlateauMemory plateau;
    private final List<Trouvee> trouvees;
    private final List<Integer> retournees;
    private final int essaisSansPaire;
    private final OptionalInt derniere;

    private MemoryEnCours(PlateauMemory plateau, List<Trouvee> trouvees, List<Integer> retournees,
            int essaisSansPaire, OptionalInt derniere) {
        this.plateau = plateau;
        this.trouvees = List.copyOf(trouvees);
        this.retournees = List.copyOf(retournees);
        this.essaisSansPaire = essaisSansPaire;
        this.derniere = derniere;
    }

    public static MemoryEnCours nouveau(PlateauMemory plateau) {
        return new MemoryEnCours(plateau, List.of(), List.of(), 0, OptionalInt.empty());
    }

    public MemoryEnCours retourner(int carte) {
        if (carte < 0 || carte >= nombreDeCartes() || trouvee(carte) || retournee(carte)) {
            return this;
        }
        var touchee = OptionalInt.of(carte);
        if (retournees.size() != 1) {
            return new MemoryEnCours(plateau, trouvees, List.of(carte), essaisSansPaire, touchee);
        }
        int premiere = retournees.getFirst();
        if (plateau.vontEnsemble(premiere, carte)) {
            return avecPaire(premiere, carte, touchee);
        }
        return new MemoryEnCours(plateau, trouvees, List.of(premiere, carte), essaisSansPaire + 1, touchee);
    }

    /** M3d et M3l : sans effet tant que l'aide n'est pas proposée. */
    public MemoryEnCours montrerUnePaire() {
        if (!aideProposee()) {
            return this;
        }
        int premiere = IntStream.range(0, nombreDeCartes()).filter(carte -> !trouvee(carte)).findFirst()
                .orElseThrow();
        int seconde = IntStream.range(0, nombreDeCartes())
                .filter(carte -> !trouvee(carte) && plateau.vontEnsemble(premiere, carte)).findFirst().orElseThrow();
        return avecPaire(premiere, seconde, OptionalInt.empty());
    }

    private MemoryEnCours avecPaire(int premiere, int seconde, OptionalInt touchee) {
        var toutes = new ArrayList<>(trouvees);
        toutes.add(new Trouvee(premiere, seconde, plateau.lecture(premiere, seconde, lectures())));
        return new MemoryEnCours(plateau, toutes, List.of(), 0, touchee);
    }

    public int nombreDeCartes() {
        return plateau.cartes().size();
    }

    public boolean trouvee(int carte) {
        return trouvees.stream().anyMatch(paire -> paire.premiere() == carte || paire.seconde() == carte);
    }

    public boolean retournee(int carte) {
        return retournees.contains(carte);
    }

    /** M3f : vide pour une carte cachée. */
    public Optional<String> texte(int carte) {
        return trouvee(carte) || retournee(carte) ? Optional.of(plateau.cartes().get(carte)) : Optional.empty();
    }

    /** La dernière carte touchée, où le clavier garde le focus (M3m). */
    public OptionalInt derniere() {
        return derniere;
    }

    /** Vrai quand deux cartes qui ne vont pas ensemble restent visibles (M3b). */
    public boolean deuxDifferentes() {
        return retournees.size() == 2;
    }

    public boolean aideProposee() {
        return essaisSansPaire >= ESSAIS_AVANT_AIDE && !toutTrouve();
    }

    /** La paire à dire : la dernière trouvée, tant qu'aucune carte n'est retournée. */
    public Optional<String> annonce() {
        return retournees.isEmpty() && !trouvees.isEmpty()
                ? Optional.of(trouvees.getLast().lecture())
                : Optional.empty();
    }

    /** Les paires trouvées, dans l'ordre (M3k). */
    public List<String> lectures() {
        return trouvees.stream().map(Trouvee::lecture).toList();
    }

    public boolean toutTrouve() {
        return trouvees.size() * 2 == nombreDeCartes();
    }
}

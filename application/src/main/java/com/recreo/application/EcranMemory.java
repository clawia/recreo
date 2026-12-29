package com.recreo.application;

import com.recreo.domain.content.Jeu;
import com.recreo.domain.mechanic.MemoryEnCours;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.IntStream;

/**
 * Tout ce que le gabarit du memory affiche. Il ne reçoit le texte d'aucune carte cachée, ni la lecture d'une paire
 * non trouvée (M3f).
 *
 * @param annonce la paire à dire en tête, voir {@link MemoryEnCours#annonce()}
 * @param lectures les paires trouvées (M3k)
 */
public record EcranMemory(Jeu jeu, List<Carte> cartes, Optional<String> annonce, List<String> lectures,
        boolean deuxDifferentes, boolean aide, boolean toutTrouve) {

    private static final int PAIRES_SUR_TROIS_COLONNES_AU_PLUS = 6;

    public enum Etat { CACHEE, RETOURNEE, TROUVEE }

    /**
     * @param texte vide tant que la carte est cachée
     * @param focus la dernière carte touchée (M3m)
     */
    public record Carte(int rang, String texte, Etat etat, boolean focus) {
    }

    public static EcranMemory de(Jeu jeu, MemoryEnCours memory) {
        OptionalInt derniere = memory.derniere();
        var cartes = IntStream.range(0, memory.nombreDeCartes())
                .mapToObj(i -> new Carte(i, memory.texte(i).orElse(""),
                        memory.trouvee(i) ? Etat.TROUVEE : memory.retournee(i) ? Etat.RETOURNEE : Etat.CACHEE,
                        derniere.isPresent() && derniere.getAsInt() == i))
                .toList();
        return new EcranMemory(jeu, cartes, memory.annonce(), memory.lectures(), memory.deuxDifferentes(),
                memory.aideProposee(), memory.toutTrouve());
    }

    /** B9 : 3 colonnes jusqu'à 6 paires, 4 au-delà. */
    public int colonnes() {
        return cartes.size() > 2 * PAIRES_SUR_TROIS_COLONNES_AU_PLUS ? 4 : 3;
    }
}

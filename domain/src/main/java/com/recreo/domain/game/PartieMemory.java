package com.recreo.domain.game;

import com.recreo.domain.content.Jeu;
import com.recreo.domain.mechanic.MemoryEnCours;
import com.recreo.domain.mechanic.PlateauMemory;
import java.util.random.RandomGenerator;

/** Une partie de memory : un seul plateau (E9), sans cœurs (V8). Immuable. */
public final class PartieMemory implements Jouee {

    private final Jeu jeu;
    private final MemoryEnCours memory;
    private final boolean finie;

    private PartieMemory(Jeu jeu, MemoryEnCours memory, boolean finie) {
        this.jeu = jeu;
        this.memory = memory;
        this.finie = finie;
    }

    public static PartieMemory nouvelle(Jeu jeu, RandomGenerator hasard) {
        var plateau = (PlateauMemory) jeu.paquet().source().tirer(jeu.nombreDeManches(), hasard).getFirst();
        return new PartieMemory(jeu, MemoryEnCours.nouveau(plateau), false);
    }

    public PartieMemory retourner(int carte) {
        return avec(memory.retourner(carte));
    }

    public PartieMemory montrerUnePaire() {
        return avec(memory.montrerUnePaire());
    }

    /** "Continuer", une fois tout trouvé. */
    public PartieMemory continuer() {
        return finie || !memory.toutTrouve() ? this : new PartieMemory(jeu, memory, true);
    }

    private PartieMemory avec(MemoryEnCours suivant) {
        return finie || suivant == memory ? this : new PartieMemory(jeu, suivant, false);
    }

    @Override
    public Jeu jeu() {
        return jeu;
    }

    @Override
    public boolean finie() {
        return finie;
    }

    public MemoryEnCours memory() {
        return memory;
    }
}

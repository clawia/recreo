package com.recreo.domain.content;

import com.recreo.domain.mechanic.Mecanique;
import java.util.Optional;
import java.util.Random;

/** Une entrée du catalogue : un paquet joué avec une mécanique. */
public record Jeu(
        String id,
        String titre,
        String consigne,
        Optional<String> consigneAdulte,
        Mecanique mecanique,
        Paquet paquet,
        int nombreDeManches) {

    private static final int PLATEAUX_AU_MOINS = 3;
    private static final int PLATEAUX_AU_PLUS = 5;

    public Jeu {
        var manches = paquet.source().toutes(new Random(0));
        for (var manche : manches) {
            if (!mecanique.manche().isInstance(manche)) {
                throw new IllegalArgumentException("la mécanique " + mecanique.id() + " ne sait pas jouer "
                        + manche.id() + " du paquet " + paquet.id());
            }
        }
        // E9 pour les plateaux.
        if (mecanique == Mecanique.ASSOCIER && (nombreDeManches < PLATEAUX_AU_MOINS
                || nombreDeManches > Math.min(PLATEAUX_AU_PLUS, manches.size()))) {
            throw new IllegalArgumentException("une partie à associer compte " + PLATEAUX_AU_MOINS + " à "
                    + PLATEAUX_AU_PLUS + " plateaux, sans dépasser ceux du paquet " + paquet.id());
        }
        if (mecanique == Mecanique.MEMORY && nombreDeManches != 1) {
            throw new IllegalArgumentException("une partie de memory compte un seul plateau");
        }
    }
}

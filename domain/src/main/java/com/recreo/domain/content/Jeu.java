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

    public Jeu {
        for (var question : paquet.source().toutes(new Random(0))) {
            if (!mecanique.question().isInstance(question)) {
                throw new IllegalArgumentException("la mécanique " + mecanique.id() + " ne sait pas jouer "
                        + question.id() + " du paquet " + paquet.id());
            }
        }
    }
}

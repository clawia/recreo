package com.recreo.application;

import com.recreo.domain.content.Jeu;
import com.recreo.domain.mechanic.Disposition;
import com.recreo.domain.mechanic.QuestionEnCours;
import java.util.Random;

/**
 * Tout ce qu'un gabarit de question affiche. Il ne lit ni la session ni le hasard, donc le jeu et le
 * contrôle d'écran emploient le même gabarit (ADR-0002).
 *
 * @param numero rang de la question, à partir de 1
 */
public record Ecran(Jeu jeu, int numero, int total, int coeurs, QuestionEnCours question) {

    /** Lue sur tout le paquet. L'ordre du tirage n'y change rien, d'où la graine fixe. */
    public Disposition disposition() {
        return Disposition.de(jeu.paquet().source().toutes(new Random(0)));
    }
}

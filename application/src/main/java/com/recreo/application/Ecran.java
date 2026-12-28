package com.recreo.application;

import com.recreo.domain.content.Jeu;
import com.recreo.domain.mechanic.QuestionEnCours;

/**
 * Tout ce qu'un gabarit de question affiche. Il ne lit ni la session ni le hasard, donc le jeu et le
 * contrôle d'écran emploient le même gabarit (ADR-0002).
 *
 * @param numero rang de la question, à partir de 1
 */
public record Ecran(Jeu jeu, int numero, int total, int coeurs, QuestionEnCours question) {
}

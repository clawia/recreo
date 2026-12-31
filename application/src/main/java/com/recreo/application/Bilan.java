package com.recreo.application;

import com.recreo.domain.content.Jeu;
import com.recreo.domain.mechanic.Question;
import com.recreo.domain.mechanic.QuestionASituer;
import java.util.List;
import java.util.Locale;

/** Ce que l'écran de fin affiche (E10). */
public record Bilan(Jeu jeu, int trouveesDuPremierCoup, int jouees, List<Question> aRevoir) {

    /** Ce que la partie compte, au singulier : « question » ou « plateau » (M2n). */
    public String unite() {
        return Ecran.unite(jeu).toLowerCase(Locale.FRENCH);
    }

    /** La droite d'une question à revoir, pour la mécanique droite graduée seulement (M7o). */
    public DroiteGraduee droite(Question question) {
        return DroiteGraduee.revue((QuestionASituer) question);
    }
}

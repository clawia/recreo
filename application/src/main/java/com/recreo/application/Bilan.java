package com.recreo.application;

import com.recreo.domain.content.Jeu;
import com.recreo.domain.mechanic.Question;
import java.util.List;
import java.util.Locale;

/** Ce que l'écran de fin affiche (E10). */
public record Bilan(Jeu jeu, int trouveesDuPremierCoup, int jouees, List<Question> aRevoir) {

    /** Ce que la partie compte, au singulier : « question » ou « plateau » (M2n). */
    public String unite() {
        return Ecran.unite(jeu).toLowerCase(Locale.FRENCH);
    }
}

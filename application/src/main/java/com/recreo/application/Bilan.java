package com.recreo.application;

import com.recreo.domain.content.Jeu;
import com.recreo.domain.mechanic.Question;
import java.util.List;

/** Ce que l'écran de fin affiche (E10). */
public record Bilan(Jeu jeu, int trouveesDuPremierCoup, int jouees, List<Question> aRevoir) {
}
